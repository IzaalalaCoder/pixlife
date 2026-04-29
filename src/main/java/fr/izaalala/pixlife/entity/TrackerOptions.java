package fr.izaalala.pixlife.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "TrackerOptions")
public class TrackerOptions {

    // ATTRIBUTES

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "name")
    private String name;

    @Column(name = "color")
    private String color;

    @ManyToOne
    @JoinColumn(name = "tracker_id")
    private Tracker tracker;

    // CONSTRUCTORS

    public TrackerOptions() {}

    // METHODS

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

    public Tracker getTracker() {
        return tracker;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setTracker(Tracker tracker) {
        this.tracker = tracker;
    }
}
