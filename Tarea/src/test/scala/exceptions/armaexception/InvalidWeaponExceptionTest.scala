package exceptions.armaexception

import armas.comunes.{Arco, Espada, Hacha}
import armas.magicas.{Baston, Varita}
import entidades.personajes.clases.comunes.{Guerrero, Ninja, Paladin}
import entidades.personajes.clases.magicas.{MagoBlanco, MagoNegro}
import exceptions.clasesExceptions.InvalidWeaponException

class InvalidWeaponExceptionTest extends munit.FunSuite {
  val varita = new Varita()
  val baston = new Baston()
  val arco = new Arco()
  val hacha = new Hacha()
  val espada = new Espada()
  val paladin = new Paladin()
  val guerrero = new Guerrero()
  val ninja = new Ninja()
  val magoBlanco = new MagoBlanco()
  val magoNegro = new MagoNegro()
  test("setWeapon no deberia equipar las armas no permitidas por el Paladin (Varita, Baston, Arco)") {
    interceptMessage[InvalidWeaponException]("Un Paladin no puede equipar esta arma")
      {paladin.setWeapon(Some(varita))}
    interceptMessage[InvalidWeaponException]("Un Paladin no puede equipar esta arma")
      {paladin.setWeapon(Some(baston))}
    interceptMessage[InvalidWeaponException]("Un Paladin no puede equipar esta arma")
      {paladin.setWeapon(Some(arco))}
  }
  test("setWeapon no deberia equipar las armas no permitidas por el Guerrero (Varita, Baston)"){
    interceptMessage[InvalidWeaponException]("Un Guerrero no puede equipar esta arma")
      {guerrero.setWeapon(Some(varita))}
    interceptMessage[InvalidWeaponException]("Un Guerrero no puede equipar esta arma")
      {guerrero.setWeapon(Some(baston))}
  }
  test("setWeapon no deberia equipar las armas no permitidas por el Ninja (Hacha, Baston)"){
    interceptMessage[InvalidWeaponException]("Un Ninja no puede equipar esta arma")
      {ninja.setWeapon(Some(hacha))}
    interceptMessage[InvalidWeaponException]("Un Ninja no puede equipar esta arma")
      {ninja.setWeapon(Some(baston))}
  }
  test("setWeapon no deberia equipar las armas no permitidas por el MagoNegro (Hacha,Arco)"){
    interceptMessage[InvalidWeaponException]("Un MagoNegro no puede equipar esta arma")
      {magoNegro.setWeapon(Some(hacha))}
    interceptMessage[InvalidWeaponException]("Un MagoNegro no puede equipar esta arma")
      {magoNegro.setWeapon(Some(arco))}
  }
  test("setWeapon no deberia equipar las armas no permitidas por el MagoBlanco (Espada,Hacha,Arco)"){
    interceptMessage[InvalidWeaponException]("Un MagoBlanco no puede equipar esta arma")
      {magoBlanco.setWeapon(Some(espada))}
    interceptMessage[InvalidWeaponException]("Un MagoBlanco no puede equipar esta arma")
      {magoBlanco.setWeapon(Some(hacha))}
  }
}
