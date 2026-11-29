package com.zara.e2e.userinterfaces;

import com.zara.e2e.utils.Constants;
import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

@DefaultUrl("#HOST" + Constants.PATH_DASHBOARD)
public class DashboardPage extends PageObject {

    public static final String URL = Constants.BASE_URL + Constants.PATH_DASHBOARD;

    public static final Target TITLE =
            Target.the("título del dashboard").locatedBy("#dashboard-title");

    public static final Target CURRENT_USER =
            Target.the("usuario actual").locatedBy("#current-user");

    public static final Target LOGOUT_BUTTON =
            Target.the("botón cerrar sesión").locatedBy("#logout-button");

    public static final Target NAV_DASHBOARD =
            Target.the("nav Dashboard").locatedBy("#nav-dashboard");
    public static final Target NAV_USERS =
            Target.the("nav Usuarios").locatedBy("#nav-users");
    public static final Target NAV_ROLES =
            Target.the("nav Roles").locatedBy("#nav-roles");
    public static final Target NAV_CATEGORIES =
            Target.the("nav Categorías").locatedBy("#nav-categories");
    public static final Target NAV_TEMPLATES =
            Target.the("nav Templates").locatedBy("#nav-templates");
    public static final Target NAV_SALES =
            Target.the("nav Ventas").locatedBy("#nav-sales");

    public static final Target MESSAGE =
            Target.the("mensaje del dashboard").locatedBy("#dashboard-message");

    public static final Target STAT_USERS =
            Target.the("estadística de usuarios").locatedBy("#stat-users-count");
    public static final Target STAT_ROLES =
            Target.the("estadística de roles").locatedBy("#stat-roles-count");
    public static final Target STAT_CATEGORIES =
            Target.the("estadística de categorías").locatedBy("#stat-categories-count");
    public static final Target STAT_TEMPLATES =
            Target.the("estadística de templates").locatedBy("#stat-templates-count");

    public static Target navLinkFor(String section) {
        return Target.the("enlace navegación " + section).locatedBy("#nav-" + section.toLowerCase());
    }
}
