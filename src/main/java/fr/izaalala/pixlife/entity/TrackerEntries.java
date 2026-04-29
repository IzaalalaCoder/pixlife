package fr.izaalala.pixlife.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "TrackersEntries", uniqueConstraints = @UniqueConstraint(
        columnNames = {"user_id", "tracker_id", "current_date"})
)
public class TrackerEntries {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "entry_date")
    @JsonProperty("entry_date")
    private LocalDate entryDate;

    @ManyToOne
    @JoinColumn(name = "tracker_id")
    private Tracker tracker;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "option_id")
    private TrackerOptions trackerOptions;

    // CONSTRUCTORS

    public TrackerEntries() {}

    // METHODS

    public int getId() {
        return id;
    }

    public Tracker getTrackers() {
        return tracker;
    }

    public User getUser() {
        return user;
    }

    public LocalDate getEntryDate() {
        return entryDate;
    }

    public TrackerOptions getTrackerOptions() {
        return trackerOptions;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTrackers(Tracker tracker) {
        this.tracker = tracker;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setEntryDate(LocalDate entryDate) {
        this.entryDate = entryDate;
    }

    public void setOption(TrackerOptions trackerOptions) {
        this.trackerOptions = trackerOptions;
    }
}
