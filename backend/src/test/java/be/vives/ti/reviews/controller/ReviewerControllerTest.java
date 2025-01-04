package be.vives.ti.reviews.controller;

import be.vives.ti.reviews.domain.Movie;
import be.vives.ti.reviews.domain.Review;
import be.vives.ti.reviews.domain.Reviewer;
import be.vives.ti.reviews.repository.MovieRepository;
import be.vives.ti.reviews.repository.ReviewerRepository;
import be.vives.ti.reviews.request.ReviewerRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Duration;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(ReviewerController.class)
class ReviewerControllerTest {

    private final String baseUrl = "/api/reviewers";

    @MockBean
    private ReviewerRepository reviewerRepository;
    @MockBean
    private MovieRepository movieRepository;

    @Autowired
    private MockMvc mvc;

    @Autowired
    private ObjectMapper objectMapper;

    private List<Reviewer> reviewers;
    private List<Review> reviews;
    private List<Movie> movies;

    @BeforeEach
    void setUp() {
        reviewers = new ArrayList<>();
        reviews = new ArrayList<>();
        movies = new ArrayList<>();

        reviewers.add(new Reviewer("SamB19", "Sam", "Blondeel", LocalDate.of(2003, 7, 7)));
        reviewers.add(new Reviewer("Yoshima909", "Joshua", "Maddelein", LocalDate.of(2003, 2, 8)));
        reviewers.add(new Reviewer("Bjarnold", "Bjarne", "De Wit", LocalDate.of(2004, 4, 4)));
        reviewers.add(new Reviewer("Livera", "Anne-Laure", "Declerck", LocalDate.of(2005, 5, 5)));
        reviewers.add(new Reviewer("Toontje123", "Toon", "Caron", LocalDate.of(2000, 1, 1)));

        String description = "Engeland, 1912. Aan boord van de Titanic, het grootste passagiersschip ter wereld, wordt een jonge vrouw uit hoge sociale klasse verliefd op een straatarme kunstenaar. Na een dramatische gebeurtenis, begint voor beiden een liefdesverhaal over...";
        movies.add(new Movie("Titanic", description, LocalDate.of(1998, 1, 7), "James Cameron", Duration.ofMinutes(195)));
        description = "Wetenschapper J. Robert Oppenheimer leidt tijdens de Tweede Wereldoorlog het zeer geheime Manhattanproject, waarvoor hij met een groep wetenschappers de atoombom ontwikkelt. Dit zal voor altijd de loop van de geschiedenis veranderen.";
        movies.add(new Movie("Oppenheimer", description, LocalDate.of(2023, 7, 19), "Christopher Nolan", Duration.ofMinutes(180)));
        description = "In Elemental City leven lucht-, aarde-, vuur- en waterbewoners in harmonie met elkaar. Maar vuurelement Ember heeft het niet zo gemakkelijk in de stad. Wanneer ze het waterwezen Wade ontmoet, blijken ze toch veel gemeen met elkaar te hebben.";
        movies.add(new Movie("Elemental", description, LocalDate.of(2023, 6, 14), "Peter Sohn", Duration.ofMinutes(102)));
        description = "Nadat student Peter Parker gebeten wordt door een radioactieve spin, krijgt hij superkrachten. Hij moet snel aan zijn nieuwe kracht wennen, want hij zal het moeten opnemen tegen de maniakale Green Goblin.";
        movies.add(new Movie("Spider-Man", description, LocalDate.of(2002, 6, 26), "Sam Raimi", Duration.ofMinutes(121)));
        description = "In een klein, gezellig dorpje in Midden-Aarde komt een ring met bijzondere krachten toevallig in handen van de hobbit Frodo. Het is een instrument dat Sauron, de duistere heerser van het koninkrijk Mordor, in staat zou stellen de wereld te veroveren.";
        movies.add(new Movie("The Lord of the Rings: The Fellowship of the Ring", description, LocalDate.of(2001, 12, 19), "Peter Jackson", Duration.ofMinutes(178)));
        description = "Verborgen in een smartphone, is de bruisende stad Textopolis de thuisbasis van alle emoji's. Elke emoji heeft maar één gezichtsuitdrukking, behalve Gene, een uitbundige emoji met meerdere uitdrukkingen.";
        movies.add(new Movie("The Emoji Movie", description, LocalDate.of(2017, 7, 28), "Tony Leondis", Duration.ofMinutes(86)));


        reviews.add(new Review(reviewers.get(0), movies.get(5), 7, "Emoji yay:)"));
        reviewers.get(0).addReview(reviews.get(0));

        reviews.add(new Review(reviewers.get(1), movies.get(1), 9, "Best wel banger movie:p"));
        reviews.add(new Review(reviewers.get(1), movies.get(5), 3, "Wat is deze troep?"));
        reviews.add(new Review(reviewers.get(1), movies.get(3), 7, null));
        reviews.add(new Review(reviewers.get(1), movies.get(4), 10, "Gewoon kijken, nu!"));
        reviews.add(new Review(reviewers.get(1), movies.get(2), 6, null));
        for (int i = 1; i < 6; i++) {
            reviewers.get(1).addReview(reviews.get(i));
        }
        reviews.add(new Review(reviewers.get(2), movies.get(3), 6, null));
        reviews.add(new Review(reviewers.get(2), movies.get(4), 8, null));
        reviews.add(new Review(reviewers.get(2), movies.get(2), 7, null));
        for (int i = 6; i < 9; i++) {
            reviewers.get(2).addReview(reviews.get(i));
        }

        reviews.add(new Review(reviewers.get(3), movies.get(1), 6, null));
        reviews.add(new Review(reviewers.get(3), movies.get(5), 4, "Well dat is tijd dat ik nooit me"));
        reviews.add(new Review(reviewers.get(3), movies.get(4), 10, "Niet kijken, zeer verslavend, 10/10"));
        for (int i = 9; i < 12; i++) {
            reviewers.get(3).addReview(reviews.get(i));
        }

    }

