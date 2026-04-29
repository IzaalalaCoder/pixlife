package fr.izaalala.pixlife.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record UserDTO(int id, String name, String username, @JsonProperty("profile_pic") String profilePic, String biography,
                      List<UserSummaryDTO> friends, List<UserSummaryDTO> blockeds) {
}