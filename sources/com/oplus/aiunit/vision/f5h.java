package com.oplus.aiunit.vision;

import android.graphics.Rect;
import com.oplus.gallery.business_lib.model.data.memories.userprofile.UserProfileSettings;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PickedDayNodeDecoration.kt */
/* loaded from: classes10.dex */
public final class f5h extends is1 {
    public UserProfileSettings.b i;
    public int j;
    public float k = 1.0f;
    public float l = 1.0f;
    public final Rect m = new Rect();
    public final vni n = new vni();

    public f5h(int i) {
        super(i);
    }

    public final Rect a(Rect rect) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(rect, "nodeRect");
        boolean z = this.g;
        vni vni = this.n;
        if (z) {
            i2 = vni.f11349a;
            i = vni.c + i2;
        } else {
            i = rect.width() - vni.f11349a;
            i2 = i - vni.c;
        }
        int i3 = ((rect.bottom - this.b.k) - rect.top) - vni.b;
        Rect rect2 = this.m;
        rect2.set(i2, i3 - vni.d, i, i3);
        return rect2;
    }
}
