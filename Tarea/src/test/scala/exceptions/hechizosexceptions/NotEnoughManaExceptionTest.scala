package exceptions.hechizosexceptions

import armas.magicas.Varita
import entidades.enemigos.Enemigo
import entidades.personajes.clases.magicas.{MagoBlanco, MagoNegro}
import exceptions.clasesExceptions.NotEnoughManaException
import hechizos.luz.Curacion
import hechizos.oscuros.Fuego

class NotEnoughManaExceptionTest extends munit.FunSuite {
  test("Un mago no deberia poder hacer un hechizo si su mana es insuficiente"){
    val magouno = new MagoBlanco(mana=0,weapon = Some(new Varita()))
    val magodos = new MagoNegro(mana=0,weapon = Some(new Varita()))
    val cura = new Curacion
    val fuego = new Fuego

    magouno.setHechizo(Some(cura))
    magodos.setHechizo(Some(fuego))
    interceptMessage[NotEnoughManaException]("YOU HAVE NO MANAAA"){magouno.cast(Some(magodos))}
    interceptMessage[NotEnoughManaException]("YOU HAVE NO MANAAA"){magodos.cast(Some(new Enemigo()))}

  }


}
