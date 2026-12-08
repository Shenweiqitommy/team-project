package use_case.journal;

import entity.JournalEntry;

import java.time.LocalDate;
import java.util.List;

/**
 * Stores journal entries. Shared by all the journal use cases.
 */
public interface JournalGateway {

    /**
     * Saves an entry, replacing the trip's existing entry for that date.
     *
     * @param entry the entry to save
     */
    void save(JournalEntry entry);

    /**
     * Finds a trip's entry for one date.
     *
     * @param tripId the trip's ID
     * @param date the day of the entry
     * @return the entry, or null if that day has none
     */
    JournalEntry findByTripAndDate(String tripId, LocalDate date);

    /**
     * Finds every entry in a trip's journal.
     *
     * @param tripId the trip's ID
     * @return the trip's entries, possibly empty
     */
    List<JournalEntry> findByTripId(String tripId);
}
