package com.oplus.aiunit.vision;

import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.aiunit.vision.r86;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorAiIDPhotoBeautyState.kt */
/* loaded from: classes10.dex */
public final class zb6 extends yb6 implements w9e {
    public cc6 u;
    public final boolean v = bq4.e("feature_is_support_ipu_beauty", false, 4);

    public zb6(q8h q8h, ViewGroup viewGroup, PhotoEditorView photoEditorView) {
        super("Beauty", q8h, viewGroup, photoEditorView);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void C() {
        kge<Integer> kge = c9h.f2690a;
        c9h.i("beauty", "compare");
        super.C();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final RectF D(RectF rectF) {
        RectF rectF2;
        p40 p40;
        RectF rectF3;
        if (!(!xzb.f(rectF) || (p40 = this.r) == null || (rectF3 = p40.l) == null)) {
            rectF3.set(rectF);
        }
        r86.b bVar = this.b.E;
        if (bVar != null) {
            bVar.K(0);
        }
        p40 p402 = this.r;
        if (p402 != null) {
            rectF2 = p402.l;
        } else {
            rectF2 = null;
        }
        if (rectF2 == null) {
            return new RectF();
        }
        return rectF2;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void E(boolean z) {
        cc6 cc6 = this.u;
        if (cc6 != null) {
            cc6.Q = z;
            if (Thread.currentThread().getId() == cc6.c.getMainLooper().getThread().getId()) {
                cc6.D0(!z);
                return;
            }
            ViewGroup viewGroup = cc6.f;
            if (viewGroup != null) {
                viewGroup.post(new Runnable(z) { // from class: com.oplus.aiunit.vision.bc6
                    public final /* synthetic */ boolean b;

                    {
                        this.b = r2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        cc6 cc62 = cc6.this;
                        Intrinsics.checkNotNullParameter(cc62, "this$0");
                        cc62.D0(!this.b);
                    }
                });
                return;
            }
            return;
        }
        kg8.K("EditorAiIDPhotoBeautyState", "[onFaceDetected] aiIDUIController is null, do not detect face!", null);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void F(boolean z) {
        super.F(z);
        O(true);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void G() {
        super.G();
        O(false);
    }

    @Override // com.oplus.aiunit.vision.yb6, com.oplus.aiunit.vision.zd6
    public final void n(View view) {
        kg8.e("EditorAiIDPhotoBeautyState", "clickCancel, name = Beauty, this = " + this, null);
        kge<Integer> kge = c9h.f2690a;
        c9h.i("beauty", TrackHelper.KEY_CANCEL);
        super.n(view);
    }

    @Override // com.oplus.aiunit.vision.yb6, com.oplus.aiunit.vision.zd6
    public final void o() {
        kge<Integer> kge = c9h.f2690a;
        c9h.i("beauty", "save");
        super.o();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void p() {
        super.p();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final ljk q() {
        if (this.v) {
            return new z40();
        }
        return new t40();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final pe6 r() {
        q8h q8h = this.d;
        Intrinsics.checkNotNullExpressionValue(q8h, "mPictureContext");
        ViewGroup viewGroup = this.f;
        Intrinsics.checkNotNullExpressionValue(viewGroup, "mRootView");
        cc6 cc6 = new cc6(q8h, viewGroup, this);
        Intrinsics.checkNotNullParameter(this, "listener");
        this.u = cc6;
        return cc6;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean y() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean z() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.w9e
    public final void d(int i, View view) {
    }
}
