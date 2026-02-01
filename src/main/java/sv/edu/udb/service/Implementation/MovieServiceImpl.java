//Juan Manuel Leiva Montes LM250403
package sv.edu.udb.service.Implementation;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sv.edu.udb.repository.MovieRepository;
import sv.edu.udb.repository.domain.Movie;
import sv.edu.udb.service.MovieService;

import java.util.Objects;


@Getter
@Service
public class MovieServiceImpl implements MovieService {

    private final MovieRepository movieRepository;
    public MovieServiceImpl(final MovieRepository movieRepository) {
        this.movieRepository = Objects.requireNonNull(movieRepository);
    }
    @Override
    public Movie findMovieById(final Long id) {
        return movieRepository.findMovieById(id);
    }


}
