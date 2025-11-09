package hechizos

import entidades.IEntidad

trait IHechizos {
  /**
   * nombre Contiene un String con el nombre de el tipo de hechizo
   * manaCost Contiene un Int con el costo de el Mana de el hechizo
   */
  val nombre:String
  val manaCost:Int

  /**
   * Cast es la funcion llamada por el mago al momento de ejecutar el hechizo esta sera redefinida en cada subclase para
   * cada caso especifico
   * @param target Objetivo en el cual se realizara la accion de el Hechizo
   * @param damage Cantidad de daño que se realizara al objetivo en el caso que ser necesario
   */
  def cast(target:Option[IEntidad],damage:Int): Unit

  /**
   * Las funciones accept*PersonajeMagico* es una funcion que se define en cada subclase para que los magos sepan si
   * pueden equipar ese hechizo.
   *
   * @return True si el hechizo puede ser equipado, false en caso contrario
   */
  def acceptMagoBlanco:Boolean
  def acceptMagoNegro:Boolean
}
