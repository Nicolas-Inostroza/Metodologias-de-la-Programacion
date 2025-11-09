package controller.gameStates

import armas.IArma
import controller.IController
import entidades.personajes.IPersonaje
import exceptions.statesExceptions.StateException
import hechizos.IHechizos
abstract class AbstractGameState extends IState {
  /**
   * action is the function that receives the player input and makes the controller change state depending on the
   * respective input.
   * @param input Input given by the players.
   */
  def action(input:Int):Unit={

  }

  /**
   *WeaponState methods.
   */
  def selectChar(input:Int):Unit = throw StateException("Not in the WeaponState")
  def changeWeapon(newWeapon:Option[IArma]): Unit= throw StateException("Not in the WeaponState")
  def unequipWeapon():Unit = throw StateException("Not in the WeaponState")
  def equipSpell(newSpell: Option[IHechizos]): Unit = throw StateException("Not in the WeaponState")
  def checkWeapon:Option[IArma] = throw StateException("Not in the WeaponState")
  def checkSpell:String = throw StateException("Not in the WeaponState")
  def goBack():Unit = throw StateException("Not in the WeaponState")
  /** --------------------------------------------------- */

  /**
   * PartyState methods.
   */
  def removeFromParty(input:Int):Unit = throw StateException("Not in the PartyState")
  def addToParty(character:IPersonaje):Unit = throw StateException("Not in the PartyState")
  /** -------------------------------------------------------- */




  /**
   * showTeam is a function that allows to print each member of the team. It was not required for the purpose of this
   * project but it was done in order to not repeat code each time it was needed.
   * @param ct This is the game controller.
   */
  def showTeam(ct:IController):Unit={
    println("Your team:")
    if (ct.getParty().getParty.nonEmpty){
      var counter = 1
      for(char<-ct.getParty().getParty){
        println(counter,"-",char)
        counter+=1
      }
    }
  }
}
