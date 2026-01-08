package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.ocs.ipu.watermark.R$array;
import com.ocs.ipu.watermark.R$string;
import com.oplus.aiunit.vision.tdj;

/* compiled from: MacaoInterceptor.java */
/* loaded from: classes11.dex */
public final class n2c implements w7b<ix2, String> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f7415a;

    public n2c(Context context) {
        this.f7415a = context;
    }

    @Override // com.oplus.aiunit.vision.w7b
    public final String a(tdj.b bVar) {
        int i;
        T t = bVar.c;
        ix2 ix2 = (ix2) t;
        Context context = this.f7415a;
        boolean z = false;
        if (ix2 != null) {
            if (!"MO".equals(ix2.h)) {
                Resources resources = context.getResources();
                String string = resources.getString(R$string.camera_macao);
                if ((TextUtils.isEmpty(ix2.g) || !ix2.g.contains(string)) && (TextUtils.isEmpty(ix2.f) || !ix2.f.contains(string))) {
                    String[] stringArray = resources.getStringArray(R$array.location_mo);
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
            i = R$string.camera_macao;
        } else {
            i = R$string.camera_macao_shown;
        }
        return resources2.getString(i);
    }
}
