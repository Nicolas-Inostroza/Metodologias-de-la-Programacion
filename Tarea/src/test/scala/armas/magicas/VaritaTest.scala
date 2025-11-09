package armas.magicas

import entidades.personajes.clases.magicas.{MagoBlanco, MagoNegro}

class VaritaTest extends munit.FunSuite {
  test("Varita con valores predeterminados"){
    val epee = new Varita()
    assertEquals(epee.name,"Varita")
    assertEquals(epee.damage,5)
    assertEquals(epee.weight,10)
    assertEquals(epee.magicDamage,40)
    assertEquals(epee.getOwner, None)
  }
  test("Varita con valores definidos"){
    val barbare = new MagoBlanco()
    val epee = new Varita("Varita de Fenix",40,50,60,Some(barbare))
    assertEquals(epee.name,"Varita de Fenix")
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
