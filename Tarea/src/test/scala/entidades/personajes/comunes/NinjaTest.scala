package entidades.personajes.comunes

import armas.comunes.{Arco, Espada, Hacha}
import armas.magicas.{Baston, Varita}
import entidades.enemigos.Enemigo
import entidades.personajes.clases.comunes.{Guerrero, Ninja}

class NinjaTest extends munit.FunSuite {
  test("Ninja con valores dados"){
    val epee= new Arco()
    val malo= new Ninja("villano",30,10,60,Some(epee))

    assertEquals(malo.name,"villano")
    assertEquals(malo.getLifePoints,30.0)
    assertEquals(malo.defense,10)
    assertEquals(malo.weight,60)
    assertEquals(malo.getWeapon,Some(epee))
  }
  test("Ninja con valores predeterminados"){

    val malo= new Ninja()

    assertEquals(malo.name,"Ninja")
    assertEquals(malo.getLifePoints,50.0)
    assertEquals(malo.defense,20)
    assertEquals(malo.weight,10)
    assertEquals(malo.getWeapon,None)
  }
  test("setWeapon deberia equipar las armas permitidas por el Ninja(Espada,Hacha,Varita)") {
    val epee = new Espada()
    val arco = new Arco()
    val varita = new Varita()

    val malo = new Ninja()
    assertEquals(malo.getWeapon, None)
    malo.setWeapon(Some(epee))
    assertEquals(malo.getWeapon, Some(epee))
    malo.setWeapon(Some(arco))
    assertEquals(malo.getWeapon,Some(arco))
    malo.setWeapon(Some(varita))
    assertEquals(malo.getWeapon,Some(varita))
    malo.setWeapon(None)
    assertEquals(malo.getWeapon,None)

  }


}
