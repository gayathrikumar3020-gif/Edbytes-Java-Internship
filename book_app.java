/**
 * EdBytes practice pack: your first Java class and objects.
 * Compile: javac book.java book_app.java
 * Run:     java BookApp
 */
class BookApp {
    public static void main(String[] args) {
        System.out.println("Book practice. Every book, author and number here is invented.");

        // One example object so the program runs before you start:
        Book example = new Book("The Quiet Harbour", "A. Sample", 240);
        System.out.println(example.summary());

        // TODO 1: create an array that holds these three Book objects:
        //   "The Quiet Harbour",      "A. Sample",  240
        //   "Practice Patterns",      "B. Example", 412
        //   "Notes From Sample Town", "C. Writer",  318
        // TODO 2: loop over the array and print each summary() on its own line.
        // TODO 3: in the same loop, add up the pages and count the books with more than 300 pages.
        // TODO 4: after the loop, print both results with clear labels.

        System.out.println("Complete the TODOs in book.java and book_app.java, then run again.");
    }
}
