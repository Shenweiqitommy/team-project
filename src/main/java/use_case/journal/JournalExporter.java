package use_case.journal;

import entity.JournalEntry;
import entity.Trip;

import java.io.IOException;
import java.util.List;

/**
 * Writes a trip's journal to a file. HTML is the only format for now; another format
 * (such as PDF) can be added as another implementation without changing the use case.
 */
public interface JournalExporter {

    /**
     * Writes the entries, in the order given, to a file, replacing the file if
     * it exists.
     *
     * @param trip the trip the journal belongs to
     * @param entries the entries to write
     * @param destinationPath where to write the file
     * @throws IOException if the file cannot be written
     */
    void export(Trip trip, List<JournalEntry> entries, String destinationPath) throws IOException;
}
