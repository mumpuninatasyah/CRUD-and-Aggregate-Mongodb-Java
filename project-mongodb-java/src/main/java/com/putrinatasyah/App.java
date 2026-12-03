package com.putrinatasyah;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import com.mongodb.client.model.Aggregates;
import com.mongodb.client.model.Projections;
import com.mongodb.client.model.Accumulators;
import com.mongodb.client.model.Sorts;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import org.bson.Document;

public class App {
    public static void main(String[] args) {
        String uri = "mongodb://localhost:27017";

        try (MongoClient mongoClient = MongoClients.create(uri)) {
            MongoDatabase database = mongoClient.getDatabase("game_store");
            MongoCollection<Document> collection = database.getCollection("transaksi");

            // Document document = new Document("id_transaction", "T022")
            //         .append("id_pengguna", "P020")
            //         .append("id_metode_pembayaran", "MP020")
            //         .append("status_pembayaran", "Lunas")
            //         .append("unit_price", 500000);

            //         collection.insertOne(document);
            // System.out.println("Data berhasil ditambahkan ke koleksi transaksi.");

            // for (Document doc : collection.find()) {
            //     System.out.println(doc.toJson());
            // }

            // Update a document
            // collection.updateOne(Filters.eq("id_transaction", "T022"), Updates.set("status_pembayaran", "Gagal"));
            // System.out.println("Data berhasil diperbarui di koleksi transaksi T022 jadi Gagal.");

            //Delete a document
            // collection.deleteOne(Filters.eq("id_transaction", "T022"));
            // System.out.println("Data T022 berhasil dihapus");

            //read
            // for (Document doc : collection.find(Filters.eq("id_transaction", "T021"))){
            //     System.out.println(doc.toJson());
            // }

            // for (String id_transaction : new String[]{"T001", "T002", "T003", "T004", "T005"}) {
            //     Document doc = collection.find(Filters.eq("id_transaction", id_transaction)).first();
            //     if (doc != null) {
            //         System.out.println(doc.toJson());
            //     } else {
            //         System.out.println("Data dengan id_transaction " + id_transaction + " tidak ditemukan.");
            //     }
            // }

            //agregate
            // for (Document d : collection.aggregate(Arrays.asList(
            //     Aggregates.match(Filters.eq("status_pembayaran", "Gagal"))
            // ))) {System.out.println(d.toJson());

            // }

            // collection.aggregate(Arrays.asList(
            //     Aggregates.group("$id_pengguna", Accumulators.sum("total_unit_price", "$unit_price")),
            //     Aggregates.project(Projections.fields(
            //         Projections.excludeId(),
            //         Projections.include("total_unit_price")
            //     ))
            // )).forEach(doc -> System.out.println(doc.toJson()));

            // List<Document> daftar = new ArrayList<>();

            // daftar.add(new Document("id_transaction", "T101").append("id_pengguna", "P010")
            //   .append("id_metode_pembayaran", "MP010").append("status_pembayaran", "Lunas").append("unit_price", 150000));
            // daftar.add(new Document("id_transaction", "T102").append("id_pengguna", "P010")
            //   .append("id_metode_pembayaran", "MP011").append("status_pembayaran", "Lunas").append("unit_price", 250000));
            // daftar.add(new Document("id_transaction", "T103").append("id_pengguna", "P011")
            //   .append("id_metode_pembayaran", "MP010").append("status_pembayaran", "Lunas").append("unit_price", 400000));
            // daftar.add(new Document("id_transaction", "T104").append("id_pengguna", "P012")
            //   .append("id_metode_pembayaran", "MP012").append("status_pembayaran", "Pending").append("unit_price", 75000));
            // daftar.add(new Document("id_transaction", "T105").append("id_pengguna", "P011")
            //   .append("id_metode_pembayaran", "MP011").append("status_pembayaran", "Lunas").append("unit_price", 300000));
            // daftar.add(new Document("id_transaction", "T106").append("id_pengguna", "P013")
            //   .append("id_metode_pembayaran", "MP010").append("status_pembayaran", "Gagal").append("unit_price", 120000));

            // collection.insertMany(daftar);
            // System.out.println(daftar.size() + " data berhasil ditambahkan.");

            for (Document d : collection.aggregate(Arrays.asList(
                 Aggregates.match(Filters.eq("status_pembayaran", "Lunas")),
                 Aggregates.group("$id_pengguna", Accumulators.sum("total", "$unit_price")),
                 Aggregates.sort(Sorts.descending("total")),
                 Aggregates.limit(3)
                
                ))) {
                    System.out.println(d.toJson());
                }



    }
} }
