package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.net.Uri;
import com.oplus.aiunit.vision.zd6;

/* compiled from: EditorBaseState.java */
/* loaded from: classes10.dex */
public final class de6 implements zd6.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ zd6 f3226a;

    public de6(zd6 zd6) {
        this.f3226a = zd6;
    }

    @Override // com.oplus.aiunit.vision.zd6.b
    public final void a(int i) {
        sum.a("[savePicture] onSaveFileTip reason: ", i, "EditorBaseState", null);
        zd6 zd6 = this.f3226a;
        zd6.j.a(500);
        zd6.b.E.p = false;
        zd6.P(true);
        zd6.O(true);
        if (i != 0) {
            kg8.e("EditorBaseState", "[savePicture] onSaveFileTip, reason = " + i + ", this = " + this, null);
            zd6.f.post(new Runnable(i) { // from class: com.oplus.aiunit.vision.be6
                public final /* synthetic */ int b;

                {
                    this.b = r2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    r86 r86 = de6.this.f3226a.b;
                    if (r86 != null) {
                        r86.B(this.b);
                    }
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.zd6.b
    public final void b(Uri uri, fue fue, fue fue2, Bitmap bitmap) {
        this.f3226a.f.post(new Runnable(uri, fue, fue2, bitmap) { // from class: com.oplus.aiunit.vision.ce6
            public final /* synthetic */ Uri b;
            public final /* synthetic */ fue c;
            public final /* synthetic */ fue d;
            public final /* synthetic */ Bitmap e;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ljk ljk;
                g4j g4j;
                de6 de6 = de6.this;
                Uri uri2 = this.b;
                fue fue3 = this.c;
                fue fue4 = this.d;
                Bitmap bitmap2 = this.e;
                de6.getClass();
                g4j g4j2 = null;
                kg8.e("EditorBaseState", "[savePicture] onSaveFileComplete result: " + uri2.toString(), null);
                de6.f3226a.j.a(500);
                zd6 zd6 = de6.f3226a;
                zd6.j.f9614a = new mok(de6, 10);
                r86 r86 = zd6.b;
                if (r86 != null) {
                    r86.A(uri2, fue3, fue4, bitmap2);
                    boolean z = true;
                    if (de6.f3226a.b.v() || de6.f3226a.b.u()) {
                        de6.f3226a.b.F(1);
                        return;
                    }
                    zd6 zd62 = de6.f3226a;
                    if (zd62.i && (ljk = zd62.g) != null && ljk.z()) {
                        ljk ljk2 = zd62.g;
                        if ((ljk2 instanceof abl) || (ljk2 instanceof avh)) {
                            vn6 vn6 = ljk2.c;
                            tu2 tu2 = vn6.g;
                            if (tu2 != null) {
                                pzl pzl = tu2.b;
                                synchronized (pzl) {
                                    if (pzl.f8759a.isEmpty()) {
                                        g4j = null;
                                    } else {
                                        g4j = pzl.h(pzl.f8759a.get(0));
                                    }
                                }
                                if (g4j != null) {
                                    tu2.b(g4j.c);
                                    g4j2 = g4j;
                                }
                                if (!(g4j2 == null || g4j2.c == null)) {
                                    vn6.r(g4j2);
                                }
                            }
                            zd6 zd63 = ljk2.e;
                            if (zd63 != null) {
                                zd63.J(false);
                            }
                        }
                    }
                    zd62.b.F(0);
                    zd62.P(false);
                    zd62.O(false);
                    boolean z2 = zd62.i;
                    q8h q8h = zd62.d;
                    if (!z2 || q8h == null) {
                        z = false;
                    }
                    if (z && (q8h.a1().d() instanceof r86)) {
                        zd62.b.F.e(zd62);
                    }
                    zd62.b.F.h(zd62);
                }
            }
        });
    }

    @Override // com.oplus.aiunit.vision.zd6.b
    public final void c(boolean z) {
        kg8.d("EditorBaseState", "[savePicture] onSaved isSucceed: " + z);
    }

    @Override // com.oplus.aiunit.vision.zd6.b
    public final void onPrepared() {
        RectF rectF;
        zd6 zd6 = this.f3226a;
        zd6.b.E.p = true;
        zd6.P(false);
        zd6.O(false);
        cy8 cy8 = zd6.c.A;
        if (cy8 != null) {
            rectF = cy8.t();
        } else {
            rectF = null;
        }
        jkd jkd = new jkd(zd6.e, rectF, 0);
        zd6.j = jkd;
        jkd.e(0);
    }
}
