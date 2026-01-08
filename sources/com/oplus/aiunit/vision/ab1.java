package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import com.oplus.aiunit.vision.r65;
import com.oplus.gallery.framework.datatmp.R$array;

/* compiled from: AttachDateTimeVi.java */
/* loaded from: classes9.dex */
public final class ab1 {

    /* renamed from: a  reason: collision with root package name */
    public static r65.a f1846a;
    public static r65.a b;
    public static r65.a c;

    public ab1(Context context) {
        Resources resources = context.getResources();
        if (f1846a == null) {
            f1846a = new r65.a(R$array.model_vi_day, resources);
        }
        if (b == null) {
            b = new r65.a(R$array.model_vi_month, resources);
        }
        if (c == null) {
            c = new r65.a(R$array.model_vi_year, resources);
        }
    }
}
