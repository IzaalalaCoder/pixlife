package fr.izaalala.pixlife.services;

import fr.izaalala.pixlife.dtos.UserCreateOrUpdateDTO;
import fr.izaalala.pixlife.dtos.UserDTO;
import fr.izaalala.pixlife.dtos.UserSummaryDTO;
import fr.izaalala.pixlife.entity.User;
import fr.izaalala.pixlife.exceptions.NotFoundException;
import fr.izaalala.pixlife.repositories.UsersRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UsersServices {

    // ATTRIBUTES

    private final UsersRepository usersRepository;

    // CONSTRUCTORS

    public UsersServices(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    // METHODS

    public void createUser(UserCreateOrUpdateDTO user) {
        if (usersRepository.existsByUsername(user.username())) {
            throw new RuntimeException("Username already exists");
        }
        User newUser = new User();
        newUser.setName(user.name());
        newUser.setUsername(user.username());
        newUser.setProfilePic(user.profilePic());
        newUser.setBiography(user.biography());
        newUser.setPassword(user.password());
        usersRepository.save(newUser);
    }

    @Transactional
    public void updateUser(int id, UserCreateOrUpdateDTO user) {
        Optional<User> userInDatabase = this.usersRepository.findById(id);
        if (userInDatabase.isPresent()) {
            if (!user.username().equals(userInDatabase.get().getUsername())) {
                if (this.usersRepository.existsByUsername(user.username())) {
                    throw new RuntimeException("Username already exists");
                }
            }
            User currentUser = userInDatabase.get();
            currentUser.setName(user.name());
            currentUser.setUsername(user.username());
            currentUser.setPassword(user.password());
            currentUser.setBiography(user.biography());
            currentUser.setProfilePic(user.profilePic());
            usersRepository.save(currentUser);
        } else {
            throw new NotFoundException("User not found");
        }
    }

    public void deleteUser(int id) {
        this.usersRepository.deleteById(id);
    }

    public UserDTO getUser(int id) {
        User user = this.usersRepository.findById(id).orElse(null);

        if (user == null) {
            throw new NotFoundException("User not found");
        }

        return toDTO(user);
    }

    public List<UserDTO> getAllUsers() {
        return usersRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public void addFriend(int meId, int friendId) {
        User me  = this.usersRepository.findById(meId).orElse(null);
        User friend = this.usersRepository.findById(friendId).orElse(null);

        if (me == null || friend == null) {
            throw new NotFoundException("User or friend not found");
        }

        if (me.equals(friend)) {
            throw new IllegalArgumentException("User cannot add themselves as a friend");
        }

        if (me.getFriends().contains(friend) && friend.getFriends().contains(me)) {
            throw new IllegalStateException("Users are already friends");
        }

        me.addFriend(friend);
        friend.addFriend(me);

        usersRepository.save(me);
        usersRepository.save(friend);

    }

    public void removeFriend(int meId, int unfriendId) {
        User me  = this.usersRepository.findById(meId).orElse(null);
        User unfriend = this.usersRepository.findById(unfriendId).orElse(null);

        if (me == null || unfriend == null) {
            throw new NotFoundException("User or unfriend not found");
        }

        if (me.equals(unfriend)) {
            throw new IllegalArgumentException("User cannot add themselves as a unfriend");
        }

        if (me.getFriends().contains(unfriend)) {
            me.removeFriend(unfriend);
            unfriend.removeFriend(me);
        }

        usersRepository.save(me);
        usersRepository.save(unfriend);
    }

    public void addBlocked(int meId, int blockedId) {
        User me  = this.usersRepository.findById(meId).orElse(null);
        User blocked = this.usersRepository.findById(blockedId).orElse(null);

        if (me == null || blocked == null) {
            throw new NotFoundException("User or blocked not found");
        }

        if (me.equals(blocked)) {
            throw new IllegalArgumentException("User cannot block themselves");
        }

        if (!me.getBlockeds().contains(blocked)) {
            me.addBlocked(blocked);
            blocked.removeFriend(me);
        }

        usersRepository.save(me);
        usersRepository.save(blocked);
    }

    public void removeBlocked(int meId, int unblockedId) {
        User me  = this.usersRepository.findById(meId).orElse(null);
        User unblocked = this.usersRepository.findById(unblockedId).orElse(null);

        if (me == null || unblocked == null) {
            throw new NotFoundException("User or unblocked not found");
        }

        if (me.equals(unblocked)) {
            throw new IllegalArgumentException("Unblocked user cannot add themselves as a unblocked");
        }

        if (me.getBlockeds().contains(unblocked)) {
            me.removeBlocked(unblocked);
        }

        usersRepository.save(me);
    }

    // UTILS

    private UserDTO toDTO(User user) {
        List<UserSummaryDTO> friends = user.getFriends().stream().map((friend) -> new UserSummaryDTO(
                friend.getId(), friend.getUsername(), friend.getProfilePic()
        )).toList();


        List<UserSummaryDTO> blockeds = user.getBlockeds().stream().map((blocked) -> new UserSummaryDTO(
                blocked.getId(), blocked.getUsername(), blocked.getProfilePic()
        )).toList();

        return new UserDTO(
                user.getId(),
                user.getName(),
                user.getUsername(),
                user.getProfilePic(),
                user.getBiography(),
                friends,
                blockeds
        );
    }
}
