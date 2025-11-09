package exceptions.combatexception

import entidades.enemigos.Enemigo
import entidades.personajes.clases.comunes.Paladin
import entidades.personajes.clases.magicas.MagoNegro
import exceptions.clasesExceptions.NoWeaponException

class NoWeaponExceptionTest extends munit.FunSuite {
  test("Un personaje no puede atacar sin arma equipada."){
    val personaje = new Paladin()
    val mago= new MagoNegro()
    val enemigo = new Enemigo()
    interceptMessage[NoWeaponException]("El personaje no tiene un arma equipada con la que atacar.")
      {personaje.attack(enemigo)}
    interceptMessage[NoWeaponException]("El personaje no tiene un arma equipada con la que atacar.")
      {mago.cast(Some(enemigo))}

  }

}
