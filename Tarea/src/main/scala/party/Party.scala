package party

import entidades.personajes.IPersonaje
import exceptions.PartyExceptions.{InvalidPartyAmountException, InvalidTeammateException}

import scala.collection.mutable.ArrayBuffer


/**
 * La clase Party representa un grupo de personajes en el juego.
 */
class Party extends IParty {
  /**
   * teammates: Es un ArrayBuffer que almacena los personajes que forman parte de la party.
   */
  private val party:ArrayBuffer[IPersonaje] = ArrayBuffer()

  /**
   * Getter de la party de personajes.
   */
  def getParty:ArrayBuffer[IPersonaje]={
    val list = party.clone()
    list
  }
  /**
   * agregar(teammate: Personaje): Agrega un personaje a la party.
   * @param teammate el personaje que se agregara a la party
   */
  def agregar(teammate:IPersonaje): Unit = {
    if(party.length<3){
      if(!party.contains(teammate)) {
        party+=teammate
      }
      else{
        throw new InvalidTeammateException("Teammate already in party.")
      }
    }
    else {
      throw new InvalidPartyAmountException("Max amount of Party members reached")
    }
  }

  /**
   * eliminar(teammate: Personaje): Elimina un personaje del grupo.
   * @param teammate el personaje que se eliminara de la party
   */
  def eliminar(teammate:IPersonaje): Unit = {
    if(party.contains(teammate)){
      party-=teammate
    }
    else {
      throw new InvalidTeammateException("Party member not Found.")
    }
  }

  /**
   * derrotados: Boolean: Verifica si todos los personajes del grupo tienen al menos 1 de vida.
   * @return true si ninguno tiene mas de 0 de vida y false si existe almenos 1 personaje de la party con mas de 0 de vida
   */
  def derrotados: Boolean = {
    var derrotado=true
    for(teammate<-party){
      if(teammate.getLifePoints>0){
        derrotado=false
      }
    }
    derrotado
  }
}
