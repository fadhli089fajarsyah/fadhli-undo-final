// fadhli fajarsyah
import java.util.Scanner;
import java.util.Stack;

class Aksi {
    private String deskripsiAksi;

    public Aksi(String deskripsiAksi) {
        this.deskripsiAksi = deskripsiAksi;
    }

    public String getDeskripsiAksi() {
        return deskripsiAksi;
    }

    @Override
    public String toString() {
        return deskripsiAksi;
    }
}

class ManajerUndo {
    private Stack<Aksi> undoStack = new Stack<>();
    private Stack<Aksi> redoStack = new Stack<>();

    public void tambahAksi(Aksi aksi) {
        undoStack.push(aksi);
        redoStack.clear();
    }

    public Aksi batalkanAksi() {
        if (undoStack.size() > 1) { 
            Aksi dibatalkan = undoStack.pop();
            System.out.println("undo berasil");
            redoStack.push(dibatalkan);
            return undoStack.peek();
        } else {
            System.out.println("Tidak ada yang bisa di-undo!");
            return undoStack.peek(); 
        }
    }

    public Aksi lakukanRedo() {
        if (!redoStack.isEmpty()) {
            Aksi redoAksi = redoStack.pop();
            System.out.println("undo berasil");
            undoStack.push(redoAksi);
            return redoAksi;
        } else {
            System.out.println("Tidak ada yang bisa di-redo!");
            return null;
        }
    }

    public Aksi lihatAksiTerakhir() {
        if (!undoStack.isEmpty()) {
            return undoStack.peek();
        } else {
            return null;
        }
    }

    public boolean apakahKosong() {
        return undoStack.isEmpty();
    }
}

public class main {
    private static String aksiSaatIni = "";
    private static ManajerUndo manajer = new ManajerUndo();

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean jalan = true;

        System.out.println("--------------------------------------------------");
        System.out.println("       EDITOR AKSI DENGAN UNDO / REDO");
        System.out.println("--------------------------------------------------\n");

        System.out.print("Masukkan aksi awal: ");
        aksiSaatIni = input.nextLine();
        if (aksiSaatIni.isEmpty()) {
            aksiSaatIni = ""; 
        }
        manajer.tambahAksi(new Aksi(aksiSaatIni)); 

        while (jalan) {
            System.out.println("\nAksi saat ini: \"" + aksiSaatIni + "\"");
            System.out.println("\nMenu:");
            System.out.println("1. Tambah aksi");
            System.out.println("2. Undo");
            System.out.println("3. Redo");
            System.out.println("4. Keluar");
            System.out.print("Pilih (gunakan angka 1-4): ");

            String pilihanUser = input.nextLine();
            int pilih;

            try {
                pilih = Integer.parseInt(pilihanUser);
            } catch (NumberFormatException e) {
                System.out.println("\nInput harus berupa angka!");
                continue;
            }

            if (pilih < 1 || pilih > 4) {
                System.out.println("\n!! Pilihan angka tidak valid! Harus 1 - 4.");
                continue;
            }

            System.out.println("\n--------------------------------------------------");
            System.out.println("                    OUTPUT");
            System.out.println("--------------------------------------------------");

            switch (pilih) {
                case 1:
             
                    System.out.print("Masukkan teks baru (lanjutkan dari \"" + aksiSaatIni + "\"): ");
                    String aksiBaru = input.nextLine();
                    if (aksiBaru.isEmpty()) {
                        aksiBaru = aksiSaatIni; 
                    }
                    ubahAksi(aksiBaru);
                    break;
                case 2:
                    undo();
                    break;
                case 3:
                    redo();
                    break;
                case 4:
                    System.out.println("Program selesai. Terima kasih!");
                    jalan = false;
                    break;
            }
        }

        input.close();
    }

    private static void ubahAksi(String aksiBaru) {
        if (!aksiSaatIni.equals(aksiBaru) && !aksiBaru.isEmpty()) {
            manajer.tambahAksi(new Aksi(aksiBaru));
            aksiSaatIni = aksiBaru;
            System.out.println("aksi berhasil diubah!");
        } else if (aksiBaru.isEmpty()) {
            System.out.println("aksi kosong, tidak diubah.");
        } else {
            System.out.println("aksi tidak berubah.");
        }
    }

    private static void undo() {
        Aksi aksiUndo = manajer.batalkanAksi();
        if (aksiUndo != null) {
            aksiSaatIni = aksiUndo.getDeskripsiAksi();
          
        }
    }

    private static void redo() {
        Aksi aksiRedo = manajer.lakukanRedo();
        if (aksiRedo != null) {
            aksiSaatIni = aksiRedo.getDeskripsiAksi();
         
        }
    }
}
