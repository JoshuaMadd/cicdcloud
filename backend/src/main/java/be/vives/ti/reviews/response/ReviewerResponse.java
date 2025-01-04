package be.vives.ti.reviews.response;

import be.vives.ti.reviews.domain.Reviewer;

import java.time.LocalDate;

public class ReviewerResponse {

    private Integer id;
    private String username;
    private String name;
    private LocalDate birthDate;

    public ReviewerResponse(Reviewer reviewer) {
        this.id = reviewer.getId();
        this.username = reviewer.getUsername();
        this.name = reviewer.getLastName() + " " + reviewer.getFirstName();
        this.birthDate = reviewer.getBirthDate();
    }

    public Integer getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getName() {
        return name;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }
}
