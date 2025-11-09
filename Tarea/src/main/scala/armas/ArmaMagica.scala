package armas

import entidades.personajes.IPersonaje
/**
 * Abstract class de la cual extienden las armas magicas(Varita y Baston).
 * @param magicDamage Cantidad de daño magico que tiene el arma magica.
 */
abstract class ArmaMagica(name:String, damage:Int, weight:Int,override val magicDamage:Int, owner:Option[IPersonaje]=None)
  extends Arma(name, damage, weight, owner) with IArma{
  override def caster(): Boolean = {
    true
  }
}