package exceptions.combatexception

import armas.comunes.Espada
import armas.magicas.Varita
import entidades.enemigos.Enemigo
import entidades.personajes.clases.comunes.Paladin
import entidades.personajes.clases.magicas.{MagoBlanco, MagoNegro}
import exceptions.entityExceptions.TargetInvalidException
import hechizos.luz.{Curacion, Paralisis, Veneno}
import hechizos.oscuros.{Fuego, Trueno}

class TargetInvalidExceptionTest extends munit.FunSuite {

  val enemigo= new Enemigo()
  val enemigodos = new Enemigo()
  test("Una entidad no puede atacar a entidades de la misma clase"){
    val personaje = new Paladin()
    val arma = new Espada()
    personaje.setWeapon(Some(arma))
    interceptMessage[TargetInvalidException]("No puedes atacar a esta entidad.")
      {enemigo.attack(enemigo)}
    interceptMessage[TargetInvalidException]("No puedes atacar a esta entidad.")
      {personaje.attack(personaje)}
  }
  test("Un hechizo que con efecto negativo no puede ser un personaje"){
    val mago = new MagoNegro(weapon = Some(new Varita()))
    val magodos = new MagoBlanco(mana=42135674,weapon = Some(new Varita()))
    mago.setHechizo(Some(new Fuego))
    interceptMessage[TargetInvalidException]("No puedes atacar a esta entidad."){mago.cast(Some(mago))}
    mago.setHechizo(Some(new Trueno))
    interceptMessage[TargetInvalidException]("No puedes atacar a esta entidad."){mago.cast(Some(mago))}
    magodos.setHechizo(Some(new Veneno))
    interceptMessage[TargetInvalidException]("No puedes atacar a esta entidad."){magodos.cast(Some(mago))}
    magodos.setHechizo(Some(new Paralisis))
    interceptMessage[TargetInvalidException]("No puedes atacar a esta entidad."){magodos.cast(Some(mago))}
    magodos.setHechizo(Some(new Curacion))
    interceptMessage[TargetInvalidException]("No puedes atacar a esta entidad."){magodos.cast(Some(new Enemigo()))}


  }
}
