package exceptions.armaexception

import armas.comunes.Espada
import armas.magicas.Varita
import entidades.personajes.clases.comunes.{Guerrero, Ninja, Paladin}
import entidades.personajes.clases.magicas.{MagoBlanco, MagoNegro}
import exceptions.armaExceptions.UniqueOwner

class UniqueOwnerTest extends munit.FunSuite {
  val epee = new Espada()
  val varita = new Varita()
  val guerrero= new Guerrero()
  guerrero.setWeapon(Some(epee))
  val mago = new MagoBlanco()
  mago.setWeapon(Some(varita))
  test("Una arma no puede ser equipada si ya tiene dueño."){
    val paladin = new Paladin()
    interceptMessage[UniqueOwner]("Esta arma ya esta siendo utilizada por alguien")
      {paladin.setWeapon(Some(epee))}
  }
  test("Una arma no puede ser equipada si ya tiene dueño."){
    val paladin = new MagoBlanco()
    interceptMessage[UniqueOwner]("Esta arma ya esta siendo utilizada por alguien")
      {paladin.setWeapon(Some(varita))}
  }
  test("Una arma no puede ser equipada si ya tiene dueño."){
    val paladin = new Guerrero()
    interceptMessage[UniqueOwner]("Esta arma ya esta siendo utilizada por alguien")
      {paladin.setWeapon(Some(epee))}
  }
  test("Una arma no puede ser equipada si ya tiene dueño."){
    val paladin = new Ninja()
    interceptMessage[UniqueOwner]("Esta arma ya esta siendo utilizada por alguien")
      {paladin.setWeapon(Some(varita))}
  }
  test("Una arma no puede ser equipada si ya tiene dueño."){
    val paladin = new MagoNegro()

    interceptMessage[UniqueOwner]("Esta arma ya esta siendo utilizada por alguien")
      {paladin.setWeapon(Some(varita))}
  }

}
