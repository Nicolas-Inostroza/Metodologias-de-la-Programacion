package controller

import armas.IArma
import controller.gameStates.IState
import entidades.enemigos.IEnemigo
import entidades.personajes.IPersonaje
import hechizos.IHechizos
import party.IParty
import turnsheduler.ITurnSheduler

trait IController {

  def changeState(st:IState):Unit
  def getParty():IParty
  def getToVictory:Int
  def subsToVictory:Unit
  def getTurns:ITurnSheduler
  def startTurns(party: IParty,enemy: IEnemigo):Unit

  def getState:IState

  def action(input:Int):Unit
  /**
   *WeaponState methods.
   */
  def selectChar(input:Int):Unit
  def changeWeapon(newWeapon:Option[IArma]): Unit
  def unequipWeapon():Unit
  def equipSpell(newSpell: Option[IHechizos]): Unit
  def checkWeapon:Option[IArma]
  def checkSpell:String
  def goBack():Unit
  /** --------------------------------------------------- */

  /**
   * PartyState methods.
   */
  def removeFromParty(input:Int):Unit
  def addToParty(character:IPersonaje):Unit
}
