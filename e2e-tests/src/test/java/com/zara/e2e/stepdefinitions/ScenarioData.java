package com.zara.e2e.stepdefinitions;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/** Names reserved by this scenario only, even if a later assertion fails. */
public final class ScenarioData {
    public record Created(String resource, String name) { }

    private static final ThreadLocal<List<Created>> CURRENT = ThreadLocal.withInitial(ArrayList::new);

    private ScenarioData() { }

    public static void start() { CURRENT.set(new ArrayList<>()); }

    public static void track(String resource, String name) {
        CURRENT.get().add(new Created(resource, name));
    }

    public static List<Created> reverseDependencyOrder() {
        List<Created> result = new ArrayList<>();
        for (String resource : List.of("templates", "categorias", "roles")) {
            CURRENT.get().stream().filter(item -> item.resource().equals(resource)).forEach(result::add);
        }
        return result;
    }

    /** Finds every exact-name match across API pages using the browser's token. */
    public static List<String> idsFor(WebDriver driver, String resource, String name) {
        Object result = ((JavascriptExecutor) driver).executeAsyncScript("""
            const resource = arguments[0], name = arguments[1], done = arguments[arguments.length - 1];
            (async () => {
              const ids = [];
              for (let page = 0; page < 100; page++) {
                const data = await window.zaraApi.request('/api/v1/' + resource + '?page=' + page + '&size=100');
                const rows = Array.isArray(data) ? data : (data.content || []);
                rows.filter(row => (row.nombre || row.name) === name)
                    .forEach(row => ids.push(String(row.id)));
                if (Array.isArray(data) || data.last || rows.length < 100) {
                  done({ids}); return;
                }
              }
              throw new Error('Se alcanzó el límite de paginación al buscar ' + resource);
            })().catch(error => done({error: error.message}));
            """, resource, name);
        if (!(result instanceof Map<?, ?> response)) {
            throw new IllegalStateException("Respuesta inesperada al consultar " + resource);
        }
        if (response.containsKey("error")) {
            throw new IllegalStateException("No se pudo consultar " + resource + ": " + response.get("error"));
        }
        if (!(response.get("ids") instanceof List<?> ids)) {
            throw new IllegalStateException("La consulta no devolvió IDs para " + resource);
        }
        return ids.stream().map(String::valueOf).toList();
    }

    public static void clear() { CURRENT.remove(); }
}
