package use_case.activity_recommendation;

import entity.RecommendedActivity;
import java.util.List;

/**
 * Finds things to do at a destination. The use case owns this interface; {@link
 * data_access.GooglePlacesDataAccessObject} implements it.
 */
public interface PlacesGateway {

    /**
     * Finds things to do at a destination.
     *
     * @param destination the city or place to search
     * @return the places found, possibly empty
     */
    List<RecommendedActivity> searchActivities(
            String destination);

    /**
     * Finds things to do at a destination that match a search term. By default
     * the term is ignored.
     *
     * @param destination the city or place to search
     * @param searchTerm what the user is looking for, such as "museums"
     * @return the places found, possibly empty
     */
    default List<RecommendedActivity> searchActivities(
            String destination, String searchTerm) {
        return searchActivities(destination);
    }
}
