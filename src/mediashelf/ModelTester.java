package mediashelf;

import java.io.File;
import java.io.IOException;
import java.time.Year;

/**
 * Quick console tests for the model classes until the GUI is done.
 *
 * @author Aero Larson
 * @version Week 4
 */
public class ModelTester {

    private static int passed = 0;
    private static int failed = 0;

    /**
     * Not used, everything here is static.
     */
    private ModelTester() {
    }

    /**
     * Runs the tests.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        System.out.println("--- making items ---");
        try {
            Book book = new Book("The Hobbit", 1937, 5, Status.FINISHED, "J.R.R. Tolkien", 310);
            Movie movie = new Movie("Inception", 2010, 4, Status.FINISHED, "Christopher Nolan", 148);
            Game game = new Game("Hollow Knight", 2017, 5, Status.IN_PROGRESS, "Switch", 52);
            System.out.println(book);
            System.out.println(movie);
            System.out.println(game);
            check("book summary", book.getSummary().equals("310 pages"));
            check("movie summary", movie.getSummary().equals("2h 28m"));
            check("game summary", game.getSummary().equals("52 hrs played"));
        } catch (InvalidMediaException e) {
            check("good items shouldn't throw: " + e.getMessage(), false);
        }

        System.out.println();
        System.out.println("--- bad values ---");
        tryBadBook("blank title", "", 2000, 3, "Author", 100);
        tryBadBook("year 1200", "Book", 1200, 3, "Author", 100);
        tryBadBook("rating 0", "Book", 2000, 0, "Author", 100);
        tryBadBook("rating 6", "Book", 2000, 6, "Author", 100);
        tryBadBook("blank author", "Book", 2000, 3, " ", 100);
        tryBadBook("0 pages", "Book", 2000, 3, "Author", 0);
        tryBadBook("| in title", "A|B", 2000, 3, "Author", 100);
        try {
            new Game("Game", 2000, 3, Status.PLANNED, "PC", -1);
            check("negative hours", false);
        } catch (InvalidMediaException e) {
            check("negative hours -> " + e.getMessage(), true);
        }

        System.out.println();
        System.out.println("--- library ---");
        try {
            Library library = new Library();
            library.addItem(new Book("The Hobbit", 1937, 5, Status.FINISHED, "J.R.R. Tolkien", 310));
            library.addItem(new Book("Project Hail Mary", 2021, 4, Status.IN_PROGRESS, "Andy Weir", 476));
            library.addItem(new Movie("Spirited Away", 2001, 5, Status.FINISHED, "Hayao Miyazaki", 125));
            library.addItem(new Movie("Inception", 2010, 4, Status.FINISHED, "Christopher Nolan", 148));
            library.addItem(new Game("Hollow Knight", 2017, 5, Status.IN_PROGRESS, "Switch", 52));
            library.addItem(new Game("Celeste", 2018, 4, Status.FINISHED, "PC", 18));
            library.addItem(new Book("Dune", 1965, 3, Status.PLANNED, "Frank Herbert", 412));
            library.addItem(new Movie("Dune: Part Two", 2024, 4, Status.PLANNED, "Denis Villeneuve", 166));
            check("8 items added", library.size() == 8);

            check("search dune", library.search("dune").size() == 2);
            check("search nolan (director)", library.search("nolan").size() == 1);
            check("filter games", library.filterByType(MediaType.GAME).size() == 2);

            library.sortByTitle();
            System.out.println("by title: " + titles(library));
            check("sort by title", library.getItems().get(0).getTitle().equals("Celeste"));

            library.sortByRating();
            System.out.println("by rating: " + titles(library));
            check("sort by rating", library.getItems().get(0).getRating() == 5
                    && library.getItems().get(7).getTitle().equals("Dune"));

            MediaItem first = library.getItems().get(0);
            check("remove", library.removeItem(first) && library.size() == 7);
        } catch (InvalidMediaException e) {
            check("library items shouldn't throw: " + e.getMessage(), false);
        }

        testWeek3();
        testWeek4();

        System.out.println();
        System.out.println("passed " + passed + ", failed " + failed);
    }

    /**
     * Week 3 tests: stats, saving, and loading.
     */
    private static void testWeek3() {
        LibraryFileManager files = new LibraryFileManager();

        System.out.println();
        System.out.println("--- stats ---");
        try {
            Library library = files.load(new File("data/sample-shelf.txt"));
            check("loaded sample file", library.size() == 8);

            LibraryStats stats = new LibraryStats();
            stats.compute(library);
            check("2 movies with 4 stars", stats.getCount(MediaType.MOVIE, 4) == 2);
            check("3 books total", stats.getTotal(MediaType.BOOK) == 3);
            check("game average 4.5", stats.getAverageRating(MediaType.GAME) == 4.5);
            check("empty library average 0", emptyAverage() == 0.0);

            System.out.println();
            System.out.println("--- save and load ---");
            File saved = new File("data/test-save.txt");
            files.save(library, saved);
            Library loaded = files.load(saved);
            check("same number of items after reload", loaded.size() == 8);
            check("first item matches", loaded.getItems().get(0).toString()
                    .equals(library.getItems().get(0).toString()));
            saved.delete();
        } catch (IOException | InvalidMediaException e) {
            check("sample file should load: " + e.getMessage(), false);
        }

        System.out.println();
        System.out.println("--- bad files ---");
        try {
            files.load(new File("data/broken-shelf.txt"));
            check("broken file", false);
        } catch (InvalidMediaException e) {
            check("broken file line " + e.getLineNumber() + " -> " + e.getMessage(),
                    e.getLineNumber() == 2);
        } catch (IOException e) {
            check("broken file: " + e.getMessage(), false);
        }

        try {
            files.load(new File("data/nope.txt"));
            check("missing file", false);
        } catch (IOException e) {
            check("missing file -> IOException", true);
        } catch (InvalidMediaException e) {
            check("missing file", false);
        }

        tryBadLine("wrong number of fields", "BOOK|Dune|1965");
        tryBadLine("unknown type", "COMIC|Watchmen|1987|5|FINISHED|Alan Moore|416");
        tryBadLine("unknown status", "BOOK|Dune|1965|3|DROPPED|Frank Herbert|412");
        tryBadLine("rating not a number", "BOOK|Dune|1965|three|PLANNED|Frank Herbert|412");
        tryBadLine("rating 9", "BOOK|Dune|1965|9|PLANNED|Frank Herbert|412");
    }

