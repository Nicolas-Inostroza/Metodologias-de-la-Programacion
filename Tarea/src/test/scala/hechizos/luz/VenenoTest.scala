package hechizos.luz

class VenenoTest extends munit.FunSuite {
  test("Una Veneno debe tener nombre Veneno costo de mana y acceptar solo a los mago blancos"){
    val cura = new Veneno

    assertEquals(cura.nombre,"Veneno")
    assertEquals(cura.manaCost,30)
    assertEquals(cura.acceptMagoNegro,false)
    assertEquals(cura.acceptMagoBlanco,true)
  }

}
