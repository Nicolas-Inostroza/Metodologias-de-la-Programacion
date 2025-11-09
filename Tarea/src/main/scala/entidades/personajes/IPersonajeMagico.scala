package entidades.personajes

/**
 * trait PersonajeMagico: Extiende el trait Personaje y agrega una propiedad adicional mana
 * para los personajes mágicos (Mago Blanco y Mago Negro).
 *
 * @param mana Cantidad de mana que tendra el personaje magico.
 */
trait IPersonajeMagico extends IPersonaje {
  def getMana:Int
}
