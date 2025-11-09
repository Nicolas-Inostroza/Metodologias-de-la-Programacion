package entidades.personajes

import armas.IArma
import entidades.{Entidad, IEntidad}
import hechizos.IHechizos

/**
 * trait Personaje es un trait con las caracteristicas principales que comparten los personajes comunes y magicos.
 *
 * @param name Nombre que tendra el personaje
 * @param lifePoints Cantidad de puntos de vida que tiene el personaje.Puede variar en caso de recibir daño.
 * @param defense Cantidad de defensa que tiene un personaje.
 * @param weight Peso que tiene el personaje.
 * @param weapon Arma que tiene el personaje puede cambiar si se la equipa y desequipa.
 */
trait IPersonaje extends Entidad{
  def getWeapon:Option[IArma]
  def setWeapon(arma: Option[IArma]):Unit
  def unequip():Unit
  def setHechizo(option: Option[IHechizos]):Unit
  def checkHechizo:String

}

