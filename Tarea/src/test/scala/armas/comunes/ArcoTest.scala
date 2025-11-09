package armas.comunes

import entidades.personajes.clases.comunes.{Guerrero, Ninja}

class ArcoTest extends munit.FunSuite {
  test("Espada con valores predeterminados"){
    val epee = new Arco()
    assertEquals(epee.name,"Arco")
    assertEquals(epee.damage,30)
    assertEquals(epee.weight,10)
    assertEquals(epee.getOwner, None)
  }
  test("Espada con valores definidos"){
    val barbare = new Guerrero()
    val epee = new Arco("Arco largo",40,50,Some(barbare))
    assertEquals(epee.name,"Arco largo")
    assertEquals(epee.damage,40)
    assertEquals(epee.weight,50)
    assertEquals(epee.getOwner, Some(barbare))
  }
  test("Agregar un dueño al arma"){
    val barbare = new Guerrero()
    val nin= new Ninja("test",0,0,0)
    val epee = new Arco()
    barbare.setWeapon(Some(epee))
    assertEquals(epee.getOwner,Some(barbare))
    barbare.unequip()
    nin.setWeapon(Some(epee))
    assertEquals(epee.getOwner,Some(nin))
    assertEquals(barbare.getWeapon,None)
  }
}
