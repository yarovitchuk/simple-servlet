package ru.javavitchuk;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.javavitchuk.model.Todo;
import ru.javavitchuk.service.TodoService;

import java.io.IOException;
import java.util.stream.Collectors;

@WebServlet("/todo/*")
public class TodoServlet extends HttpServlet {

    private TodoService todoService;
    private ObjectMapper mapper;

    @Override
    public void init() {
        var context = getServletContext();
        this.todoService = (TodoService) context.getAttribute(TodoService.NAME);
        this.mapper = (ObjectMapper) context.getAttribute("objectMapper");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        var path = req.getPathInfo();
        if (path == null || !path.startsWith("/")) {
            resp.getOutputStream().println("Error by resolving url");
            return;
        }
        var substring = path.substring(1);
        if (substring.isEmpty()) {
            resp.getOutputStream().println("Error id not resolvable");
            return;
        }

        var id = Integer.parseInt(path.substring(1));
        var todo = todoService.get(id);
        resp.getOutputStream().println(mapper.writeValueAsString(todo));
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        if (req.getPathInfo() != null) {
            resp.getOutputStream().println("Error by resolving url");
            return;
        }

        var body = req.getReader().lines()
                .collect(Collectors.joining(System.lineSeparator()));

        var todo = mapper.readValue(body, Todo.class);
        todo = todoService.create(todo);
        resp.getOutputStream().println(mapper.writeValueAsString(todo));
    }
}
