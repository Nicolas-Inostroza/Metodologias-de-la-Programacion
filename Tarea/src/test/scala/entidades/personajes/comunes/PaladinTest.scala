package entidades.personajes.comunes

import armas.comunes.{Arco, Espada, Hacha}
import armas.magicas.{Baston, Varita}
import entidades.personajes.clases.comunes.{Guerrero, Paladin}

class PaladinTest extends munit.FunSuite {
  test("Paladin con valores dados"){
    val epee= new Espada()
    val malo= new Paladin("villano",30,10,60,Some(epee))

    assertEquals(malo.name,"villano")
    assertEquals(malo.getLifePoints,30.0)
    assertEquals(malo.defense,10)
    assertEquals(malo.weight,60)
    assertEquals(malo.getWeapon,Some(epee))
  }
  test("Paladin con valores predeterminados"){

    val malo= new Paladin()

    assertEquals(malo.name,"Paladin")
    assertEquals(malo.getLifePoints,70.0)
    assertEquals(malo.defense,50)
    assertEquals(malo.weight,60)
    assertEquals(malo.getWeapon,None)
    malo.setWeapon(None)
    assertEquals(malo.getWeapon,None)
  }
  test("setWeapon deberia equipar las armas permitidas por el Paladin(Espada,Hacha)") {
    val epee = new Espada()
    val hacha = new Hacha()

    val malo = new Paladin()
    assertEquals(malo.getWeapon, None)
    malo.setWeapon(Some(epee))
    assertEquals(malo.getWeapon, Some(epee))
    malo.setWeapon(Some(hacha))
    assertEquals(malo.getWeapon,Some(hacha))

  }


}
