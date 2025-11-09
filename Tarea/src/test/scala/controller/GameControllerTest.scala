package controller

import controller.gameStates.WanderState

class GameControllerTest extends munit.FunSuite {
    var controlador:IController=_
  override def beforeEach(context: BeforeEach): Unit ={
    controlador = new GameController
  }
  test("A controller state should change"){
    val Wandering = new WanderState(controlador)
    controlador.changeState(Wandering)
    assertEquals(controlador.getState,Wandering)
  }
  test("to victory should change when subsToVictory is called"){
    assertEquals(controlador.getToVictory,10)
    controlador.subsToVictory
    assertEquals(controlador.getToVictory,9)
  }

}
