package use_case.trip_memories;

import entity.JournalEntry;
import entity.Trip;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Result of the View Trip Memories use case, passed from the interactor to the
 * presenter.
 */
public class ViewTripMemoriesOutputData {
  private final Trip trip;
  private final List<JournalEntry> entries;

  /**
   * Creates the output data.
   *
   * @param trip the trip
   * @param entries the journal entries
   */
  public ViewTripMemoriesOutputData(
      Trip trip,
      List<JournalEntry> entries) {

    this.trip = trip;
    this.entries = Collections.unmodifiableList(new ArrayList<>(entries));
  }

  /**
   * Returns the trip.
   *
   * @return the trip
   */
  public Trip getTrip() {
    return trip;
  }

  /**
   * Returns the entries.
   *
   * @return the entries
   */
  public List<JournalEntry> getEntries() {
    return entries;
  }

  /**
   * Returns the entry count.
   *
   * @return the entry count
   */
  public int getEntryCount() {
    return entries.size();
  }

  /**
   * Returns the photo count.
   *
   * @return the photo count
   */
  public int getPhotoCount() {
    int count = 0;
    for (JournalEntry entry : entries) {
      count += entry.getPhotoPaths().size();
    }
    return count;
  }
}
