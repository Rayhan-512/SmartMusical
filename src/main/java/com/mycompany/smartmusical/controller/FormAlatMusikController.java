package com.mycompany.smartmusical.controller;

/**
 * Mengatur proses pengisian dan pengolahan formulir alat musik,
 * termasuk penerimaan input dan validasi data dari pengguna.
 */

import com.mycompany.smartmusical.view.DialogHelper;
import com.mycompany.smartmusical.model.SmartMusical;
import com.mycompany.smartmusical.model.Piano;
import com.mycompany.smartmusical.model.Gitar;
import com.mycompany.smartmusical.model.Drum;
import com.mycompany.smartmusical.model.Biola;
import com.mycompany.smartmusical.model.AlatMusikException;
import com.mycompany.smartmusical.model.AlatMusik;
import java.time.LocalDate;
import java.util.Optional;
import java.util.regex.Pattern;

import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

public class FormAlatMusikController {
    
    @FXML
    private void handleEnter(KeyEvent event) {
        if (event.getCode() == javafx.scene.input.KeyCode.ENTER) {
            statusLabel.setText("Tombol Enter ditekan.");
            System.out.println("Tombol Enter ditekan!");
            event.consume();
        }
    }

    @FXML
    private void handleKlikForm(MouseEvent event) {
        System.out.println("Jumlah klik: " + event.getClickCount());
    }
    
    @FXML
    private TextField namaField;

    @FXML
    private ComboBox<String> jenisComboBox;

    @FXML
    private TextField hargaField;

    @FXML
    private DatePicker tanggalProduksiPicker;

    @FXML
    private TextField jumlahDetailField;

    @FXML
    private TextArea deskripsiArea;

    @FXML
    private CheckBox kondisiCheckBox;

    @FXML
    private Label statusLabel;

    private SmartMusical sistem;

    public void setSistem(SmartMusical sistem) {
        this.sistem = sistem;
    }

    @FXML
    public void initialize() {
        jenisComboBox.getItems().addAll(
            "Gitar",
            "Piano",
            "Drum",
            "Biola"
        );

        tanggalProduksiPicker.setValue(LocalDate.now());

        kondisiCheckBox.setSelected(true);

        statusLabel.setText("Silakan isi formulir.");
    }

    @FXML
    private void validasiNama(KeyEvent event) {
        String nama = namaField.getText();

        if (nama == null || nama.trim().isEmpty()) {
            statusLabel.setText("Nama alat musik belum diisi.");
        } else {
            statusLabel.setText("Nama alat musik sudah diisi.");
        }
    }

    @FXML
    private void validasiHarga(KeyEvent event) {
        String harga = hargaField.getText();

        if (!harga.isEmpty()
                && !Pattern.matches("[0-9]+(\\.[0-9]+)?", harga)) {
            statusLabel.setText("Harga harus berupa angka.");
        } else {
            statusLabel.setText("Format harga diperiksa.");
        }
    }

    @FXML
    private void efekTombol(MouseEvent event) {
        statusLabel.setText("Tombol siap digunakan.");
    }
        
    @FXML
    private void bukaDialogDeskripsi(ActionEvent event) {
        Optional<String> hasil = DialogHelper.mintaInputTeks("Deskripsi Alat Musik", "Masukkan deskripsi alat musik:", deskripsiArea.getText());

        hasil.ifPresent(deskripsi -> {
            if (deskripsi.trim().isEmpty()) {
                DialogHelper.tampilkanPeringatan("Deskripsi Kosong", "Deskripsi alat musik tidak boleh kosong.");
                return;
            }
            
            deskripsiArea.setText(deskripsi.trim());
            statusLabel.setText("Deskripsi berhasil ditambahkan.");
        });
    }


    @FXML
    private void simpanAlatMusik(ActionEvent event) {
        System.out.println("Event berasal dari: " + event.getSource());

        try {
            if (sistem == null) {
                throw new IllegalStateException(
                    "Objek SmartMusical belum dihubungkan."
                );
            }

            String nama = namaField.getText().trim();

            if (nama.isEmpty()) {
                tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Input Tidak Lengkap",
                    "Nama alat musik tidak boleh kosong."
                );
                namaField.requestFocus();
                return;
            }

            if (!Pattern.matches("[\\p{L}0-9 .'-]+", nama)) {
                tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Format Nama Tidak Valid",
                    "Nama hanya boleh berisi huruf, angka, spasi, titik, apostrof, dan tanda hubung."
                );
                namaField.requestFocus();
                return;
            }

            String jenis = jenisComboBox.getValue();

