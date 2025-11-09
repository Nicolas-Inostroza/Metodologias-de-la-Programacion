package hechizos.luz

import entidades.IEntidad
import exceptions.entityExceptions.TargetInvalidException
import hechizos.Hechizos
import sun.rmi.transport.Target

class Veneno extends HechizosLuz {
  val nombre: String = "Veneno"
  val manaCost:Int = 30

}
