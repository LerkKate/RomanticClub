package controller;

import model.GameState;
import model.Player;
import service.GameLogic;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;


@WebServlet(name = "GameServlet", urlPatterns = {"/game"})
public class GameServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html; charset=UTF-8");
        req.setCharacterEncoding("UTF-8");


        HttpSession session = req.getSession();
        GameState gameState = (GameState) session.getAttribute("gameState");

        if (gameState == null) {
            gameState = GameLogic.startGame();
            session.setAttribute("gameState", gameState);
        } else {
            if (gameState.gameOver) {
                boolean pathOfKidness = gameState.isPathOfKind();
                session.setAttribute("pathOfKidness", pathOfKidness);
                String name = (String) session.getAttribute("name");
                session.setAttribute("name", name);
                req.getRequestDispatcher("/WEB-INF/views/result.jsp").
                        forward(req, response);
            } else {
                GameState newState = GameLogic.newStep(gameState, "Продолжить");
                session.setAttribute("gameState", newState);
                if (newState.getCurrentStep() == 1 || newState.getCurrentStep() == 3 || newState.getCurrentStep() == 5) {
                    session.setAttribute("showChoice", true);
                } else {
                    session.setAttribute("showChoice", false);
                }
            }
        }
        req.getRequestDispatcher("/WEB-INF/views/game.jsp").
                forward(req, response);
    }


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse response)
            throws ServletException, IOException {
        // Устанавливаем кодировку
        req.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        // Получаем сессию и объекты игры
        HttpSession session = req.getSession();
        GameState currentState = (GameState) session.getAttribute("gameState");
        Player player = Player.getFromSession(session);

        // Получаем выбор игрока
        String choice = req.getParameter("choice");
        response.setContentType("text/plain;charset=UTF-8");


        // Обработка перезапуска игры
        if ("restart".equals(choice)) {
            session.removeAttribute("gameState");
            session.setAttribute("player", player.incrementGames());
            response.sendRedirect(req.getContextPath() + "/game");
            return;
        }

        try {
            // Обрабатываем выбор игрока
            GameState newState = GameLogic.newStep(currentState, choice);
            session.setAttribute("gameState", newState);
            if (newState.getCurrentStep() == 1 || newState.getCurrentStep() == 3 || newState.getCurrentStep() == 5) {
                session.setAttribute("showChoice", true);
            } else {
                session.setAttribute("showChoice", false);
            }

        } catch (IllegalArgumentException e) {
            // Обработка неверного выбора
            req.setAttribute("error", "Неверный выбор, попробуйте еще раз");
            req.getRequestDispatcher("/WEB-INF/views/game.jsp").forward(req, response);
        }
    }

    public String getResultString(String choice) {
        if ("Доброта".equals(choice)) {
            return "Вы выбрали путь доброты!";
        } else {
            return "Вы выбрали путь хитрости!";
        }
    }
}
