const API_URL = 'http://localhost:8080/api';

let allBooks = [];
let allMembers = [];
let allBorrowings = [];

// Load data on page load
window.onload = () => {
    loadBooks();
    loadMembers();
    loadBorrowings();
    loadCategories();
};

// Tab Navigation
function showTab(tabName) {
    document.querySelectorAll('.tab-content').forEach(tab => {
        tab.classList.remove('active');
    });
    document.querySelectorAll('.tab-btn').forEach(btn => {
        btn.classList.remove('active');
    });
    
    document.getElementById(`${tabName}-tab`).classList.add('active');
    event.target.classList.add('active');
}

// BOOKS FUNCTIONS
async function loadBooks() {
    try {
        const response = await fetch(`${API_URL}/books`);
        const data = await response.json();
        allBooks = data.data || [];
        displayBooks(allBooks);
    } catch (error) {
        showError('books-list', 'Gagal memuat data buku');
    }
}

function displayBooks(books) {
    const container = document.getElementById('books-list');
    
    if (books.length === 0) {
        container.innerHTML = '<div class="loading">Tidak ada buku</div>';
        return;
    }
    
    container.innerHTML = books.map(book => `
        <div class="card">
            <img src="${book.coverImage || 'https://via.placeholder.com/200x300/4a90e2/ffffff?text=No+Cover'}" 
                 alt="${book.title}" 
                 class="book-cover" 
                 onerror="this.src='https://via.placeholder.com/200x300/4a90e2/ffffff?text=No+Cover'">
            <h3>${book.title}</h3>
            <p><strong>Penulis:</strong> ${book.author}</p>
            <p><strong>Penerbit:</strong> ${book.publisher} (${book.publishYear})</p>
            <p><strong>Kategori:</strong> ${book.category}</p>
            <p><strong>Bahasa:</strong> ${book.language} | <strong>Halaman:</strong> ${book.pages}</p>
            <p class="description">${book.description ? book.description.substring(0, 100) + '...' : ''}</p>
            <p><strong>Stok:</strong> ${book.stock} | <strong>Tersedia:</strong> ${book.available}</p>
            <span class="badge ${book.available > 0 ? 'available' : 'unavailable'}">
                ${book.available > 0 ? 'Tersedia' : 'Habis'}
            </span>
            ${book.available > 0 ? `
                <button class="borrow-btn" onclick="showQuickBorrowForm(${book.id}, '${book.title.replace(/'/g, "\\'")}')">📖 Pinjam Buku</button>
            ` : ''}
        </div>
    `).join('');
}

function searchBooks() {
    const searchTerm = document.getElementById('search-books').value.toLowerCase();
    const filtered = allBooks.filter(book => 
        book.title.toLowerCase().includes(searchTerm) ||
        book.author.toLowerCase().includes(searchTerm) ||
        book.isbn.toLowerCase().includes(searchTerm)
    );
    displayBooks(filtered);
}

async function loadCategories() {
    const categories = [...new Set(allBooks.map(book => book.category))];
    const select = document.getElementById('category-filter');
    select.innerHTML = '<option value="">Semua Kategori</option>' + 
        categories.map(cat => `<option value="${cat}">${cat}</option>`).join('');
}

function filterByCategory() {
    const category = document.getElementById('category-filter').value;
    const filtered = category ? allBooks.filter(book => book.category === category) : allBooks;
    displayBooks(filtered);
}

function showAddBookForm() {
    document.getElementById('add-book-form').style.display = 'block';
}

function hideAddBookForm() {
    document.getElementById('add-book-form').style.display = 'none';
    document.querySelector('#add-book-form form').reset();
}

async function addBook(event) {
    event.preventDefault();
    
    const book = {
        title: document.getElementById('book-title').value,
        author: document.getElementById('book-author').value,
        isbn: document.getElementById('book-isbn').value,
        publisher: document.getElementById('book-publisher').value,
        publishYear: parseInt(document.getElementById('book-year').value),
        category: document.getElementById('book-category').value,
        pages: parseInt(document.getElementById('book-pages').value),
        language: document.getElementById('book-language').value,
        stock: parseInt(document.getElementById('book-stock').value),
        description: document.getElementById('book-description').value
    };
    
    try {
        const response = await fetch(`${API_URL}/books`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(book)
        });
        
        if (response.ok) {
            alert('Buku berhasil ditambahkan!');
            hideAddBookForm();
            loadBooks();
            loadCategories();
        } else {
            alert('Gagal menambahkan buku');
        }
    } catch (error) {
        alert('Error: ' + error.message);
    }
}

