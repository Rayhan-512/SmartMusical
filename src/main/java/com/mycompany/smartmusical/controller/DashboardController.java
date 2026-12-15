package com.mycompany.smartmusical.controller;

/**
 * Mengatur interaksi dan proses yang berkaitan dengan halaman dashboard
 * SmartMusical, termasuk pengelolaan informasi yang ditampilkan.
 */

import com.mycompany.smartmusical.model.AlatMusik;
import com.mycompany.smartmusical.model.AlatMusikException;
import com.mycompany.smartmusical.model.Pelanggan;
import com.mycompany.smartmusical.model.SmartMusical;
import com.mycompany.smartmusical.model.TransaksiPeminjaman;

import com.mycompany.smartmusical.view.DialogHelper;

import java.io.IOException;
import java.util.Locale;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.KeyEvent;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class DashboardController {

    private SmartMusical sistem;

    private Runnable onLogoutCallback;

    private final TransaksiPeminjaman transaksi = new TransaksiPeminjaman();

    private final ObservableList<AlatMusik> dataAlat = FXCollections.observableArrayList();

    private final ObservableList<Pelanggan> dataPelanggan = FXCollections.observableArrayList();

    @FXML
    private Label lblPetugas;

    @FXML
    private Label lblJumlahAlat;

    @FXML
    private Label lblJumlahPelanggan;

    @FXML
    private TableView<AlatMusik> alatTable;

    @FXML
    private TableColumn<AlatMusik, String> namaColumn;

    @FXML
    private TableColumn<AlatMusik, String> jenisColumn;

    @FXML
    private TableColumn<AlatMusik, String> hargaColumn;

    @FXML
    private TableColumn<AlatMusik, String> tahunColumn;

    @FXML
    private TextField pencarianField;

    @FXML
    private TableView<Pelanggan> pelangganTable;

    @FXML
    private TableColumn<Pelanggan, String> idColumn;

    @FXML
    private TableColumn<Pelanggan, String> namaPelangganColumn;

    @FXML
    private ComboBox<String> pelangganComboBox;

    @FXML
    private ComboBox<String> alatComboBox;

    @FXML
    private TextArea hasilTransaksiArea;

    @FXML
    private TextArea logTransaksiArea;

    @FXML
    private Label lblStatus;

    @FXML
    public void initialize() {

        namaColumn.setCellValueFactory(
                data -> new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getNama()
                )
        );

        jenisColumn.setCellValueFactory(
                data -> new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getClass().getSimpleName()
                )
        );

        hargaColumn.setCellValueFactory(
                data -> new javafx.beans.property.SimpleStringProperty(
                        String.format(
                                Locale.forLanguageTag("id-ID"),
                                "Rp %,.0f",
                                data.getValue().getHarga()
                        )
                )
        );

        tahunColumn.setCellValueFactory(
                data -> new javafx.beans.property.SimpleStringProperty(
                        String.valueOf(
                                data.getValue().getTahunProduksi()
                        )
                )
        );

        idColumn.setCellValueFactory(
                data -> new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getId()
                )
        );

        namaPelangganColumn.setCellValueFactory(
                data -> new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getNama()
                )
        );

        alatTable.setItems(dataAlat);
        pelangganTable.setItems(dataPelanggan);

        lblStatus.setText("SmartMusical siap digunakan.");
    }

    public void initData(
            SmartMusical sistem,
            String username,
            Runnable onLogout) {

        this.sistem = sistem;
        this.onLogoutCallback = onLogout;

        lblPetugas.setText("Petugas aktif: " + username);

        refreshData();
    }

    private void refreshData() {

        if (sistem == null) {
            return;
        }

        dataAlat.setAll(sistem.getDaftarAlatMusik());

        dataPelanggan.setAll(
                sistem.getDaftarPelanggan()
        );

        lblJumlahAlat.setText(
                "Jumlah Alat Musik: " + sistem.getJumlahKoleksi()
        );

        lblJumlahPelanggan.setText(
                "Jumlah Pelanggan: " + sistem.getJumlahPelanggan()
        );

        perbaruiPilihanTransaksi();

        try {
            logTransaksiArea.setText(
                    sistem.bacaLogTransaksiTeks()
            );
        } catch (IOException e) {
            logTransaksiArea.setText(
                    "Gagal membaca log: " + e.getMessage()
            );
        }

        terapkanFilterAlat();
    }

    private void perbaruiPilihanTransaksi() {

        pelangganComboBox.getItems().clear();
        alatComboBox.getItems().clear();

        for (Pelanggan pelanggan : sistem.getDaftarPelanggan()) {
            pelangganComboBox.getItems().add(
                    pelanggan.getId()
            );
        }

        for (AlatMusik alat : sistem.getDaftarAlatMusik()) {
            alatComboBox.getItems().add(
                    alat.getNama()
            );
        }
    }

    @FXML
    private void handlePencarian(KeyEvent event) {
        terapkanFilterAlat();
    }

    private void terapkanFilterAlat() {

        if (sistem == null) {
            return;
        }

        final String kataKunci = pencarianField.getText().trim().toLowerCase();
        sistem.getDaftarAlatMusik().stream().filter(alat -> alat.getNama().toLowerCase().contains(kataKunci)).forEach(alat -> {
        });

        dataAlat.setAll(sistem.getDaftarAlatMusik().stream().filter(alat -> alat.getNama().toLowerCase().contains(kataKunci)).toList());
    }

    @FXML
    private void handleBukaFormAlat(ActionEvent event) {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/com/mycompany/smartmusical/view/FormAlatMusik.fxml"
                    )
            );

            Parent halamanForm = loader.load();

            FormAlatMusikController controller =
                    loader.getController();

            controller.setSistem(sistem);

            Stage formStage = new Stage();

            formStage.setTitle("Form Tambah Alat Musik");

            formStage.initOwner(
                    ((Node) event.getSource())
                            .getScene()
                            .getWindow()
            );

            formStage.initModality(
                    Modality.APPLICATION_MODAL
            );

            formStage.setScene(
                    new Scene(halamanForm)
            );

            formStage.showAndWait();

            refreshData();

            lblStatus.setText(
                    "Data alat musik telah diperbarui."
            );

        } catch (IOException e) {

            tampilkanAlert(
                    AlertType.ERROR,
                    "Kesalahan Form",
                    "Form tidak dapat dibuka: " + e.getMessage()
            );

        }
    }

    @FXML
    private void handleProsesPinjam(ActionEvent event) {

        String idPelanggan = pelangganComboBox.getValue();
        String namaAlat = alatComboBox.getValue();

        if (idPelanggan == null || namaAlat == null) {

            tampilkanAlert(
                    AlertType.WARNING,
                    "Input Belum Lengkap",
                    "Pilih pelanggan dan alat musik terlebih dahulu."
            );

            return;
        }

        try {

            Pelanggan pelanggan =
                    sistem.cariPelanggan(idPelanggan);

            AlatMusik alat =
                    sistem.cariAlatMusik(namaAlat);

            transaksi.prosesPinjam(pelanggan, alat);

            hasilTransaksiArea.setText(
                    "TRANSAKSI BERHASIL\n\n"
                    + "ID Pelanggan : " + pelanggan.getId() + "\n"
                    + "Nama         : " + pelanggan.getNama() + "\n"
                    + "Alat Musik   : " + alat.getNama() + "\n"
                    + "Status       : Peminjaman berhasil diproses.\n\n"
                    + "Riwayat telah dicatat."
            );

            pelangganComboBox.setValue(null);
            alatComboBox.setValue(null);

            refreshLog();

            lblStatus.setText(
                    "Transaksi berhasil diproses."
            );

            tampilkanAlert(
                    AlertType.INFORMATION,
                    "Transaksi Berhasil",
                    "Peminjaman alat musik berhasil diproses."
            );

        } catch (AlatMusikException | IllegalArgumentException e) {

            tampilkanAlert(
                    AlertType.WARNING,
                    "Transaksi Gagal",
                    e.getMessage()
            );
        }
    }


    private void refreshLog() {

        try {
            logTransaksiArea.setText(
                    sistem.bacaLogTransaksiTeks()
            );

        } catch (IOException e) {
            tampilkanAlert(
                    AlertType.ERROR,
                    "Gagal Membaca Log",
                    e.getMessage()
            );
        }
    }

    @FXML
    private void handleMuatLog(ActionEvent event) {

        refreshLog();

        lblStatus.setText(
                "Riwayat transaksi berhasil dimuat."
        );
    }

    @FXML
    private void handleSimpanData(ActionEvent event) {
        sistem.simpanDataKeFile();       
        lblStatus.setText("Data telah berhasil disimpan.");
        
        tampilkanAlert(AlertType.INFORMATION, "Simpan Data", "Data telah berhasil disimpan.");
    }

    @FXML
    private void handleLogout(ActionEvent event) {

        Alert konfirmasi = new Alert(
                AlertType.CONFIRMATION
        );

        konfirmasi.setTitle("Konfirmasi Logout");
        konfirmasi.setHeaderText(null);
        konfirmasi.setContentText(
                "Apakah kamu yakin ingin keluar dari Dashboard?"
        );

        ButtonType hasil = konfirmasi.showAndWait()
                .orElse(ButtonType.CANCEL);

        if (hasil == ButtonType.OK) {

            sistem.simpanDataKeFile();

            if (onLogoutCallback != null) {
                onLogoutCallback.run();
            }
        }
    }

    private void tampilkanAlert(
            AlertType tipe,
            String judul,
            String pesan) {

        Alert alert = new Alert(tipe);

        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);

        alert.showAndWait();
    }
}
