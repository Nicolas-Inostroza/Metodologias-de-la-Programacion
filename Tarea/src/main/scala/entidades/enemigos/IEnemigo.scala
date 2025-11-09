package entidades.enemigos

import entidades.IEntidad

/**
 * El trait Enemigo es de donde extendera la clase Enemigos.
 * @tparam damage Daño del enemigo.
 */

trait IEnemigo extends IEntidad {
  val damage:Int
}
