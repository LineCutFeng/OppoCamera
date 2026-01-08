package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.aiunit.vision.mtb;
import com.oplus.aiunit.vision.wp4;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;

/* compiled from: EditorEnhanceTextCorrectState.java */
/* loaded from: classes10.dex */
public final class eh6 extends zd6 {
    public pil p;
    public com.oplus.gallery.pictureeditorpage.app.enhance.correct.a q;
    public mtb s;
    public boolean t = true;
    public final a u = new a();
    public fh6 r = new fh6(this);

    public eh6(q8h q8h, ViewGroup viewGroup, PhotoEditorView photoEditorView) {
        super("EnhanceTextCorrect", q8h, viewGroup, photoEditorView);
        this.c.z = PhotoEditorView.PreviewMode.EDIT;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final RectF D(RectF rectF) {
        float f = (float) wp4.d.f;
        rectF.left += f;
        rectF.right -= f;
        return rectF;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void N(boolean z) {
        super.N(z);
        this.c.g0 = false;
        S(this.t);
        this.t = false;
    }

    public final void T() {
        pil pil = this.p;
        if (pil == null) {
            kg8.K("EnhanceTextCorrect", "setAnimTexture, can't set animation texture, because mSuperTextImagePack is null", null);
            return;
        }
        Bitmap bitmap = pil.d.d;
        if (bitmap == null || bitmap.isRecycled()) {
            kg8.o("EnhanceTextCorrect", "setAnimTexture, , animBitmap is null or recycled", null);
            kim.g(R$string.picture3d_enhance_text_correct_fail);
            return;
        }
        PhotoEditorView photoEditorView = this.c;
        photoEditorView.g0 = true;
        photoEditorView.X();
        photoEditorView.b0(new wed(bitmap), false);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void n(View view) {
        T();
        super.n(view);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void o() {
        boolean z;
        if (this.q == null) {
            kg8.K("EnhanceTextCorrect", "mUIController is busying now, do not response click done!", null);
        } else if (this.g == null) {
            kg8.K("EnhanceTextCorrect", "mSheet is null", null);
        } else {
            if (this.c.h0 == PhotoEditorView.a.ENDED) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                kg8.K("EnhanceTextCorrect", "Animation is not finish", null);
                return;
            }
            mtb mtb = this.s;
            if (mtb == null) {
                int i = R$string.picture3d_enhance_text_correcting;
                mtb.a aVar = new mtb.a(this.e, false);
                aVar.k(i);
                aVar.e(false);
                mtb mtb2 = (mtb) aVar.a();
                mtb2.k();
                this.s = mtb2;
            } else if (!mtb.f()) {
                this.s.k();
            }
            P(false);
            O(false);
            ((j97) this.g).b0(new jmn(this, 2));
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void p() {
        super.p();
        this.c.M(this.u);
        this.t = true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final ljk q() {
        return new j97();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final pe6 r() {
        com.oplus.gallery.pictureeditorpage.app.enhance.correct.a aVar = new com.oplus.gallery.pictureeditorpage.app.enhance.correct.a(this.d, this.f, this);
        this.q = aVar;
        return aVar;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void t() {
        super.t();
        this.c.P(this.u);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void w(q8h q8h, PhotoEditorView photoEditorView, r86 r86) {
        super.w(q8h, photoEditorView, r86);
        pil a0 = ((j97) this.g).a0();
        this.p = a0;
        if (a0 == null) {
            kg8.n("EnhanceTextCorrect", "createSheet, image pack is null!");
            n(null);
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean y() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean z() {
        return false;
    }

    /* compiled from: EditorEnhanceTextCorrectState.java */
    /* loaded from: classes10.dex */
    public class a implements PhotoEditorView.b {
        public a() {
        }

        @Override // com.oplus.gallery.photoeditor.base.PhotoEditorView.b
        public final void onAnimationEnd(int i) {
            eh6 eh6 = eh6.this;
            eh6.getClass();
            t3c.a().post(new dm2(eh6, 4));
            if (i != 64) {
                eh6.j.a(0);
            }
            eh6.c.P(eh6.u);
        }

        @Override // com.oplus.gallery.photoeditor.base.PhotoEditorView.b
        public final void onAnimationStart(int i) {
            if (i != 64) {
                eh6.this.j.e(0);
            }
        }

        @Override // com.oplus.gallery.photoeditor.base.PhotoEditorView.b
        public final void n() {
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void k() {
    }
}
