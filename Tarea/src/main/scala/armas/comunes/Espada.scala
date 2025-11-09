package armas.comunes

import armas.{Arma, IArma}
import entidades.personajes.IPersonaje
import entidades.personajes.clases.comunes.{Guerrero, Ninja, Paladin}
import entidades.personajes.clases.magicas.{MagoBlanco, MagoNegro}
/**
 * Clase que extiende de Armas para crear una Espada con parametros especificos.
 *
 *
 * @constructor Crea una Espada con nombre, daño, peso y dueño
 *
 * @example
 * {{{
 *   val épée = new Espada("Nombre del Arco",20,10,owner[Personaje])
 * }}}
 */
class Espada(name:String="Espada",damage:Int=20,weight:Int=30 ,owner:Option[IPersonaje]=None)
  extends Arma(name,damage,weight,owner){

  def acceptGuerrero(personaje:Guerrero):Boolean={
    true
  }
  def acceptNinja(personaje:Ninja):Boolean={
    true
  }
  def acceptPaladin(personaje:Paladin):Boolean={
    true
  }
  def acceptMagoBlanco(personaje:MagoBlanco):Boolean={
    false
  }
  def acceptMagoNegro(personaje:MagoNegro):Boolean={
    true
  }


}
