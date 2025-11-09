package armas.magicas

import armas.ArmaMagica
import entidades.personajes.IPersonaje
import entidades.personajes.clases.comunes.{Guerrero, Ninja, Paladin}
import entidades.personajes.clases.magicas.{MagoBlanco, MagoNegro}


/**Armas Magicas:
 * class Varita: Representa una varita mágica, un tipo de arma mágica que hereda de la clase abstracta ArmaMagica.
 */
class Varita(name:String="Varita",damage:Int=5,weight:Int=10,magicDamage:Int=40 ,owner:Option[IPersonaje]=None)
  extends ArmaMagica(name,damage,weight,magicDamage,owner) {

  def acceptGuerrero(personaje:Guerrero):Boolean={
    false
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
    true
  }
}
