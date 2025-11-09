package armas.comunes

import armas.Arma
import entidades.personajes.IPersonaje
import entidades.personajes.clases.comunes.{Guerrero, Ninja, Paladin}
import entidades.personajes.clases.magicas.{MagoBlanco, MagoNegro}


/**
 * Clase que extiende de Armas para crear un Hacha con parametros especificos.
 *
 *
 * @constructor Crea un Hacha con nombre, daño, peso y dueño
 *
 * @example
 * {{{
 *   val hache = new Hacha("Nombre del Arco",20,10,owner[Personaje])
 * }}}
 */
class Hacha(name:String="Hacha",damage:Int=50,weight:Int=15 ,owner:Option[IPersonaje]=None)
  extends Arma(name,damage,weight,owner){
  def acceptGuerrero(personaje:Guerrero):Boolean={
    true
  }
  def acceptNinja(personaje:Ninja):Boolean={
    false
  }
  def acceptPaladin(personaje:Paladin):Boolean={
    true
  }
  def acceptMagoBlanco(personaje:MagoBlanco):Boolean={
    false
  }
  def acceptMagoNegro(personaje:MagoNegro):Boolean={
    false
  }

}
