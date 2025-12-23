package traffickSystemApplication.exceptions.ticketException;

import traffickSystemApplication.exceptions.officerException.OfficerExistException;

public class TicketExistException extends OfficerExistException {
    public TicketExistException(String message) {
        super(message);
    }
}
