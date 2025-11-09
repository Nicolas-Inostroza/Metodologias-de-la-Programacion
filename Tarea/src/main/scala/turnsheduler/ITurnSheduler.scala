package turnsheduler

import entidades.IEntidad
import entidades.enemigos.IEnemigo

import scala.collection.mutable.ArrayBuffer


trait ITurnSheduler {
  val enemie:IEnemigo
  def addCharacter(character: IEntidad):Unit
  def removeCharacter(character: IEntidad):Unit
  def checkActionbars():Unit
  def getTurnQueue:ArrayBuffer[IEntidad]
  def getAtaqueQueue: ArrayBuffer[IEntidad]
  def removeAtaqueQueue(character:IEntidad): Unit
}
