package entidades.enemigos

import armas.comunes.Espada
import entidades.enemigos.Enemigo
import entidades.personajes.clases.comunes.Paladin

class EnemigoTest extends munit.FunSuite {
  var malo:Enemigo= _
  override def beforeEach(context: BeforeEach):Unit= {
    malo= new Enemigo()
  }
  test("Enemigo con valores dados"){
    malo= new Enemigo("villano",30,10,5,60)

    assertEquals(malo.name,"villano")
    assertEquals(malo.getLifePoints,30.0)
    assertEquals(malo.damage,10)
    assertEquals(malo.defense,5)
    assertEquals(malo.weight,60)
  }
  test("Enemigo con valores predeterminados"){
    assertEquals(malo.name,"Louis XVI")
    assertEquals(malo.getLifePoints,80.0)
    assertEquals(malo.damage,20)
    assertEquals(malo.defense,50)
    assertEquals(malo.weight,30)
  }
  test("The enemie must be capable of inflicting damage to another Entity"){
    val hero = new Paladin(lifePoints=20,defense = 0)
    assertEquals(hero.getLifePoints,20.0)
    malo.attack(hero)
    assertEquals(hero.getLifePoints,0.0)
  }
  test("The enemies must be able to receive damage"){
    malo= new Enemigo(lifePoints=20,defense = 0)
    assertEquals(malo.getLifePoints,20.0)
    malo.receiveDamage(20)
    assertEquals(malo.getLifePoints,0.0)
  }
  test("Enemies shouldn't be able to do negative damage"){
    val hero = new Paladin(lifePoints=20,defense = 90000)
    assertEquals(hero.getLifePoints,20.0)
    malo.attack(hero)
    assertEquals(hero.getLifePoints,20.0)
  }
}
