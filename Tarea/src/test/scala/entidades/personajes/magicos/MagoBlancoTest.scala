package entidades.personajes.magicos

import armas.comunes.{Arco, Espada, Hacha}
import armas.magicas.{Baston, Varita}
import entidades.personajes.clases.comunes.Guerrero
import entidades.personajes.clases.magicas.MagoBlanco
import hechizos.luz.{Curacion, Paralisis, Veneno}

class MagoBlancoTest extends munit.FunSuite {
  test("MagoBlanco con valores dados"){
    val epee= new Varita()
    val malo= new MagoBlanco("villano",30,10,60,80,Some(epee))

    assertEquals(malo.name,"villano")
    assertEquals(malo.getLifePoints,30.0)
    assertEquals(malo.defense,10)
    assertEquals(malo.weight,60)
    assertEquals(malo.getMana,80)
    assertEquals(malo.getWeapon,Some(epee))
  }
  test("MagoBlanco con valores predeterminados"){

    val malo= new MagoBlanco()

    assertEquals(malo.name,"MagoBlanco")
    assertEquals(malo.getLifePoints,50.0)
    assertEquals(malo.defense,30)
    assertEquals(malo.weight,25)
    assertEquals(malo.getMana,60)
    assertEquals(malo.getWeapon,None)
  }
  test("setWeapon deberia equipar las armas permitidas por el MagoBlanco (Varita, Baston)") {
    val varita = new Varita()
    val baston = new Baston()
    val arco = new Arco()

    val malo = new MagoBlanco()
    assertEquals(malo.getWeapon, None)
    malo.setWeapon(Some(varita))
    assertEquals(malo.getWeapon, Some(varita))
    malo.setWeapon(Some(baston))
    assertEquals(malo.getWeapon,Some(baston))
    malo.setWeapon(Some(arco))
    assertEquals(malo.getWeapon,Some(arco))
    malo.setWeapon(None)
    assertEquals(malo.getWeapon,None)

  }
  test("Un MagoBlanco puede equiparse los hechizos de luz"){
    val mago = new MagoBlanco()
    val cura = new Curacion
    val veneno = new Veneno
    val parali = new Paralisis

    mago.setHechizo(Some(cura))
    assertEquals(mago.checkHechizo,"Curacion")
    mago.setHechizo(Some(veneno))
    assertEquals(mago.checkHechizo,"Veneno")
    mago.setHechizo(Some(parali))
    assertEquals(mago.checkHechizo,"Paralisis")
  }
}
