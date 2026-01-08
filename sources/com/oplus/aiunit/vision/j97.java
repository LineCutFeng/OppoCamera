package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;

/* compiled from: EnhanceTextCorrectSheet.java */
/* loaded from: classes10.dex */
public final class j97 extends nw1 {
    public a s;

    /* compiled from: EnhanceTextCorrectSheet.java */
    /* loaded from: classes10.dex */
    public static class a extends Handler {

        /* renamed from: a  reason: collision with root package name */
        public Runnable f5810a;

        public a() {
            super(Looper.myLooper());
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Runnable runnable;
            if (message.what == 1 && (runnable = this.f5810a) != null) {
                runnable.run();
                this.f5810a = null;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void A(q8h q8h, PhotoEditorView photoEditorView, zd6 zd6, vn6 vn6) {
        super.A(q8h, photoEditorView, zd6, vn6);
        this.r = new com.oplus.gallery.business_lib.supertext.a(q8h.v0());
        this.s = new a();
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void D() {
        c0();
        super.D();
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void G() {
        super.G();
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final int L(zd6.b bVar) {
        return super.L(bVar);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void S() {
        super.S();
        pil a0 = a0();
        if (a0 != null) {
            this.d.d0(new yyl(a0.d.d));
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final int T(zd6.b bVar) {
        Bitmap bitmap;
        com.oplus.gallery.business_lib.supertext.a aVar;
        Message obtain = Message.obtain();
        obtain.what = 1;
        this.s.sendMessageDelayed(obtain, 500);
        pil a0 = a0();
        if (a0 == null || (aVar = this.r) == null) {
            kg8.K("EnhanceTextCorrectSheet", "doCorrect, imagePack or engine is null", null);
            bitmap = null;
        } else {
            cjl cjl = a0.d;
            bitmap = aVar.a(cjl.d, a0.d());
            if (xvl.a(cjl.e).c != 0) {
                bitmap = this.r.c(cjl.e, bitmap);
            }
        }
        Bitmap d0 = nw1.d0(bitmap);
        pil a02 = a0();
        if (a02 == null) {
            return 2;
        }
        pil pil = new pil(a02.c());
        pil.d.f2823a = d0;
        this.c.b.f11340a = pil;
        if (d0 == null) {
            bVar.a(7);
            this.j = false;
            if (t() != null) {
                kg8.o("EnhanceTextCorrectSheet", "bitmap is null", null);
                this.b.r0().runOnUiThread(new g97(0));
            }
            return 7;
        }
        kg8.e("EnhanceTextCorrectSheet", "summitSaveTask, result bitmap width = " + d0.getWidth() + ",bitmap height = " + d0.getHeight(), null);
        yyl yyl = new yyl(d0);
        StringBuilder sb = new StringBuilder("summitSaveTask, texture = ");
        sb.append(yyl);
        kg8.e("EnhanceTextCorrectSheet", sb.toString(), null);
        this.f.b(new rcj(yyl), new i97(this, yyl, bVar));
        return 0;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final boolean z() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void s(re8.c cVar) {
    }
}
