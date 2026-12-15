package Module_2;

import java.util.List;

public class Student {

    // Поля экземпляра класса
    private final String firstName;
    private final String lastName;
    private final List<Book> books;
    private final String id;

    public Student(String firstName, String lastName, List<Book> books) {

        if ( books.size() < 5 ) {
            throw new IllegalArgumentException("Количество книг на руках не может быть меньше 5");
        }

        //Присвоение ИД в удобном формате
        this.id = String.format("%03d", StudentRepository.getIncrementCounterId());

        this.firstName = firstName;
        this.lastName = lastName;
        this.books = List.copyOf(books);
    }

    public List<Book> getBooks() {
        return books;
    }

    @Override
    public String toString() {
        return id + ":" + firstName + " " + lastName;
    }

}
