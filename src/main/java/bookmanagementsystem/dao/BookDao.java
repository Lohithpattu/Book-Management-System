package bookmanagementsystem.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import bookmanagementsystem.dto.Book;

public class BookDao {
	
	EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("dev");
	
	EntityManager entityManager = entityManagerFactory.createEntityManager();
	
	EntityTransaction entityTransaction = entityManager.getTransaction();
	
	
	public List<Book> getBookDetails()
	{
		Query q = entityManager.createQuery("SELECT b FROM Book b");
		
		List<Book> bookList = q.getResultList();
		
		if (bookList.isEmpty())
		{
			return null;
		}
		else
		{
			return bookList;
		}
	}
	
	
	public void addBook(Book book)
	{
		entityTransaction.begin();
		entityManager.persist(book);
		entityTransaction.commit();
		
	}
	
	public void editBook(Book book)
	{
		entityTransaction.begin();
		entityManager.merge(book);
		entityTransaction.commit();
	}
	
	public void deleteBook(int id)
	{
		Book book = entityManager.find(Book.class, id);
		
		if (book == null)
		{
			return;
		}
		else
		{
			entityTransaction.begin();
			entityManager.remove(book);
			entityTransaction.commit();
		}
	}

}
