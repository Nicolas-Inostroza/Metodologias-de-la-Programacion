package exceptions.partyexceptions

import entidades.personajes.IPersonaje
import entidades.personajes.clases.comunes.Guerrero
import entidades.personajes.clases.magicas.MagoBlanco
import exceptions.PartyExceptions.InvalidTeammateException
import party.Party

class InvalidTeammateExceptionTest extends munit.FunSuite {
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
  test("We can't add a character to the party if he is already in it."){
    interceptMessage[InvalidTeammateException]("An invalid action was tried on the party: --Teammate already in party.")
      {equipo.agregar(tante)}
  }
  test("We can't remove a character that is not in the party."){
    val cousin = new Guerrero()
    interceptMessage[InvalidTeammateException]("An invalid action was tried on the party: --Party member not Found.")
      {equipo.eliminar(cousin)}

  }
}
