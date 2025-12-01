package empleados;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.regex.Pattern;

public class Validaciones {


    public static String validateNombres(String s) {
        if (s == null || s.trim().isEmpty()) return "Nombres es obligatorio.";
        String t = s.trim();
        if (t.length() < 3 || t.length() > 25) return "Nombres debe tener entre 3 y 25 caracteres.";
        if (!Pattern.matches("^[A-Za-zÁÉÍÓÚáéíóúÑñ\\s'-]+$", t)) return "Nombres contiene caracteres inválidos.";
        return null;
    }

    public static String validateApellidos(String s) {
        if (s == null || s.trim().isEmpty()) return "Apellidos es obligatorio.";
        String t = s.trim();
        if (t.length() < 6 || t.length() > 18) return "Apellidos debe tener entre 6 y 18 caracteres.";
        if (!Pattern.matches("^[A-Za-zÁÉÍÓÚáéíóúÑñ\\s'-]+$", t)) return "Apellidos contiene caracteres inválidos.";
        return null;
    }

    public static String validateDireccion(String s) {
        if (s == null || s.trim().isEmpty()) return "Dirección es obligatoria.";
        String t = s.trim();
        if (t.length() < 10 || t.length() > 75) return "Dirección debe tener entre 10 y 75 caracteres.";
        return null;
    }

    public static String validateTelefono(String s) {
        if (s == null || s.trim().isEmpty()) return "Teléfono es obligatorio.";
        String t = s.trim();
        if (!t.matches("^\\d+$")) return "Teléfono debe contener solo dígitos.";
        if (t.length() != 8) return "Teléfono debe tener exactamente 8 dígitos (formato local en El Salvador).";

        char first = t.charAt(0);
        if (first != '6' && first != '7' && first != '2') {
            return "Teléfono no inicia con dígito válido para El Salvador (esperado 2, 6 o 7).";
        }

        int prefix4 = Integer.parseInt(t.substring(0, 4));
        boolean ok = false;

        if ((prefix4 >= 7720 && prefix4 <= 7739) ||
                (prefix4 >= 7200 && prefix4 <= 7299) ||
                (prefix4 >= 7000 && prefix4 <= 7099)) ok = true;

        if ((prefix4 >= 7740 && prefix4 <= 7759) ||
                (prefix4 >= 7740 && prefix4 <= 7799)) ok = ok || true;

        if ((prefix4 >= 7760 && prefix4 <= 7779) ||
                (prefix4 >= 7300 && prefix4 <= 7449)) ok = ok || true;

        if ((prefix4 >= 7780 && prefix4 <= 7784) ||
                (prefix4 >= 7450 && prefix4 <= 7459)) ok = ok || true;

        if (!ok) {
            return "Teléfono no coincide con rangos/prefijos conocidos de operadores autorizados en El Salvador.";
        }

        return null;
    }

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+" +
                    "@[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?" +
                    "(?:\\.[a-zA-Z]{2,})+$"
    );

    public static String validateEmail(String s) {
        if (s == null || s.trim().isEmpty()) return "Correo electrónico es obligatorio.";
        String t = s.trim();
        if (!EMAIL_PATTERN.matcher(t).matches()) return "Correo electrónico no cumple el formato estándar.";
        return null;
    }

    public static String validateFechaNacimiento(String s) {
        if (s == null || s.trim().isEmpty()) return "Fecha de nacimiento es obligatoria.";
        String t = s.trim();

        if (!t.matches("^\\d{2}/\\d{2}/\\d{4}$")) return "Fecha debe tener formato DD/MM/YYYY.";

        String[] parts = t.split("/");
        int dd = Integer.parseInt(parts[0]);
        int mm = Integer.parseInt(parts[1]);
        int yyyy = Integer.parseInt(parts[2]);

        if (mm < 1 || mm > 12) return "Mes inválido en la fecha de nacimiento.";
        int maxDay;
        switch (mm) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                maxDay = 31; break;
            case 4: case 6: case 9: case 11:
                maxDay = 30; break;
            case 2:
                boolean isLeap = (yyyy % 4 == 0 && (yyyy % 100 != 0 || yyyy % 400 == 0));
                maxDay = isLeap ? 29 : 28;
                break;
            default:
                return "Mes inválido.";
        }

        if (dd < 1 || dd > maxDay) return String.format("Día inválido para %02d/%04d.", mm, yyyy);

        LocalDate today = LocalDate.now();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate birth;
        try {
            birth = LocalDate.parse(t, fmt);
        } catch (DateTimeParseException ex) {
            return "Fecha de nacimiento no parseable.";
        }

        int edad = today.getYear() - birth.getYear();
        if (birth.plusYears(edad).isAfter(today)) edad--;

        if (edad < 18) return "El empleado debe tener al menos 18 años.";
        if (edad > 65) return "Edad máxima permitida (razonable) es 65 años.";
        return null;
    }
}

