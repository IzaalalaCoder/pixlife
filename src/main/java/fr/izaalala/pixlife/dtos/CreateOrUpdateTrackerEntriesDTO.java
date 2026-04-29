package fr.izaalala.pixlife.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDate;

public record CreateOrUpdateTrackerEntriesDTO(@JsonProperty("entry_date") LocalDate entryDate,
                                              @JsonProperty("tracker_id") int trackerId, @JsonProperty("user_id") int userId,
                                              @JsonProperty("option_id") int optionId) {
}
