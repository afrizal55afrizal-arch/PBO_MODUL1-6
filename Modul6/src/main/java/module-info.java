package com.example.demo_modul6;

// Library utama JavaFX
import javafx.application.Application;

// Digunakan untuk menyimpan data yang terhubung ke TableView
import javafx.collections.*;

// Mengatur posisi dan jarak komponen
import javafx.geometry.*;

// Scene = isi dari window
import javafx.scene.Scene;

// Komponen GUI seperti Button, Label, TextField, TableView
import javafx.scene.control.*;

// Menghubungkan atribut object ke kolom tabel
import javafx.scene.control.cell.PropertyValueFactory;

// Layout JavaFX
import javafx.scene.layout.*;

// Window utama JavaFX
import javafx.stage.Stage;

// Class utama aplikasi
public class MainApp extends Application {

    // Menyimpan seluruh data Building
    // ObservableList akan otomatis meng-update TableView
    private ObservableList<Building> data =
            FXCollections.observableArrayList();

    // Label untuk menampilkan jumlah gedung
    private Label totalLabel =
            new Label("Total Building : 0");

    // Method pertama yang dijalankan JavaFX
    @Override
    public void start(Stage stage) {

        // Judul aplikasi
        Label title =
                new Label("BUILDING MANAGEMENT SYSTEM");

        // Mengatur ukuran, ketebalan dan warna tulisan
        title.setStyle(
                "-fx-font-size:24px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-text-fill:darkblue;"
        );

        // TextField input nama gedung
        TextField tfNama = new TextField();

        // TextField input alamat
        TextField tfAlamat = new TextField();

        // TextField input jumlah lantai
        TextField tfLantai = new TextField();

        // ComboBox status gedung
        ComboBox<String> cbStatus =
                new ComboBox<>();

        // Isi pilihan status
        cbStatus.getItems().addAll(
                "Active",
                "Inactive",
                "Maintenance"
        );

        // ComboBox tipe gedung
        ComboBox<String> cbTipe =
                new ComboBox<>();

        // Isi pilihan tipe
        cbTipe.getItems().addAll(
                "Hospital",
                "School",
                "Office"
        );

        // Label tambahan khusus hospital
        Label extraLabel =
                new Label("Number of Beds");

        // Input jumlah tempat tidur
        TextField extraField =
                new TextField();

        // Awalnya disembunyikan
        extraLabel.setVisible(false);
        extraField.setVisible(false);

        // Event saat tipe gedung dipilih
        cbTipe.setOnAction(e -> {

            // Mengambil nilai ComboBox
            String tipe = cbTipe.getValue();

            // Jika hospital tampilkan field bed
            if(tipe != null &&
                    tipe.equals("Hospital")) {

                extraLabel.setVisible(true);
                extraField.setVisible(true);

            } else {

                // Selain hospital disembunyikan
                extraLabel.setVisible(false);
                extraField.setVisible(false);
            }
        });

        // Membuat form menggunakan GridPane
        GridPane form = new GridPane();

        // Jarak horizontal
        form.setHgap(10);

        // Jarak vertikal
        form.setVgap(10);

        // Menambahkan komponen ke form

        form.add(new Label("Building Name"),0,0);
        form.add(tfNama,1,0);

        form.add(new Label("Address"),0,1);
        form.add(tfAlamat,1,1);

        form.add(new Label("Floors"),0,2);
        form.add(tfLantai,1,2);

        form.add(new Label("Status"),0,3);
        form.add(cbStatus,1,3);

        form.add(new Label("Type"),0,4);
        form.add(cbTipe,1,4);

        form.add(extraLabel,0,5);
        form.add(extraField,1,5);

        // Membuat tabel
        TableView<Building> table =
                new TableView<>();

        // Kolom nama
        TableColumn<Building,String> colNama =
                new TableColumn<>("Name");

        colNama.setCellValueFactory(
                new PropertyValueFactory<>("nama"));

        // Kolom alamat
        TableColumn<Building,String> colAlamat =
                new TableColumn<>("Address");

        colAlamat.setCellValueFactory(
                new PropertyValueFactory<>("alamat"));

        // Kolom lantai
        TableColumn<Building,Integer> colLantai =
                new TableColumn<>("Floors");

        colLantai.setCellValueFactory(
                new PropertyValueFactory<>("lantai"));

        // Kolom status
        TableColumn<Building,String> colStatus =
                new TableColumn<>("Status");

        colStatus.setCellValueFactory(
                new PropertyValueFactory<>("status"));

        // Kolom tipe
        TableColumn<Building,String> colTipe =
                new TableColumn<>("Type");

        colTipe.setCellValueFactory(
                new PropertyValueFactory<>("tipe"));

        // Menambahkan seluruh kolom ke tabel
        table.getColumns().addAll(
                colNama,
                colAlamat,
                colLantai,
                colStatus,
                colTipe
        );

        // Menghubungkan tabel dengan ObservableList
        table.setItems(data);

        // Tombol tambah data
        Button btnAdd =
                new Button("Add Building");

        // Tombol hapus data
        Button btnDelete =
                new Button("Delete Selected");

        // Tombol reset form
        Button btnReset =
                new Button("Reset Form");

        // Event tombol Add
        btnAdd.setOnAction(e -> {

            try {

                // Validasi field kosong
                if(tfNama.getText().isEmpty()
                        || tfAlamat.getText().isEmpty()
                        || tfLantai.getText().isEmpty()
                        || cbStatus.getValue() == null
                        || cbTipe.getValue() == null) {

                    showAlert(
                            "Please fill all fields!");

                    return;
                }

                // Mengubah input lantai menjadi integer
                int lantai =
                        Integer.parseInt(
                                tfLantai.getText());

                // Validasi jumlah lantai
                if(lantai <= 0){

                    showAlert(
                            "Floor must be greater than 0");

                    return;
                }

                // Membuat object Building baru
                Building building =
                        new Building(
                                tfNama.getText(),
                                tfAlamat.getText(),
                                lantai,
                                cbStatus.getValue(),
                                cbTipe.getValue()
                        );

                // Menambahkan object ke list
                data.add(building);

                // Update total gedung
                updateTotal();

                // Mengosongkan form
                tfNama.clear();
                tfAlamat.clear();
                tfLantai.clear();

                cbStatus.setValue(null);
                cbTipe.setValue(null);

            } catch(Exception ex) {

                // Jika input lantai bukan angka
                showAlert(
                        "Floor must be numeric!");
            }
        });

        // Event tombol delete
        btnDelete.setOnAction(e -> {

            // Mengambil data yang dipilih user
            Building selected =
                    table.getSelectionModel()
                            .getSelectedItem();

            // Jika ada yang dipilih
            if(selected != null){

                // Hapus dari list
                data.remove(selected);

                // Update total gedung
                updateTotal();
            }
        });

        // Event tombol reset
        btnReset.setOnAction(e -> {

            // Mengosongkan semua input
            tfNama.clear();
            tfAlamat.clear();
            tfLantai.clear();

            cbStatus.setValue(null);
            cbTipe.setValue(null);
        });

        // Menyusun tombol secara horizontal
        HBox buttonBox =
                new HBox(
                        10,
                        btnAdd,
                        btnDelete,
                        btnReset
                );

        // Layout utama aplikasi
        VBox root =
                new VBox(
                        20,
                        title,
                        form,
                        buttonBox,
                        totalLabel,
                        table
                );

        // Memberi padding
        root.setPadding(
                new Insets(20));

        // Membuat scene
        Scene scene =
                new Scene(
                        root,
                        900,
                        650
                );

        // Judul window
        stage.setTitle(
                "Building Management System");

        // Menampilkan scene ke stage
        stage.setScene(scene);

        // Menampilkan window
        stage.show();
    }

    // Method untuk update jumlah gedung
    private void updateTotal(){

        totalLabel.setText(
                "Total Building : "
                        + data.size());
    }

    // Method untuk menampilkan popup warning
    private void showAlert(String message){

        Alert alert =
                new Alert(
                        Alert.AlertType.WARNING);

        alert.setHeaderText(null);

        alert.setContentText(message);

        alert.showAndWait();
    }

    // Method utama program
    public static void main(String[] args) {

        launch(args);
    }
}