package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.ocs.ipu.watermark.R$string;
import com.oplus.aiunit.vision.tdj;
import java.util.List;

/* compiled from: TaiWanInterceptor.java */
/* loaded from: classes11.dex */
public final class ksl implements w7b<ix2, String> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f6455a;
    public final yl4 b;

    public ksl(Context context, gho gho) {
        yl4 yl4;
        this.f6455a = context;
        if (gho == null) {
            yl4 = null;
        } else {
            yl4 = (yl4) gho.b;
        }
        this.b = yl4;
    }

    @Override // com.oplus.aiunit.vision.w7b
    public final String a(tdj.b bVar) {
        boolean z;
        String str;
        StringBuilder sb;
        String a2;
        T t = bVar.c;
        ix2 ix2 = (ix2) t;
        Context context = this.f6455a;
        String string = context.getResources().getString(R$string.camera_china);
        String string2 = context.getResources().getString(R$string.camera_taiwan);
        if (ix2 != null && ("TW".equals(ix2.h) || ((!TextUtils.isEmpty(ix2.g) && ix2.g.contains(string2)) || ((!TextUtils.isEmpty(ix2.f) && ix2.f.contains(string2)) || (!TextUtils.isEmpty(ix2.f) && ix2.f.contains("Taiwan")))))) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return (String) bVar.a((ix2) t);
        }
        if (gzb.e) {
            if (b(ix2.e)) {
                a2 = ix2.e;
            } else if (b(ix2.f)) {
                a2 = ix2.f;
            } else if (b(ix2.d)) {
                a2 = ix2.d;
            } else if (b(ix2.e)) {
                a2 = ix2.d;
            } else {
                a2 = "";
            }
            if (TextUtils.isEmpty(a2)) {
                if (!TextUtils.isEmpty(ix2.f)) {
                    return ix2.f;
                }
                if (!TextUtils.isEmpty(ix2.e)) {
                    return ix2.e;
                }
                if (!TextUtils.isEmpty(ix2.d)) {
                    return ix2.d;
                }
                return "";
            }
        } else {
            boolean b = gzb.b(context.getApplicationContext());
            if (b) {
                str = "，";
            } else {
                str = ", ";
            }
            if (b) {
                if (TextUtils.isEmpty(ix2.e)) {
                    sb = zm7.b(string, string2);
                } else {
                    sb = wdo.a(string);
                    sb.append(ix2.e);
                }
                return sb.toString();
            } else if (TextUtils.isEmpty(ix2.e)) {
                a2 = fq.a(string2, str, string);
            } else {
                a2 = o58.a(new StringBuilder(), ix2.e, str, string);
            }
        }
        return a2;
    }

    public final boolean b(String str) {
        boolean z;
        yl4 yl4 = this.b;
        if (yl4 == null) {
            return false;
        }
        List<String> c = yl4.c();
        if (c == null || c.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!z && !TextUtils.isEmpty(str)) {
            for (String str2 : c) {
                if (str.endsWith(str2)) {
                    return true;
                }
            }
        }
        return false;
    }
}
