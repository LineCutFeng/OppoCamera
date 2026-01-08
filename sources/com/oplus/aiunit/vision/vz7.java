package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.oplus.ocs.camera.ipuapi.R$string;
import com.oplus.ocs.camera.ipusdk.IPULog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: FilterProcessResult.java */
/* loaded from: classes11.dex */
public final class vz7 extends lt1 {

    /* renamed from: a  reason: collision with root package name */
    public List<Bitmap> f11497a = null;
    public List<HashMap<String, Object>> b = null;

    public static void a(Context context, List list, boolean z) {
        Object obj;
        if (list != null && list.size() >= 1) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                HashMap hashMap = (HashMap) it.next();
                String str = (String) hashMap.get("drawing_item_filter_name");
                if (!TextUtils.isEmpty(str)) {
                    String[] split = str.split("\\.");
                    if (split.length >= 3) {
                        String str2 = split[2];
                        int i = R$string.camera_filter_none;
                        try {
                            i = context.getResources().getIdentifier(str2, "string", context.getPackageName());
                        } catch (Exception e) {
                            IPULog.e("FilterProcessResult", "getIdentifier, error", e);
                        }
                        if (i <= 0) {
                            i = R$string.camera_filter_none;
                        }
                        if (z) {
                            obj = Integer.valueOf(i);
                        } else {
                            obj = context.getString(i);
                        }
                        hashMap.put("drawing_item_filter_name", obj);
                    }
                }
            }
        }
    }

    public static void c(Context context, HashMap hashMap) {
        if (hashMap != null && hashMap.size() >= 1) {
            for (List list : hashMap.values()) {
                a(context, list, true);
            }
        }
    }

    public final void b(Context context, List list) {
        a(context, list, false);
        this.b = list;
    }

    public final void d(List<Bitmap> list) {
        this.f11497a = list;
    }
}
