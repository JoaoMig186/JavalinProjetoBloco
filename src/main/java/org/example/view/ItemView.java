package org.example.view;

import org.example.model.Item;

import java.util.List;
import java.util.Map;

public class ItemView {

    public static String renderList(List<Item> items) {
        StringBuilder html = new StringBuilder("""
                <!DOCTYPE html>
                <html lang="pt">
                <head>
                    <meta charset="UTF-8">
                    <title>Lista de Itens</title>
                    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
                </head>
                <body class="container mt-5">
                    <h1>Lista de Itens</h1>
                    <a href="/items/new" class="btn btn-primary mb-3">Adicionar Novo Item</a>
                    <table class="table table-striped">
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Nome</th>
                                <th>Descrição</th>
                                <th>Ações</th>
                            </tr>
                        </thead>
                        <tbody>
                """);
        for (Item item : items) {
            html.append(String.format("""
                    <tr>
                        <td>%d</td>
                        <td>%s</td>
                        <td>%s</td>
                        <td>
                            <a href="/items/edit/%d" class="btn btn-sm btn-warning">Editar</a>
                            <form action="/items/delete/%d" method="post" style="display:inline;">
                                <button type="submit" class="btn btn-sm btn-danger">Deletar</button>
                            </form>
                        </td>
                    </tr>
                    """, item.getId(), item.getName(), item.getDescription(), item.getId(), item.getId()));
        }
        html.append("""
                        </tbody>
                    </table>
                </body>
                </html>
                """);
        return html.toString();
    }

    public static String renderForm(Map<String, Object> model) {
        Object id = model.get("id");
        String action = id != null ? "/items/edit/" + id : "/items";
        String title = id != null ? "Editar Item" : "Novo Item";
        String name = (String) model.getOrDefault("name", "");
        String description = (String) model.getOrDefault("description", "");

        return String.format("""
                <!DOCTYPE html>
                <html lang="pt">
                <head>
                    <meta charset="UTF-8">
                    <title>%s</title>
                    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
                </head>
                <body class="container mt-5">
                    <h1>%s</h1>
                    <form action="%s" method="post">
                        <div class="mb-3">
                            <label for="name" class="form-label">Nome</label>
                            <input type="text" class="form-control" id="name" name="name" value="%s" required>
                        </div>
                        <div class="mb-3">
                            <label for="description" class="form-label">Descrição</label>
                            <input type="text" class="form-control" id="description" name="description" value="%s" required>
                        </div>
                        <button type="submit" class="btn btn-success">Salvar</button>
                        <a href="/items" class="btn btn-secondary">Cancelar</a>
                    </form>
                </body>
                </html>
                """, title, title, action, name, description);
    }
}
