package entidades.personajes

import armas.IArma
import entidades.{Entidad, IEntidad}
import exceptions.clasesExceptions.{InvalidSpellException, NoSpellEquippedException, NoWeaponException}
import exceptions.entityExceptions.{DeadTargetException, TargetInvalidException}
import hechizos.IHechizos

/**
 * Abstract class que extiende de el trait Personaje y de la cual extienden los personajes comunes(Paladin, Guerrero, Ninja).
 *
 */
abstract class Personaje( name:String,
                          lifePoints:Double,
                          defense:Int,
                          weight:Int,
                         private var weapon:Option[IArma])extends Entidad(name,lifePoints,defense,weight) with IPersonaje{


  /**
   * Getter del arma de el Personaje
   * @return El arma de el personaje, si este no tiene duevuelve None.
   */
  def getWeapon:Option[IArma]={
    weapon
  }

  /**
   * Setter que permite cambiar el arma de el Personaje a la dada. Esta funcion sera implementada nuevamente en cada
   * subclase para poner las restricciones necesarias segun el tipo de arma.
   *
   * @param arma Arma que le sera equipada.
   */
 override def setWeapon(arma:Option[IArma]): Unit = {
    weapon=arma
  }
  /**
   * Getter que nos da la cantidad a la que debe igualar/superar la barra de accion para que la Entidad tenga su turno
   * @return Como es un PersonajeMagico devuelve weight + 0.5 * weapon.weight.
   */
  def getMaxActionbar: Double={
    val poids = weapon.map(_.weight).getOrElse(0)
    val maxactbar = poids * 0.5 + weight
    maxactbar
  }


  /**
   * attack es una funccion que permite a el personaje realizar un ataque a otra entidad dada, modificando su vida si el daño es mayor a la
   * defensa del oponente.
   *
   * @param character Entidad a la cual atacara el Personaje
   *
   *
   */

  def attack(character:IEntidad):Unit={
    val weaponDamage = weapon.map(_.damage).getOrElse(0)
    if(checkWeapon()){
      val totalDamage = weaponDamage - character.defense
      if(character.attackEnemy) {
        if(character.getLifePoints == 0){
          throw new DeadTargetException
        }
        if (totalDamage >= 0) {

          character.receiveDamage(totalDamage)

        }
      }
      else{
        throw new TargetInvalidException
      }
    }
    else{
      throw new NoWeaponException
    }
  }
  def unequip(): Unit = {
    if(weapon.nonEmpty){
      val arma= weapon.get
      arma.setOwner(None)
      weapon=None
    }
  }

  def attackPlayer: Boolean = {
    true
  }

  def attackEnemy: Boolean = {
    false
  }

  /**
   * checkWeapon es una fuccion que ve si el personaje tiene o no un arma equipada. Con esto al realizar un ataque el
   * personaje hara o no daño a su objetivo.
   *
   * @return En el caso que si tenga una arma equipada se devolvera true en caso contrario sera false
   *
   */
  protected def checkWeapon(): Boolean = {
    val tengoArma = weapon.getOrElse(0)
    if(tengoArma != 0){
      true
    }else{
      false
    }
  }

  def afectar(): Boolean = {
    false
  }

  override def checkHechizo: String ={
    throw new InvalidSpellException
  }

  override def setHechizo(option: Option[IHechizos]): Unit ={
    throw  new InvalidSpellException
  }

  def cast(character:Option[IEntidad]):Unit= throw new NoSpellEquippedException
}









