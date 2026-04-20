import java.io.*;
import java.util.ArrayList;

public class FileHandler {

    private static final String DATA_FILE = "data/events.dat";
    private FileHandler() {}

    public static void saveAll(ArrayList<Event> events) {
        ensureDataDirExists();
        try (PrintWriter pw = new PrintWriter(new FileWriter(DATA_FILE))) {

            for (Event e : events) {
                pw.println(
                    e.getEventId()         + "|" +
                    e.getEventName()       + "|" +
                    e.getEventDate()       + "|" +
                    e.getEventTime()       + "|" +
                    e.getLocation()        + "|" +
                    e.getMaxParticipants() + "|" +
                    e.isCancelled()
                );
            }

            for (Event e : events) {
                for (String pid : e.getRegisteredParticipants()) {
                    pw.println("REG|" + e.getEventId() + "|" + pid);
                }
            }

            for (Event e : events) {
                for (String pid : e.getWaitlist()) {
                    pw.println("WAIT|" + e.getEventId() + "|" + pid);
                }
            }

        } catch (IOException ex) {
            System.out.println("  [FileHandler] ERROR saving data: " + ex.getMessage());
        }
    }

    
    public static ArrayList<Event> loadAll() {
        ArrayList<Event> events = new ArrayList<>();
        File f = new File(DATA_FILE);

        if (!f.exists()) return events;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                if (line.startsWith("REG|")) {
                    String[] parts = line.split("\\|", -1);
                    if (parts.length < 3) continue;
                    int    eventId = Integer.parseInt(parts[1]);
                    String pid     = parts[2];
                    Event  target  = findById(events, eventId);
                    if (target != null) target.addRegistered(pid);

                } else if (line.startsWith("WAIT|")) {
                    String[] parts = line.split("\\|", -1);
                    if (parts.length < 3) continue;
                    int    eventId = Integer.parseInt(parts[1]);
                    String pid     = parts[2];
                    Event  target  = findById(events, eventId);
                    if (target != null) target.addToWaitlist(pid);

                } else {
                    String[] parts = line.split("\\|", -1);
                    if (parts.length < 7) continue;
                    int     id        = Integer.parseInt(parts[0]);
                    String  name      = parts[1];
                    String  date      = parts[2];
                    String  time      = parts[3];
                    String  location  = parts[4];
                    int     maxP      = Integer.parseInt(parts[5]);
                    boolean cancelled = Boolean.parseBoolean(parts[6]);

                    Event e = new Event(id, name, date, time, location, maxP);
                    e.setCancelled(cancelled);
                    events.add(e);
                }
            }
        } catch (IOException | NumberFormatException ex) {
            System.out.println("  [FileHandler] ERROR loading data: " + ex.getMessage());
        }

        return events;
    }

    private static Event findById(ArrayList<Event> events, int id) {
        for (Event e : events) {
            if (e.getEventId() == id) return e;
        }
        return null;
    }

    private static void ensureDataDirExists() {
        File dir = new File("data");
        if (!dir.exists()) dir.mkdirs();
    }
}