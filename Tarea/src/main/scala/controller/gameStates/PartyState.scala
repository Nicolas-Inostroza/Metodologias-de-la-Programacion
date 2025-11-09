package controller.gameStates

import controller.IController
import entidades.personajes.IPersonaje


/**
 * The PartyState allows the player to perform changes to the party they are using, that being add/remove a character.
 * @param ct The game controller.
 */
class PartyState(ct:IController) extends AbstractGameState {

  /**
   * every time a PartyState is initialized a message showing the player their actual party is shown.
   */
    showTeam(ct)
  /** ---------------------------------------------------------- */

  /**
   * addToParty allows the player to add a character to the party.
    * @param character The character the player wants to add.
   */
  override def addToParty(character:IPersonaje):Unit={
    ct.getParty().agregar(character)
  }

  /**
   * removeFromParty allows the player to remove one of the character in the party.This will only happen if the party
   * will remain with one or more characters.
   * @param input The player inputs the number of the character he wants to remove.
   */
  override def removeFromParty(input:Int):Unit={
    if(ct.getParty().getParty.length !=1) {
      ct.getParty().eliminar(ct.getParty().getParty(input - 1))
    }
  }

  /**
   * Methos that allows the player to go back to the ConfigState.
   */
  override def goBack():Unit={
    ct.changeState(new ConfigState(ct))
  }

}
