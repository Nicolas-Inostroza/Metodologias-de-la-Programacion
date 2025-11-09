package hechizos.luz

import armas.magicas.Varita
import entidades.enemigos.Enemigo
import entidades.personajes.clases.magicas.MagoBlanco

class CuracionTest extends munit.FunSuite {
  test("Una curacion debe tener nombre curacion costo de mana y acceptar solo a los mago blancos"){
    val cura = new Curacion

    assertEquals(cura.nombre,"Curacion")
    assertEquals(cura.manaCost,15)
    assertEquals(cura.acceptMagoNegro,false)
    assertEquals(cura.acceptMagoBlanco,true)
  }
  test("Curacion debe curar a un personaje dañado en un total de 30% de su vida maxima sin pasarse este limite."){
    val mago = new MagoBlanco(lifePoints = 100,weapon = Some(new Varita()))
    mago.receiveDamage(50)
    mago.setHechizo(Some(new Curacion))
    mago.cast(Some(mago))
    assertEquals(mago.getLifePoints,80.0)
    mago.cast(Some(mago))
    assertEquals(mago.getLifePoints,100.0)
  }
}