    /**
     * Week 4 tests: trying to break things with weird input.
     */
    private static void testWeek4() {
        LibraryFileManager files = new LibraryFileManager();

        System.out.println();
        System.out.println("--- empty library ---");
        Library empty = new Library();
        check("search empty library", empty.search("dune").size() == 0);
        check("blank search on empty library", empty.search("").size() == 0);
        empty.sortByTitle();
        empty.sortByRating();
        check("sorting empty library doesn't crash", empty.size() == 0);
        try {
            File saved = new File("data/test-empty.txt");
            files.save(empty, saved);
            check("save and load empty library", files.load(saved).size() == 0);
            saved.delete();
            check("load empty file", files.load(new File("data/empty-shelf.txt")).size() == 0);
        } catch (IOException | InvalidMediaException e) {
            check("empty library: " + e.getMessage(), false);
        }

        System.out.println();
        System.out.println("--- messy file (blank lines, spaces, lowercase) ---");
        try {
            Library messy = files.load(new File("data/messy-shelf.txt"));
            check("messy file has 3 items", messy.size() == 3);
            check("lowercase movie read as MOVIE",
                    messy.getItems().get(1).getType() == MediaType.MOVIE);
            check("spaces trimmed off title",
                    messy.getItems().get(2).getTitle().equals("Celeste"));
        } catch (InvalidMediaException e) {
            check("messy file line " + e.getLineNumber() + " -> " + e.getMessage(), false);
        } catch (IOException e) {
            check("messy file: " + e.getMessage(), false);
        }

        System.out.println();
        System.out.println("--- missing fields ---");
        tryBadLine("blank title", "BOOK||1965|3|PLANNED|Frank Herbert|412");
        tryBadLine("blank author", "BOOK|Dune|1965|3|PLANNED||412");
        tryBadLine("blank year", "BOOK|Dune||3|PLANNED|Frank Herbert|412");
        tryBadLine("blank type", "|Dune|1965|3|PLANNED|Frank Herbert|412");
        tryBadLine("extra field", "BOOK|Dune|1965|3|PLANNED|Frank Herbert|412|oops");
        tryBadLine("empty line", "");

        System.out.println();
        System.out.println("--- letters and weird numbers ---");
        tryBadLine("letters after pages", "BOOK|Dune|1965|3|PLANNED|Frank Herbert|412pages");
        tryBadLine("decimal rating", "BOOK|Dune|1965|3.5|PLANNED|Frank Herbert|412");
        tryBadLine("number too big for int", "BOOK|Dune|1965|3|PLANNED|Frank Herbert|99999999999");
        tryBadLine("negative minutes", "MOVIE|Up|2009|5|FINISHED|Pete Docter|-96");
        tryBadLine("plural type name", "BOOKS|Dune|1965|3|PLANNED|Frank Herbert|412");

        System.out.println();
        System.out.println("--- file problems ---");
        try {
            files.save(new Library(), new File("no-such-folder/shelf.txt"));
            check("save into missing folder", false);
        } catch (IOException e) {
            check("save into missing folder -> IOException", true);
        }
        try {
            files.load(new File("data"));
            check("load a folder", false);
        } catch (IOException e) {
            check("load a folder -> IOException", true);
        } catch (InvalidMediaException e) {
            check("load a folder", false);
        }

        System.out.println();
        System.out.println("--- other stuff ---");
        Library library = new Library();
        try {
            library.addItem(null);
            check("adding null", false);
        } catch (IllegalArgumentException e) {
            check("adding null -> " + e.getMessage(), true);
        }

        LibraryStats stats = new LibraryStats();
        stats.compute(library);
        try {
            check("count for rating 6 is 0", stats.getCount(MediaType.BOOK, 6) == 0);
            check("count for rating 0 is 0", stats.getCount(MediaType.BOOK, 0) == 0);
        } catch (ArrayIndexOutOfBoundsException e) {
            check("count for bad rating crashed: " + e.getMessage(), false);
        }

        try {
            Movie twoHours = new Movie("Movie", 2000, 3, Status.PLANNED, "Someone", 120);
            check("120 minutes -> " + twoHours.getSummary(), twoHours.getSummary().equals("2h"));
            int nextYear = Year.now().getValue() + 1;
            new Book("Coming Soon", nextYear, 3, Status.PLANNED, "Author", 100);
            check("next year is ok", true);
            new Game("Not Started", 2020, 3, Status.PLANNED, "PC", 0);
            check("0 hours is ok", true);
        } catch (InvalidMediaException e) {
            check("should be ok: " + e.getMessage(), false);
        }
        tryBadBook("2 years from now", "Book", Year.now().getValue() + 2, 3, "Author", 100);

        // really long title, make sure it saves and loads the same
        try {
            String longTitle = "";
            for (int i = 0; i < 50; i++) {
                longTitle += "very long title ";
            }
            Library longOne = new Library();
            longOne.addItem(new Book(longTitle, 2000, 3, Status.PLANNED, "Author", 100));
            File saved = new File("data/test-long.txt");
            files.save(longOne, saved);
            String loadedTitle = files.load(saved).getItems().get(0).getTitle();
            saved.delete();
            check("800 character title saves and loads", loadedTitle.equals(longTitle.trim()));
        } catch (IOException | InvalidMediaException e) {
            check("long title: " + e.getMessage(), false);
        }
    }

