package hechizos.luz

class ParalisisTest extends munit.FunSuite {
  test("Una Paralisis debe tener nombre Paralisis costo de mana y acceptar solo a los mago blancos"){
    val cura = new Paralisis

    assertEquals(cura.nombre,"Paralisis")
    assertEquals(cura.manaCost,25)
    assertEquals(cura.acceptMagoNegro,false)
    assertEquals(cura.acceptMagoBlanco,true)
  }

}
