package exceptions.PartyExceptions

class InvalidPartyAmountException(details: String) extends Exception(s"A problem has been found --$details"){

}
