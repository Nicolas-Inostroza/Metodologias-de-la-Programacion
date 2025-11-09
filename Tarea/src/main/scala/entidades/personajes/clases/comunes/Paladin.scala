package entidades.personajes.clases.comunes

import armas.IArma
import entidades.personajes.Personaje
import exceptions.armaExceptions.UniqueOwner
import exceptions.clasesExceptions.InvalidWeaponException
/**
 *
 * La clase Paladin extiende de Personaje heredando sus parametros.
 *
 * @constructor La clase Paladin crea un Paladin con nombre, vida, defensa, peso y un arma
 *
 * @example
 * {{{
 *   val chevalier= new Paladin("nombre",10,20,30,Option[Arma])
 * }}}
 */

class Paladin(name:String="Paladin",lifePoints:Int=70,defense: Int=50,weight:Int=60,weapon:Option[IArma]=None)
  extends Personaje(name,lifePoints,defense,weight,weapon){

  override def setWeapon(arma: Option[IArma]): Unit = {
    if (arma.isEmpty) {
      super.setWeapon(arma)
    }
    else {
      val palo = arma.get
      val accepted = palo.acceptPaladin(this)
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
        throw new InvalidWeaponException("Paladin")
      }
    }
  }
}
