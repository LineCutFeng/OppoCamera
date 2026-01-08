package com.oplus.aiunit.vision;

import android.util.Log;
import com.atlas.statistic.uploader.StatisticUpLoadListener;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* compiled from: KibanaUploaderImpl.java */
/* loaded from: classes11.dex */
public final class sfb implements Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ StatisticUpLoadListener f9901a;

    public sfb(StatisticUpLoadListener statisticUpLoadListener) {
        this.f9901a = statisticUpLoadListener;
    }

    @Override // okhttp3.Callback
    public final void onFailure(Call call, IOException iOException) {
        Log.e("StatisticUploaderImpl", "onFailure: " + iOException.getMessage());
        StatisticUpLoadListener statisticUpLoadListener = this.f9901a;
        if (statisticUpLoadListener != null) {
            statisticUpLoadListener.upLoadFail(-1000, iOException.getLocalizedMessage());
        }
    }

    @Override // okhttp3.Callback
    public final void onResponse(Call call, Response response) {
        Log.e("StatisticUploaderImpl", "onResponse: " + response.body().string());
        boolean isSuccessful = response.isSuccessful();
        StatisticUpLoadListener statisticUpLoadListener = this.f9901a;
        if (!isSuccessful || response.code() != 200) {
            if (statisticUpLoadListener != null) {
                statisticUpLoadListener.upLoadFail(-1000, response.message());
            }
        } else if (statisticUpLoadListener != null) {
            statisticUpLoadListener.upLoadSuccess();
        }
    }
}
