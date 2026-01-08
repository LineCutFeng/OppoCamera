package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ClipRatio;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.OperateMode;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.common.GifSynthesisDataManager;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GifSynthesisRatioState.kt */
/* loaded from: classes10.dex */
public final class k49 extends zd6 {
    public k49(q8h q8h, ViewGroup viewGroup, PhotoEditorView photoEditorView) {
        super("GifSynthesisRatio", q8h, viewGroup, photoEditorView);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean B() {
        kg8.e("GifSynthesisRatioState", "onBackPressed", null);
        super.B();
        return true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void n(View view) {
        GifSynthesisDataManager gifSynthesisDataManager;
        GifSynthesisViewModel b;
        kg8.e("GifSynthesisRatioState", "clickCancel", null);
        super.n(view);
        r86 r86 = this.b;
        if (r86 != null && (gifSynthesisDataManager = r86.H) != null && (b = gifSynthesisDataManager.b()) != null) {
            b.Z(OperateMode.CANCEL, ClipRatio.RATIO_ORIGINAL);
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void o() {
        GifSynthesisDataManager gifSynthesisDataManager;
        GifSynthesisViewModel b;
        kg8.e("GifSynthesisRatioState", "clickDone", null);
        r86 r86 = this.b;
        if (!(r86 == null || (gifSynthesisDataManager = r86.H) == null || (b = gifSynthesisDataManager.b()) == null)) {
            b.Z(OperateMode.APPLY, b.c);
        }
        P(false);
        O(false);
        this.b.F.h(this);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void p() {
        GifSynthesisDataManager gifSynthesisDataManager;
        GifSynthesisViewModel b;
        super.p();
        r86 r86 = this.b;
        if (r86 != null && (gifSynthesisDataManager = r86.H) != null && (b = gifSynthesisDataManager.b()) != null) {
            b.Z(OperateMode.EDIT, b.c);
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final ljk q() {
        return new j49();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final pe6 r() {
        q8h q8h = this.d;
        Intrinsics.checkNotNullExpressionValue(q8h, "mPictureContext");
        return new l49(q8h, this.f, this);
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
