package com.zara.e2e.userinterfaces;

import com.zara.e2e.utils.Constants;
import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

@DefaultUrl("#HOST" + Constants.PATH_TEMPLATES)
public class TemplatesPage extends PageObject {

    public static final String URL = Constants.BASE_URL + Constants.PATH_TEMPLATES;

    public static final Target TITLE =
            Target.the("título de templates").locatedBy("#templates-title");

    public static final Target NAME_INPUT =
            Target.the("campo nombre template").locatedBy("#template-name");
    public static final Target CATEGORY_SELECT =
            Target.the("select categoría template").locatedBy("#template-category");
    public static final Target DESCRIPTION_INPUT =
            Target.the("campo descripción template").locatedBy("#template-description");
    public static final Target CREATE_BUTTON =
            Target.the("botón crear template").locatedBy("#template-create");
    public static final Target REFRESH_BUTTON =
            Target.the("botón refrescar templates").locatedBy("#templates-refresh");
    public static final Target MESSAGE =
            Target.the("mensaje de templates").locatedBy("#templates-message");
    public static final Target SUCCESS_MESSAGE =
            Target.the("confirmación de creación de template").locatedBy("#templates-message.success");
    public static final Target ERROR_MESSAGE =
            Target.the("error de templates").locatedBy("#templates-message.error");
    public static final Target TABLE =
            Target.the("tabla de templates").locatedBy("#templates-table");
    public static final Target TABLE_BODY =
            Target.the("cuerpo tabla templates").locatedBy("#templates-tbody");
    public static final Target ALL_ROWS =
            Target.the("filas de templates").locatedBy("#templates-tbody tr[data-testid='template-row']");

    public static Target rowByName(String name) {
        return Target.the("fila de template " + name)
                .locatedBy(String.format(
                        "//tbody[@id='templates-tbody']/tr[td[@data-testid='template-cell-name' and normalize-space()='%s']]",
                        name));
    }

    public static Target categoryForRow(String name) {
        return Target.the("categoría del template " + name)
                .locatedBy(String.format(
                        "//tbody[@id='templates-tbody']/tr[td[@data-testid='template-cell-name' and normalize-space()='%s']]/td[3]",
                        name));
    }
}
