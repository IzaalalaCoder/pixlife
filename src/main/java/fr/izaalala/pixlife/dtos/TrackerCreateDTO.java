package fr.izaalala.pixlife.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.util.List;

public record TrackerCreateDTO(String name, LocalDate start_date, LocalDate end_date, Boolean is_active,
                               String visibility, @JsonProperty("user_id") Integer userId,
                               List<TrackerOptionInTrackerCreateDTO> options) {

}
