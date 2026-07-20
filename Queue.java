// Queue.java
// Antrian pelanggan berbasis Linked List (FIFO)
// front = pelanggan yang paling dulu dilayani, rear = pelanggan terakhir masuk

public class Queue {
    private NodePelanggan front, rear;
    private int jumlahAntrian;

    public Queue() {
        front = rear = null;
        jumlahAntrian = 0;
    }

    // Enqueue -> tambah pelanggan baru di belakang antrian
    public void enqueue(String nomorAntrian, String namaPelanggan, double totalBelanja) {
        NodePelanggan baru = new NodePelanggan(nomorAntrian, namaPelanggan, totalBelanja);
        if (rear == null) {
            front = rear = baru;
        } else {
            rear.next = baru;
            rear = baru;
        }
        jumlahAntrian++;
        System.out.println("Data pelanggan ditambahkan ke antrian!");
    }

    // Dequeue -> keluarkan pelanggan paling depan (yang akan dilayani)
    public NodePelanggan dequeue() {
        if (front == null) {
            System.out.println("Antrian kosong, tidak ada pelanggan yang bisa dilayani.");
            return null;
        }
        NodePelanggan dilayani = front;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        jumlahAntrian--;
        return dilayani;
    }

    // Tampilkan antrian saat ini dari depan ke belakang
    public void tampilkanAntrian() {
        if (front == null) {
            System.out.println("Antrian kosong.");
            return;
        }
        System.out.println("Antrian Pelanggan Saat Ini:");
        NodePelanggan current = front;
        while (current != null) {
            System.out.println("No: " + current.nomorAntrian +
                    " | Nama: " + current.namaPelanggan +
                    " | Total: " + current.totalBelanja);
            current = current.next;
        }
    }

    public boolean isEmpty() {
        return front == null;
    }

    public int getJumlahAntrian() {
        return jumlahAntrian;
    }
}
