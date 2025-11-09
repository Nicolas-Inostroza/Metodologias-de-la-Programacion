package entidades.personajes.clases.comunes

import armas.IArma
import entidades.personajes.Personaje
import exceptions.armaExceptions.UniqueOwner
import exceptions.clasesExceptions.InvalidWeaponException

/**
 *
 * La clase Ninja extiende de Personaje heredando sus parametros
 *
 * @constructor La clase Ninja crea un Ninja con nombre, vida, defensa, peso y un arma
 *
 * @example
 * {{{
 *   val ombre= new Ninja("nombre",10,20,30,Option[Arma])
 * }}}
 */
class Ninja(name:String="Ninja",lifePoints:Int=50,defense: Int=20,weight:Int=10,weapon:Option[IArma]=None)
  extends Personaje(name,lifePoints,defense,weight,weapon){

  override def setWeapon(arma: Option[IArma]): Unit = {
    if (arma.isEmpty) {
      super.setWeapon(arma)
    }
    else {
      val palo = arma.get
      val accepted = palo.acceptNinja(this)
      if (accepted){
        if(palo.getOwner.isEmpty) {
          super.setWeapon(arma)
          palo.setOwner(Some(this))
        }
        else{
          throw new UniqueOwner
        }

      }
      else{
        throw new InvalidWeaponException("Ninja")
      }
    }
  }
}