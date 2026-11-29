package com.zara.e2e.userinterfaces;

import com.zara.e2e.utils.Constants;
import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

@DefaultUrl("#HOST" + Constants.PATH_USERS)
public class UsersPage extends PageObject {

    public static final String URL = Constants.BASE_URL + Constants.PATH_USERS;

    public static final Target TITLE =
            Target.the("título de usuarios").locatedBy("#users-title");

    public static final Target NAME_INPUT =
            Target.the("campo nombre usuario").locatedBy("#user-name");
    public static final Target EMAIL_INPUT =
            Target.the("campo correo usuario").locatedBy("#user-email");
    public static final Target PASSWORD_INPUT =
            Target.the("campo contraseña usuario").locatedBy("#user-password");
    public static final Target ROLE_SELECT =
            Target.the("select rol usuario").locatedBy("#user-role");
    public static final Target CREATE_BUTTON =
            Target.the("botón crear usuario").locatedBy("#user-create");
    public static final Target REFRESH_BUTTON =
            Target.the("botón refrescar usuarios").locatedBy("#users-refresh");
    public static final Target MESSAGE =
            Target.the("mensaje de usuarios").locatedBy("#users-message");
    public static final Target TABLE =
            Target.the("tabla de usuarios").locatedBy("#users-table");
    public static final Target TABLE_BODY =
            Target.the("cuerpo tabla usuarios").locatedBy("#users-tbody");
    public static final Target ALL_ROWS =
            Target.the("filas de usuarios").locatedBy("#users-tbody tr[data-testid='user-row']");

    public static Target rowByName(String name) {
        return Target.the("fila de usuario " + name)
                .locatedBy(String.format("//tbody[@id='users-tbody']/tr[td[2][normalize-space()='%s']]", name));
    }
}
