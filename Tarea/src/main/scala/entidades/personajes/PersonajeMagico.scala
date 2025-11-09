package entidades.personajes

import armas.IArma
import entidades.IEntidad
import exceptions.clasesExceptions.{InvalidSpellException, NoSpellEquippedException, NoWeaponException, NotEnoughManaException, NotMagicWeaponException}
import exceptions.entityExceptions.{DeadTargetException, TargetInvalidException}
import hechizos.IHechizos

/**
 * Abstract class que extiende de el trait PersonajeMagico y la clase Personaje
 * y de la cual extienden los personajes magicos(Mago Blanco y Mago Negro).
 */
abstract class PersonajeMagico( name:String,
                                lifePoints:Double,
                                defense:Int,
                                weight:Int,
                               private var mana:Int,
                               weapon:Option[IArma]) extends Personaje(name,lifePoints,defense,weight,weapon) with IPersonajeMagico {

  /**
   * Getter que devuelve el mana del PersonajeMagico
   * @return La cantidad de mana.
   */
  def getMana:Int={
    mana
  }

  /**
   * equippedMagic es la variable que contiene al hechizo que usara el Mago
   */
  private var equippedMagic: Option[IHechizos] = None

  /**
   * Getter que permite saber que tipo de hechizo se tiene equipado si se tiene equipado alguno
   * @return String con nombre del tipo de hechizo o "No hay hechizo seleccionado" en caso de no tener hechizo
   */
  override def checkHechizo: String = {

    if(equippedMagic.isEmpty){
      val vacio= "No hay hechizo seleccionado"
      vacio
    }
    else{
      val tipo = equippedMagic.get.nombre
      tipo
    }
  }

  /**
   * Setter que permite a el mago equipar un hechizo esta funcion sera redefinida dentro de cada subclase para que solo
   * se puedan equipar los hechizos correspondientes a su subclase
   * @param hechizo Option con el hechizo a equipar.
   */
  override def setHechizo(hechizo:Option[IHechizos]): Unit = {
    equippedMagic=hechizo
  }


  /**
   * cast es una funcion que permite al mago poder ejercer el efecto de su hechizo equipado siempre y cuando se cumplan
   * las sigueintes condiciones:
   * -tiene un arma equipada
   * -es un arma magica
   * -tiene hechizo equipado
   * -el objetivo no esta muerto
   * -el mana de el mago es suficiente
   * En caso de no cumplir alguna de estas condiciones se levantara una Exception Correspondiente.
   * @param character Objetivo en el que se ejecutara el efecto de el hechizo.
   */
   override def cast(character:Option[IEntidad]):Unit={
    if(checkWeapon()){
        if(weapon.map(_.caster()).get){
          val weaponDamage = weapon.map(_.magicDamage).getOrElse(0)
          if(checkHechizo != "No hay hechizo seleccionado"){
            val magia=equippedMagic.get
            if(character.map(_.getLifePoints).get == 0.0){
              throw new DeadTargetException
            }
            if(mana>=magia.manaCost) {
              mana-=magia.manaCost
              magia.cast(character,weaponDamage)
            }
            else{
              throw new NotEnoughManaException
            }
          }
          else{
            throw new NoSpellEquippedException
          }

        }
        else{
          throw new NotMagicWeaponException
        }
    }
    else{
      throw new NoWeaponException
    }
  }

  override def isMage: Boolean = true
}
