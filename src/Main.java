import java.io.File;

public class Main {

    public static void main(String[] args) {

        // Crear archivos de ejemplo en myBooks
        String myBooksPath = "./myBooks";
        String[] titles = {"The Great Gatsby", "1984", "To Kill a Mockingbird"};
        String[] authors = {"F. Scott Fitzgerald", "George Orwell", "Harper Lee"};

        // Crear archivos
        for (int i = 0; i < titles.length; i++) {
            String fileName = titles[i] + ".txt";
            String content = "Title: " + titles[i] + "\nAuthor: " + authors[i] + "\nSample Content...";
            FileCreator.createSampleFile(myBooksPath, fileName, content);
        }

        // Listar archivos
        DirectoryManager.listFilesAndDirectories(myBooksPath);

        // Crear directorio de backup
        String myBooksBackupPath = "./myBooksBackup";
        DirectoryManager.createDirectory(myBooksBackupPath);

        // Renombrar directorio de backup
        String newDirectoryPath = "./BooksBackupDirectory";
        DirectoryManager.renameDirectory(myBooksBackupPath, newDirectoryPath);

        // Copiar archivos a backup
        DirectoryManager.copyFiles(myBooksPath, newDirectoryPath);

        // Borrar un archivo específico
        String fileToDelete = "./myBooks/1984.txt";
        DirectoryManager.deleteFile(fileToDelete);

        // Serializar libro
        Book book = new Book("1984", "George Orwell", "978-0451524935");
        String bookBackupFile = "./myBooks/book.ser";
        Book.serializeBook(book, bookBackupFile);

        // Deserializar libro
        Book deserializedBook = Book.deserializeBook(bookBackupFile);
        System.out.println("Deserialized Book: " + deserializedBook);
    }
}
