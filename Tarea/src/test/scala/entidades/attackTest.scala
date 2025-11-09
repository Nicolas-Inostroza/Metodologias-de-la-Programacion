package entidades

import armas.comunes.Arco
import armas.magicas.Varita
import entidades.enemigos.Enemigo
import entidades.personajes.clases.comunes.Ninja
import entidades.personajes.clases.magicas.{MagoBlanco, MagoNegro}
import hechizos.luz.{Curacion, Veneno}
import hechizos.oscuros.{Fuego, Trueno}

class attackTest extends munit.FunSuite {
  test("Characters must be capable of inflicting damage to another Entity"){
    val enemie = new Enemigo(lifePoints=20,defense = 0)
    val epee = new Arco()
    val hero = new Ninja(weapon = Some(epee))
    assertEquals(enemie.getLifePoints,20.0)
    hero.attack(enemie)
    assertEquals(enemie.getLifePoints,0.0)
  }
  test("Characters should be able to receive damage"){
    val enemie = new Enemigo(damage = 900)
    val hero = new Ninja(lifePoints = 1,defense = 0)
    assertEquals(hero.getLifePoints,1.0)
    enemie.attack(hero)
    assertEquals(hero.getLifePoints,0.0)
  }
  test("Characters shouldn't be able to do negative damage"){
    val enemie = new Enemigo(lifePoints=20,defense = 90000)
    val epee = new Arco()
    val hero = new Ninja(weapon = Some(epee))
    assertEquals(enemie.getLifePoints,20.0)
    hero.attack(enemie)
    assertEquals(enemie.getLifePoints,20.0)
  }
  test("A mage should spend the corresponding mana when casting a spell"){
    val mago = new MagoBlanco(mana=100,weapon=Some(new Varita()))
    val cura = new Curacion()
    mago.setHechizo(Some(cura))
    mago.cast(Some(mago))
    assertEquals(mago.getMana,85)
  }
  test("A damage spell should do damage to the target."){
    val mago =new MagoNegro(weapon = Some(new Varita(magicDamage = 20)))
    val fuego = new Fuego()
    val enemie = new Enemigo(lifePoints = 100)
    mago.setHechizo(Some(fuego))
    mago.cast(Some(enemie))
    assertEquals(enemie.getLifePoints,80.0)
    mago.setHechizo(Some(new Trueno))
    mago.cast(Some(enemie))
    assertEquals(enemie.getLifePoints,60.0)
  }
}
