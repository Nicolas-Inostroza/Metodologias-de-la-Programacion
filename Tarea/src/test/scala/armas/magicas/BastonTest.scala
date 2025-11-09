package armas.magicas

import entidades.personajes.clases.comunes.{Guerrero, Ninja, Paladin}
import entidades.personajes.clases.magicas.{MagoBlanco, MagoNegro}

class BastonTest extends munit.FunSuite {
  test("Baston con valores predeterminados"){
    val epee = new Baston()
    assertEquals(epee.name,"Baston")
    assertEquals(epee.damage,5)
    assertEquals(epee.weight,15)
    assertEquals(epee.magicDamage,50)
    assertEquals(epee.getOwner, None)
  }
  test("Baston con valores definidos"){
    val barbare = new MagoBlanco()
    val epee = new Baston("Baculo Sagrado",40,50,60,Some(barbare))
    assertEquals(epee.name,"Baculo Sagrado")
    assertEquals(epee.damage,40)
    assertEquals(epee.weight,50)
    assertEquals(epee.magicDamage,60)
    assertEquals(epee.getOwner, Some(barbare))
  }
  test("Agregar un dueño al arma"){
    val barbare = new MagoBlanco()
    val nin= new MagoNegro("test",0,0,0,0)
    val epee = new Varita()
    barbare.setWeapon(Some(epee))
    assertEquals(epee.getOwner,Some(barbare))
    barbare.unequip()
    nin.setWeapon(Some(epee))
    assertEquals(epee.getOwner,Some(nin))
    assertEquals(barbare.getWeapon,None)
  }

}
