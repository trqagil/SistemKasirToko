// Stack.java
// Riwayat transaksi berbasis Linked List (LIFO)
// top = transaksi paling baru, selalu ditampilkan paling atas

public class Stack {
    private NodePelanggan top;
    private int jumlahTransaksi;

    public Stack() {
        top = null;
        jumlahTransaksi = 0;
    }

    // Push -> simpan transaksi pelanggan yang baru selesai dilayani
    public void push(NodePelanggan pelanggan) {
        pelanggan.next = top; // sisipkan di atas top lama
        top = pelanggan;
        jumlahTransaksi++;
    }

    // Tampilkan riwayat transaksi dari yang terbaru ke yang paling lama
    public void tampilkanRiwayat() {
        if (top == null) {
            System.out.println("Belum ada riwayat transaksi.");
            return;
        }
        System.out.println("Riwayat Transaksi (terbaru di atas):");
        NodePelanggan current = top;
        while (current != null) {
            System.out.println("No: " + current.nomorAntrian +
                    " | Nama: " + current.namaPelanggan +
                    " | Total: " + current.totalBelanja);
            current = current.next;
        }
    }

    public int getJumlahTransaksi() {
        return jumlahTransaksi;
    }
}
