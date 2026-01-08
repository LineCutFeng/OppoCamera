package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.ocs.ipu.watermark.R$array;
import com.ocs.ipu.watermark.R$string;
import com.oplus.aiunit.vision.tdj;

/* compiled from: HongKongInterceptor.java */
/* loaded from: classes11.dex */
public final class sz9 implements w7b<ix2, String> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f10155a;

    public sz9(Context context) {
        this.f10155a = context;
    }

    @Override // com.oplus.aiunit.vision.w7b
    public final String a(tdj.b bVar) {
        int i;
        T t = bVar.c;
        ix2 ix2 = (ix2) t;
        Context context = this.f10155a;
        boolean z = false;
        if (ix2 != null) {
            if (!"HK".equals(ix2.h)) {
                Resources resources = context.getResources();
                String string = resources.getString(R$string.camera_hongkong);
                if ((TextUtils.isEmpty(ix2.g) || !ix2.g.contains(string)) && (TextUtils.isEmpty(ix2.f) || !ix2.f.contains(string))) {
                    String[] stringArray = resources.getStringArray(R$array.location_hk);
                    for (String str : stringArray) {
                        if ((TextUtils.isEmpty(ix2.g) || !ix2.g.contains(str)) && (TextUtils.isEmpty(ix2.f) || !ix2.f.contains(str))) {
                        }
                    }
                }
            }
            z = true;
            break;
        }
        if (!z) {
            return (String) bVar.a((ix2) t);
        }
        Resources resources2 = context.getResources();
        if (gzb.e) {
            i = R$string.camera_hongkong;
        } else {
            i = R$string.camera_hongkong_shown;
        }
        return resources2.getString(i);
    }
}