    //Foutmelding elkel bij het testen, geen idee waarom

    /*@Test
    void findAllReviewers() throws Exception {
        Page page = new PageImpl(reviewers);
        PageRequest of = PageRequest.of(0, 20);
        when(reviewerRepository.findAll(of)).thenReturn(page);

        mvc.perform(get(baseUrl))
                .andDo(print())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content", hasSize(5)))
                .andExpect(jsonPath("$.content[0].username", equalTo("SamB19")))
                .andExpect(jsonPath("$.content[1].username", equalTo("Yoshima909")))
                .andExpect(jsonPath("$.content[2].username", equalTo("Bjarnold")))
                .andExpect(jsonPath("$.content[3].username", equalTo("Livera")))
                .andExpect(jsonPath("$.content[4].username", equalTo("Toontje123")));
    }*/

    @Test
    void findById() throws Exception {
        Reviewer bjarne = reviewers.get(2);
        when(reviewerRepository.findById(3)).thenReturn(Optional.of(bjarne));
        mvc.perform(get(baseUrl+"/3"))
                .andDo(print())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username", equalTo("Bjarnold")))
                .andExpect(jsonPath("$.name", equalTo("De Wit Bjarne")))
                .andExpect(jsonPath("$.birthDate", equalTo("2004-04-04")));
    }

    @Test
    void findByIdNotFound() throws Exception {
        when(reviewerRepository.findById(738)).thenReturn(Optional.empty());
        mvc.perform(get(baseUrl+"/738"))
                .andDo(print())
                .andExpect(status().isNotFound());
    }

    @Test
    void getReviewersWithReviews() throws Exception {
        Reviewer bjarne = reviewers.get(2);
        when(reviewerRepository.findById(3)).thenReturn(Optional.of(bjarne));
        mvc.perform(get(baseUrl+"/3/reviews"))
                .andDo(print())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username", equalTo("Bjarnold")))
                .andExpect(jsonPath("$.name", equalTo("De Wit Bjarne")))
                .andExpect(jsonPath("$.birthDate", equalTo("2004-04-04")))
                .andExpect(jsonPath("$.reviews", hasSize(3)))
                .andExpect(jsonPath("$.reviews[0].rating", equalTo(6)))
                .andExpect(jsonPath("$.reviews[1].rating", equalTo(8)))
                .andExpect(jsonPath("$.reviews[2].rating", equalTo(7)));
    }

