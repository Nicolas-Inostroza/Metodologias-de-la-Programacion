package exceptions.combatexception

import armas.comunes.Espada
import entidades.enemigos.Enemigo
import entidades.personajes.clases.magicas.MagoNegro
import exceptions.clasesExceptions.NotMagicWeaponException
import hechizos.oscuros.Trueno

class NotMagicWeaponExceptionTest extends munit.FunSuite {
  test("Un Mago solo puede usar un hechizo con un arma magica equipada"){
    val mago = new MagoNegro(weapon = Some(new Espada()))
    mago.setHechizo(Some(new Trueno))
    interceptMessage[NotMagicWeaponException]("This is not a magic weapon"){mago.cast(Some(new Enemigo()))}

  }
}
