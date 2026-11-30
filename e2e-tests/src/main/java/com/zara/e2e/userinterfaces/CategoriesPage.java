package com.zara.e2e.userinterfaces;

import com.zara.e2e.utils.Constants;
import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

@DefaultUrl("#HOST" + Constants.PATH_CATEGORIES)
public class CategoriesPage extends PageObject {

    public static final String URL = Constants.BASE_URL + Constants.PATH_CATEGORIES;

    public static final Target TITLE =
            Target.the("título de categorías").locatedBy("#categories-title");

    public static final Target NAME_INPUT =
            Target.the("campo nombre categoría").locatedBy("#category-name");
    public static final Target DESCRIPTION_INPUT =
            Target.the("campo descripción categoría").locatedBy("#category-description");
    public static final Target CREATE_BUTTON =
            Target.the("botón crear categoría").locatedBy("#category-create");
    public static final Target REFRESH_BUTTON =
            Target.the("botón refrescar categorías").locatedBy("#categories-refresh");
    public static final Target MESSAGE =
            Target.the("mensaje de categorías").locatedBy("#categories-message");
    public static final Target SUCCESS_MESSAGE =
            Target.the("confirmación de creación de categoría").locatedBy("#categories-message.success");
    public static final Target TABLE =
            Target.the("tabla de categorías").locatedBy("#categories-table");
    public static final Target TABLE_BODY =
            Target.the("cuerpo tabla categorías").locatedBy("#categories-tbody");
    public static final Target ALL_ROWS =
            Target.the("filas de categorías").locatedBy("#categories-tbody tr[data-testid='category-row']");

    public static Target rowByName(String name) {
        return Target.the("fila de categoría " + name)
                .locatedBy(String.format(
                        "//tbody[@id='categories-tbody']/tr[td[@data-testid='category-cell-name' and normalize-space()='%s']]",
                        name));
    }
}
