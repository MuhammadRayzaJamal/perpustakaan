package com.kevbook.perpustakaan.config;

import com.kevbook.perpustakaan.model.Book;
import com.kevbook.perpustakaan.model.Member;
import com.kevbook.perpustakaan.model.Borrowing;
import com.kevbook.perpustakaan.model.User;
import com.kevbook.perpustakaan.repository.BookRepository;
import com.kevbook.perpustakaan.repository.MemberRepository;
import com.kevbook.perpustakaan.repository.BorrowingRepository;
import com.kevbook.perpustakaan.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private BookRepository bookRepository;
    
    @Autowired
    private MemberRepository memberRepository;
    
    @Autowired
    private BorrowingRepository borrowingRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Override
    public void run(String... args) throws Exception {
        // Clear existing data
        borrowingRepository.deleteAll();
        memberRepository.deleteAll();
        bookRepository.deleteAll();
        userRepository.deleteAll();
        
        // Create default user
        User defaultUser = new User("rayza", "12345", "ADMIN");
        userRepository.save(defaultUser);
        System.out.println("===================================");
        System.out.println("User default berhasil dibuat!");
        System.out.println("Username: rayza");
        System.out.println("Password: 12345");
        System.out.println("===================================");
        
        // Create dummy books
        List<Book> books = Arrays.asList(
            createBook(
                "Laskar Pelangi",
                "Andrea Hirata",
                "978-979-3062-79-2",
                "Bentang Pustaka",
                2005,
                "Fiksi",
                "Kisah inspiratif tentang perjuangan 10 anak Melayu Belitong yang bersekolah di SD Muhammadiyah, sebuah sekolah miskin yang hampir roboh. Mereka memiliki semangat tinggi untuk belajar meski dalam keterbatasan. Novel ini mengajarkan tentang pentingnya pendidikan, persahabatan, dan tidak mudah menyerah.",
                529,
                "Indonesia",
                5,
                "https://images.tokopedia.net/img/cache/700/product-1/2017/8/24/18689698/18689698_6f3e1e3c-d5e7-4f16-b0e8-5f5e5f1e3d2c_700_700.jpg"
            ),
            createBook(
                "Bumi Manusia",
                "Pramoedya Ananta Toer",
                "978-602-0304-15-4",
                "Lentera Dipantara",
                1980,
                "Fiksi Sejarah",
                "Novel pertama dari Tetralogi Buru yang menceritakan kisah Minke, seorang pemuda Jawa yang bersekolah di HBS. Dia jatuh cinta pada Annelies, putri seorang nyai. Novel ini menggambarkan kehidupan sosial di Indonesia pada masa kolonial Belanda dengan konflik kelas, ras, dan hukum.",
                535,
                "Indonesia",
                4,
                "https://cdn.gramedia.com/uploads/items/9789799731234.jpg"
            ),
            createBook(
                "Ronggeng Dukuh Paruk",
                "Ahmad Tohari",
                "978-979-516-208-4",
                "Gramedia Pustaka Utama",
                1982,
                "Fiksi",
                "Trilogi yang menceritakan kisah Srintil, seorang gadis desa yang menjadi ronggeng terkenal di Dukuh Paruk. Novel ini mengangkat tema tradisi, budaya, dan pergolakan politik tahun 1960-an yang mempengaruhi kehidupan masyarakat desa.",
                395,
                "Indonesia",
                3,
                "https://cdn.gramedia.com/uploads/items/img20230616_14033551.jpg"
            ),
            createBook(
                "Perahu Kertas",
                "Dee Lestari",
                "978-979-22-6515-8",
                "Bentang Pustaka",
                2009,
                "Fiksi Romansa",
                "Novel yang menceritakan kisah cinta antara Kugy, gadis eksentrik yang gemar menulis dongeng, dan Keenan, pemuda tampan yang berbakat melukis. Mereka memiliki mimpi besar namun harus menghadapi berbagai rintangan dan pilihan hidup yang tidak mudah.",
                456,
                "Indonesia",
                6,
                "https://cdn.gramedia.com/uploads/picture_meta/2023/4/12/kz8akdrhyafm9yjxpqpfeg.jpg"
            ),
            createBook(
                "Negeri 5 Menara",
                "Ahmad Fuadi",
                "978-602-8811-04-4",
                "Gramedia Pustaka Utama",
                2009,
                "Fiksi Inspiratif",
                "Novel inspiratif tentang perjuangan enam santri dari berbagai daerah di Indonesia yang belajar di Pondok Madani (Gontor). Mereka memiliki mimpi setinggi menara dan berusaha keras untuk meraihnya. Novel ini mengajarkan tentang persahabatan, kegigihan, dan mimpi.",
                423,
                "Indonesia",
                5,
                "https://cdn.gramedia.com/uploads/items/Negeri_5_Menara.jpg"
            ),
            createBook(
                "Harry Potter and the Philosopher's Stone",
                "J.K. Rowling",
                "978-0-7475-3269-9",
                "Bloomsbury",
                1997,
                "Fantasi",
                "Harry Potter, seorang anak yatim piatu yang tinggal bersama keluarga Dursley yang kejam, menemukan bahwa dia adalah seorang penyihir pada ulang tahunnya yang ke-11. Dia kemudian bersekolah di Hogwarts School of Witchcraft and Wizardry dan memulai petualangan magis yang luar biasa.",
                332,
                "English",
                8,
                "https://m.media-amazon.com/images/I/81YOuOGFCJL._AC_UF1000,1000_QL80_.jpg"
            ),
            createBook(
                "The Lord of the Rings",
                "J.R.R. Tolkien",
                "978-0-618-34399-6",
                "George Allen & Unwin",
                1954,
                "Fantasi",
                "Epik fantasi tentang Frodo Baggins yang harus menghancurkan One Ring yang sangat berkuasa di gunung berapi Mordor. Dia ditemani oleh fellowship yang terdiri dari berbagai ras di Middle-earth untuk menyelamatkan dunia dari kegelapan Sauron.",
                1178,
                "English",
                3,
                "https://m.media-amazon.com/images/I/71jLBXtWJWL._AC_UF1000,1000_QL80_.jpg"
            ),
            createBook(
                "To Kill a Mockingbird",
                "Harper Lee",
                "978-0-06-112008-4",
                "J. B. Lippincott & Co.",
                1960,
                "Fiksi Klasik",
                "Novel yang menceritakan tentang rasisme di Amerika Selatan tahun 1930-an melalui mata Scout Finch yang masih kecil. Ayahnya, Atticus Finch, adalah pengacara yang membela seorang pria kulit hitam yang dituduh melakukan kejahatan. Novel ini mengajarkan tentang keadilan, empati, dan keberanian moral.",
                324,
                "English",
                4,
                "https://m.media-amazon.com/images/I/81aY1lxk+9L._AC_UF1000,1000_QL80_.jpg"
            ),
            createBook(
                "1984",
                "George Orwell",
                "978-0-452-28423-4",
                "Secker & Warburg",
                1949,
                "Fiksi Distopia",
                "Novel distopia tentang Winston Smith yang hidup di negara totaliter Oceania di bawah pengawasan Big Brother. Pemerintah mengontrol segala aspek kehidupan warganya, termasuk pikiran. Novel ini membahas tema pengawasan, propaganda, dan manipulasi informasi.",
                328,
                "English",
                5,
                "https://m.media-amazon.com/images/I/71rpa1-kyvL._AC_UF1000,1000_QL80_.jpg"
            ),
            createBook(
                "The Great Gatsby",
                "F. Scott Fitzgerald",
                "978-0-7432-7356-5",
                "Charles Scribner's Sons",
                1925,
                "Fiksi Klasik",
                "Novel tentang Jay Gatsby, seorang miliuner misterius yang mengadakan pesta mewah di Long Island tahun 1920-an. Cerita ini mengeksplorasi tema American Dream, kekayaan, cinta obsesif, dan dekadensi masyarakat kaya Amerika.",
                180,
                "English",
                6,
                "https://m.media-amazon.com/images/I/71FTb9X6wsL._AC_UF1000,1000_QL80_.jpg"
            ),
            createBook(
                "Pride and Prejudice",
                "Jane Austen",
                "978-0-14-143951-8",
                "T. Egerton",
                1813,
                "Fiksi Romansa",
                "Novel klasik tentang Elizabeth Bennet dan Mr. Darcy yang pada awalnya saling tidak suka karena prasangka dan kesombongan, namun akhirnya jatuh cinta. Novel ini mengkritik masyarakat Inggris abad ke-19 dan ekspektasi terhadap perempuan.",
                432,
                "English",
                4,
                "https://m.media-amazon.com/images/I/71Q1tPupKjL._AC_UF1000,1000_QL80_.jpg"
            ),
            createBook(
                "The Catcher in the Rye",
                "J.D. Salinger",
                "978-0-316-76948-0",
                "Little, Brown and Company",
                1951,
                "Fiksi",
                "Novel yang menceritakan beberapa hari dalam kehidupan Holden Caulfield, seorang remaja yang dikeluarkan dari sekolahnya. Dia berkeliling New York City dan mengalami berbagai kejadian yang membuatnya mempertanyakan kemunafikan dunia orang dewasa.",
                277,
                "English",
                3,
                "https://m.media-amazon.com/images/I/91HPG31dTwL._AC_UF1000,1000_QL80_.jpg"
            ),
            createBook(
                "Sapiens: A Brief History of Humankind",
                "Yuval Noah Harari",
                "978-0-06-231609-7",
                "Harvill Secker",
                2011,
                "Non-Fiksi",
                "Buku yang menelusuri sejarah umat manusia dari evolusi Homo sapiens di Afrika hingga revolusi abad ke-21. Harari membahas bagaimana manusia mendominasi dunia melalui revolusi kognitif, pertanian, dan sains. Buku ini memberikan perspektif baru tentang sejarah manusia.",
                443,
                "English",
                7,
                "https://m.media-amazon.com/images/I/713jIoMO3UL._AC_UF1000,1000_QL80_.jpg"
            ),
            createBook(
                "Atomic Habits",
                "James Clear",
                "978-0-7352-1129-2",
                "Avery",
                2018,
                "Self-Help",
                "Buku tentang bagaimana membentuk kebiasaan baik dan menghilangkan kebiasaan buruk melalui perubahan kecil yang konsisten. Clear menjelaskan bahwa perbaikan 1% setiap hari akan menghasilkan hasil yang luar biasa dalam jangka panjang.",
                320,
                "English",
                10,
                "https://m.media-amazon.com/images/I/81YkqyaFVEL._AC_UF1000,1000_QL80_.jpg"
            ),
            createBook(
                "Educated",
                "Tara Westover",
                "978-0-399-59050-4",
                "Random House",
                2018,
                "Memoir",
                "Memoar tentang Tara Westover yang tumbuh dalam keluarga Mormon fundamentalis di Idaho tanpa pendidikan formal. Dia berhasil masuk ke universitas dan mendapatkan PhD dari Cambridge. Kisah ini tentang kekuatan pendidikan dan menemukan identitas diri.",
                334,
                "English",
                5,
                "https://m.media-amazon.com/images/I/81NhJj8b4HL._AC_UF1000,1000_QL80_.jpg"
            )
        );
        
        bookRepository.saveAll(books);
        System.out.println("===================================");
        System.out.println("Dummy data berhasil diinisialisasi!");
        System.out.println("Total buku: " + books.size());
        System.out.println("===================================");
        
        // Create dummy members
        List<Member> members = Arrays.asList(
            createMember("M001", "Ahmad Rizki", "ahmad.rizki@email.com", "081234567890", "Jl. Merdeka No. 10, Jakarta"),
            createMember("M002", "Siti Nurhaliza", "siti.nur@email.com", "081234567891", "Jl. Sudirman No. 25, Bandung"),
            createMember("M003", "Budi Santoso", "budi.santoso@email.com", "081234567892", "Jl. Diponegoro No. 15, Surabaya"),
            createMember("M004", "Dewi Lestari", "dewi.lestari@email.com", "081234567893", "Jl. Gatot Subroto No. 8, Semarang"),
            createMember("M005", "Eko Prasetyo", "eko.prasetyo@email.com", "081234567894", "Jl. Ahmad Yani No. 30, Yogyakarta"),
            createMember("M006", "Fitri Handayani", "fitri.handayani@email.com", "081234567895", "Jl. Pahlawan No. 12, Malang"),
            createMember("M007", "Gilang Ramadhan", "gilang.ramadhan@email.com", "081234567896", "Jl. Veteran No. 20, Solo"),
            createMember("M008", "Hana Wijaya", "hana.wijaya@email.com", "081234567897", "Jl. Pemuda No. 5, Medan"),
            createMember("M009", "Indra Gunawan", "indra.gunawan@email.com", "081234567898", "Jl. Asia Afrika No. 18, Makassar"),
            createMember("M010", "Jessica Tan", "jessica.tan@email.com", "081234567899", "Jl. Gajah Mada No. 22, Denpasar")
        );
        
        memberRepository.saveAll(members);
        System.out.println("Total anggota: " + members.size());
        
        // Create dummy borrowings
        List<Borrowing> borrowings = Arrays.asList(
            // Active borrowings
            createBorrowing(members.get(0), books.get(0), LocalDate.now().minusDays(5), LocalDate.now().plusDays(9), null, "Dipinjam"),
            createBorrowing(members.get(1), books.get(2), LocalDate.now().minusDays(3), LocalDate.now().plusDays(11), null, "Dipinjam"),
            createBorrowing(members.get(2), books.get(5), LocalDate.now().minusDays(7), LocalDate.now().plusDays(7), null, "Dipinjam"),
            createBorrowing(members.get(3), books.get(8), LocalDate.now().minusDays(2), LocalDate.now().plusDays(12), null, "Dipinjam"),
            createBorrowing(members.get(4), books.get(10), LocalDate.now().minusDays(4), LocalDate.now().plusDays(10), null, "Dipinjam"),
            
            // Returned borrowings
            createBorrowing(members.get(5), books.get(1), LocalDate.now().minusDays(20), LocalDate.now().minusDays(6), LocalDate.now().minusDays(5), "Dikembalikan"),
            createBorrowing(members.get(6), books.get(3), LocalDate.now().minusDays(25), LocalDate.now().minusDays(11), LocalDate.now().minusDays(10), "Dikembalikan"),
            createBorrowing(members.get(7), books.get(6), LocalDate.now().minusDays(18), LocalDate.now().minusDays(4), LocalDate.now().minusDays(3), "Dikembalikan"),
            createBorrowing(members.get(8), books.get(9), LocalDate.now().minusDays(15), LocalDate.now().minusDays(1), LocalDate.now(), "Dikembalikan"),
            
            // Overdue borrowings
            createBorrowing(members.get(9), books.get(4), LocalDate.now().minusDays(20), LocalDate.now().minusDays(6), null, "Terlambat"),
            createBorrowing(members.get(0), books.get(7), LocalDate.now().minusDays(18), LocalDate.now().minusDays(4), null, "Terlambat"),
            createBorrowing(members.get(1), books.get(11), LocalDate.now().minusDays(22), LocalDate.now().minusDays(8), null, "Terlambat")
        );
        
        borrowingRepository.saveAll(borrowings);
        System.out.println("Total peminjaman: " + borrowings.size());
        System.out.println("===================================");
    }
    
    private Book createBook(String title, String author, String isbn, String publisher, 
                           Integer publishYear, String category, String description, 
                           Integer pages, String language, Integer stock, String coverImage) {
        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setIsbn(isbn);
        book.setPublisher(publisher);
        book.setPublishYear(publishYear);
        book.setCategory(category);
        book.setDescription(description);
        book.setPages(pages);
        book.setLanguage(language);
        book.setStock(stock);
        book.setAvailable(stock);
        book.setCoverImage(coverImage);
        return book;
    }
    
    private Member createMember(String memberNumber, String name, String email, String phone, String address) {
        Member member = new Member();
        member.setMemberId(memberNumber);
        member.setName(name);
        member.setEmail(email);
        member.setPhone(phone);
        member.setAddress(address);
        member.setJoinDate(LocalDate.now().minusMonths((long)(Math.random() * 12)));
        member.setActive(true);
        return member;
    }
    
    private Borrowing createBorrowing(Member member, Book book, LocalDate borrowDate, 
                                     LocalDate dueDate, LocalDate returnDate, String status) {
        Borrowing borrowing = new Borrowing();
        borrowing.setMember(member);
        borrowing.setBook(book);
        borrowing.setBorrowDate(borrowDate);
        borrowing.setDueDate(dueDate);
        borrowing.setReturnDate(returnDate);
        borrowing.setStatus(status);
        
        // Update book availability
        if ("Dipinjam".equals(status) || "Terlambat".equals(status)) {
            book.setAvailable(book.getAvailable() - 1);
        }
        
        return borrowing;
    }
}
