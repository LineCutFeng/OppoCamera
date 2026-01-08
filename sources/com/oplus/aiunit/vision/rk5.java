package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.anim.parser.moshi.JsonReader;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DiskCacheAdapter.java */
/* loaded from: classes5.dex */
public final class rk5 implements ok5, nan {

    /* renamed from: a  reason: collision with root package name */
    public static final rk5 f9518a = new rk5();

    public static final int d(View view, int i) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return view.getContext().getResources().getDimensionPixelSize(i);
    }

    public static float[] e(int i, int i2, List list) {
        if (i < 0 || i2 < 0 || i + i2 > list.size()) {
            return new float[0];
        }
        float[] fArr = new float[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            fArr[i3] = ((Float) list.get(i + i3)).floatValue();
        }
        return fArr;
    }

    @Override // com.oplus.aiunit.vision.nan
    public Object b(JsonReader jsonReader, float f) {
        return Integer.valueOf(Math.round(ceb.d(jsonReader) * f));
    }

    @Override // com.oplus.aiunit.vision.ok5
    public File c(heb heb) {
        return null;
    }

    @Override // com.oplus.aiunit.vision.ok5
    public void a(heb heb, n35 n35) {
    }
}
