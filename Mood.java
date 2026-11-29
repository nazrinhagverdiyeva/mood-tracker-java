import java.time.LocalDate;
import java.time.LocalTime;

public class Mood {
    private String name;
    private LocalDate date;
    private LocalTime time;
    private String notes;

    public Mood(String name, LocalDate date, LocalTime time, String notes) {
        this.name = name;
        this.date = date;
        this.time = time;
        this.notes = notes;
    }

    public Mood(String name, LocalDate date, LocalTime time) {
        this.name = name;
        this.date = date;
        this.time = time;
    }

    public Mood(String name) {
        this.name = name;
        this.date = LocalDate.now();
        this.time = LocalTime.now();
    }

    public String getName() {
        return name;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getTime() {
        return time;
    }

    public String getNotes() {
        return notes;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    @Override
    public String toString() {
        return "Mood{" +
                "name='" + name + '\'' +
                ", date=" + date +
                ", time=" + time +
                ", notes='" + notes + '\'';
    }

    public boolean equals(Mood mood) {
        if(mood.name.equalsIgnoreCase(this.name) &&
                mood.getDate().equals(this.date) &&
                mood.getTime().equals(this.time)) {
            return true;
        } else {
            return false;
        }
    }
}
