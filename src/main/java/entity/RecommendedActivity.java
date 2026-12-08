package entity;

/**
 * A place suggested by Google Places as something to do at a trip's
 * destination.
 */
public class RecommendedActivity {

    private final String placeId;
    private final String name;
    private final String address;
    private final String category;
    private final String description;
    private final double rating;
    private final int reviewCount;
    private final String photoName;
    private final String photoAuthor;
    private final String photoAuthorUri;

    /**
     * Creates a recommended activity.
     *
     * @param placeId the Google Places ID of the place
     * @param name the name
     * @param address the address
     * @param category the kind of place
     * @param description a short description
     * @param rating the average rating, out of 5
     * @param reviewCount how many reviews it has
     * @param photoName the Google Places photo name, or null
     */
    public RecommendedActivity(
            String placeId,
            String name,
            String address,
            String category,
            String description,
            double rating,
            int reviewCount,
            String photoName) {

        this(placeId, name, address, category, description,
                rating, reviewCount, photoName, "", "");
    }

    /**
     * Creates a recommended activity.
     *
     * @param placeId the Google Places ID of the place
     * @param name the name
     * @param address the address
     * @param category the kind of place
     * @param description a short description
     * @param rating the average rating, out of 5
     * @param reviewCount how many reviews it has
     * @param photoName the Google Places photo name, or null
     * @param photoAuthor the photo author's name
     * @param photoAuthorUri a link to the photo author's profile
     */
    public RecommendedActivity(
            String placeId,
            String name,
            String address,
            String category,
            String description,
            double rating,
            int reviewCount,
            String photoName,
            String photoAuthor,
            String photoAuthorUri) {

        if (placeId == null || placeId.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Place ID cannot be empty.");
        }

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Activity name cannot be empty.");
        }

        this.placeId = placeId.trim();
        this.name = name.trim();
        this.address = address == null ? "" : address;
        this.category = category == null
                ? "Sightseeing" : category;
        this.description = description == null
                ? "" : description;
        this.rating = Math.max(0, Math.min(5, rating));
        this.reviewCount = Math.max(0, reviewCount);
        this.photoName = photoName == null ? "" : photoName;
        this.photoAuthor =
                photoAuthor == null ? "" : photoAuthor;
        this.photoAuthorUri =
                photoAuthorUri == null ? "" : photoAuthorUri;
    }

    /**
     * Returns the place ID.
     *
     * @return the place ID
     */
    public String getPlaceId() { return placeId; }
    /**
     * Returns the name.
     *
     * @return the name
     */
    public String getName() { return name; }
    /**
     * Returns the address.
     *
     * @return the address
     */
    public String getAddress() { return address; }
    /**
     * Returns the category.
     *
     * @return the category
     */
    public String getCategory() { return category; }
    /**
     * Returns the description.
     *
     * @return the description
     */
    public String getDescription() { return description; }
    /**
     * Returns the rating.
     *
     * @return the rating
     */
    public double getRating() { return rating; }
    /**
     * Returns the review count.
     *
     * @return the review count
     */
    public int getReviewCount() { return reviewCount; }
    /**
     * Returns the photo name.
     *
     * @return the photo name
     */
    public String getPhotoName() { return photoName; }
    /**
     * Returns the photo author.
     *
     * @return the photo author
     */
    public String getPhotoAuthor() { return photoAuthor; }
    /**
     * Returns the photo author URI.
     *
     * @return the photo author URI
     */
    public String getPhotoAuthorUri() { return photoAuthorUri; }

    /**
     * Returns whether Google Places gave a photo for this place.
     *
     * @return true if there is a photo to show
     */
    public boolean hasPhoto() {
        return !photoName.isEmpty();
    }

    /**
     * Returns the recommendation score.
     *
     * @return the recommendation score
     */
    public int getRecommendationScore() {
        if (rating <= 0 || reviewCount == 0) {
            return 0;
        }

        double ratingScore = rating / 5.0 * 80.0;
        double popularityScore =
                Math.min(20.0,
                        Math.log1p(reviewCount)
                                / Math.log1p(10000.0) * 20.0);

        return (int) Math.round(
                ratingScore + popularityScore);
    }
}
