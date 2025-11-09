package controller.gameStates

import armas.IArma
import entidades.personajes.IPersonaje
import exceptions.statesExceptions.StateException
import hechizos.IHechizos

trait IState {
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
