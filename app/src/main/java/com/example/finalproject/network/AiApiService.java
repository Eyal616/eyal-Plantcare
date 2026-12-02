package com.example.finalproject.network;

import okhttp3.MultipartBody;
import retrofit2.Call;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;

public interface AiApiService {
    @Multipart
    @POST("api/plant/diagnose")
    Call<AiResponse> analyzePlantImage(
            @Part MultipartBody.Part image
    );
}
