package hechizos.oscuros

import entidades.IEntidad
import exceptions.entityExceptions.TargetInvalidException
import hechizos.Hechizos

abstract class HechizosOscuros extends Hechizos {
  def cast(target:Option[IEntidad],damage:Int): Unit = {
    if(target.get.afectar()){
      target.get.receiveDamage(damage)
    }
    else{
      throw new TargetInvalidException
    }
  }

  def acceptMagoBlanco:Boolean={
    false
  }
  def acceptMagoNegro:Boolean={
    true
  }

}
