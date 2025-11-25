class Magazine extends LibraryItem implements Borrowable {
    int edition;
    boolean borrowed = false;

    Magazine(String title, int year, int edition) {
        super(title, year);
        this.edition = edition;
    }

    @Override
    void showInfo() {
        System.out.println("Majalah: " + title + " (" + year + ")");
    }

    @Override
    public void borrow() {
        if (!borrowed) {
            borrowed = true;
            System.out.println("Majalah \"" + title + "\" berhasil dipinjam dari Perpustakaan UTI.");
        } else {
            System.out.println("Majalah sedang dipinjam.");
        }
    }

    @Override
    public void returnItem() {
        borrowed = false;
        System.out.println("Majalah dikembalikan ke Perpustakaan UTI.");
    }
}
