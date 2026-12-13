package io.github.rayirving.sceneit.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "votes")
public class Vote {
    @EmbeddedId
    private VoteId voteId;

    @ManyToOne(fetch = FetchType.LAZY)  // Declare the relationship
    @JoinColumn(name = "user_id")       // State what column it uses
    @MapsId("userId")                   // State that the column is also a part of the Primary Key
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)  // Declare the relationship
    @JoinColumn(name = "review_id")     // State what column it uses
    @MapsId("reviewId")                 // State that the column is also a part of the Primary Key
    private Review review;

    private String type;

    protected Vote() {
    }

    public Vote(User user, Review review, String type) {
        this.user = user;
        this.review = review;
        this.voteId = new VoteId(user.getUserId(), review.getReviewId());

        this.type = type;
    }

    public VoteId getVoteId() {
        return voteId;
    }

    public User getUser() {
        return user;
    }

    public Review getReview() {
        return review;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
