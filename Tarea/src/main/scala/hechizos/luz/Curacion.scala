package hechizos.luz

import entidades.IEntidad
import hechizos.Hechizos

class Curacion extends HechizosLuz{
  val nombre: String = "Curacion"
  val manaCost = 15
  override def cast(target:Option[IEntidad],damage:Int): Unit = {
    val entidad= target.get
    entidad.heal()
  }
}
