package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.oplus.aiunit.vision.gbj;
import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;

/* compiled from: EnhanceTextSheet.java */
/* loaded from: classes10.dex */
public final class r97 extends nw1 {
    public Handler s;
    public boolean t;

    /* compiled from: EnhanceTextSheet.java */
    /* loaded from: classes10.dex */
    public class a implements gbj.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ zd6.b f9339a;
        public final /* synthetic */ rtb b;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(zd6.b bVar, rtb rtb) {
            this.f9339a = bVar;
            this.b = rtb;
        }

        @Override // com.oplus.aiunit.vision.gbj.a
        public final void a(int i) {
            zd6.b bVar = this.f9339a;
            if (bVar != null) {
                bVar.a(i);
                if (i == 3) {
                    this.b.a(0);
                }
            }
        }

        @Override // com.oplus.aiunit.vision.gbj.a
        public final void b(Uri uri, fue fue, fue fue2, String str, Bitmap bitmap) {
            this.b.a(500);
            rtb rtb = this.b;
            rtb.f9614a = new q97(this, rtb, uri, fue, fue2, this.f9339a, bitmap, str);
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void A(q8h q8h, PhotoEditorView photoEditorView, zd6 zd6, vn6 vn6) {
        super.A(q8h, photoEditorView, zd6, vn6);
        this.s = new Handler(Looper.getMainLooper());
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final int L(zd6.b bVar) {
        kg8.e("EnhanceTextSheet", "onSave, mIsSaving = " + this.t + ", this = " + this, null);
        if (this.t) {
            return 1;
        }
        pil a0 = a0();
        if (a0 == null) {
            return 4;
        }
        rtb rtb = new rtb(t(), R$string.common_msg_saving);
        rtb.e(0);
        this.t = this.c.o(a0, bVar, new a(bVar, rtb));
        return 0;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final boolean z() {
        return this.c.b();
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void s(re8.c cVar) {
    }
}
