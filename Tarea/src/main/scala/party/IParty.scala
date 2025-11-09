package party

import entidades.personajes.{IPersonaje, Personaje}

import scala.collection.mutable.ArrayBuffer


trait IParty {
  def agregar(teammate:IPersonaje): Unit
  def eliminar(teammate:IPersonaje): Unit
  def derrotados: Boolean
  def getParty:ArrayBuffer[IPersonaje]

}
