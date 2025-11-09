package armas

import entidades.personajes.IPersonaje
/**
 * Abstract class de la cual extienden las armas comunes(Espada, Hacha, Arco).
 * @param name Nombre que tendra el Arma
 * @param damage Cantidad de daño que tiene un arma.
 * @param weight Peso que tiene el arma.
 * @param owner Dueño del arma este puede cambiar al ser desequipada o equipada.
 */
abstract class Arma(val name:String, val damage:Int, val weight:Int, private var owner:Option[IPersonaje]=None) extends IArma {
  val magicDamage:Int = 0
  /**
   * Definimos el Getter que devuelve el dueño del arma.
   * @return Devuelve un Option[IPersonaje] que es el dueño del arma.
   */
  def getOwner:Option[IPersonaje]={
    owner
  }

  def setOwner(dueno: Option[IPersonaje]): Unit = {
    if (owner.isEmpty){
      owner=dueno
    }
    else {
      val anterior = owner.get
      anterior.setWeapon(None)
      owner = dueno
    }
  }
  def caster(): Boolean = {
    false
  }
}