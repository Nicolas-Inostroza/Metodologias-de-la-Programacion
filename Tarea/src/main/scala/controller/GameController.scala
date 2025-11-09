package controller

import armas.IArma
import controller.gameStates.{IState, StartState}
import entidades.enemigos.IEnemigo
import entidades.personajes.IPersonaje
import hechizos.IHechizos
import party.{IParty, Party}
import turnsheduler.{ITurnSheduler, TurnSheduler}

/**
 *The GameController is the one the player should interact with in order to play the game.
 * The controller has the party of character the player chooses, with their equipement(weapon and/or spells), and
 * the state of the game.
 *
 *
 */
class GameController extends IController {


  /**
   * variables which save the state of the game aswell as the Party and turnsheduler in use.
   * tovictory is a counter with how many time a WanderState has to resolve in order to win.
   */
  private var gameState:IState = _

  private val characters: IParty = new Party()

  private var tovictory = 10

  private var turns:ITurnSheduler = _


  /**
   * This method allows to change the game current state.
   * @param st The state to which the game has to change
   */
  def changeState(st: IState): Unit = {
    gameState = st
  }

  /**
   * getter that returns the actuel gamestate.
   * @return gameState
   */
  def getState:IState=gameState
  /**
   * A getter that returns the party of characters.
   * @return The party
   */
  def getParty(): IParty = {
    characters
  }


  /**
   * A getter that returns the tovictory counter.
   * @return tovictory
   */
  def getToVictory:Int={
    tovictory
  }

  /**
   * Method that allows to decrease the counter.
   */
  def subsToVictory:Unit={
    tovictory -=1
  }

  /**
   * A getter that returns the turnsheduler in use.
   * @return The turnsheduler
   */
  def getTurns:ITurnSheduler={
    turns
  }

  /**
   * Method called when the game passes to the combat State. It initialize a new Turnsheduler.
   * @param party The party created
   * @param enemy The enemy to fight
   */
  def startTurns(party:IParty,enemy:IEnemigo):Unit={
    turns = new TurnSheduler(party,enemy)
  }

  /**
   * Lets the player make the corresponding action of the state
   * @param input player input
   */
  def action(input: Int): Unit = {
    gameState.action(input)
  }

  /**
   *WeaponState methods.
   */
  def selectChar(input:Int):Unit = gameState.selectChar(input)
  def changeWeapon(newWeapon:Option[IArma]): Unit = gameState.changeWeapon(newWeapon)
  def unequipWeapon():Unit = gameState.unequipWeapon()
  def equipSpell(newSpell: Option[IHechizos]): Unit = gameState.equipSpell(newSpell)
  def checkWeapon:Option[IArma] = gameState.checkWeapon
  def checkSpell:String = gameState.checkSpell
  def goBack():Unit = gameState.goBack()
  /** --------------------------------------------------- */

  /**
   * PartyState methods.
   */
  def removeFromParty(input:Int):Unit = gameState.removeFromParty(input)
  def addToParty(character:IPersonaje):Unit = gameState.addToParty(character)


  /**
   * Allows the start of the game the moment the controller is created.
   */
 changeState(new StartState(this))
}
