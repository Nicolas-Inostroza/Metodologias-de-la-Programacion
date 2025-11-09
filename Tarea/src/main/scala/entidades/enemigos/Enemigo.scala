package entidades.enemigos

import entidades.{Entidad, IEntidad}
import exceptions.clasesExceptions.NoSpellEquippedException
import exceptions.entityExceptions.{DeadTargetException, TargetInvalidException}

/**
 * La clase Enemigo representa a un enemigo en el juego. Extiende de la abstract class Entidad y del trait IEnemigo.
 */
class Enemigo(name:String="Louis XVI", lifePoints:Double=80,val damage:Int=20,defense:Int=50,weight:Int=30)
  extends Entidad(name,lifePoints,defense,weight) with IEnemigo {

  /**
   * Getter que nos da la cantidad a la que debe igualar/superar la barra de accion para que la Entidad tenga su turno
   * @return Como es un Enemigo devuelve weight.
   */
  def getMaxActionbar:Double={
    weight
  }

  /**
   * attack es una funccion que permite a el Enemigo realizar un ataque a otra entidad dada, modificando su vida si el daño es mayor a la
   * defensa del oponente.
   *
   * @param character Entidad a la cual atacara el Enemigo.
   *
   *
   */
  def attack(character:IEntidad): Unit = {
    val totalDamage = damage - character.defense
    if(character.attackPlayer) {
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

  def attackPlayer: Boolean = {
    false
  }

  def attackEnemy: Boolean = {
    true
  }

  /**
   * Redefinimmos la funcion heal con el objetivo de evitar que se pueda seleccionar un enemigo para curar.Para esto
   * la funcion levantara una TargetInvalidException.
   */
  override def heal(): Unit = {
    throw new TargetInvalidException
  }


  def afectar(): Boolean = {
    true
  }
  def cast(character:Option[IEntidad]):Unit= throw new NoSpellEquippedException
}
