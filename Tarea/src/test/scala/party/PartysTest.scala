package party

import entidades.personajes.IPersonaje
import entidades.personajes.clases.comunes.Guerrero
import entidades.personajes.clases.magicas.{MagoBlanco, MagoNegro}

class PartysTest extends munit.FunSuite {
  var equipo:Party= _
  var tante:IPersonaje= _
  var tonton:IPersonaje= _
  override def beforeEach(context: BeforeEach):Unit= {
    equipo= new Party()
    tante= new Guerrero("Tante",10,0,0)
    tonton= new MagoBlanco("Tonton",10,0,0,0)
    equipo.agregar(tante)
    equipo.agregar(tonton)
  }

  test("Agregar personajes a Party"){

    val cousin= new Guerrero("Cousin",10,0,0)

    equipo.agregar(cousin)

    assertEquals(equipo.getParty.size,3)

    assertEquals(equipo.getParty(0),tante)
    assertEquals(equipo.getParty(1),tonton)
    assertEquals(equipo.getParty(2),cousin)
  }
  test("Eliminar personaje de Party"){
    equipo.eliminar(tante)
    assertEquals(equipo.getParty.size,1)
    assertEquals(equipo.getParty(0),tonton)
  }
  test("Party derrotada"){
    //Party con todos los integrantes derrotados
    tante.receiveDamage(7689)
    tonton.receiveDamage(7689)
    assertEquals(equipo.derrotados,true)

    //Party con al menos 1 integrante vivo
    val soeur= new MagoNegro("Soeur",10,0,0,0)

    equipo.agregar(soeur)
    assertEquals(equipo.derrotados,false)
  }
}
