package exceptions.combatexception

import armas.magicas.Varita
import entidades.enemigos.Enemigo
import entidades.personajes.clases.magicas.MagoBlanco
import exceptions.entityExceptions.DeadTargetException
import hechizos.luz.{Curacion, Veneno}

class DeadTargetExceptionTest extends munit.FunSuite {
  test("Una entidad muerta no puede ser seleccionada con ataques ni hechizos"){
    val mago = new MagoBlanco(lifePoints = 0.0,weapon=Some(new Varita()))
    mago.setHechizo(Some(new Veneno))
    val enemigo = new Enemigo(lifePoints = 0.0)
    interceptMessage[DeadTargetException]("Target is already dead."){mago.cast(Some(enemigo))}
    interceptMessage[DeadTargetException]("Target is already dead."){mago.attack(enemigo)}
    interceptMessage[DeadTargetException]("Target is already dead."){enemigo.attack(mago)}

  }

}
