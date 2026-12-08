package use_case.trip_memories;

import entity.JournalEntry;
import java.util.List;

/**
 * Reads the journal entries shown on the trip memories screen.
 */
public interface TripMemoriesGateway {
  /**
   * Finds every journal entry in a trip.
   *
   * @param tripId the trip's ID
   * @return the trip's entries, possibly empty
   */
  List<JournalEntry> findByTripId(String tripId);
}
