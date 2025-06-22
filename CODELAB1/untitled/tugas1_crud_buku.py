# tugas1_crud_buku.py
import json
import os

FILE_NAME = "data_buku.json"


def load_data():
    """Membaca data buku dari file JSON, kalau belum ada -> list kosong."""
    if not os.path.exists(FILE_NAME):
        return []
    with open(FILE_NAME, "r", encoding="utf-8") as f:
        try:
            return json.load(f)
        except json.JSONDecodeError:
            return []


def save_data(books):
    """Menyimpan list buku ke file JSON."""
    with open(FILE_NAME, "w", encoding="utf-8") as f:
        json.dump(books, f, indent=4, ensure_ascii=False)


def tampilkan_buku(books):
    """Menampilkan semua data buku."""
    if not books:
        print("\nBelum ada data buku.")
        return

    print("\n=== DATA BUKU DI PERPUSTAKAAN ===")
    for i, buku in enumerate(books, start=1):
        print(f"{i}. ID      : {buku['id']}")
        print(f"   Judul   : {buku['judul']}")
        print(f"   Penulis : {buku['pengarang']}")
        print(f"   Tahun   : {buku['tahun']}")
        print("-" * 35)


def tambah_buku(books):
    """Menambahkan buku baru (ID tidak boleh sama)."""
    print("\n=== TAMBAH BUKU ===")
    id_buku = input("ID buku        : ").strip()
    if not id_buku:
        print("ID tidak boleh kosong.")
        return

    # Cek ID unik
    for b in books:
        if b["id"] == id_buku:
            print("ID sudah dipakai, gagal menambah buku.")
            return

    judul = input("Judul buku     : ").strip()
    pengarang = input("Pengarang      : ").strip()
    tahun = input("Tahun terbit   : ").strip()

    buku_baru = {
        "id": id_buku,
        "judul": judul,
        "pengarang": pengarang,
        "tahun": tahun
    }

    books.append(buku_baru)
    save_data(books)
    print("Buku berhasil ditambahkan.")


def cari_buku_by_id(books, id_buku):
    """Mencari buku berdasarkan ID."""
    for b in books:
        if b["id"] == id_buku:
            return b
    return None


def update_buku(books):
    """Mengupdate data buku berdasarkan ID."""
    print("\n=== UPDATE DATA BUKU ===")
    id_buku = input("Masukkan ID buku yang akan diupdate: ").strip()

    buku = cari_buku_by_id(books, id_buku)
    if not buku:
        print("Buku dengan ID tersebut tidak ditemukan.")
        return

    print("Kosongkan input kalau tidak ingin mengubah field.")
    judul_baru = input(f"Judul baru ({buku['judul']}): ").strip()
    pengarang_baru = input(f"Pengarang baru ({buku['pengarang']}): ").strip()
    tahun_baru = input(f"Tahun baru ({buku['tahun']}): ").strip()

    if judul_baru:
        buku["judul"] = judul_baru
    if pengarang_baru:
        buku["pengarang"] = pengarang_baru
    if tahun_baru:
        buku["tahun"] = tahun_baru

    save_data(books)
    print("Data buku berhasil diupdate.")


def hapus_buku(books):
    """Menghapus buku berdasarkan ID."""
    print("\n=== HAPUS BUKU ===")
    id_buku = input("Masukkan ID buku yang akan dihapus: ").strip()

    buku = cari_buku_by_id(books, id_buku)
    if not buku:
        print("Buku dengan ID tersebut tidak ditemukan.")
        return

    konfirmasi = input(f"Yakin hapus buku '{buku['judul']}'? (y/n): ").lower()
    if konfirmasi == "y":
        books.remove(buku)
        save_data(books)
        print("Buku berhasil dihapus.")
    else:
        print("Penghapusan dibatalkan.")


def main():
    books = load_data()

    while True:
        print("\n=== MENU PERPUSTAKAAN (CRUD JSON) ===")
        print("1. Tampilkan semua buku")
        print("2. Tambah buku baru")
        print("3. Update data buku")
        print("4. Hapus buku")
        print("5. Keluar")

        pilihan = input("Pilih menu (1-5): ").strip()

        if pilihan == "1":
            tampilkan_buku(books)
        elif pilihan == "2":
            tambah_buku(books)
        elif pilihan == "3":
            update_buku(books)
        elif pilihan == "4":
            hapus_buku(books)
        elif pilihan == "5":
            print("Keluar dari program.")
            break
        else:
            print("Pilihan tidak valid, coba lagi.")


if __name__ == "__main__":
    main()
