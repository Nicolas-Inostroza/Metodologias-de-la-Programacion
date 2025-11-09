package controller.gameStates

import controller.IController
import entidades.enemigos.{Enemigo, IEnemigo}

import scala.util.Random


/**
 * The Wander State is use to simulate the player walking around the world each step they take(action(1)) gets them
 * closer to the victory screen.
 * @param ct This game controller
 */
class WanderState(ct:IController,val random:Int = Random.nextInt()) extends AbstractGameState {

  /**
   * We check if the player has reach the end.
   */
  if(ct.getToVictory <=0){
    ct.changeState(new EndState(ct))
  }

  /**
   * If the player hasn't reach the end we print the option he can take.
   */
  println("What do you want to do?")
  println("1-Wander around")
  println("2-Go to the menu.")


  /**
   * We create a variable that saves the enemy if it appears.
   */
  private var enemy: IEnemigo = _


  /**
   * action in this States has two option if the input 1 is chosen then the player gets 1 step closer to victory and
   * a random number is generated.If it is in the first 20 number (0-19) an enemy appears which the player has to fight.
   * If the enemy doesn't appear then we go to the next wander State.
   * @param input Input given by the players.
   */
  override def action(input: Int):Unit={
    if(input == 1){
      ct.subsToVictory
      if (random<=19){
        enemy = new Enemigo()

        ct.changeState(new CombatState(ct,enemy))
      }else{
        ct.changeState(new WanderState(ct))
      }
    }
    else if(input == 2){
      ct.changeState(new ConfigState(ct))
    }
  }
}
