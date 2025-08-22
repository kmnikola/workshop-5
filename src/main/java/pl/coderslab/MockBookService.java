package pl.coderslab;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class MockBookService implements BookService {
    private List<Book> list;

    public MockBookService() {
        list = new ArrayList<>();
        list.add(new Book("9076174083", "Harry Potter and the Philosopher's Stone", "J.K. Rowling", "Bloomsbury", "fantasy"));
    }

    public List<Book> getBooks() {
        return list;
    }

    public Optional<Book> get(Long id) {
        return list.stream().filter(book -> book.getId() == id).findFirst();
    }

    public void add(Book book) {
        list.add(book);
    }

    public void delete(Long id) {
        getBooks().removeIf(book -> book.getId() == id);
    }

    public void update(Book book) {
        getBooks().stream()
                .filter(book1 -> book1.getId() == book.getId())
                .findFirst()
                .ifPresent(book1 -> {
                    book1.setTitle(book.getTitle());
                    book1.setAuthor(book.getAuthor());
                    book1.setPublisher(book.getPublisher());
                    book1.setIsbn(book.getIsbn());
                    book1.setType(book.getType());
                });
    }

}
