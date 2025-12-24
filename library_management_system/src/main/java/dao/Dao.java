package dao;

import java.util.LinkedList;

import entity.Book;
import entity.Library;

public interface Dao {
	boolean saveLibrary(Library library);
	boolean addBook(Book book);
	boolean isLibary_idPresent(int library_id);
	int generateLibrary_id();
	int generateBookId();
	LinkedList<Book> getBookById(int bookId);
	LinkedList<Book> getBookByLibraryId(int libId);
	LinkedList<Book> getBookByAurthor(String author);
	int updateBookTable(int bookID, int choice);
	int deleteBookById(int id);
	int deleteLibraryById(int id);
	boolean isBookIdPresent(int id);
	boolean isLibaryIdPresent(int id);
	int updateLibraryTable(int id, int choice);

}
