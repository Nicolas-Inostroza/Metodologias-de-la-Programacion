package hechizos.luz

import entidades.IEntidad
import exceptions.entityExceptions.TargetInvalidException
import hechizos.Hechizos

abstract class HechizosLuz extends Hechizos{
  def acceptMagoBlanco:Boolean={
    true
  }
  def acceptMagoNegro:Boolean={
    false
  }

  def cast(target:Option[IEntidad],damage:Int): Unit = {
    val objetivo = target.get
    if(!objetivo.afectar()){
      throw new TargetInvalidException
    }

  }
}
