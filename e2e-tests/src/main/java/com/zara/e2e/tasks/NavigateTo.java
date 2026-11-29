package com.zara.e2e.tasks;

import com.zara.e2e.interactions.Wait;
import com.zara.e2e.userinterfaces.DashboardPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

/**
 * Navega a una sección del dashboard usando la barra lateral/nav.
 */
public class NavigateTo implements Task {

    public enum Section {
        DASHBOARD("dashboard"),
        USERS("users"),
        ROLES("roles"),
        CATEGORIES("categories"),
        TEMPLATES("templates"),
        SALES("sales");

        public final String id;
        Section(String id) { this.id = id; }

        public static Section from(String input) {
            if (input == null) throw new IllegalArgumentException("sección nula");
            String key = input.trim().toLowerCase();
            switch (key) {
                case "dashboard":  return DASHBOARD;
                case "usuarios":
                case "users":      return USERS;
                case "roles":      return ROLES;
                case "categorías":
                case "categorias":
                case "categories": return CATEGORIES;
                case "templates":  return TEMPLATES;
                case "ventas":
                case "sales":      return SALES;
                default:
                    throw new IllegalArgumentException("Sección no soportada: " + input);
            }
        }
    }

    private final Section section;

    public NavigateTo(Section section) { this.section = section; }

    public static NavigateTo the(Section section) {
        return Tasks.instrumented(NavigateTo.class, section);
    }

    public static NavigateTo section(String name) {
        return Tasks.instrumented(NavigateTo.class, Section.from(name));
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(DashboardPage.navLinkFor(section.id)),
                Wait.demoPause()
        );
    }
}
