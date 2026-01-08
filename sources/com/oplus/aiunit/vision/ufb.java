package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.atlas.statistic.StatisticUploadManager;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.HashMap;
import java.util.Map;

/* compiled from: KibanaWrapper.java */
/* loaded from: classes11.dex */
public final class ufb implements ana {

    /* renamed from: a  reason: collision with root package name */
    public String f10788a = "";

    @Override // com.oplus.aiunit.vision.ana
    public final void a(Context context, HashMap hashMap) {
        String str = (String) hashMap.get(MapBundleKey.MapObjKey.OBJ_URL);
        if (TextUtils.isEmpty(str)) {
            dve.b("kibana url is null");
            return;
        }
        String str2 = (String) hashMap.get("country_code");
        this.f10788a = str2;
        str2.getClass();
        String str3 = "CN";
        if (!str2.equals(str3)) {
            str3 = "IN";
            if (!str2.equals(str3)) {
                str3 = "SG";
            }
        }
        Log.e("lxx", "initStatistic===" + str);
        StatisticUploadManager.getInstance().init(context.getApplicationContext(), "20151", new tfb(context));
        StatisticUploadManager.getInstance().addUploadUrl(str3.concat("2015198"), str);
        StatisticUploadManager.getInstance().setMaxNum(1);
        StatisticUploadManager.getInstance().setUploadSize(1);
        StatisticUploadManager.getInstance().showLog(false);
    }

    @Override // com.oplus.aiunit.vision.ana
    public final void b(Context context, String str, Map<String, String> map) {
        String str2;
        if (TextUtils.isEmpty(this.f10788a)) {
            str2 = "CN2015198";
        } else if (TextUtils.equals(this.f10788a, "CN") || TextUtils.equals(this.f10788a, "IN")) {
            str2 = vdo.a(new StringBuilder(), this.f10788a, "2015198");
        } else {
            str2 = "SG2015198";
        }
        StatisticUploadManager.getInstance().addEvent(context, "2015198", "PaySDK", "PaySDK", "SDK", str, this.f10788a, str2, map);
    }
}
