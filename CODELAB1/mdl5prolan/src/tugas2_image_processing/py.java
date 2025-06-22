# tugas2_image_processing.py
        from PIL import Image
import os
import shutil


def main():
sumber = "image.jpg"               # ganti kalau nama file berbeda
        resized = "resized_image.jpg"
copied = "copied_image.jpg"
target_folder = "output_images"    # folder tujuan

    # 1. Cek file sumber
    if not os.path.exists(sumber):
print(f"File {sumber} tidak ditemukan di direktori ini.")
        return

                # 2. Buka image.jpg dan ubah ukuran ke 200x200, simpan resized_image.jpg
with Image.open(sumber) as img:
        print("Ukuran asli gambar :", img.size)
        img_resized = img.resize((200, 200))
        img_resized.save(resized, "JPEG")
        print(f"Gambar di-resize ke 200x200 dan disimpan sebagai {resized}")

        # 3. Salin resized_image.jpg ke copied_image.jpg
        shutil.copy(resized, copied)
        print(f"Gambar hasil resize disalin ke {copied}")

        # 4. Pindahkan salinan ke folder berbeda
        os.makedirs(target_folder, exist_ok=True)
        dest_copied_path = os.path.join(target_folder, copied)

        # Kalau file tujuan sudah ada, hapus dulu biar tidak error
        if os.path.exists(dest_copied_path):
        os.remove(dest_copied_path)

        shutil.move(copied, dest_copied_path)
        print(f"{copied} dipindahkan ke folder {target_folder}")

        # 5. Ubah format gambar yang sudah dipindahkan menjadi PNG
        with Image.open(dest_copied_path) as img:
        converted_path = os.path.join(target_folder, "image_converted.png")
        img.save(converted_path, "PNG")
        print(f"Format gambar diubah ke PNG dan disimpan sebagai {converted_path}")

        print("Selesai.")


        if __name__ == "__main__":
        main()
