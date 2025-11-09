package armas.comunes

import entidades.personajes.clases.comunes.{Guerrero, Paladin}

class HachaTest extends munit.FunSuite {
  test("Espada con valores predeterminados"){
    val epee = new Hacha()
    assertEquals(epee.name,"Hacha")
    assertEquals(epee.damage,50)
    assertEquals(epee.weight,15)
    assertEquals(epee.getOwner, None)
  }
  test("Espada con valores definidos"){
    val barbare = new Guerrero()
    val epee = new Hacha("Doble Hacha",40,50,Some(barbare))
    assertEquals(epee.name,"Doble Hacha")
    assertEquals(epee.damage,40)
    assertEquals(epee.weight,50)
    assertEquals(epee.getOwner, Some(barbare))
  }
  test("Agregar un dueño al arma"){
    val barbare = new Guerrero()
    val nin= new Paladin("test",0,0,0)
    val epee = new Espada()
    barbare.setWeapon(Some(epee))
    assertEquals(epee.getOwner,Some(barbare))
    barbare.unequip()
    nin.setWeapon(Some(epee))
    assertEquals(epee.getOwner,Some(nin))
    assertEquals(barbare.getWeapon,None)
  }
}