            if (jenis == null) {
                tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Jenis Belum Dipilih",
                    "Silakan pilih jenis alat musik."
                );
                jenisComboBox.requestFocus();
                return;
            }

            String inputHarga = hargaField.getText().trim();

            if (!Pattern.matches("[0-9]+(\\.[0-9]+)?", inputHarga)) {
                tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Harga Tidak Valid",
                    "Harga harus berupa angka yang benar."
                );
                hargaField.requestFocus();
                return;
            }

            double harga = Double.parseDouble(inputHarga);

            if (!Double.isFinite(harga) || harga <= 0) {
                tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Harga Tidak Valid",
                    "Harga harus lebih besar dari nol."
                );
                hargaField.requestFocus();
                return;
            }

            if (tanggalProduksiPicker.getValue() == null) {
                tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Tanggal Belum Dipilih",
                    "Silakan pilih tanggal produksi."
                );
                return;
            }

            LocalDate tanggal = tanggalProduksiPicker.getValue();

            if (tanggal.isAfter(LocalDate.now())
                    || tanggal.getYear() < 1900) {
                tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Tanggal Tidak Valid",
                    "Tahun produksi harus antara 1900 dan tahun sekarang."
                );
                return;
            }

            int tahun = tanggal.getYear();

            String inputDetail = jumlahDetailField.getText().trim();

            if (!inputDetail.matches("[0-9]+")) {
                tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Jumlah Detail Tidak Valid",
                    "Jumlah detail harus berupa angka bulat."
                );
                jumlahDetailField.requestFocus();
                return;
            }

            int jumlahDetail = Integer.parseInt(inputDetail);

            if (jumlahDetail <= 0) {
                tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Jumlah Detail Tidak Valid",
                    "Jumlah detail harus lebih dari nol."
                );
                return;
            }

            if (!kondisiCheckBox.isSelected()) {
                tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Kondisi Belum Dikonfirmasi",
                    "Pastikan kondisi alat musik sudah diperiksa."
                );
                return;
            }

            for (AlatMusik alat : sistem.getDaftarAlatMusik()) {
                if (alat.getNama().equalsIgnoreCase(nama)) {
                    tampilkanAlert(
                        Alert.AlertType.WARNING,
                        "Data Duplikat",
                        "Nama alat musik tersebut sudah terdaftar."
                    );
                    return;
                }
            }

            AlatMusik alatBaru;

            switch (jenis) {
                case "Gitar":
                    alatBaru = new Gitar(
                        nama, harga, tahun, jumlahDetail
                    );
                    break;

                case "Piano":
                    alatBaru = new Piano(
                        nama, harga, tahun, jumlahDetail
                    );
                    break;

                case "Drum":
                    alatBaru = new Drum(
                        nama, harga, tahun, jumlahDetail
                    );
                    break;

                case "Biola":
                    alatBaru = new Biola(
                        nama, harga, tahun, jumlahDetail
                    );
                    break;

                default:
                    throw new IllegalArgumentException(
                        "Jenis alat musik tidak dikenali."
                    );
            }

            Alert konfirmasi = new Alert(
                Alert.AlertType.CONFIRMATION
            );

            konfirmasi.setTitle("Konfirmasi Penyimpanan");
            konfirmasi.setHeaderText("Simpan alat musik?");
            konfirmasi.setContentText(
                "Nama: " + nama
                + "\nJenis: " + jenis
                + "\nHarga: Rp" + harga
                + "\nTahun: " + tahun
            );

            Optional<ButtonType> hasil = konfirmasi.showAndWait();

            if (hasil.isPresent()
                    && hasil.get() == ButtonType.OK) {

                sistem.tambahAlatMusik(alatBaru);
                sistem.simpanDataKeFile();

                tampilkanAlert(
                    Alert.AlertType.INFORMATION,
                    "Berhasil",
                    "Alat musik berhasil ditambahkan dan disimpan."
                );

                statusLabel.setText(
                    "Alat musik berhasil ditambahkan."
                );

                resetForm(null);

            } else {
                statusLabel.setText(
                    "Penyimpanan dibatalkan."
                );
            }

        } catch (NumberFormatException e) {
            tampilkanAlert(
                Alert.AlertType.ERROR,
                "Kesalahan Angka",
                "Input angka tidak dapat diproses."
            );

        } catch (AlatMusikException e) {
            tampilkanAlert(
                Alert.AlertType.ERROR,
                "Kesalahan Data",
                e.getMessage()
            );

        } catch (Exception e) {
            tampilkanAlert(
                Alert.AlertType.ERROR,
                "Kesalahan Aplikasi",
                "Terjadi kesalahan: " + e.getMessage()
            );
        }
    }

    @FXML
    private void resetForm(javafx.event.ActionEvent event) {
        namaField.clear();
        jenisComboBox.getSelectionModel().clearSelection();
        hargaField.clear();
        tanggalProduksiPicker.setValue(LocalDate.now());
        jumlahDetailField.clear();
        deskripsiArea.clear();
        kondisiCheckBox.setSelected(true);

        statusLabel.setText("Form berhasil direset.");
    }

    private void tampilkanAlert(
            Alert.AlertType tipe,
            String judul,
            String pesan) {

        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }
}