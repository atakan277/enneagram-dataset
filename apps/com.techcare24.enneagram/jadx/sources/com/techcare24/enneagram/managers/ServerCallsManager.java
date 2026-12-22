package com.techcare24.enneagram.managers;

import android.util.Log;
import com.techcare24.enneagram.interfaces.CheckInternetConnectionCompletion;
import com.techcare24.enneagram.interfaces.GetSheetDataCompletion;
import com.techcare24.enneagram.retrofit.RetrofitClientInstance;
import com.techcare24.enneagram.retrofit.services.GetSheetDataService;
import com.techcare24.enneagram.utils.Keys;
import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes2.dex */
public class ServerCallsManager {
    public static void checkInternetConnection(final CheckInternetConnectionCompletion completion) {
        getSheetDataBySheetName(Keys.QUESTIONS, new GetSheetDataCompletion() { // from class: com.techcare24.enneagram.managers.ServerCallsManager$$ExternalSyntheticLambda0
            @Override // com.techcare24.enneagram.interfaces.GetSheetDataCompletion
            public final void onComplete(int i, String str) {
                ServerCallsManager.lambda$checkInternetConnection$0(completion, i, str);
            }
        });
    }

    static /* synthetic */ void lambda$checkInternetConnection$0(CheckInternetConnectionCompletion checkInternetConnectionCompletion, int i, String str) {
        if (i == 0) {
            checkInternetConnectionCompletion.onComplete(false);
        } else {
            checkInternetConnectionCompletion.onComplete(true);
        }
    }

    public static void getSheetDataBySheetName(String sheetName, final GetSheetDataCompletion completion) {
        Call<ResponseBody> data = ((GetSheetDataService) RetrofitClientInstance.getRetrofitInstance().create(GetSheetDataService.class)).getData(sheetName);
        Log.d("ServerCallsManager", data.request().url().toString());
        data.enqueue(new Callback<ResponseBody>() { // from class: com.techcare24.enneagram.managers.ServerCallsManager.1
            @Override // retrofit2.Callback
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                if (response.code() == 400) {
                    completion.onComplete(1, "");
                    return;
                }
                if (response.body() == null) {
                    completion.onComplete(3, "");
                    return;
                }
                try {
                    completion.onComplete(0, response.body().string());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                completion.onComplete(2, "");
            }
        });
    }
}
