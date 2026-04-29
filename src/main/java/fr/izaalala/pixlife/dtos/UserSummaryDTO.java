package fr.izaalala.pixlife.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

public record UserSummaryDTO(int id, String username, @JsonProperty("profile_pic") String profilePic) {

}
