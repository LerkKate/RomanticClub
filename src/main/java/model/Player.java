package model;

import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Player {
    public String name;
    public int countGames;

    public static Player getFromSession(HttpSession session) {
        Player player = (Player) session.getAttribute("player");
        if (player == null) {
            player = new Player();
            session.setAttribute("player", player);
        }
        return player;
    }
public Player incrementGames() {
    this.countGames++;
    return this;
}

    public String setName(String name) {
        this.name = name;
        return name;
    }


}
