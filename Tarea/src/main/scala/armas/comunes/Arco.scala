package armas.comunes

import armas.Arma
import entidades.personajes.IPersonaje
import entidades.personajes.clases.comunes.{Guerrero, Ninja, Paladin}
import entidades.personajes.clases.magicas.{MagoBlanco, MagoNegro}

/**
 * Clase que extiende de Armas para crear un Arco con parametros especificos.
 *
 *
 * @constructor Crea un Arco con nombre, daño, peso y dueño
 *
 * @example
 * {{{
 *   val arc = new Arco("Nombre del Arco",20,10,owner[Personaje])
 * }}}
 */
class Arco(name:String="Arco",damage:Int=30,weight:Int=10 ,owner:Option[IPersonaje]=None)
  extends Arma(name,damage,weight,owner){

  def acceptGuerrero(personaje:Guerrero):Boolean={
    true
  }
  def acceptNinja(personaje:Ninja):Boolean={
    true
  }
  def acceptPaladin(personaje:Paladin):Boolean={
    false
  }
  def acceptMagoBlanco(personaje:MagoBlanco):Boolean={
    true
  }
  def acceptMagoNegro(personaje:MagoNegro):Boolean={
    false
  }

}
