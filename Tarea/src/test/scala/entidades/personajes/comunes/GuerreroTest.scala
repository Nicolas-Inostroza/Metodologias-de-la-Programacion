package entidades.personajes.comunes

import armas.comunes.{Arco, Espada, Hacha}
import armas.magicas.{Baston, Varita}
import entidades.enemigos.Enemigo
import entidades.personajes.clases.comunes.Guerrero
import exceptions.PartyExceptions.InvalidPartyAmountException

class GuerreroTest extends munit.FunSuite {
  test("Guerrero con valores dados"){
    val epee= new Espada()
    val malo= new Guerrero("villano",30,10,60,Some(epee))

    assertEquals(malo.name,"villano")
    assertEquals(malo.getLifePoints,30.0)
    assertEquals(malo.defense,10)
    assertEquals(malo.weight,60)
    assertEquals(malo.getWeapon,Some(epee))
  }
  test("Guerrero con valores predeterminados"){

    val malo= new Guerrero()

    assertEquals(malo.name,"Guerrero")
    assertEquals(malo.getLifePoints,80.0)
    assertEquals(malo.defense,30)
    assertEquals(malo.weight,40)
    assertEquals(malo.getWeapon,None)
  }
  test("setWeapon deberia equipar las armas permitidas por el guerrero (Espada,Hacha,Arco)") {
    val epee = new Espada()
    val hacha = new Hacha()
    val arco = new Arco()

    val malo = new Guerrero()
    assertEquals(malo.getWeapon, None)
    malo.setWeapon(Some(epee))
    assertEquals(malo.getWeapon, Some(epee))
    malo.setWeapon(Some(hacha))
    assertEquals(malo.getWeapon,Some(hacha))
    malo.setWeapon(Some(arco))
    assertEquals(malo.getWeapon,Some(arco))
    malo.setWeapon(None)
    assertEquals(malo.getWeapon,None)
  }

}
