package controller.gameStates

import controller.IController

/**
 * The StartState is the first state you go when the game starts it welcomes you and send you to the ConfigState
 *
 * @param ct This is the controller wich has all the informacion about the game.
 *
 */

class StartState(ct:IController) extends AbstractGameState {
  println("Welcome to the fantasy world.\n Lets start by choosing your team.")
  override def action(input:Int):Unit= {
    ct.changeState(new ConfigState(ct))
  }

}
