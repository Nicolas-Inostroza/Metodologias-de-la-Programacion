package armas.magicas

import armas.ArmaMagica
import entidades.personajes.IPersonaje
import entidades.personajes.clases.comunes.{Guerrero, Ninja, Paladin}
import entidades.personajes.clases.magicas.{MagoBlanco, MagoNegro}

class Baston(name:String="Baston",damage:Int=5,weight:Int=15,magicDamage:Int=50 ,owner:Option[IPersonaje]=None)
  extends ArmaMagica(name,damage,weight,magicDamage,owner) {

  def acceptGuerrero(personaje:Guerrero):Boolean={
    false
  }
  def acceptNinja(personaje:Ninja):Boolean={
    false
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
