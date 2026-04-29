package fr.izaalala.pixlife.controller;

import fr.izaalala.pixlife.dtos.*;
import fr.izaalala.pixlife.services.TrackerEntriesService;
import fr.izaalala.pixlife.services.TrackersOptionsServices;
import fr.izaalala.pixlife.services.TrackersServices;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@RequestMapping(path = "trackers")
public class TrackersController {

    // ATTRIBUTES

    private final TrackersServices trackersServices;
    private final TrackersOptionsServices trackersOptionsServices;
    private final TrackerEntriesService trackersEntriesServices;

    // CONSTRUCTOR

    public TrackersController(TrackersServices trackersServices,
                              TrackersOptionsServices trackersOptionsServices,
                              TrackerEntriesService trackerEntriesService) {
        this.trackersServices = trackersServices;
        this.trackersOptionsServices = trackersOptionsServices;
        this.trackersEntriesServices = trackerEntriesService;
    }

    // METHODS

    @ResponseStatus(value = HttpStatus.CREATED)
    @PostMapping(consumes = APPLICATION_JSON_VALUE)
    public void create(@RequestBody TrackerCreateDTO trackerDTO) {
        this.trackersServices.create(trackerDTO);
    }

    @ResponseStatus(value = HttpStatus.OK)
    @PutMapping(consumes = APPLICATION_JSON_VALUE)
    public void update(@RequestBody TrackerUpdateDTO trackerUpdateDTO) {
        this.trackersServices.update(trackerUpdateDTO);
    }

    @ResponseStatus(value = HttpStatus.OK)
    @DeleteMapping(path = "{id}")
    public void delete(@PathVariable int id) {
        this.trackersServices.delete(id);
    }

    @ResponseStatus(value = HttpStatus.OK)
    @GetMapping(path = "{id}")
    public TrackerDTO getById(@PathVariable int id) {
        return this.trackersServices.getById(id);
    }

    @ResponseStatus(value = HttpStatus.OK)
    @GetMapping(path = "user/{id}")
    public List<TrackerDTO> getByUser(@PathVariable int id) {
        return this.trackersServices.getAllByUser(id);
    }

    @ResponseStatus(value = HttpStatus.OK)
    @GetMapping(path = "all")
    public List<TrackerDTO> getAll() {
        return this.trackersServices.getAll();
    }

    @PostMapping(path = "options", consumes = APPLICATION_JSON_VALUE)
    public void createNewOption(@RequestBody TrackerOptionCreateDTO trackerOptionCreateDTO) {
        this.trackersOptionsServices.create(trackerOptionCreateDTO);
    }

    @PutMapping(path = "options/{id}", consumes = APPLICATION_JSON_VALUE)
    public void updateOption(@PathVariable int id, @RequestBody TrackerOptionUpdateDTO trackerOptionsUpdateDTO) {
        this.trackersOptionsServices.update(trackerOptionsUpdateDTO);
    }

    @GetMapping(path = "options/{id}")
    public TrackerOptionDTO getOptionById(@PathVariable int id) {
        return this.trackersOptionsServices.getTrackerOptions(id);
    }

    @GetMapping(path = "options/by/tracker/{id}")
    public List<TrackerOptionDTO> getTrackerOptionsByTrackerId(@PathVariable int id) {
        return this.trackersOptionsServices.getTrackerOptionsByTrackerId(id);
    }

    @DeleteMapping(path = "options/{id}")
    public void deleteTrackerOption(@PathVariable int id) {
        this.trackersOptionsServices.delete(id);
    }

    @PostMapping(path = "entries", consumes = APPLICATION_JSON_VALUE)
    @ResponseStatus(value = HttpStatus.CREATED)
    public void createTrackerEntries(@RequestBody CreateOrUpdateTrackerEntriesDTO createOrUpdateTrackerEntriesDTO) {
        this.trackersEntriesServices.save(createOrUpdateTrackerEntriesDTO);
    }

    @PutMapping(path = "entries/{id}", consumes = APPLICATION_JSON_VALUE)
    @ResponseStatus(value = HttpStatus.OK)
    public void updateTrackerEntries(@PathVariable int id, @RequestBody CreateOrUpdateTrackerEntriesDTO createOrUpdateTrackerEntriesDTO) {
        this.trackersEntriesServices.update(createOrUpdateTrackerEntriesDTO, id);
    }

    @DeleteMapping(path = "entries/{id}")
    @ResponseStatus(value = HttpStatus.OK)
    public void deleteTrackerEntries(@PathVariable int id) {
        this.trackersEntriesServices.delete(id);
    }

    @GetMapping(path = "entries/{id}")
    @ResponseStatus(value = HttpStatus.OK)
    public TrackerEntriesDTO getTrackerEntries(@PathVariable int id) {
        return this.trackersEntriesServices.getTrackerEntriesById(id);
    }

    @GetMapping(path = "entries/by/tracker/{trackerId}")
    @ResponseStatus(value = HttpStatus.OK)
    public List<TrackerEntriesDTO> getTrackerEntriesByTrackerId(@PathVariable int trackerId) {
        return this.trackersEntriesServices.getTrackerEntriesByTrackerId(trackerId);
    }
}
