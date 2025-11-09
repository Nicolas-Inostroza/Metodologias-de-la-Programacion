package hechizos.oscuros

class TruenoTest extends munit.FunSuite {
  test("Una Trueno debe tener nombre Trueno costo de mana y acceptar solo a los mago blancos"){
    val cura = new Trueno

    assertEquals(cura.nombre,"Trueno")
    assertEquals(cura.manaCost,20)
    assertEquals(cura.acceptMagoNegro,true)
    assertEquals(cura.acceptMagoBlanco,false)
  }

}
