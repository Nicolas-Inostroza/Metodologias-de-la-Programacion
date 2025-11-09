package entidades.personajes.clases.magicas

import armas.IArma
import entidades.personajes.PersonajeMagico
import exceptions.armaExceptions.UniqueOwner
import exceptions.clasesExceptions.{InvalidSpellException, InvalidWeaponException}
import hechizos.IHechizos



/**
 *
 * La clase Mago Blanco hereda los parametros del trait PersonajesMagicos.

 * @constructor La clase MagoBlanco crea un Mago Blanco con parametros de nombre, vida,defensa,mana,peso y Arma
 *
 * @example
 * {{{
 *   val magicien = new MagoBlanco("nombre",10,20,30,40,Varita())
 * }}}
 */
class MagoBlanco(name:String="MagoBlanco",lifePoints:Double=50,defense: Int=30,weight:Int=25,mana:Int=60,weapon:Option[IArma]=None)
  extends PersonajeMagico(name:String,lifePoints:Double,defense: Int,weight: Int,mana:Int, weapon:Option[IArma]){

  override def setWeapon(arma: Option[IArma]): Unit = {
    if (arma.isEmpty) {
      super.setWeapon(arma)
    }
    else {
      val palo = arma.get
      val accepted = palo.acceptMagoBlanco(this)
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
        throw new InvalidWeaponException("MagoBlanco")
      }
    }
  }

  override def setHechizo(hechizo: Option[IHechizos]): Unit = {
    if(hechizo.nonEmpty){
      if(hechizo.get.acceptMagoBlanco)
        super.setHechizo(hechizo)
      else{
        throw new InvalidSpellException
      }
    }
  }
}