// MEMBERS FUNCTIONS
async function loadMembers() {
    try {
        const response = await fetch(`${API_URL}/members`);
        const data = await response.json();
        allMembers = data.data || [];
        displayMembers(allMembers);
        updateMemberSelect();
    } catch (error) {
        showError('members-list', 'Gagal memuat data anggota');
    }
}

function displayMembers(members) {
    const container = document.getElementById('members-list');
    
    if (members.length === 0) {
        container.innerHTML = '<div class="loading">Tidak ada anggota</div>';
        return;
    }
    
    container.innerHTML = members.map(member => `
        <div class="card">
            <h3>${member.name}</h3>
            <p><strong>ID:</strong> ${member.memberId || 'N/A'}</p>
            <p><strong>Email:</strong> ${member.email}</p>
            <p><strong>Telepon:</strong> ${member.phone}</p>
            <p><strong>Alamat:</strong> ${member.address}</p>
            <p><strong>Bergabung:</strong> ${member.joinDate || 'N/A'}</p>
            <span class="badge ${member.active ? 'active' : 'unavailable'}">
                ${member.active ? 'Aktif' : 'Nonaktif'}
            </span>
        </div>
    `).join('');
}

function searchMembers() {
    const searchTerm = document.getElementById('search-members').value.toLowerCase();
    const filtered = allMembers.filter(member => 
        member.name.toLowerCase().includes(searchTerm) ||
        member.email.toLowerCase().includes(searchTerm) ||
        (member.memberId && member.memberId.toLowerCase().includes(searchTerm))
    );
    displayMembers(filtered);
}

function showAddMemberForm() {
    document.getElementById('add-member-form').style.display = 'block';
}

function hideAddMemberForm() {
    document.getElementById('add-member-form').style.display = 'none';
    document.querySelector('#add-member-form form').reset();
}

async function addMember(event) {
    event.preventDefault();
    
    const member = {
        name: document.getElementById('member-name').value,
        email: document.getElementById('member-email').value,
        phone: document.getElementById('member-phone').value,
        address: document.getElementById('member-address').value
    };
    
    try {
        const response = await fetch(`${API_URL}/members`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(member)
        });
        
        if (response.ok) {
            alert('Anggota berhasil ditambahkan!');
            hideAddMemberForm();
            loadMembers();
        } else {
            alert('Gagal menambahkan anggota');
        }
    } catch (error) {
        alert('Error: ' + error.message);
    }
}

// BORROWINGS FUNCTIONS
async function loadBorrowings() {
    try {
        const response = await fetch(`${API_URL}/borrowings`);
        const data = await response.json();
        allBorrowings = data.data || [];
        displayBorrowings(allBorrowings);
    } catch (error) {
        showError('borrowings-list', 'Gagal memuat data peminjaman');
    }
}

function displayBorrowings(borrowings) {
    const container = document.getElementById('borrowings-list');
    
    if (borrowings.length === 0) {
        container.innerHTML = '<div class="loading">Tidak ada peminjaman</div>';
        return;
    }
    
    container.innerHTML = borrowings.map(borrowing => `
        <div class="card">
            <h3>${borrowing.book ? borrowing.book.title : 'N/A'}</h3>
            <p><strong>Peminjam:</strong> ${borrowing.member ? borrowing.member.name : 'N/A'}</p>
            <p><strong>Tanggal Pinjam:</strong> ${borrowing.borrowDate}</p>
            <p><strong>Tanggal Kembali:</strong> ${borrowing.dueDate}</p>
            ${borrowing.returnDate ? `<p><strong>Dikembalikan:</strong> ${borrowing.returnDate}</p>` : ''}
            ${borrowing.fine > 0 ? `<p><strong>Denda:</strong> Rp ${borrowing.fine.toLocaleString()}</p>` : ''}
            <span class="badge ${borrowing.status.toLowerCase()}">${borrowing.status}</span>
            ${borrowing.status === 'BORROWED' ? 
                `<button onclick="returnBook(${borrowing.id})" style="margin-top:10px;padding:8px 15px;background:#4caf50;color:white;border:none;border-radius:5px;cursor:pointer;">Kembalikan</button>` 
                : ''}
        </div>
    `).join('');
}

function filterByStatus() {
    const status = document.getElementById('status-filter').value;
    const filtered = status ? allBorrowings.filter(b => b.status === status) : allBorrowings;
    displayBorrowings(filtered);
}

function showBorrowForm() {
    document.getElementById('borrow-form').style.display = 'block';
    updateMemberSelect();
    updateBookSelect();
}

function hideBorrowForm() {
    document.getElementById('borrow-form').style.display = 'none';
    document.querySelector('#borrow-form form').reset();
}

