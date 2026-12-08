package use_case.journal;

import java.io.IOException;

/**
 * Keeps a copy of each photo the user attaches, so the journal still shows it if the original file moves.
 */
public interface PhotoStorage {

    /**
     * Copies an image into app storage. A photo that is already in storage is
     * returned unchanged.
     *
     * @param sourcePath the photo's current path
     * @return the copy's path
     * @throws IOException if the photo cannot be copied
     */
    String store(String sourcePath) throws IOException;
}
