package software.ulpgc.kata3;

import java.util.Arrays;
import java.util.List;

public record CatalogSummary(List<String> titles, int total) {
    public static CatalogSummary from(Book[] books) {
        List<String> titles = Arrays.stream(books)
                .filter(book -> book.year() >= 2020)
                .map(Book::title)
                .sorted()
                .toList();
        return new CatalogSummary(titles, titles.size());
    }
}