package fr.izaalala.pixlife.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

public record UserCreateOrUpdateDTO(String name, String username, @JsonProperty("profile_pic") String profilePic,
                                    String biography, String password) {
}