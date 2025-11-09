package hechizos.oscuros


class FuegoTest extends munit.FunSuite {
  test("Una Fuego debe tener nombre Fuego costo de mana y acceptar solo a los mago blancos"){
    val cura = new Fuego

    assertEquals(cura.nombre,"Fuego")
    assertEquals(cura.manaCost,15)
    assertEquals(cura.acceptMagoNegro,true)
    assertEquals(cura.acceptMagoBlanco,false)
  }

}
