package exceptions.partyexceptions

import entidades.personajes.IPersonaje
import entidades.personajes.clases.comunes.{Guerrero, Ninja}
import entidades.personajes.clases.magicas.MagoBlanco
import exceptions.PartyExceptions.InvalidPartyAmountException
import party.Party

class InvalidPartyAmountExceptionTest extends munit.FunSuite {
  var equipo:Party= _
  var tante:IPersonaje= _
  var tonton:IPersonaje= _
  var cousin:IPersonaje= _
  override def beforeEach(context: BeforeEach):Unit= {
    equipo= new Party()
    tante= new Guerrero("Tante",10,0,0)
    tonton= new MagoBlanco("Tonton",10,0,0,0)
    cousin = new Ninja()
    equipo.agregar(tante)
    equipo.agregar(tonton)
    equipo.agregar(cousin)
  }
  test("Una party no puede tener mas de 3 integrantes"){
    val cousine= new Guerrero()
    interceptMessage[InvalidPartyAmountException]("A problem has been found --Max amount of Party members reached")
      {equipo.agregar(cousine)}
  }

}
