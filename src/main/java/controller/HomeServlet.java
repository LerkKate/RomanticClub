package controller;

import model.Player;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Text;

import java.io.IOException;
import java.util.HashMap;


@WebServlet(name = "HomeServlet", urlPatterns = {"/home"})
public class HomeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // Получаем или создаем игрока в сессии
        Player.getFromSession(req.getSession());
        HashMap<Integer,String>map = Text.getTexts();
        // Устанавливаем кодировку ответа
        resp.setContentType("text/html; charset=UTF-8");
        req.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(req, resp);
    }

    /**
     * Обработка POST запроса - сохранение имени игрока
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html; charset=UTF-8");

        // Получаем сессию и игрока
        HttpSession session = req.getSession();
        Player player = Player.getFromSession(session);

        // Получаем имя из параметров запроса
        String playerName = req.getParameter("playerName");

        // Проверяем и сохраняем имя
        if (playerName != null && !playerName.isBlank()) {
            player.setName(playerName.trim());
            session.setAttribute("name", playerName);
        } else {
            // Если имя не введено, добавляем сообщение об ошибке
            req.setAttribute("error", "Пожалуйста, введите ваше имя");
            doGet(req, resp);
            return;
        }

        // Перенаправляем на страницу игры
        resp.sendRedirect(req.getContextPath() + "/game");
    }
}
