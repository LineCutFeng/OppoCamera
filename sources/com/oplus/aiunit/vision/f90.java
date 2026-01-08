package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.os.Bundle;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class f90 implements z2a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h90 f4042a;

    public /* synthetic */ f90(h90 h90) {
        this.f4042a = h90;
    }

    @Override // com.oplus.aiunit.vision.z2a
    public final void a(int i) {
        boolean z;
        h90 h90 = this.f4042a;
        h90.getClass();
        Bitmap bitmap = null;
        kg8.e("AiRepairSheet", "finish, alertType = " + i, null);
        vn0<Bundle> vn0 = h90.r;
        y2a y2a = vn0.c;
        if (y2a != null) {
            y2a.dismiss();
        }
        vn0.c = null;
        if (i == 200) {
            g4j k = h90.c.k();
            if (k != null) {
                bitmap = k.c;
            }
            if (bitmap != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                h90.f0();
                return;
            }
            g90 g90 = new g90(h90);
            h90.B = g90;
            h90.c.a(g90);
            return;
        }
        h90.e.n(null);
    }
}
