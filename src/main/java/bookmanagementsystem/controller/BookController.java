package bookmanagementsystem.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import bookmanagementsystem.dao.BookDao;
import bookmanagementsystem.dto.Book;

@Controller
public class BookController {

	
	@RequestMapping("/bookdetails")
	public ModelAndView getBookDetails()
	{
		BookDao bookDao = new BookDao();
		
		List<Book> bookList = bookDao.getBookDetails();
		
		ModelAndView modelAndView = new ModelAndView("bookList.jsp");
		
		modelAndView.addObject("Alldata", bookList);
		
		return modelAndView;
	}
	
	
	@RequestMapping("/savebook")
	public ModelAndView addBook(@ModelAttribute Book book)
	{
		System.out.println(book);
		
		BookDao bookDao = new BookDao();
		
		bookDao.addBook(book);
		
		List<Book> bookList = bookDao.getBookDetails();
		
		ModelAndView modelAndView = new ModelAndView("bookList.jsp");
		
		modelAndView.addObject("Alldata", bookList);
		
		return modelAndView;
	}
	
	
	@RequestMapping("/editbook")
	public ModelAndView editBook(@ModelAttribute Book book)
	{
		System.out.println(book);
		
		BookDao bookDao = new BookDao();
		
		bookDao.editBook(book);
		
		List<Book> bookList = bookDao.getBookDetails();
		
		ModelAndView modelAndView = new ModelAndView("bookList.jsp");
		
		modelAndView.addObject("Alldata", bookList);
		
		return modelAndView;
		
		
	}
	
	
	@RequestMapping("/deletebook")
	public ModelAndView deleteBook(@ModelAttribute Book b)
	{
		System.out.println(b);
		
		BookDao bookDao = new BookDao();
		
		bookDao.deleteBook(b.getId());
		
		List<Book> bookList = bookDao.getBookDetails();
		
		ModelAndView modelAndView = new ModelAndView("bookList.jsp");
		
		modelAndView.addObject("Alldata", bookList);
		
		return modelAndView;
	}
	
}
