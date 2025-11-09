package controller.gameStates

import party.IParty
import controller.IController

/**
 * This is the ConfigState here the player has the option to reconfigure his party, that means removing/adding weapons,
 * character or spells changing the state acordingly. after the player is done it goes to the WanderState.
 * @param ct This is the controller which has the properties of the game.
 */
class ConfigState(ct:IController) extends AbstractGameState {
  val party: IParty = ct.getParty()
  println("What do you want to do?")
  println("1-Equipment")
  println("2-Party")
  println("3-Go to the world")


  /**
   * action receives an Int refering to the option the player wants to take. The numbers are given in the initilization
   * of the State.
   * @param input Input given by the players.
   */
  override def action(input:Int):Unit={
    if(input == 1 && party.getParty.nonEmpty){
      ct.changeState(new WeaponState(ct))
    }else if(input == 2){
      ct.changeState(new PartyState(ct))
    } else if(input == 3 && party.getParty.nonEmpty){
      ct.changeState(new WanderState(ct))
    }
  }
}
