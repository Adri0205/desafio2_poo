package empleados;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.*;

@WebServlet(name = "empleados.EmployeeRegisterServlet", urlPatterns = {"/register"})
public class RegistroEmpleados extends HttpServlet {

    private static final String SESSION_IDS = "Carnets Generados";
    private static final String SESSION_EMPLOYEES = "Empleados Registrados";

    @Override
    protected void doGet(jakarta.servlet.http.HttpServletRequest req, jakarta.servlet.http.HttpServletResponse resp)
            throws ServletException, IOException {
        resp.sendRedirect(req.getContextPath() + "/register.html");
    }

    @Override
    protected void doPost(jakarta.servlet.http.HttpServletRequest req, jakarta.servlet.http.HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        String action = req.getParameter("action");
        if ("cancel".equalsIgnoreCase(action)) {
            resp.sendRedirect(req.getContextPath() + "/register.html");
            return;
        }

        String nombres = req.getParameter("nombres");
        String apellidos = req.getParameter("apellidos");
        String direccion = req.getParameter("direccion");
        String telefono = req.getParameter("telefono");
        String email = req.getParameter("email");
        String fechaNacimiento = req.getParameter("fechaNacimiento");

        List<String> errores = new ArrayList<>();


        String v;
        v = Validaciones.validateNombres(nombres); if (v != null) errores.add(v);
        v = Validaciones.validateApellidos(apellidos); if (v != null) errores.add(v);
        v = Validaciones.validateDireccion(direccion); if (v != null) errores.add(v);
        v = Validaciones.validateTelefono(telefono); if (v != null) errores.add(v);
        v = Validaciones.validateEmail(email); if (v != null) errores.add(v);
        v = Validaciones.validateFechaNacimiento(fechaNacimiento); if (v != null) errores.add(v);

        if (!errores.isEmpty()) {
            req.setAttribute("errors", errores);
            req.getRequestDispatcher("/result.jsp").forward(req, resp);
            return;
        }

        Empleados emp = new Empleados(nombres.trim(), apellidos.trim(), direccion.trim(),
                telefono.trim(), email.trim(), fechaNacimiento.trim());

        HttpSession session = req.getSession(true);
        @SuppressWarnings("unchecked")
        Set<String> ids = (Set<String>) session.getAttribute(SESSION_IDS);
        if (ids == null) {
            ids = new HashSet<>();
            session.setAttribute(SESSION_IDS, ids);
        }

        String carnet;
        Random rnd = new Random();
        String[] apellidoParts = apellidos.trim().split("\\s+");
        char inicial1 = apellidoParts.length >= 1 && apellidoParts[0].length() > 0 ? Character.toUpperCase(apellidoParts[0].charAt(0)) : 'X';
        char inicial2 = 'X';
        if (apellidoParts.length >= 2 && apellidoParts[1].length() > 0) {
            inicial2 = Character.toUpperCase(apellidoParts[1].charAt(0));
        } else {
            String a0 = apellidoParts[0];
            if (a0.length() >= 2) inicial2 = Character.toUpperCase(a0.charAt(1));
            else inicial2 = inicial1;
        }

        do {
            int num = 1000 + rnd.nextInt(9000);
            carnet = String.format("c-%c%c%04d", inicial1, inicial2, num);
        } while (ids.contains(carnet));
        ids.add(carnet);
        emp.setCarnet(carnet);

        @SuppressWarnings("unchecked")
        List<Empleados> empleados = (List<Empleados>) session.getAttribute(SESSION_EMPLOYEES);
        if (empleados == null) {
            empleados = new ArrayList<>();
            session.setAttribute(SESSION_EMPLOYEES, empleados);
        }
        empleados.add(emp);

        req.setAttribute("employee", emp);
        req.getRequestDispatcher("/result.jsp").forward(req, resp);
    }
}

