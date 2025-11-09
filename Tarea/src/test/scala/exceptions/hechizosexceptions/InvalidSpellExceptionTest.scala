package exceptions.hechizosexceptions

import entidades.personajes.clases.magicas.{MagoBlanco, MagoNegro}
import exceptions.clasesExceptions.InvalidSpellException
import hechizos.luz.{Curacion, Paralisis, Veneno}
import hechizos.oscuros.{Fuego, Trueno}

class InvalidSpellExceptionTest extends munit.FunSuite {
  test("Un mago Blanco no puede equiparse hechizos oscuros"){
    val mago = new MagoBlanco()
    interceptMessage[InvalidSpellException]("Este personaje no puede usar este hechizo"){mago.setHechizo(Some(new Fuego))}
    interceptMessage[InvalidSpellException]("Este personaje no puede usar este hechizo"){mago.setHechizo(Some(new Trueno))}
  }
  test("Un mago Blanco no puede equiparse hechizos oscuros"){
    val mago = new MagoNegro()
    interceptMessage[InvalidSpellException]("Este personaje no puede usar este hechizo"){mago.setHechizo(Some(new Curacion))}
    interceptMessage[InvalidSpellException]("Este personaje no puede usar este hechizo"){mago.setHechizo(Some(new Paralisis))}
    interceptMessage[InvalidSpellException]("Este personaje no puede usar este hechizo"){mago.setHechizo(Some(new Veneno))}
  }
}