function updateMemberSelect() {
    const select = document.getElementById('borrow-member');
    select.innerHTML = '<option value="">Pilih Anggota</option>' +
        allMembers.map(m => `<option value="${m.id}">${m.name}</option>`).join('');
}

function updateBookSelect() {
    const availableBooks = allBooks.filter(b => b.available > 0);
    const select = document.getElementById('borrow-book');
    select.innerHTML = '<option value="">Pilih Buku</option>' +
        availableBooks.map(b => `<option value="${b.id}">${b.title} (Tersedia: ${b.available})</option>`).join('');
}

async function borrowBook(event) {
    event.preventDefault();
    
    const borrowing = {
        memberId: parseInt(document.getElementById('borrow-member').value),
        bookId: parseInt(document.getElementById('borrow-book').value)
    };
    
    try {
        const response = await fetch(`${API_URL}/borrowings`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(borrowing)
        });
        
        if (response.ok) {
            alert('Buku berhasil dipinjam!');
            hideBorrowForm();
            loadBorrowings();
            loadBooks();
        } else {
            const error = await response.json();
            alert('Gagal meminjam buku: ' + (error.message || 'Unknown error'));
        }
    } catch (error) {
        alert('Error: ' + error.message);
    }
}

async function returnBook(borrowingId) {
    if (!confirm('Kembalikan buku ini?')) return;
    
    try {
        const response = await fetch(`${API_URL}/borrowings/${borrowingId}/return`, {
            method: 'PUT'
        });
        
        if (response.ok) {
            alert('Buku berhasil dikembalikan!');
            loadBorrowings();
            loadBooks();
        } else {
            alert('Gagal mengembalikan buku');
        }
    } catch (error) {
        alert('Error: ' + error.message);
    }
}

function showError(containerId, message) {
    document.getElementById(containerId).innerHTML = 
        `<div class="error">${message}</div>`;
}

// Quick borrow from book list
function showQuickBorrowForm(bookId, bookTitle) {
    if (allMembers.length === 0) {
        alert('Belum ada anggota terdaftar. Silakan tambah anggota terlebih dahulu.');
        return;
    }
    
    const memberOptions = allMembers
        .filter(m => m.active)
        .map(m => `<option value="${m.id}">${m.name} (${m.memberId})</option>`)
        .join('');
    
    const modal = document.createElement('div');
    modal.id = 'quick-borrow-modal';
    modal.style.cssText = 'position:fixed;top:0;left:0;width:100%;height:100%;background:rgba(0,0,0,0.5);display:flex;align-items:center;justify-content:center;z-index:1000;';
    modal.innerHTML = `
        <div style="background:white;padding:30px;border-radius:10px;max-width:400px;width:90%;">
            <h3 style="margin-top:0;color:#333;">Pinjam Buku</h3>
            <p style="color:#666;margin-bottom:20px;"><strong>Buku:</strong> ${bookTitle}</p>
            <form id="quick-borrow-form">
                <select id="quick-borrow-member" required style="width:100%;padding:10px;margin-bottom:15px;border:1px solid #ddd;border-radius:5px;font-size:14px;">
                    <option value="">Pilih Anggota</option>
                    ${memberOptions}
                </select>
                <div style="display:flex;gap:10px;">
                    <button type="submit" style="flex:1;padding:10px;background:#4a90e2;color:white;border:none;border-radius:5px;cursor:pointer;font-weight:600;">Pinjam</button>
                    <button type="button" onclick="closeQuickBorrowForm()" style="flex:1;padding:10px;background:#ccc;color:#333;border:none;border-radius:5px;cursor:pointer;font-weight:600;">Batal</button>
                </div>
            </form>
        </div>
    `;
    
    document.body.appendChild(modal);
    
    document.getElementById('quick-borrow-form').onsubmit = async (e) => {
        e.preventDefault();
        const memberId = document.getElementById('quick-borrow-member').value;
        if (!memberId) {
            alert('Pilih anggota terlebih dahulu');
            return;
        }
        await submitQuickBorrow(memberId, bookId);
    };
}

function closeQuickBorrowForm() {
    const modal = document.getElementById('quick-borrow-modal');
    if (modal) {
        modal.remove();
    }
}

async function submitQuickBorrow(memberId, bookId) {
    try {
        const response = await fetch(`${API_URL}/borrowings`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ memberId: parseInt(memberId), bookId: parseInt(bookId) })
        });
        
        if (response.ok) {
            alert('Buku berhasil dipinjam!');
            closeQuickBorrowForm();
            loadBooks();
            loadBorrowings();
        } else {
            const error = await response.json();
            alert('Gagal meminjam buku: ' + (error.message || 'Unknown error'));
        }
    } catch (error) {
        alert('Error: ' + error.message);
    }
}
