package com.zara.e2e.userinterfaces;

import com.zara.e2e.utils.Constants;
import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

@DefaultUrl("#HOST" + Constants.PATH_ROLES)
public class RolesPage extends PageObject {

    public static final String URL = Constants.BASE_URL + Constants.PATH_ROLES;

    public static final Target TITLE =
            Target.the("título de roles").locatedBy("#roles-title");

    public static final Target NAME_INPUT =
            Target.the("campo nombre rol").locatedBy("#role-name");
    public static final Target DESCRIPTION_INPUT =
            Target.the("campo descripción rol").locatedBy("#role-description");
    public static final Target CREATE_BUTTON =
            Target.the("botón crear rol").locatedBy("#role-create");
    public static final Target REFRESH_BUTTON =
            Target.the("botón refrescar roles").locatedBy("#roles-refresh");
    public static final Target MESSAGE =
            Target.the("mensaje de roles").locatedBy("#roles-message");
    public static final Target SUCCESS_MESSAGE =
            Target.the("confirmación de creación de rol").locatedBy("#roles-message.success");
    public static final Target TABLE =
            Target.the("tabla de roles").locatedBy("#roles-table");
    public static final Target TABLE_BODY =
            Target.the("cuerpo tabla roles").locatedBy("#roles-tbody");
    public static final Target ALL_ROWS =
            Target.the("filas de roles").locatedBy("#roles-tbody tr[data-testid='role-row']");

    public static Target rowByName(String name) {
        return Target.the("fila de rol " + name)
                .locatedBy(String.format(
                        "//tbody[@id='roles-tbody']/tr[td[@data-testid='role-cell-name' and normalize-space()='%s']]",
                        name));
    }

    public static Target descriptionForRow(String name) {
        return Target.the("descripción del rol " + name)
                .locatedBy(String.format(
                        "//tbody[@id='roles-tbody']/tr[td[@data-testid='role-cell-name' and normalize-space()='%s']]/td[3]",
                        name));
    }

    public static Target deleteButtonForRow(String name) {
        return Target.the("botón eliminar rol " + name)
                .locatedBy(String.format(
                        "//tbody[@id='roles-tbody']/tr[td[@data-testid='role-cell-name' and normalize-space()='%s']]//button[@data-testid='role-delete']",
                        name));
    }
}
