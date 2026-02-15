package controller;

import model.GameState;
import model.Phrases;
import model.Player;
import model.Text;
import service.GameLogic;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;

import static model.Text.phrases;
import static service.GameLogic.picturePath;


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
            req.getRequestDispatcher("/WEB-INF/views/game.jsp").
                    forward(req, response);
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
                if (newState.getCurrentStep() == 30 || newState.getCurrentStep() == 32 || newState.getCurrentStep() == 34) {
                    if (newState.getCurrentStep() == 30) {
                        session.setAttribute("world", "Маска");
                    }
                    if (newState.getCurrentStep() == 32) {
                        session.setAttribute("world", "Ванильное небо");
                    }
                    if (newState.getCurrentStep() == 34) {
                        session.setAttribute("world", "Гарри Поттер и Дары смерти:часть 2");
                    }
                    session.setAttribute("showPicture", true);
                    session.setAttribute("pathImage", gameState.getPathImage());
                    req.getRequestDispatcher("/WEB-INF/views/labyrinth.jsp").
                            forward(req, response);
                    return;
                }
                if (newState.getCurrentStep() == 36 || newState.getCurrentStep() == 38 || newState.getCurrentStep() == 40 || newState.getCurrentStep() == 42|| newState.getCurrentStep() == 44) {

                    ArrayList<Phrases> variants = phrases.get(newState.getCurrentStep());
                    session.setAttribute("variants",variants);
                    session.setAttribute("correctIndex", 1);
                    session.setAttribute("showPicture", true);
                    session.setAttribute("pathImage", gameState.getPathImage());
                    req.getRequestDispatcher("/WEB-INF/views/keyPhrase.jsp").
                            forward(req, response);
                    return;
                }
                if (!(newState.getCurrentStep() % 2 == 0) && newState.getCurrentStep() < 29) {
                    //session.setAttribute("showPicture", false);
                    session.setAttribute("showPicture", true);
                    session.setAttribute("showChoice", true);
                    session.setAttribute("pathImage", gameState.getPathImage());
                    //session.setAttribute("showChoice", false);
                    req.getRequestDispatcher("/WEB-INF/views/game.jsp").
                            forward(req, response);
                } else {
                    session.setAttribute("showChoice", false);
                    //session.setAttribute("showChoice", true);
                    session.setAttribute("showPicture", false);
                    //session.setAttribute("showPicture", true);
                    req.getRequestDispatcher("/WEB-INF/views/game.jsp").
                            forward(req, response);
//                    if (newState.getCurrentStep() < 29) {
//                        session.setAttribute("showPicture", true);
//                        session.setAttribute("pathImage", gameState.getPathImage());
//                        req.getRequestDispatcher("/WEB-INF/views/game.jsp").
//                                forward(req, response);
//                    }
                }
            }
        }
//        req.getRequestDispatcher("/WEB-INF/views/game.jsp").
//                forward(req, response);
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
            if (!(newState.getCurrentStep() % 2 == 0) && (newState.getCurrentStep() < 29)) {
                session.setAttribute("showChoice", true);
                session.setAttribute("showPicture", true);
                session.setAttribute("pathImage", currentState.getPathImage());
                //session.setAttribute("showChoice", false);
            } else {
                session.setAttribute("showChoice", false);
                //session.setAttribute("showChoice", true);
                if (newState.getCurrentStep() % 2 == 0&& newState.getCurrentStep() >28) {
                    session.setAttribute("showPicture", true);
                    session.setAttribute("pathImage", currentState.getPathImage());
                } else {
                    session.setAttribute("showPicture", false);
                }
            }

        } catch (IllegalArgumentException e) {
            // Обработка неверного выбора
            req.setAttribute("error", "Неверный выбор, попробуйте еще раз");
        }
        req.getRequestDispatcher("/WEB-INF/views/game.jsp").forward(req, response);

    }

    public String getResultString(String choice) {
        if ("Доброта".equals(choice)) {
            return "Вы выбрали путь доброты!";
        } else {
            return "Вы выбрали путь хитрости!";
        }
    }
}
