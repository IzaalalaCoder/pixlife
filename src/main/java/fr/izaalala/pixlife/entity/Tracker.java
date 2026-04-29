package fr.izaalala.pixlife.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import fr.izaalala.pixlife.enums.Visibility;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Trackers")
public class Tracker {

    // ATTRIBUTES

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "name")
    private String name;

    @Column(name = "start_date")
    @JsonProperty("start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    @JsonProperty("end_date")
    private LocalDate endDate;

    @Column(name = "is_active")
    @JsonProperty("is_active")
    private Boolean isActive;

    @Column(name = "visibility")
    private Visibility visibility = Visibility.PUBLIC;

    @OneToMany(mappedBy = "tracker", cascade = CascadeType.ALL)
    private List<TrackerOptions> trackerOptions= new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private User user;

    // CONSTRUCTORS

    public Tracker() {}

    // METHODS

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public String getVisibility() {
        return visibility.getValue();
    }

    public List<TrackerOptions> getTrackerOptions() {
        return trackerOptions;
    }

    public User getUser() {
        return user;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public void setVisibility(Visibility visibility) {
        this.visibility = visibility;
    }

    public void setTrackerOptions(List<TrackerOptions> trackerOptions) {
        this.trackerOptions = trackerOptions;
    }

    public void addTrackerOptions(TrackerOptions trackerOptions) {
        this.trackerOptions.add(trackerOptions);
    }

    public void removeTrackerOptions(TrackerOptions trackerOptions) {
        this.trackerOptions.remove(trackerOptions);
    }

    public void setUser(User user) {
        this.user = user;
    }
}
