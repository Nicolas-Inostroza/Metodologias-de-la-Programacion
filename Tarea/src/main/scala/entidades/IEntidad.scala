package entidades

import armas.IArma

/**
 * trait Entidad es un trait con las caracteristicas principales que comparten los personajes y enemigos.
 *
 *  name Nombre que tendra la entidad.
 *  lifePoints Cantidad de puntos de vida que tiene la entidad.Puede variar en caso de recibir daño.
 *  defense Cantidad de defensa que tiene una entidad.
 *  weight Peso que tiene la entidad.
 *  getLifePoints es un getter que devuelve la vida de la Entidad
 *  getActionbar es un getter que devuelve la action bar de la Entidad
 *  getMaxActionbar es un getter que devuelve el numero que la barra de accion de la Entidad debe igualar o superar para poder atacar
 *  addToActionBar agrega una cantidad a la barra de accion de la Entidad
 *  setActionBar Cambia la action bar de la Entidad a un numero dado
 */



trait IEntidad {
  val name:String
  val defense: Int
  val weight: Int
  val maxHp:Double
  def getLifePoints:Double
  def getActionbar: Double
  def getMaxActionbar: Double
  def addToActionBar():Unit
  def setActionBar(number:Double):Unit
  def attack(character:IEntidad):Unit
  def attackPlayer: Boolean
  def attackEnemy: Boolean
  def receiveDamage(damage:Int):Unit
  def heal():Unit

  /**
   * This method is use to check if the character is a mage(can change or add spells to his equipment)
   */
  def isMage:Boolean

  /**
   * Esta funcion es parte de un double dispatch para evitar que un personaje pueda ser seleccionado como objetivo de
   * hechizos con efectos negativos.
   * @return True si es un Enemigo y False si es un personaje
   */
  def afectar():Boolean

  def cast(character:Option[IEntidad]):Unit

  def setWeapon(arma:Option[IArma]): Unit

  def setEffect(effecto:String,damage:Int,counter:Int):Unit
  def apllyEffect():Unit
  def getEffect:String
}
