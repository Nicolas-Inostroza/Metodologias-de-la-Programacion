package armas

import entidades.personajes.IPersonaje
import entidades.personajes.clases.comunes.{Guerrero, Ninja, Paladin}
import entidades.personajes.clases.magicas.{MagoBlanco, MagoNegro}

/**
 * trait Arma: Define las propiedades comunes de un arma, como el nombre, el daño y el peso.
 * getOwner es un getter que devuelve el dueño del arma. Este puede cambiar.
 * getTipo es un getter que devuelve el tipo de el arma para saber a que clase pertenece sin necesidad de un cast.
 */
trait IArma {
  val name:String
  val damage:Int
  val weight:Int
  val magicDamage:Int
  def getOwner:Option[IPersonaje]

  /**
   *
   * setOwner permite cambiar el dueño del arma a uno dado.Esta funcion se utiliza al equipar un arma a un personaje y
   * no se espera que se llame por si sola.
   *
   */
  def setOwner(owner:Option[IPersonaje]):Unit

  /**
   * Las funciones accept*Personaje* estan definidas dentro de cada arma con el fin de utilizar double dispatch para
   * saber si ese personaje puede equiparse un arma especifica.
   *
   * @return Estas funciones devuelven true en caso de que el personaje si pueda equiparse esa arma y false en caso
   *        contrario
   */
  def acceptGuerrero(guerrero: Guerrero):Boolean
  def acceptNinja(ninja: Ninja):Boolean
  def acceptPaladin(paladin:Paladin): Boolean
  def acceptMagoBlanco(magoblanco: MagoBlanco):Boolean
  def acceptMagoNegro(magonegro: MagoNegro): Boolean

  /**
   * Caster es una funcion que nos permite saber si el arma equipada por el personaje es efectivamente un arma magica
   * para esto definiremos caster de manera distinta en Arma y ArmaMagica
   * @return True si es un ArmaMagica y False si no lo es.
   */
  def caster():Boolean
}
