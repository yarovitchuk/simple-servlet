package ru.javavitchuk.listener;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import ru.javavitchuk.dao.TodoRepository;
import ru.javavitchuk.service.TodoService;

@WebListener
public class InitializeDIListener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        var todoRepo = new TodoRepository();
        var todoService = new TodoService(todoRepo);
        var objectMapper = new ObjectMapper();

        var context = sce.getServletContext();
        context.setAttribute(TodoService.NAME, todoService);
        context.setAttribute("objectMapper", objectMapper);
    }
}
