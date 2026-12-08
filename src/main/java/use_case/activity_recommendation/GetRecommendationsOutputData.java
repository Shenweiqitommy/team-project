package use_case.activity_recommendation;

import entity.RecommendedActivity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Result of the Get Activity Recommendations use case, passed from the
 * interactor to the presenter.
 */
public class GetRecommendationsOutputData {

    private final String destination;
    private final List<RecommendedActivity> recommendations;

    /**
     * Creates the output data.
     *
     * @param destination where the trip goes
     * @param recommendations the recommendations
     */
    public GetRecommendationsOutputData(
            String destination,
            List<RecommendedActivity> recommendations) {

        this.destination = destination;

        this.recommendations =
                Collections.unmodifiableList(
                        new ArrayList<>(recommendations));
    }

    /**
     * Returns the destination.
     *
     * @return the destination
     */
    public String getDestination() {
        return destination;
    }

    /**
     * Returns the recommendations.
     *
     * @return the recommendations
     */
    public List<RecommendedActivity> getRecommendations() {
        return recommendations;
    }
}
