package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.atlas.statistic.uploader.IStatisticUpLoader;
import com.atlas.statistic.uploader.StatisticUpLoadListener;
import com.oplus.aiunit.aikit.base.http.HttpConstant.HttpConstant;
import com.oplus.aiunit.vision.s21;
import java.util.List;
import java.util.concurrent.TimeUnit;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;

/* compiled from: KibanaUploaderImpl.java */
/* loaded from: classes11.dex */
public final class tfb implements IStatisticUpLoader {

    /* renamed from: a  reason: collision with root package name */
    public static OkHttpClient f10326a;

    public tfb(Context context) {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder writeTimeout = builder.connectTimeout(10, timeUnit).readTimeout(30, timeUnit).writeTimeout(30, timeUnit);
        writeTimeout.addInterceptor(new ou9(context));
        f10326a = writeTimeout.build();
    }

    @Override // com.atlas.statistic.uploader.IStatisticUpLoader
    public final void upLoad(int i, String str, List<String> list, StatisticUpLoadListener statisticUpLoadListener) {
        if (list != null && !list.isEmpty()) {
            StringBuilder a2 = wdo.a("{\"data\":[");
            if (list.size() > 0) {
                for (String str2 : list) {
                    a2.append((Object) str2);
                    a2.append(",");
                }
                a2.setCharAt(a2.length() - 1, ']');
                a2.append("}");
            } else {
                a2.append("]}");
            }
            String sb = a2.toString();
            if (!TextUtils.isEmpty(sb)) {
                MediaType parse = MediaType.parse(HttpConstant.JSON_MEDIA_TYPE);
                Log.e("StatisticUploaderImpl", "url:" + str + "---content:" + list);
                Request.Builder builder = new Request.Builder();
                builder.post(RequestBody.create(parse, sb));
                builder.url(str);
                s21.b.f9729a.c.execute(new geo(2, this, statisticUpLoadListener, builder));
            } else if (statisticUpLoadListener != null) {
                statisticUpLoadListener.upLoadFail(-1, "数据为空");
            }
        } else if (statisticUpLoadListener != null) {
            statisticUpLoadListener.upLoadFail(-1, "数据为空");
        }
    }
}
