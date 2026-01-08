package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import androidx.annotation.NonNull;
import com.oplus.aiunit.eraser.data.RequestParamConstant;
import com.oplus.aiunit.vision.g7l;
import java.util.HashMap;
import java.util.Objects;

/* compiled from: TrackEvent.java */
/* loaded from: classes11.dex */
public abstract class imm {

    /* renamed from: a  reason: collision with root package name */
    public final Context f5556a;
    public final ArrayMap<String, Object> b;
    public String c = "";

    public imm(@NonNull Context context) {
        esd esd;
        Objects.requireNonNull(context, "TrackEvent: context is null");
        this.f5556a = context;
        ArrayMap<String, Object> arrayMap = new ArrayMap<>();
        this.b = arrayMap;
        arrayMap.put("dataType", Integer.valueOf(b()));
        arrayMap.put("ssoid", kmh.f6385a.c("ssoid", "0"));
        g7l g7l = g7l.a.f4452a;
        if (g7l.f4451a == null) {
            g7l.a();
        }
        arrayMap.put("statSId", g7l.f4451a);
        String a2 = m01.a(context);
        if (TextUtils.isEmpty(a2)) {
            Log.w("OplusTrack-TrackEvent", "appId is empty");
        } else {
            c(a2);
        }
        HashMap hashMap = esd.c;
        synchronized (esd.class) {
            esd = (esd) esd.c.get(a2);
        }
        if (esd != null) {
            esd.b().getClass();
            arrayMap.put("headerFlag", 0);
            arrayMap.put(RequestParamConstant.PARAM_KEY_APP_VERSION, esd.b().b);
            arrayMap.put("appPackage", esd.b().f3398a);
            arrayMap.put("appName", esd.b().c);
            return;
        }
        arrayMap.put(RequestParamConstant.PARAM_KEY_APP_VERSION, m01.d(context));
        arrayMap.put("appPackage", m01.c(context));
        arrayMap.put("appName", m01.b(context));
    }

    public final void a(String str, String str2) {
        this.b.put(str, str2);
    }

    public abstract int b();

    public final void c(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.c = str;
            a("appIdStr", str);
            if (TextUtils.isDigitsOnly(this.c)) {
                this.b.put("appId", Integer.valueOf(Integer.parseInt(this.c)));
            }
        }
    }
}
