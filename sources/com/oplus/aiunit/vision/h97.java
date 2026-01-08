package com.oplus.aiunit.vision;

import android.graphics.Bitmap;

/* compiled from: EnhanceTextCorrectSheet.java */
/* loaded from: classes10.dex */
public final class h97 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Bitmap f4977a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ i97 c;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public h97(i97 i97, Bitmap bitmap, boolean z) {
        this.c = i97;
        this.f4977a = bitmap;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap = this.f4977a;
        i97 i97 = this.c;
        if (bitmap != null) {
            i97.c.c0();
            i97.c.c.b.f = i97.f5398a;
        }
        i97.c.q(i97.b, this.b);
    }
}
