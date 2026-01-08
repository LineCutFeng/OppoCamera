package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;

/* compiled from: EnhanceTextEffectSheet.java */
/* loaded from: classes10.dex */
public final class k97 extends nw1 {
    public Handler s;
    public Bitmap t;
    public boolean u = false;
    public boolean v = false;
    public yvl w;

    /* compiled from: EnhanceTextEffectSheet.java */
    /* loaded from: classes10.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            k97 k97 = k97.this;
            k97.v = true;
            if (k97.e.j.b()) {
                k97.f0(k97.w);
                k97.e.j.a(500);
            }
        }
    }

    /* compiled from: EnhanceTextEffectSheet.java */
    /* loaded from: classes10.dex */
    public class b implements c {
        public b() {
        }
    }

    /* compiled from: EnhanceTextEffectSheet.java */
    /* loaded from: classes10.dex */
    public interface c {
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void A(q8h q8h, PhotoEditorView photoEditorView, zd6 zd6, vn6 vn6) {
        super.A(q8h, photoEditorView, zd6, vn6);
        this.r = new com.oplus.gallery.business_lib.supertext.a(q8h.v0());
        this.s = new Handler(Looper.getMainLooper());
        b0(new vs4(this, 4));
        ((jh6) this.e.h).F = new b();
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void D() {
        Bitmap bitmap;
        synchronized (this) {
            this.u = true;
        }
        c0();
        pil a0 = a0();
        if (a0 != null && (bitmap = a0.d.f2823a) != null) {
            this.c.b.e = new yyl(bitmap);
            super.D();
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void S() {
        super.S();
        yvl yvl = this.w;
        if (yvl != null && this.v) {
            f0(yvl);
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final int T(zd6.b bVar) {
        Bitmap bitmap;
        pil a0 = a0();
        if (a0 == null) {
            return 5;
        }
        cjl cjl = a0.d;
        if (cjl.f2823a == null || cjl.d == null) {
            return 5;
        }
        if (this.w != null) {
            synchronized (this) {
                bitmap = f0(this.w);
            }
        } else {
            bitmap = null;
        }
        if (bitmap == null) {
            this.j = false;
            if (bVar != null) {
                bVar.a(7);
            }
            gh6 gh6 = (gh6) this.e;
            gh6.P(true);
            gh6.O(true);
            return 7;
        }
        a0.d.e = this.w.c;
        yyl yyl = new yyl(bitmap);
        pil pil = new pil(a0.c());
        pil.d.f2823a = bitmap;
        this.c.b.f11340a = pil;
        if (bVar != null) {
            bVar.onPrepared();
        }
        kg8.e("EnhanceTextEffectSheet", "summitSaveTask, texture = " + yyl, null);
        this.f.b(new rcj(yyl), new m97(this, bVar));
        return 0;
    }

    public final void e0() {
        this.s.post(new ct(this, 9));
    }

    public final Bitmap f0(yvl yvl) {
        if (yvl == null) {
            e0();
            return null;
        }
        Bitmap bitmap = this.t;
        int i = yvl.c;
        if (i != 0) {
            com.oplus.gallery.business_lib.supertext.a aVar = this.r;
            if (aVar == null) {
                e0();
                return null;
            }
            bitmap = aVar.c(i, bitmap);
            if (bitmap == null) {
                e0();
                return null;
            }
        }
        Bitmap d0 = nw1.d0(bitmap);
        if (d0 == null) {
            return null;
        }
        c0();
        yyl yyl = new yyl(d0);
        this.d.d0(yyl);
        this.c.b.f = yyl;
        return d0;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final boolean z() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void s(re8.c cVar) {
    }
}
