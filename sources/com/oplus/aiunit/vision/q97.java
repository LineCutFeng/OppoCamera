package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import com.oplus.aiunit.vision.r97;
import com.oplus.aiunit.vision.rtb;
import com.oplus.aiunit.vision.zd6;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class q97 implements rtb.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r97.a f8875a;
    public final /* synthetic */ rtb b;
    public final /* synthetic */ Uri c;
    public final /* synthetic */ fue d;
    public final /* synthetic */ fue e;
    public final /* synthetic */ zd6.b f;
    public final /* synthetic */ Bitmap g;
    public final /* synthetic */ String h;

    public /* synthetic */ q97(r97.a aVar, rtb rtb, Uri uri, fue fue, fue fue2, zd6.b bVar, Bitmap bitmap, String str) {
        this.f8875a = aVar;
        this.b = rtb;
        this.c = uri;
        this.d = fue;
        this.e = fue2;
        this.f = bVar;
        this.g = bitmap;
        this.h = str;
    }

    @Override // com.oplus.aiunit.vision.rtb.c
    public final void i() {
        Uri uri = this.c;
        fue fue = this.d;
        fue fue2 = this.e;
        zd6.b bVar = this.f;
        Bitmap bitmap = this.g;
        r97.a aVar = this.f8875a;
        aVar.getClass();
        this.b.f9614a = null;
        r97.this.s.post(new Runnable(bitmap, uri, fue, fue2, bVar) { // from class: com.oplus.aiunit.vision.p97

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ zd6.b f8395a;
            public final /* synthetic */ Uri b;
            public final /* synthetic */ fue c;
            public final /* synthetic */ fue d;
            public final /* synthetic */ Bitmap e;

            {
                this.f8395a = r5;
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                zd6.b bVar2 = this.f8395a;
                if (bVar2 != null) {
                    bVar2.b(this.b, this.c, this.d, this.e);
                }
            }
        });
        e01.c().p0(this.h);
    }
}
