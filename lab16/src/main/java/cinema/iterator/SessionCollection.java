package cinema.iterator;

public interface SessionCollection {
    SessionIterator createChronologicalIterator();
    SessionIterator createMovieIterator(String movie);
    SessionIterator createFreeSeatsIterator();
}