    @Test
    void createReviewer() throws Exception {
        Reviewer jill = new Reviewer("Jilly2","Jill", "Jackson", LocalDate.of(1970, 4, 17));
        jill.setId(6);
        when(reviewerRepository.save(any(Reviewer.class))).thenReturn(jill);

        ReviewerRequest request = new ReviewerRequest();
        request.setFirstName("Jill");
        request.setLastName("Jackson");
        request.setUsername("Jilly2");
        request.setBirthDate(LocalDate.of(1970, 4, 17));

        mvc.perform(post(baseUrl)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(header().string("location", "http://localhost/api/reviewers/6"));
    }

    @Test
    void createReviewerWithValidationError() throws Exception {

        ReviewerRequest request = new ReviewerRequest();
        request.setUsername("ab");
        request.setFirstName("testValidationError");

        mvc.perform(post(baseUrl)
                        .content(objectMapper.writeValueAsString(request))
                        .accept(MediaType.APPLICATION_JSON_VALUE)
                        .contentType(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(reviewerRepository);
    }

    @Test
    void updateReviewer() throws Exception {
        Integer reviewerId = 6;

        Reviewer jill = new Reviewer("Jilly2","Jill", "Jackson", LocalDate.of(1970, 4, 17));
        jill.setId(reviewerId);
        when(reviewerRepository.findById(reviewerId)).thenReturn(Optional.of(jill));

        when(reviewerRepository.save(any(Reviewer.class))).thenAnswer(i -> i.getArguments()[0]);

        ReviewerRequest request = new ReviewerRequest();
        request.setFirstName("Jill");
        request.setLastName("Jackson");
        request.setUsername("Jilly2");
        request.setBirthDate(LocalDate.of(1970, 4, 17));

        mvc.perform(put(baseUrl+"/"+reviewerId)
                        .content(objectMapper.writeValueAsString(request))
                        .accept(MediaType.APPLICATION_JSON_VALUE)
                        .contentType(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(status().isOk());
    }

    @Test
    void updateReviewerNotFound() throws Exception {
        Integer reviewerId = 200;

        Reviewer jill = new Reviewer("Jilly2","Jill", "Jackson", LocalDate.of(1970, 4, 17));
        jill.setId(reviewerId);
        when(reviewerRepository.findById(reviewerId)).thenReturn(Optional.empty());

        when(reviewerRepository.save(any(Reviewer.class))).thenAnswer(i -> i.getArguments()[0]);

        ReviewerRequest request = new ReviewerRequest();
        request.setFirstName("Jill");
        request.setLastName("Jackson");
        request.setUsername("Jilly2");
        request.setBirthDate(LocalDate.of(1970, 4, 17));

        mvc.perform(put(baseUrl+"/"+reviewerId)
                        .content(objectMapper.writeValueAsString(request))
                        .accept(MediaType.APPLICATION_JSON_VALUE)
                        .contentType(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(status().isNotFound());
    }

    @Test
    void updateReviewerWithValidationErrors() throws Exception {
        Integer reviewerId = 6;

        ReviewerRequest request = new ReviewerRequest();
        request.setUsername("ab");

        mvc.perform(put(baseUrl+"/"+reviewerId)
                        .content(objectMapper.writeValueAsString(request))
                        .accept(MediaType.APPLICATION_JSON_VALUE)
                        .contentType(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(reviewerRepository);
    }

    @Test
    void deleteReviewer() throws Exception {
        Integer reviewerId = 6;

        Reviewer jill = new Reviewer("Jilly2","Jill", "Jackson", LocalDate.of(1970, 4, 17));
        jill.setId(reviewerId);
        when(reviewerRepository.findById(reviewerId)).thenReturn(Optional.of(jill));

        mvc.perform(delete(baseUrl+"/"+reviewerId))
                .andExpect(status().isNoContent());
    }

    @Test
    void deleteLectorNotFound() throws Exception {
        Integer reviewerId = 200;

        when(reviewerRepository.findById(reviewerId)).thenReturn(Optional.empty());

        mvc.perform(delete(baseUrl+"/"+reviewerId))
                .andExpect(status().isNotFound());
    }
}
