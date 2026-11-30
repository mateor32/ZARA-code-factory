package com.zara.e2e.userinterfaces;

import com.zara.e2e.utils.Constants;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;

@DefaultUrl("#HOST" + Constants.PATH_LOGIN)
public class LoginPage extends PageObject {

    public static final String URL = Constants.BASE_URL + Constants.PATH_LOGIN;

    public static final Target EMAIL_INPUT =
            Target.the("campo correo de login").locatedBy("#login-email");

    public static final Target PASSWORD_INPUT =
            Target.the("campo contraseña de login").locatedBy("#login-password");

    public static final Target SUBMIT_BUTTON =
            Target.the("botón Ingresar").locatedBy("#login-submit");

    public static final Target MESSAGE =
            Target.the("mensaje de login").locatedBy("#login-message");
    public static final Target ERROR_MESSAGE =
            Target.the("error de login").locatedBy("#login-message.error");

    public static final Target REGISTER_LINK =
            Target.the("enlace ir al registro").locatedBy("#go-to-register");

    public static final Target TITLE =
            Target.the("título del login").locatedBy("#login-title");
}
