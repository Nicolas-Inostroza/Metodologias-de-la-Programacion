package turnsheduler

import entidades.IEntidad
import entidades.enemigos.{Enemigo, IEnemigo}
import party.{IParty, Party}

import scala.collection.mutable.ArrayBuffer

/**
 * trait Entidad es un trait con las caracteristicas principales que comparten los personajes y enemigos.
 *
 * @param enemie Enemigo contra el que se inicia la pelea.
 * @param team Equipo de personajes representado por una Party.
 *
 * @constructor Crea un generador de turnos con una party de personajes y un enemigo.
 *
 * @example
 *{{{
 *   val turnos=new TurnSheduler(Party,enemigo)
 *}}}
 */

class TurnSheduler(val team:IParty,val enemie:IEnemigo) extends ITurnSheduler {
  val target: IEnemigo = enemie
  /**
   *Estas variables son listas donde en una se guardan las Entidades que participan en los turnos (queueleuleu), y
   * en la otra se agregarn los personajes que completan su turno
   */
  private val queueleuleu: ArrayBuffer[IEntidad] = ArrayBuffer()
  private val ataquequeue: ArrayBuffer[IEntidad] = ArrayBuffer()

  /**
   * addChacracter es una funcion para agregar a Entidades a la cola de turnos. Esto con la idea de agregar personajes u enemigos extra
   *
   * @param character Entidad que sera agregada a la cola de turnos.
   * @example
   * {{{
   *   queueleuleu== [MagoBlanco,Guerrero]
   *   addCharacter(Enemigo)
   *   queueleuleu== [MagoBlanco,Guerrero,Enemigo]
   * }}}
   */
  def addCharacter(character: IEntidad): Unit = {
    queueleuleu += character
  }


  /**
   * removeCharacter es una funcion para quitar a Entidades a la cola de turnos. Esto con la idea de quitar personajes
   * u enemigos en caso de ser derrotados o que no formen parte del combate.
   *
   * @param character Entidad que sera agregada a la cola de turnos.
   * @example
   * {{{
   *   queueleuleu== [Enemigo,MagoBlanco,Guerrero]
   *   removeCharacter(Enemigo)
   *   queueleuleu== [MagoBlanco,Guerrero]
   * }}}
   */
  def removeCharacter(character: IEntidad): Unit = {
    queueleuleu -= character
  }


  /**
   * checkActionbars es la funcion principal de la cola de turnos aqui se verifica si alguna entidad de la cola
   * tiene su barra de accion "cargada" lo qeu los mueve a la cola de ataque listo para realizar su ataque.
   * En el caso que ningun personaje sea agregado a la cola de ataque la barra de action de todos ellso sera aumentada.
   */
  def checkActionbars(): Unit = {
    for(personne<-queueleuleu){
      if(personne.getActionbar >= personne.getMaxActionbar){
        if(!ataquequeue.contains(personne))
          ataquequeue+= personne
          val diference = personne.getActionbar - personne.getMaxActionbar

          personne.setActionBar(diference)
      }
    }
    if (ataquequeue.nonEmpty) {
      ataquequeue.sortBy(_.getActionbar).reverse
    }else{
      updateActionBars()
    }
  }


  /**
   * updateActionBars llama al metodo addToActionBar de las entidades de la cola aumentando su barras de acciones.
   */
  private def updateActionBars(): Unit = {
    for(gens<-queueleuleu){
      gens.addToActionBar()
    }
  }

  /**
   * getTurnQueue es un getter para obetener la lista de entidades con barra dde accion "cargada".
   * @return Devuelve la lista de turnos que contiene las entidades en combate.
   */
  def getTurnQueue:ArrayBuffer[IEntidad]={
    queueleuleu
  }

  /**
   * getAtaqueQueue es un getter para obetener la lista de entidades con barra dde accion "cargada".
   * @return Devuelve la lista ataquequeue que contiene las entidades con barra de accion cargada.
   */
  def getAtaqueQueue:ArrayBuffer[IEntidad]={
    ataquequeue
  }

  /**
   * Funcion que recibe una Entidad y la elimina de la lista de ataque. Esto para poder eliminar a aquellos
   * que ya realizaron su accion.
   */
  def removeAtaqueQueue(gens:IEntidad): Unit = {
    gens.setActionBar(0)
    ataquequeue-=gens
  }

  /**
   * Al crear un nuevo TurnsSheduler se agrega de manera automatica a la lista queueleuleu todos los personajes
   * de la Party y al enemigo que van a enfrentar.
   */
  for(personnage<-team.getParty){
    addCharacter(personnage)
    personnage.setActionBar(0)
  }
  addCharacter(enemie)
  enemie.setActionBar(0)

}
