package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.OperateMode;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.PlayOrder;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.common.GifSynthesisDataManager;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GifSynthesisPlayOrderState.kt */
/* loaded from: classes10.dex */
public final class g39 extends zd6 {
    public GifSynthesisViewModel p;

    public g39(q8h q8h, ViewGroup viewGroup, PhotoEditorView photoEditorView) {
        super("GifSynthesisPlayOrder", q8h, viewGroup, photoEditorView);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean B() {
        kg8.e("GifSynthesisPlayOrderState", "onBackPressed", null);
        super.B();
        return true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void n(View view) {
        kg8.e("GifSynthesisPlayOrderState", "clickCancel", null);
        GifSynthesisViewModel gifSynthesisViewModel = this.p;
        if (gifSynthesisViewModel != null) {
            gifSynthesisViewModel.b0(OperateMode.CANCEL, PlayOrder.ORDER_POSITIVE);
        }
        super.n(view);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void o() {
        kg8.e("GifSynthesisPlayOrderState", "clickDone", null);
        P(false);
        O(false);
        GifSynthesisViewModel gifSynthesisViewModel = this.p;
        if (gifSynthesisViewModel != null) {
            gifSynthesisViewModel.b0(OperateMode.APPLY, gifSynthesisViewModel.d);
        }
        this.b.F.h(this);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void p() {
        GifSynthesisViewModel gifSynthesisViewModel;
        GifSynthesisDataManager gifSynthesisDataManager;
        super.p();
        r86 r86 = this.b;
        if (r86 == null || (gifSynthesisDataManager = r86.H) == null) {
            gifSynthesisViewModel = null;
        } else {
            gifSynthesisViewModel = gifSynthesisDataManager.b();
        }
        this.p = gifSynthesisViewModel;
        if (gifSynthesisViewModel != null) {
            gifSynthesisViewModel.b0(OperateMode.EDIT, gifSynthesisViewModel.d);
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final ljk q() {
        return new f39();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final pe6 r() {
        q8h q8h = this.d;
        Intrinsics.checkNotNullExpressionValue(q8h, "mPictureContext");
        return new h39(q8h, this.f, this);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean y() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean z() {
        return true;
    }
}
