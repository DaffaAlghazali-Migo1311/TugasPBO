class Book extends LibraryItem implements Borrowable {
    String author;
    boolean borrowed = false;

    Book(String title, int year, String author) {
        super(title, year);
        this.author = author;
    }

    @Override
    void showInfo() {
        System.out.println("Buku: " + title + " (" + year + ")");
    }

    @Override
    public void borrow() {
        if (!borrowed) {
            borrowed = true;
            System.out.println("Buku \"" + title + "\" berhasil dipinjam dari Perpustakaan UTI.");
        } else {
            System.out.println("Buku sedang dipinjam.");
        }
    }

    @Override
    public void returnItem() {
        borrowed = false;
        System.out.println("Buku dikembalikan ke Perpustakaan UTI.");
    }
}
