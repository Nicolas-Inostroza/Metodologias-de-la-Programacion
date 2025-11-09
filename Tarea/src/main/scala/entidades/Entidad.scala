package entidades

import armas.IArma
import entidades.personajes.IPersonajeMagico
import exceptions.clasesExceptions.InvalidWeaponException

/**
 * Clase abstracta que crea una entidad extiende de los traits IEntidad.
 *
 * @param name Nombre que tendra la entidad.
 * @param lifePoints Cantidad de puntos de vida que tiene la entidad.Puede variar en caso de recibir daño.
 * @param defense Cantidad de defensa que tiene una entidad.
 * @param weight Peso que tiene la entidad.
 */

abstract class Entidad(val name:String,
              private var lifePoints:Double,
              val defense:Int,
              val weight:Int)extends IEntidad {

  val maxHp:Double = lifePoints
  private var Effect:String = _
  private var effecterdamage:Int = _
  private var effectCounter:Int = _

  /**
   * Getter de la vida de la Entidad
   *
   * @return lifePoints
   */
  def getLifePoints: Double = {
    val actuallife = lifePoints
    actuallife
  }

  /** creacion de la barra de accion para la Entidad */
  private var actionBar: Double = 0

  /**
   * Getter de la barra de accion
   * @return actionBar
   */
  def getActionbar: Double = {
    val actualactionbar = actionBar
    actualactionbar
  }

  /**
   * Agrega 5 a la barra de accion de la Entidad
   */
  def addToActionBar(): Unit = {
    actionBar+=5
  }

  /**
   * Iguala la barra de accion a un numero dado. Se usa para reiniciar la barra de accion y guerdar la diferencia con el maximo.
   * @param number Cantidad a la que sera igualada la barra de accion.
   */
  def setActionBar(number:Double): Unit = {
    actionBar = number

  }

  /**
   * receiveDamage es una funcion que permite a la entidad recibir daño de otra fuente.
   * @param damage Cantidad de daño que deberia recibir la entidad.
   */
  def receiveDamage(damage:Int): Unit = {
    if(damage > lifePoints){
      lifePoints=0
    }
    else{
      lifePoints=lifePoints-damage
    }
  }

  /**
   * La funcion heal permite que el hechizo Curacion pueda realizar su efecto de recuperar vida a un personaje.
   * La vida que este puede recuperar es 30% de la vida maxima siempre y cuando no sobrepase a la vida maxima.
   * NOTA: Esta funcion sera redefinida en la clase Enemigo con el fin de evitar que se puedan seleccionar enemigos como
   * objetivo de la curacion.
   */
  def heal(): Unit = {
    val newlife = lifePoints + (3.0 / 10.0) * maxHp
    if(newlife>maxHp){
      lifePoints=maxHp
    }
    else{
      lifePoints=newlife
    }
  }

  /**
   * This method allows the entity togain a effect.
   * @param effecto The new effect to set
   */
  def setEffect(effecto:String,damage:Int,counter:Int):Unit={
    if(Effect == ""){
      Effect=effecto
      effecterdamage=damage
      effectCounter=counter
    }
  }

  /**
   * Getter for the effect the entity has
   * @return A String with the name of the effect
   */
  def getEffect:String={
    Effect
  }

  /**
   * Method that makes the effect take action and reducing its counter by 1.
   */
  def apllyEffect():Unit={
    if(Effect == "Quemado"){
      lifePoints -= effecterdamage/2

    }else if(Effect == "Envenenado"){
      lifePoints -= effecterdamage/3
    }
    effectCounter-=1
    if(effectCounter==0){
      Effect = ""
    }
  }

  /**
   * Method to check if the entity is a mage
   * @return
   */
  def isMage:Boolean={
    false
  }

  /**
   * Weapon setter throw an exception if it is not a IPersonaje
   * @param arma
   */
  def setWeapon(arma:Option[IArma]): Unit = throw new InvalidWeaponException("Enemigo")
}
