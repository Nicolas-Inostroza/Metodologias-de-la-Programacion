package entidades.personajes.magicos

import armas.comunes.{Arco, Espada, Hacha}
import armas.magicas.{Baston, Varita}
import entidades.personajes.clases.magicas.{MagoBlanco, MagoNegro}
import hechizos.oscuros.{Fuego, Trueno}

class MagoNegroTest extends munit.FunSuite {
  test("MagoNegro con valores dados"){
    val epee= new Varita()
    val malo= new MagoNegro("villano",30,10,60,80,Some(epee))

    assertEquals(malo.name,"villano")
    assertEquals(malo.getLifePoints,30.0)
    assertEquals(malo.defense,10)
    assertEquals(malo.weight,60)
    assertEquals(malo.getMana,80)
    assertEquals(malo.getWeapon,Some(epee))
  }
  test("MagoNegro con valores predeterminados"){

    val malo= new MagoNegro()

    assertEquals(malo.name,"MagoNegro")
    assertEquals(malo.getLifePoints,50.0)
    assertEquals(malo.defense,30)
    assertEquals(malo.weight,25)
    assertEquals(malo.getMana,50)
    assertEquals(malo.getWeapon,None)
  }
  test("setWeapon deberia equipar las armas permitidas por el MagoNegro (Espada,Varita, Baston)") {
    val varita = new Varita()
    val baston = new Baston()
    val espada = new Espada()

    val malo = new MagoNegro()
    assertEquals(malo.getWeapon, None)
    malo.setWeapon(Some(varita))
    assertEquals(malo.getWeapon, Some(varita))
    malo.setWeapon(Some(baston))
    assertEquals(malo.getWeapon,Some(baston))
    malo.setWeapon(Some(espada))
    assertEquals(malo.getWeapon,Some(espada))
    malo.setWeapon(None)
    assertEquals(malo.getWeapon,None)

  }
  test("Un MagoNegro deberia poder equiparse los hechizos oscuros"){
    val mago = new MagoNegro()
    val feu= new Fuego
    val tru= new Trueno

    mago.setHechizo(Some(feu))
    assertEquals(mago.checkHechizo,"Fuego")
    mago.setHechizo(Some(tru))
    assertEquals(mago.checkHechizo,"Trueno")
  }
}
