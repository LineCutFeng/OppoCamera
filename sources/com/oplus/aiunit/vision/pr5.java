package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.vn6;

/* compiled from: DoodleSheet.java */
/* loaded from: classes10.dex */
public final class pr5 extends vn6.f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ig6 f8624a;

    public pr5(ig6 ig6) {
        this.f8624a = ig6;
    }

    @Override // com.oplus.aiunit.vision.vn6.f, com.oplus.aiunit.vision.vn6.e
    public final void c(yyl yyl) {
        this.f8624a.z0("onTextureUploaded", null);
    }

    @Override // com.oplus.aiunit.vision.vn6.f, com.oplus.aiunit.vision.vn6.d
    public final void d(yyl yyl) {
        Bitmap bitmap = yyl.d;
        if (bitmap != null) {
            ig6 ig6 = this.f8624a;
            ig6.P.post(new lgo(5, ig6, bitmap));
        }
    }
}
