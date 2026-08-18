package factories;

import models.BotDifficultyLevel;
import strategies.BotPlayingStrategy;
import strategies.RandomBotPlayingStrategy;

public class BotPlayingStrategyFactory {
    public static BotPlayingStrategy getStrategyForDifficultyLevel(BotDifficultyLevel botDifficultyLevel) {
        return new RandomBotPlayingStrategy();
//        return null;
    }
}
