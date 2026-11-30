package com.zara.e2e.userinterfaces;

import com.zara.e2e.utils.Constants;
import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

@DefaultUrl("#HOST" + Constants.PATH_REGISTER)
public class RegisterPage extends PageObject {

    public static final String URL = Constants.BASE_URL + Constants.PATH_REGISTER;

    public static final Target NAME_INPUT =
            Target.the("campo nombre de registro").locatedBy("#register-name");

    public static final Target EMAIL_INPUT =
            Target.the("campo correo de registro").locatedBy("#register-email");

    public static final Target PASSWORD_INPUT =
            Target.the("campo contraseña de registro").locatedBy("#register-password");

    public static final Target PASSWORD_CONFIRM_INPUT =
            Target.the("campo confirmación contraseña").locatedBy("#register-password-confirm");

    public static final Target SUBMIT_BUTTON =
            Target.the("botón Registrarme").locatedBy("#register-submit");

    public static final Target MESSAGE =
            Target.the("mensaje de registro").locatedBy("#register-message");
    public static final Target ERROR_MESSAGE =
            Target.the("error de registro").locatedBy("#register-message.error");

    public static final Target LOGIN_LINK =
            Target.the("enlace ir al login").locatedBy("#go-to-login");

    public static final Target TITLE =
            Target.the("título del registro").locatedBy("#register-title");
}
