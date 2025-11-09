package controller.gameStates

import armas.IArma
import controller.IController
import entidades.IEntidad


/**
 * This State allows the player to make an action with the corresponding character.
 * @param ct This game controller
 */
class PlayerTurnState(ct:IController) extends AbstractGameState {


  /**
   * Start of the turn message.
   */
  println("What do you want this character to do?")
  println("attack")
  println("cast spell (only for mages)")
  println("change weapon")
  println("Who do you want to target?")
  println("1-Ally one")
  println("2-Ally 2")
  println("3-Ally 3")
  println("4-Enemy")

  /**
   * variables in order not to repeat too much text.
   */
  private val characterturn: IEntidad = ct.getTurns.getAtaqueQueue(0)
  private val enemie = ct.getTurns.enemie


  /**
   * Each time a character turn starts the diferent effect caused by spells will happen and if the life is 0 at the end
   * the turn is skipped and the character removed from the turnsheduler.
   */
  if (characterturn.getEffect == "Paralisado"){
    characterturn.apllyEffect()
    ct.getTurns.removeAtaqueQueue(characterturn)
    ct.changeState(new CombatState(ct,enemie))
  }
  characterturn.apllyEffect()
  if (characterturn.getLifePoints==0){
    ct.getTurns.removeCharacter(characterturn)
    ct.getTurns.removeAtaqueQueue(characterturn)
    ct.changeState(new CombatState(ct,enemie))
  }


  /**
   * Allows the character to attack the enemie the party is fighting
   */
  def attack(input:Int):Unit={
    if (input<=ct.getTurns.getTurnQueue.length) {
      ct.getTurns.getAtaqueQueue(0).attack(ct.getTurns.getTurnQueue(input - 1))
      ct.getTurns.removeAtaqueQueue(characterturn)
      ct.changeState(new CombatState(ct, enemie))
    }
  }


  /**
   * Allows the character to cast his equipped spell to the designated target
   */
  def cast(input:Int):Unit={

    if(characterturn.isMage){
      if(input==4){
        characterturn.cast(Some(enemie))
        ct.getTurns.removeAtaqueQueue(characterturn)
        ct.changeState(new CombatState(ct,enemie))

      }
      else if(input <= ct.getTurns.getTurnQueue.length){
        characterturn.cast(Some(ct.getTurns.getTurnQueue(input-1)))
      }
    }
  }

  /**
   * Method that allows the character to change weapons.
   * @param newWeapon The new weapon to equip
   */
  override def changeWeapon(newWeapon: Option[IArma]): Unit = {
    characterturn.setWeapon(newWeapon)
  }

}

