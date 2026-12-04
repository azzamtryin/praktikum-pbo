import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class MahasiswaCSVManager {
    private static final String FILE_NAME = "data_mahasiswa.csv";
    private static final String HEADER = "NIM,Nama,Program Studi,IPK";

    // Read dari file CSV ke Collections (ArrayList)
    public List<Mahasiswa> loadFromCSV() throws IOException {
        List<Mahasiswa> list = new ArrayList<>();
        File file = new File(FILE_NAME);

        // Jika file belum ada, buat file baru beserta headernya
        if (!file.exists()) {
            saveToCSV(list);
            return list;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            boolean isHeader = true;
            while ((line = br.readLine()) != null) {
                if (isHeader) {
                    isHeader = false;
                    continue;
                }
                if (line.trim().isEmpty()) continue;

                // String operation: split(",")
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    String nim = parts[0].trim();
                    String nama = parts[1].trim();
                    String prodi = parts[2].trim();
                    double ipk = Double.parseDouble(parts[3].trim());
                    list.add(new Mahasiswa(nim, nama, prodi, ipk));
                }
            }
        }
        return list;
    }

    // Write dari Collections (ArrayList) ke file CSV
    public void saveToCSV(List<Mahasiswa> list) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            bw.write(HEADER);
            bw.newLine();
            for (Mahasiswa m : list) {
                bw.write(m.toCSV());
                bw.newLine();
            }
        }
    }
}