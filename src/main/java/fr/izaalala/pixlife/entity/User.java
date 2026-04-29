package fr.izaalala.pixlife.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Users")
public class User {

    // ATTRIBUTES

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "name")
    private String name;

    @Column(name = "username")
    private String username;

    @Column(name = "profile_pic")
    @JsonProperty("profile_pic")
    private String profilePic;

    @Column(name = "password")
    private String password;

    @Column(name = "biography")
    private String biography;

    @ManyToMany
    @JoinTable(name = "Block",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "user_block_id"))
    private List<User> blockeds = new ArrayList<>();

    @ManyToMany
    @JoinTable(name = "Friend",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "user_friend_id"))
    private List<User> friends = new ArrayList<>();

    // CONSTRUCTORS

    public User() {}

    // METHODS

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getUsername() {
        return username;
    }

    public String getProfilePic() {
        return profilePic;
    }

    public String getPassword() {
        return password;
    }

    public String getBiography() {
        return biography;
    }

    public List<User> getBlockeds() {
        return blockeds;
    }

    public List<User> getFriends() {
        return friends;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setProfilePic(String profilePic) {
        this.profilePic = profilePic;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setBiography(String biography) {
        this.biography = biography;
    }

    public void setBlocked(List<User> blockeds) {
        this.blockeds = blockeds;
    }

    public void setFriends(List<User> friends) {
        this.friends = friends;
    }

    public void addBlocked(User blockedUser) {
        if (!this.blockeds.contains(blockedUser)) {
            this.blockeds.add(blockedUser);
            this.friends.remove(blockedUser);
        }
    }

    public void removeBlocked(User blockedUser) {
        this.blockeds.remove(blockedUser);
    }

    public void addFriend(User friend) {
        if (!this.friends.contains(friend)) {
            this.friends.add(friend);
        }
    }

    public void removeFriend(User friend) {
        this.friends.remove(friend);
    }
}
