package controller.gameStates

import controller.IController
import entidades.enemigos.IEnemigo

class CombatState(ct:IController,enemy:IEnemigo) extends AbstractGameState {
  if(ct.getParty().derrotados || enemy.getLifePoints==0){
    ct.changeState(new EndState(ct))
  }
  override def action(input:Int):Unit={
    if(ct.getTurns.getAtaqueQueue.isEmpty){
      ct.getTurns.checkActionbars()
    }else {
        ct.changeState(new PlayerTurnState(ct))
    }
  }
}
