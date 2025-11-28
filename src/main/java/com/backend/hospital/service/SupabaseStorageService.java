package com.backend.hospital.service;

import okhttp3.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;

@Service
public class SupabaseStorageService {

    @Value("${supabase.url:https://your-project.supabase.co}")
    private String supabaseUrl;

    @Value("${supabase.key:your-anon-key}")
    private String supabaseKey;

    @Value("${supabase.bucket:medicines-images}")
    private String bucketName;

    private final OkHttpClient client = new OkHttpClient();

    public String uploadImage(MultipartFile file) {
        try {
            String originalFilename = file.getOriginalFilename();
            String extension = "";
            if (originalFilename != null && originalFilename.contains(".")) {
                extension = originalFilename.substring(originalFilename.lastIndexOf('.'));
            }
            String filename = UUID.randomUUID().toString() + extension;

            RequestBody requestBody = RequestBody.create(
                    file.getBytes(),
                    MediaType.parse(file.getContentType())
            );

            String uploadUrl = supabaseUrl + "/storage/v1/object/" + bucketName + "/" + filename;

            Request request = new Request.Builder()
                    .url(uploadUrl)
                    .addHeader("Authorization", "Bearer " + supabaseKey)
                    .addHeader("Content-Type", file.getContentType())
                    .post(requestBody)
                    .build();

            try (Response response = client.newCall(request).execute()) {
                if (!response.isSuccessful()) {
                    throw new RuntimeException("Error al subir archivo a Supabase: " + response.message());
                }

                String publicUrl = supabaseUrl + "/storage/v1/object/public/" + bucketName + "/" + filename;
                return publicUrl;
            }
        } catch (IOException e) {
            throw new RuntimeException("Error al procesar el archivo", e);
        }
    }
}
