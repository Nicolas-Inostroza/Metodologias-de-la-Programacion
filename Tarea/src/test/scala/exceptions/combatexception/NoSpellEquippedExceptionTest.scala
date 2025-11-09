package exceptions.combatexception

import armas.magicas.Varita
import entidades.enemigos.Enemigo
import entidades.personajes.clases.magicas.{MagoBlanco, MagoNegro}
import exceptions.clasesExceptions.NoSpellEquippedException

class NoSpellEquippedExceptionTest extends munit.FunSuite {
  test("No puedes usar un hechizo si no tienes hechizo equipado"){
    val magouno = new MagoBlanco(mana=6789,weapon = Some(new Varita()))
    val magodos = new MagoNegro(mana= 12312,weapon = Some(new Varita()))
    assertEquals(magouno.checkHechizo,"No hay hechizo seleccionado")
    interceptMessage[NoSpellEquippedException]("No magic equipped"){magouno.cast(Some(magodos))}
    interceptMessage[NoSpellEquippedException]("No magic equipped"){magodos.cast(Some(new Enemigo()))}

  }

}
