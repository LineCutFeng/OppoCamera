package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.na1;
import com.oplus.aiunit.vision.zd6;

/* compiled from: EditorPhotoDataAdapter.java */
/* loaded from: classes10.dex */
public final class xn6 implements na1.c<Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ zd6.b f12196a;
    public final /* synthetic */ vn6 b;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public xn6(vn6 vn6, zd6.b bVar) {
        this.b = vn6;
        this.f12196a = bVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.na1.c
    public final void a(Bitmap bitmap) {
        this.b.c();
        zd6.b bVar = this.f12196a;
        if (bVar != null) {
            bVar.c(true);
        }
    }
}
