package exceptions.statesExceptions

/**
 * Exception if any method not corresponding to the specific state is called.
 * @param str Message to be shown
 */
case class StateException(str: String) extends Exception(s"$str"){

}
