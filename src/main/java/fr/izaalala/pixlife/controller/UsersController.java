package fr.izaalala.pixlife.controller;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

import fr.izaalala.pixlife.dtos.UserCreateOrUpdateDTO;
import fr.izaalala.pixlife.dtos.UserDTO;
import fr.izaalala.pixlife.services.UsersServices;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/users")
public class UsersController {

    // ATTRIBUTES

    private final UsersServices usersServices;

    // CONSTRUCTORS

    public UsersController(UsersServices usersServices) {
        this.usersServices = usersServices;
    }

    // METHODS

    @ResponseStatus(value = HttpStatus.CREATED)
    @PostMapping(consumes = APPLICATION_JSON_VALUE)
    public void createUser(@RequestBody UserCreateOrUpdateDTO userCreateOrUpdateDTO) {
        this.usersServices.createUser(userCreateOrUpdateDTO);
    }

    @ResponseStatus(value = HttpStatus.OK)
    @PutMapping(path = "{id}", consumes = APPLICATION_JSON_VALUE)
    public void updateUser(@PathVariable int id, @RequestBody UserCreateOrUpdateDTO userCreateOrUpdateDTO) {
        this.usersServices.updateUser(id, userCreateOrUpdateDTO);
    }

    @ResponseStatus(value = HttpStatus.OK)
    @DeleteMapping(path = "{id}")
    public void deleteUser(@PathVariable int id) {
        this.usersServices.deleteUser(id);
    }

    @ResponseStatus(value = HttpStatus.OK)
    @GetMapping(path = "{id}")
    public UserDTO getUser(@PathVariable int id) {
        return this.usersServices.getUser(id);
    }

    @ResponseStatus(value = HttpStatus.OK)
    @GetMapping(path = "all")
    public List<UserDTO>getAllUsers() {
        return this.usersServices.getAllUsers();
    }

    @ResponseStatus(value = HttpStatus.OK)
    @PutMapping(path = "{meId}/friend/{newFriendId}")
    public void addNewFriend(@PathVariable int meId, @PathVariable int newFriendId) {
        this.usersServices.addFriend(meId, newFriendId);
    }

    @ResponseStatus(value = HttpStatus.OK)
    @DeleteMapping(path = "{meId}/friend/{unfriendId}")
    public void removeFriend(@PathVariable int meId, @PathVariable int unfriendId) {
        this.usersServices.removeFriend(meId, unfriendId);
    }

    @ResponseStatus(value = HttpStatus.OK)
    @PutMapping(path = "{meId}/block/{newBlockId}")
    public void addNewBlocked(@PathVariable int meId, @PathVariable int newBlockId) {
        this.usersServices.addBlocked(meId, newBlockId);
    }

    @ResponseStatus(value = HttpStatus.OK)
    @DeleteMapping(path = "{meId}/block/{unblockId}")
    public void removeBlocked(@PathVariable int meId, @PathVariable int unblockId) {
        this.usersServices.removeBlocked(meId, unblockId);
    }
}