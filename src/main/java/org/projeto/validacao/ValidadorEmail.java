package org.projeto.validacao;

import java.util.regex.Pattern;

public final class ValidadorEmail {

    private static final Pattern EMAIL_VALIDO = Pattern.compile(
            "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
    );

    private ValidadorEmail() {
        // impede instanciação
    }

    public static boolean validar(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return EMAIL_VALIDO.matcher(email.trim()).matches();
    }
}
