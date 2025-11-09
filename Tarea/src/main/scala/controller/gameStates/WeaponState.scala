package controller.gameStates

import armas.IArma
import controller.IController
import entidades.personajes.IPersonaje
import hechizos.IHechizos


/**
 * Weapon state is the state where the player has the option to modify the equipment of it party members.
 * After the player is done with the configuration the method goback brings him back to the ConfigState.
 * @param ct This game controller
 */
class WeaponState(ct:IController) extends AbstractGameState {

  showTeam(ct)

  /**
   * variables used to know wich character is being modified and if it is a mage.
   */
  private var selected:IPersonaje = _
  private var ismage:Boolean = _


  /**
   * Method that allows the player to chose which character from the party to modify.
   *
   * @param input Number of the chosen character given by the showTeam method.
   */
  override def selectChar(input:Int):Unit={
    if(input<= ct.getParty().getParty.length){
      selected = ct.getParty().getParty(input-1)
      ismage = selected.isMage
    }
  }


  /**
   * Method that allows the player to change the selected character weapon
   * @param newWeapon New weapon to be equipped.
   */
  override def changeWeapon(newWeapon:Option[IArma]): Unit = {
    if(newWeapon.nonEmpty){
      selected.setWeapon(newWeapon)
    }
  }


  /**
   * Method that allows the player to unequip the current weapon of the selected character.
   */
  override def unequipWeapon():Unit={
    selected.unequip()
  }

  /**
   * Method that allows the player to equip a diferent Spell.
   * @param newSpell The spell to be equipped
   */
  override def equipSpell(newSpell: Option[IHechizos]): Unit = {
    if(ismage){
      selected.setHechizo(newSpell)
    }
  }

  /**
   * Method that allows the player to check the current weapon of the selected character.
   * @return A Option[IArma] containing the current weapon of the player
   */
  override def checkWeapon:Option[IArma]={
    selected.getWeapon
  }

  /**
   * Method that allows the player to check which spell the selected character has equipped.
   * @return A String containing the name of the spell.
   */
  override def checkSpell:String={
    if(ismage){
      selected.checkHechizo
    }else{"Not a mage"}
  }

  /**
   * This method allows the player to go back to the configState.
    */
  override def goBack():Unit={
    ct.changeState(new ConfigState(ct))
  }
}
