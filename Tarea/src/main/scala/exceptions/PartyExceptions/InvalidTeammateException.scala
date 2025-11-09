package exceptions.PartyExceptions

class InvalidTeammateException(details:String) extends Exception(s"An invalid action was tried on the party: --$details"){

}