    /**
     * @return the average for an empty library
     */
    private static double emptyAverage() {
        LibraryStats stats = new LibraryStats();
        stats.compute(new Library());
        return stats.getAverageRating(MediaType.BOOK);
    }

    /**
     * Parses a line that should fail and checks that it does.
     *
     * @param what what's being tested
     * @param line the save file line
     */
    private static void tryBadLine(String what, String line) {
        try {
            new RecordParser().parse(line, 1);
            check(what, false);
        } catch (InvalidMediaException e) {
            check(what + " -> " + e.getMessage(), true);
        }
    }

    /**
     * Makes a book that should fail and checks that it does.
     *
     * @param what   what's being tested
     * @param title  title
     * @param year   year
     * @param rating rating
     * @param author author
     * @param pages  pages
     */
    private static void tryBadBook(String what, String title, int year, int rating,
            String author, int pages) {
        try {
            new Book(title, year, rating, Status.PLANNED, author, pages);
            check(what, false);
        } catch (InvalidMediaException e) {
            check(what + " -> " + e.getMessage(), true);
        }
    }

    /**
     * Prints PASS or FAIL.
     *
     * @param what what was checked
     * @param ok   true if it passed
     */
    private static void check(String what, boolean ok) {
        if (ok) {
            passed++;
            System.out.println("PASS " + what);
        } else {
            failed++;
            System.out.println("FAIL " + what);
        }
    }

    /**
     * @param library the library
     * @return the titles in order, for printing
     */
    private static String titles(Library library) {
        String result = "";
        for (MediaItem item : library.getItems()) {
            result += item.getTitle() + ", ";
        }
        return result;
    }
}
