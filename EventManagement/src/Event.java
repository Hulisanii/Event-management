import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
public class Event {

    private int     eventId;
    private String  eventName;
    private String  eventDate;       
    private String  eventTime;        
    private String  location;
    private int     maxParticipants;
    private boolean cancelled;

    private ArrayList<String> registeredParticipants;


    private Queue<String> waitlist;

    public Event(int eventId, String eventName, String eventDate,
                 String eventTime, String location, int maxParticipants) {
        this.eventId             = eventId;
        this.eventName           = eventName;
        this.eventDate           = eventDate;
        this.eventTime           = eventTime;
        this.location            = location;
        this.maxParticipants     = maxParticipants;
        this.cancelled           = false;
        this.registeredParticipants = new ArrayList<>();
        this.waitlist               = new LinkedList<>();
    }

    public boolean hasSpace() {
        return registeredParticipants.size() < maxParticipants;
    }

    public boolean isAlreadyInvolved(String participantId) {
        return registeredParticipants.contains(participantId)
                || waitlist.contains(participantId);
    }

    public void addRegistered(String participantId) {
        registeredParticipants.add(participantId);
    }
    public void addToWaitlist(String participantId) {
        waitlist.add(participantId);
    }
    public boolean removeRegistered(String participantId) {
        return registeredParticipants.remove(participantId);
    }
    public boolean removeFromWaitlist(String participantId) {
        return waitlist.remove(participantId);
    }
    public String promoteFromWaitlist() {
        return waitlist.poll();
    }
    public void printSummary() {
        String tag = cancelled ? " [CANCELLED]" : "";
        System.out.printf("  ID: %-5d | %-28s | %s %s | %-18s | Registered: %d/%d | Waitlist: %d%s%n",
                eventId,
                eventName,
                eventDate, eventTime,
                location,
                registeredParticipants.size(), maxParticipants,
                waitlist.size(),
                tag);
    }

    public void printDetails() {
        System.out.printf ("    Event ID   : %-30d │%n", eventId);
        System.out.printf ("    Name       : %-30s │%n", eventName + (cancelled ? " [CANCELLED]" : ""));
        System.out.printf ("    Date       : %-30s │%n", eventDate);
        System.out.printf ("    Time       : %-30s │%n", eventTime);
        System.out.printf ("    Location   : %-30s │%n", location);
        System.out.printf ("    Capacity   : %d / %-27d │%n", registeredParticipants.size(), maxParticipants);
        System.out.println(" ");
        System.out.printf ("    REGISTERED (%d):%-29s│%n",
                registeredParticipants.size(), "");
        if (registeredParticipants.isEmpty()) {
            System.out.println("  │    (none)                                   │");
        } else {
            for (String p : registeredParticipants) {
                System.out.printf("  │    • %-39s│%n", p);
            }
        }
        System.out.printf ("  │  WAITLIST   (%d):%-29s│%n",
                waitlist.size(), "");
        if (waitlist.isEmpty()) {
            System.out.println("  │    (none)                                   │");
        } else {
            int pos = 1;
            for (String w : waitlist) {
                System.out.printf("  │    %d. %-38s│%n", pos++, w);
            }
        }

    }

    public int               getEventId()             { return eventId;            }
    public String            getEventName()           { return eventName;          }
    public String            getEventDate()           { return eventDate;          }
    public String            getEventTime()           { return eventTime;          }
    public String            getLocation()            { return location;           }
    public int               getMaxParticipants()     { return maxParticipants;    }
    public boolean           isCancelled()            { return cancelled;          }
    public ArrayList<String> getRegisteredParticipants() { return registeredParticipants; }
    public Queue<String>     getWaitlist()            { return waitlist;           }
    public void setEventName(String eventName)  { this.eventName  = eventName;  }
    public void setEventTime(String eventTime)  { this.eventTime  = eventTime;  }
    public void setLocation(String location)    { this.location   = location;   }
    public void setCancelled(boolean cancelled) { this.cancelled  = cancelled;  }
}