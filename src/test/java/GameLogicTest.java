
import model.GameState;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import service.GameLogic;
import static model.Text.*;
import static service.GameLogic.textOnStep;


public class GameLogicTest {
    public GameState gameState;


    @BeforeTest
    public void startGame() {
        initialText();
        finalText();
        gameState = new GameState();
        gameState = GameState.initial();
    }

    @Test
    public void firstStep() {
        Assert.assertTrue(gameState.getCurrentStep()==0);
        Assert.assertTrue(gameState.getMessage().equals(texts.get(0)));
    }

    @Test
    public void evenPass() {
        gameState.nextStep(2,textOnStep(2));
        Assert.assertTrue(gameState.getCurrentStep()==2);
        Assert.assertEquals(texts.get(2),gameState.getMessage());
    }

    @Test
    public void choiceKindness(){
        gameState.incrStat(1,textOnStep(1),0,1);
        Assert.assertTrue(gameState.getCurrentStep()==1);
        Assert.assertEquals(texts.get(1),gameState.getMessage());
        Assert.assertTrue(gameState.getKindness()==1);
    }

    @Test
    public void choiceCunning(){
        gameState.incrStat(1,textOnStep(1),1,0);
        Assert.assertTrue(gameState.getCurrentStep()==1);
        Assert.assertEquals(texts.get(1),gameState.getMessage());
        Assert.assertTrue(gameState.getCunning()==1);
    }

    @Test
    public void moreChoices(){
        gameState.incrStat(1,textOnStep(1),1,0);
        gameState.incrStat(1,textOnStep(1),1,1);
    }

    @Test
    public void finalStep(){
        gameState.incrStat(6,textOnStep(6),2,1);
        GameState newState = GameLogic.newStep(gameState,"test");
        Assert.assertTrue(newState.getCurrentStep()==7);
        Assert.assertEquals(finalText.get("cunning"),newState.getMessage());
    }
}
