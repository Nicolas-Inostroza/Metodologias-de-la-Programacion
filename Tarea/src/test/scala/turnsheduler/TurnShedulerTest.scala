package turnsheduler

import entidades.enemigos.Enemigo
import entidades.personajes.clases.comunes.{Guerrero, Ninja, Paladin}
import entidades.personajes.clases.magicas.{MagoBlanco, MagoNegro}
import party.Party

class TurnShedulerTest extends munit.FunSuite {
  var turns:TurnSheduler = _
  var lesBleus:Party = _
  var chevalier: Paladin = _
  var barbare: Guerrero = _
  var sorcier:MagoNegro = _
  var enemie: Enemigo = _
  override def beforeEach(context: BeforeEach):Unit= {
    lesBleus = new Party()
    chevalier = new Paladin()
    barbare = new Guerrero()
    sorcier = new MagoNegro()
    enemie = new Enemigo()
    lesBleus.agregar(chevalier)
    lesBleus.agregar(barbare)
    lesBleus.agregar(sorcier)
    turns = new TurnSheduler(lesBleus,enemie)
  }
  test("addCharacter should add a Entity to the TurnShedulers queue") {
    val personne = new Ninja()
    turns.addCharacter(personne)
    assertEquals(turns.getTurnQueue.contains(personne),true)
  }
  test("removeCharacter should remove a Entity from the TurnSheduler"){
    turns.removeCharacter(sorcier)
    assertEquals(turns.getTurnQueue.contains(sorcier),false)
  }
  test("checkActionBars should move Entitys withs full action bars to the attack queue"){
    lesBleus.getParty.foreach(_.setActionBar(1000))
    turns.checkActionbars()
    assertEquals(turns.getAtaqueQueue.nonEmpty,true)
    assertEquals(turns.getAtaqueQueue.isEmpty,false)

  }
  test("checkActionBars should contains every Entity with charged action bar"){
    turns.getTurnQueue.foreach(_.setActionBar(1000))
    turns.checkActionbars()
    assertEquals(turns.getAtaqueQueue.contains(barbare),true)
    assertEquals(turns.getAtaqueQueue.contains(chevalier),true)
    assertEquals(turns.getAtaqueQueue.contains(sorcier),true)
    assertEquals(turns.getAtaqueQueue.contains(enemie),true)

  }
  test("removing someone from the attack queue should set their action bar to 0 and remove them from the queue"){
    val personne= new Ninja(weight = 0)
    turns.addCharacter(personne)
    turns.checkActionbars()
    assertEquals(turns.getAtaqueQueue.contains(personne),true)

    turns.removeAtaqueQueue(personne)
    assertEquals(turns.getAtaqueQueue.contains(personne),false)
    assertEquals(personne.getActionbar,0.0)

  }
  test("Checking the action bars without someone entering the attack queue should increase the action bars of everyone by 5"){
    val personne= new Ninja(weight = 20)
    turns.addCharacter(personne)
    turns.checkActionbars()
    assertEquals(turns.getAtaqueQueue.contains(personne),false)
    assertEquals(personne.getActionbar,5.0)
  }

}
