package cz.appwizards.memogame.resources

sealed class GameState {
    class Prepare : GameState()
    class Play : GameState()
    class Finished : GameState()
}
