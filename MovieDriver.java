import java.util.Scanner;
public class MovieDriver {
	
	public static void main(String[] args ) {
	char flag;
		do {
				Scanner scanner=new Scanner(System.in);
	Movie newMovie=new Movie();
	System.out.println("Enter the name of a movie");
	String MovieName=scanner.nextLine();
	System.out.println("Enter the rating of the movie");
	String rating=scanner.nextLine();
	System.out.println("Enter the number of tickets sold for this movie");
	int ticketsSold=scanner.nextInt();
	newMovie.setTitle(MovieName);
	newMovie.setRating(rating);
	newMovie.setSoldTickets(ticketsSold);
	System.out.println(newMovie.toString());
	System.out.println("Do you want to enter another? (y or n)");
	flag=scanner.next().charAt(0);
	}while(flag=='y'||flag=='Y');
		System.out.println("GoodBye");

	}
	
	

}
