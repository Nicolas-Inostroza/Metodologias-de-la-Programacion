package controller.gameStates

import controller.{GameController, IController}


/**
 * The EndState represents the end of the game either a victory or a lose.
 * @param ct The game controller
 *
 */
class EndState(ct:IController) extends AbstractGameState {

  /**
   * Consult in order to check if the EndState was trigger by the victory event or not and send the correct message.
   */
  private val victoria = ct.getParty().derrotados

  if(victoria){
    println("CONGRATULATION HEROES YOU COMPLETED THE DUNGEON!!!!!!!")

  }
  else{println("YOU FAILED...")}
  println("Play Again?")
  println("1-yes")
  println("2-no")


  /**
   * In this case action is a function that allows the player to choose between a new game or not
   * @param input Input the user gives.
   */
  override def action(input:Int): Unit = {
    if(input==1){
      ct.changeState(new StartState(new GameController))

    }
  }
}
