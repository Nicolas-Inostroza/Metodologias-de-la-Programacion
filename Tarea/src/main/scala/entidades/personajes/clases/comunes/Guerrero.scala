package entidades.personajes.clases.comunes

import armas.IArma
import entidades.personajes.Personaje
import exceptions.armaExceptions.UniqueOwner
import exceptions.clasesExceptions.InvalidWeaponException

/**
 *
 * La clase Guerrero extiende de Personaje heredando sus parametros.
 *
 * @constructor La clase Guerrero crea un Guerrero con nombre, vida, defensa, peso y un arma
 *
 * @example
 * {{{
 *   val barbare= new Guerrero("nombre",10,20,30,Option[Arma])
 * }}}
 */
class Guerrero(name:String="Guerrero",lifePoints:Int=80,defense: Int=30,weight:Int=40,weapon:Option[IArma]=None)
  extends Personaje(name,lifePoints,defense,weight,weapon){

  override def setWeapon(arma: Option[IArma]): Unit ={
    if(arma.isEmpty){
      super.setWeapon(None)
    }
    else {
      val palo=arma.get
      val accepted = palo.acceptGuerrero(this)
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
        throw new InvalidWeaponException("Guerrero")
      }
    }
  }
}
