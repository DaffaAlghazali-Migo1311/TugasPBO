class DigitalMedia extends LibraryItem implements Borrowable {
    double fileSize;
    String format;
    boolean borrowed = false;

    DigitalMedia(String title, int year, double fileSize, String format) {
        super(title, year);
        this.fileSize = fileSize;
        this.format = format;
    }

    @Override
    void showInfo() {
        System.out.println("Digital Media: " + title + " (" + year + ")");
    }

    @Override
    public void borrow() {
        if (!borrowed) {
            borrowed = true;
            System.out.println("Digital Media \"" + title + "\" berhasil dipinjam dari Perpustakaan UTI.");
        } else {
            System.out.println("Digital Media sedang dipinjam.");
        }
    }

    @Override
    public void returnItem() {
        borrowed = false;
        System.out.println("Digital Media dikembalikan ke Perpustakaan UTI.");
    }
}
