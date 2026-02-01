//Juan Manuel Leiva Montes LM250403


package sv.edu.udb.repository;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import sv.edu.udb.repository.domain.Movie;

import java.util.List;
import java.util.NoSuchElementException;

@Component
public class MovieRepository {

    private List<Movie> listofMovies;

    @PostConstruct
    private void init(){
        final Movie movia_1 = Movie
                .builder()
                .id(1L)
                .name("Inception")
                .type("Science Fiction")
                .releaseYear(2010)
                .build();

        final Movie movia_2 = Movie
                .builder()
                .id(2L)
                .name("Butterfly_Effect")
                .type("Science Fiction Thriller")
                .releaseYear(2004)
                .build();

        final Movie movia_3 = Movie
                .builder()
                .id(1L)
                .name("Iterestellar")
                .type("Science Fiction")
                .releaseYear(2014)
                .build();

        this.listofMovies = List.of(movia_1, movia_2, movia_3);
    }

    public Movie findMovieById(final Long id){
        return this.listofMovies
                .stream()
                .filter(movie -> id.equals(movie.getId()))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Movie doesn't exists"));
    }
}
