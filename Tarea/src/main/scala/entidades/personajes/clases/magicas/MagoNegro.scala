package entidades.personajes.clases.magicas

import armas.IArma
import entidades.personajes.PersonajeMagico
import exceptions.armaExceptions.UniqueOwner
import exceptions.clasesExceptions.{InvalidSpellException, InvalidWeaponException}
import hechizos.IHechizos

/**
 * La clase Mago Blanco hereda los parametros del trait PersonajesMagicos.

 * @constructor La clase MagoBlanco crea un Mago Blanco con parametros de nombre, vida,defensa,mana,peso y Arma
 *
 * @example
 * {{{
 *   val sorcier = new MagoNegro("nombre",10,20,30,40,Baston())
 * }}}
 */
class MagoNegro(name:String="MagoNegro",lifePoints:Double=50,defense: Int=30,weight:Int=25,mana:Int=50,weapon:Option[IArma]=None)
  extends PersonajeMagico(name,lifePoints,defense,weight,mana, weapon){


  override def setWeapon(arma: Option[IArma]): Unit = {
    if (arma.isEmpty) {
      super.setWeapon(arma)
    }
    else {
      val palo = arma.get
      val accepted = palo.acceptMagoNegro(this)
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
        throw new InvalidWeaponException("MagoNegro")
      }
    }
  }

  override def setHechizo(hechizo: Option[IHechizos]): Unit = {
    if(hechizo.nonEmpty){
      if(hechizo.get.acceptMagoNegro)
        super.setHechizo(hechizo)
      else{
        throw new InvalidSpellException
      }
    }
  }


}