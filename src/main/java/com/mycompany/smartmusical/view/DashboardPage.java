package com.mycompany.smartmusical.view;

/**
 * Menyediakan tampilan halaman dashboard SmartMusical yang digunakan
 * untuk menampilkan informasi dan fitur utama aplikasi.
 */

import com.mycompany.smartmusical.view.LoginPage;
import com.mycompany.smartmusical.controller.FormAlatMusikController;
import com.mycompany.smartmusical.model.TransaksiPeminjaman;
import com.mycompany.smartmusical.model.SmartMusical;
import com.mycompany.smartmusical.model.Piano;
import com.mycompany.smartmusical.model.Pelanggan;
import com.mycompany.smartmusical.model.Gitar;
import com.mycompany.smartmusical.model.Drum;
import com.mycompany.smartmusical.model.Biola;
import com.mycompany.smartmusical.model.AlatMusikException;
import com.mycompany.smartmusical.model.AlatMusik;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import javafx.scene.control.TextArea;
import java.util.ArrayList;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class DashboardPage {
    public static Scene create(
        Stage stage, SmartMusical sistem) {
        ObservableList<AlatMusik> dataAlat = FXCollections.observableArrayList(sistem.getDaftarAlatMusik());
        FilteredList<AlatMusik> dataFilter = new FilteredList<>(dataAlat, p -> true);
        
        Label title = new Label("Dashboard SmartMusical");
        title.setStyle("-fx-font-size: 25px;" + "-fx-font-weight: bold;" + "-fx-text-fill: #1e3a5f;");
        Label info = new Label("Sistem Manajemen Alat Musik dan Pelanggan");
        
        Label jumlahAlat = new Label();
        Label jumlahPelanggan = new Label();
        
        jumlahAlat.setStyle("-fx-font-size: 15px;");
        jumlahPelanggan.setStyle("-fx-font-size: 15px;");
        
        Runnable perbaruiRingkasan = () -> {
            jumlahAlat.setText("Jumlah Alat Musik: " + sistem.getJumlahKoleksi());
            jumlahPelanggan.setText("Jumlah Pelanggan: " + sistem.getJumlahPelanggan());
        };
        
        perbaruiRingkasan.run();
        HBox ringkasan = new HBox(30, jumlahAlat, jumlahPelanggan);
        ringkasan.setAlignment(Pos.CENTER_LEFT);
        
        VBox header = new VBox(8, title, info, ringkasan);
        header.setPadding(new Insets(15));
        
        TableView<AlatMusik> tabelAlat = new TableView<>(dataFilter);
        TableColumn<AlatMusik, String> kolomNama = new TableColumn<>("Nama Alat Musik");
        kolomNama.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNama()));
        TableColumn<AlatMusik, String> kolomJenis = new TableColumn<>("Jenis");
        kolomJenis.setCellValueFactory(data -> {
            AlatMusik alat = data.getValue();
            String jenis = alat.getClass().getSimpleName();
            return new SimpleStringProperty(jenis);
        });

        TableColumn<AlatMusik, String> kolomHarga = new TableColumn<>("Harga");
        kolomHarga.setCellValueFactory(data -> new SimpleStringProperty(String.format("Rp %,.0f", data.getValue().getHarga())));
        TableColumn<AlatMusik, String> kolomTahun = new TableColumn<>("Tahun Produksi");
        kolomTahun.setCellValueFactory(data -> new SimpleStringProperty(String.valueOf(data.getValue().getTahunProduksi())));   
        TableColumn<AlatMusik, String> kolomDeskripsi = new TableColumn<>("Deskripsi");
        kolomDeskripsi.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getDeskripsi()));
        tabelAlat.getColumns().addAll(kolomNama, kolomJenis, kolomHarga, kolomTahun, kolomDeskripsi);
        
        kolomNama.setPrefWidth(150);
        kolomJenis.setPrefWidth(90);
        kolomHarga.setPrefWidth(120);
        kolomTahun.setPrefWidth(110);
        kolomDeskripsi.setPrefWidth(200);
        
        TextField pencarian = new TextField();
        pencarian.setPromptText("Cari nama alat musik...");
        
        pencarian.setOnKeyReleased(event -> {
            String kataKunci = pencarian.getText().trim().toLowerCase();
            dataFilter.setPredicate(alat -> {

        if (kataKunci.isEmpty()) {
            return true;
        }

        return alat.getNama()
                .toLowerCase()
                .contains(kataKunci);
            });
        });
        
        VBox tabAlat = new VBox(10, pencarian, tabelAlat);
        tabAlat.setPadding(new Insets(12));
        VBox.setVgrow(tabelAlat,javafx.scene.layout.Priority.ALWAYS);
        
        TableView<Pelanggan> tabelPelanggan = new TableView<>();
        ObservableList<Pelanggan> dataPelanggan = FXCollections.observableArrayList(sistem.getDaftarPelanggan());
        tabelPelanggan.setItems(dataPelanggan);
        TableColumn<Pelanggan, String> kolomId = new TableColumn<>("ID Pelanggan");
        kolomId.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getId()));

        TableColumn<Pelanggan, String> kolomPelanggan = new TableColumn<>("Nama Pelanggan");
        kolomPelanggan.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNama()));
        tabelPelanggan.getColumns().addAll(kolomId, kolomPelanggan);

        kolomId.setPrefWidth(150);
        kolomPelanggan.setPrefWidth(200);

        Tab tabDaftarAlat = new Tab("Daftar Alat Musik", tabAlat);
        Tab tabDaftarPelanggan = new Tab("Daftar Pelanggan", tabelPelanggan);
        Label judulTransaksi = new Label("Form Transaksi Peminjaman");
        
        judulTransaksi.setStyle("-fx-font-size: 20px;" + "-fx-font-weight: bold;");
        
        ComboBox<String> pilihPelanggan = new ComboBox<>();
        
        for (Pelanggan pelanggan : sistem.getDaftarPelanggan()) {
            pilihPelanggan.getItems().add(pelanggan.getId());
        }
        
        pilihPelanggan.setPromptText("Pilih ID pelanggan");
        
        ComboBox<String> pilihAlat = new ComboBox<>();
        
        for (AlatMusik alat : sistem.getDaftarAlatMusik()) {
            pilihAlat.getItems().add(alat.getNama());
        }
        
        pilihAlat.setPromptText("Pilih alat musik");
        
        Button prosesButton = new Button("Proses Peminjaman");
        
        prosesButton.setStyle("-fx-background-color: #1e3a5f;" + "-fx-text-fill: white;");
        
        prosesButton.setMaxWidth(Double.MAX_VALUE);
        
        TransaksiPeminjaman transaksi = new TransaksiPeminjaman();
        
        TextArea hasilTransaksi = new TextArea();
        
        hasilTransaksi.setEditable(false);
        hasilTransaksi.setPromptText("Informasi transaksi akan ditampilkan di sini.");
        hasilTransaksi.setPrefRowCount(8);
        
        prosesButton.setOnAction(event -> {
            
            try {               
                String id = pilihPelanggan.getValue();
                String namaAlat = pilihAlat.getValue();
                
                if (id == null || namaAlat == null) {
                    throw new IllegalArgumentException("Pilih pelanggan dan alat musik terlebih dahulu.");
                }
                
                Pelanggan pelanggan = sistem.cariPelanggan(id);
                AlatMusik alat = sistem.cariAlatMusik(namaAlat);
                
                transaksi.prosesPinjam(pelanggan, alat);
                
                hasilTransaksi.setText(
                        "TRANSAKSI BERHASIL\n\n" + "ID Pelanggan : " + pelanggan.getId() + "\n" +
                        "Nama         : " + pelanggan.getNama() + "\n" + "Alat Musik   : " + alat.getNama() + "\n" +
                        "Status       : Peminjaman berhasil diproses.\n\n" + "Riwayat transaksi telah berhasil dicatat.");
                
                pilihPelanggan.setValue(null);
                pilihAlat.setValue(null);
            
            } catch (AlatMusikException | IllegalArgumentException e) {
                
                tampilkanPesan(Alert.AlertType.WARNING, "Transaksi Gagal", e.getMessage());
                }
            });
        
        VBox formTransaksi = new VBox(15, judulTransaksi, new Label("ID Pelanggan"), pilihPelanggan,
                new Label("Alat Musik"), pilihAlat, prosesButton, new Label("Hasil Transaksi"), hasilTransaksi);
        
        formTransaksi.setPadding(new Insets(20));
        formTransaksi.setAlignment(Pos.TOP_LEFT);
        
        Label judulLog = new Label("Riwayat Transaksi");
        judulLog.setStyle("-fx-font-size: 20px;" + "-fx-font-weight: bold;");
        
        TextArea areaLog = new TextArea();
        areaLog.setEditable(false);
        areaLog.setWrapText(true);
        
        Button muatLogButton = new Button("Muat Riwayat Transaksi");
        
        Runnable perbaruiLog = () -> {
            
            try {
                Path lokasiLog = Path.of("log_transaksi.txt");
                
                if (Files.exists(lokasiLog)) {
                    String isiLog = Files.readString(lokasiLog);                   
                
                    if (isiLog.isBlank()) {
                    areaLog.setText("Belum ada riwayat transaksi.");                   
            
                    } else {
                        areaLog.setText(isiLog);
                    }
                
                } else {
                    areaLog.setText("File log transaksi belum tersedia.");
                }
            
            } catch (IOException e) {
                areaLog.setText("Gagal membaca log: " + e.getMessage());
            }
        };
        
        muatLogButton.setOnAction(event -> {        
            perbaruiLog.run();
        });
        
        VBox tampilanLog = new VBox(12, judulLog, muatLogButton, areaLog);
        
        tampilanLog.setPadding(new Insets(20));
        VBox.setVgrow(areaLog,javafx.scene.layout.Priority.ALWAYS);

        tabDaftarAlat.setClosable(false);
        tabDaftarPelanggan.setClosable(false);
        
        Tab tabTransaksi = new Tab("Transaksi Peminjaman", formTransaksi);
        Tab tabRiwayat = new Tab("Riwayat Transaksi", tampilanLog);
        
        tabDaftarAlat.setClosable(false);
        tabDaftarPelanggan.setClosable(false);
        tabTransaksi.setClosable(false);
        tabRiwayat.setClosable(false);
        
        TabPane tabPane = new TabPane(tabDaftarAlat, tabDaftarPelanggan, tabTransaksi,tabRiwayat);

        Label formTitle = new Label("Tambah Alat Musik");
        formTitle.setStyle("-fx-font-size: 18px;" +"-fx-font-weight: bold;");

        ComboBox<String> jenisAlat = new ComboBox<>();
        jenisAlat.getItems().addAll("Gitar", "Piano", "Drum", "Biola");
        jenisAlat.setPromptText("Pilih jenis alat");

        TextField namaAlat = new TextField();
        namaAlat.setPromptText("Nama alat musik");

        TextField hargaAlat = new TextField();
        hargaAlat.setPromptText("Harga");

        TextField tahunAlat = new TextField();
        tahunAlat.setPromptText("Tahun produksi");

        TextField jumlahDetail = new TextField();
        jumlahDetail.setPromptText("Jumlah senar/tuts/komponen");

        GridPane form = new GridPane();
        form.setHgap(8);
        form.setVgap(12);

        form.add(new Label("Jenis"), 0, 0);
        form.add(jenisAlat, 0, 1);

        form.add(new Label("Nama"), 0, 2);
        form.add(namaAlat, 0, 3);

        form.add(new Label("Harga"), 0, 4);
        form.add(hargaAlat, 0, 5);

        form.add(new Label("Tahun"), 0, 6);
        form.add(tahunAlat, 0, 7);

        form.add(new Label("Jumlah Detail"), 0, 8);
        form.add(jumlahDetail, 0, 9);

        Button tambahButton = new Button("Tambah Alat");
        Button simpanButton = new Button("Simpan Data");

        tambahButton.setMaxWidth(Double.MAX_VALUE);
        simpanButton.setMaxWidth(Double.MAX_VALUE);

        tambahButton.setStyle("-fx-background-color: #1e3a5f;" + "-fx-text-fill: white;");
        simpanButton.setStyle("-fx-background-color: #287a4b;" + "-fx-text-fill: white;");
        
        tambahButton.setOnMouseEntered(event -> {
            tambahButton.setStyle("-fx-background-color: #315b8c;" + "-fx-text-fill: white;");
        });
        
        tambahButton.setOnMouseExited(event -> {
            tambahButton.setStyle("-fx-background-color: #1e3a5f;" + "-fx-text-fill: white;");
        });
        
        simpanButton.setOnMouseEntered(event -> {
            simpanButton.setStyle("-fx-background-color: #369b62;" + "-fx-text-fill: white;");
        });
        simpanButton.setOnMouseExited(event -> {
            simpanButton.setStyle("-fx-background-color: #287a4b;" + "-fx-text-fill: white;");
        });
        
        tambahButton.setOnAction(event -> {
            try {
                String jenis = jenisAlat.getValue();
                String nama = namaAlat.getText().trim();
                
                if (jenis == null || nama.isEmpty()) {
                    throw new IllegalArgumentException("Jenis dan nama alat harus diisi.");
                }
                
                double harga = Double.parseDouble(hargaAlat.getText().trim());
                int tahun = Integer.parseInt(tahunAlat.getText().trim());
                int jumlah = Integer.parseInt(jumlahDetail.getText().trim());

                if (harga <= 0 || tahun < 1900 || tahun > 2026 || jumlah <= 0) {
                    throw new IllegalArgumentException("Periksa kembali harga, tahun, dan jumlah.");
                }

                AlatMusik alatBaru;
                
                switch (jenis) {
                    case "Gitar":
                        alatBaru = new Gitar(nama, harga, tahun, jumlah);
                        break;

                    case "Piano":
                        alatBaru = new Piano(nama, harga, tahun, jumlah);
                        break;

                    case "Drum":
                        alatBaru = new Drum(nama, harga, tahun, jumlah);
                        break;

                    default:
                        alatBaru = new Biola(nama, harga, tahun, jumlah);
                        break;
                }

                sistem.tambahAlatMusik(alatBaru);
                dataAlat.setAll(sistem.getDaftarAlatMusik());
                
                perbaruiRingkasan.run();
                
                namaAlat.clear();
                hargaAlat.clear();
                tahunAlat.clear();
                jumlahDetail.clear();
                jenisAlat.setValue(null);

                tampilkanPesan(Alert.AlertType.INFORMATION, "Berhasil", "Alat musik berhasil ditambahkan.");

            } catch (NumberFormatException e) {
                tampilkanPesan(Alert.AlertType.ERROR, "Input Tidak Valid", "Harga, tahun, dan jumlah harus berupa angka.");

            } catch (IllegalArgumentException | AlatMusikException e) {
                tampilkanPesan(Alert.AlertType.WARNING, "Peringatan", e.getMessage());
            }
        });
        
        simpanButton.setOnAction(event -> {
            sistem.simpanDataKeFile();

            tampilkanPesan(Alert.AlertType.INFORMATION, "Simpan Data", "Data telah berhasil disimpan.");
        });

        Button bukaFormFXML = new Button("Buka Form Alat Musik");
        
        bukaFormFXML.setMaxWidth(Double.MAX_VALUE);
        
        bukaFormFXML.setStyle("-fx-background-color: #64748b;" + "-fx-text-fill: white;");
        bukaFormFXML.setOnAction(event -> {
            try {
                FXMLLoader loader = new FXMLLoader(
                        DashboardPage.class.getResource("/com/mycompany/smartmusical/view/FormAlatMusik.fxml"));
                
                Parent halaman = loader.load();
                
                FormAlatMusikController controller = loader.getController();
                
                controller.setSistem(sistem);
                
                Stage formStage = new Stage();
                
                formStage.setTitle("Form Tambah Alat Musik");
                formStage.initOwner(stage);
                formStage.setScene(new Scene(halaman));
                
                formStage.setOnHidden(e -> {                    
                    dataAlat.setAll(sistem.getDaftarAlatMusik());
                    perbaruiRingkasan.run();
                });
                formStage.show();
            
            } catch (Exception e) {
                tampilkanPesan(Alert.AlertType.ERROR, "Kesalahan", "Form tidak dapat dibuka: " + e.getMessage());
                e.printStackTrace();
            }
        });
        
        VBox formBox = new VBox(12, formTitle, bukaFormFXML, form, tambahButton, simpanButton);

        formBox.setPadding(new Insets(15));
        formBox.setPrefWidth(240);
        formBox.setStyle("-fx-background-color: #f4f6f9;");
        
        Button logoutButton = new Button("Logout");
        
        logoutButton.setOnMouseEntered(event -> {
            logoutButton.setStyle("-fx-background-color: #c0392b;" + "-fx-text-fill: white;");
        });
        
        logoutButton.setOnMouseExited(event -> {
            logoutButton.setStyle("");
        });

        logoutButton.setOnAction(event -> {
            sistem.simpanDataKeFile();
            stage.setTitle("SmartMusical - Login");
            stage.setScene(LoginPage.create(stage, sistem));
        });

        HBox topBar = new HBox(header, logoutButton);
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setPadding(new Insets(10));
        HBox.setHgrow(header, javafx.scene.layout.Priority.ALWAYS);
        
        BorderPane root = new BorderPane();
        root.setTop(topBar);
        root.setCenter(tabPane);
        root.setRight(formBox);
        root.setPadding(new Insets(10));
        root.setStyle("-fx-background-color: white;");

        return new Scene(root, 1050, 650);
    }

    private static void tampilkanPesan(
            Alert.AlertType jenis,
            String judul,
            String pesan) {

        Alert alert = new Alert(jenis);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }
}