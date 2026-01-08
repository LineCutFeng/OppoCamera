package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.OperateMode;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.common.GifSynthesisDataManager;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GifSynthesisSpeedState.kt */
/* loaded from: classes10.dex */
public final class x49 extends zd6 {
    public x49(q8h q8h, ViewGroup viewGroup, PhotoEditorView photoEditorView) {
        super("GifSynthesisSpeed", q8h, viewGroup, photoEditorView);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean B() {
        kg8.e("GifSynthesisSpeedState", "onBackPressed", null);
        super.B();
        return true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void n(View view) {
        GifSynthesisDataManager gifSynthesisDataManager;
        GifSynthesisViewModel b;
        super.n(view);
        kg8.e("GifSynthesisSpeedState", "clickCancel", null);
        r86 r86 = this.b;
        if (r86 != null && (gifSynthesisDataManager = r86.H) != null && (b = gifSynthesisDataManager.b()) != null) {
            b.a0(OperateMode.CANCEL, b.b);
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void o() {
        GifSynthesisDataManager gifSynthesisDataManager;
        GifSynthesisViewModel b;
        kg8.e("GifSynthesisSpeedState", "clickDone", null);
        r86 r86 = this.b;
        if (!(r86 == null || (gifSynthesisDataManager = r86.H) == null || (b = gifSynthesisDataManager.b()) == null)) {
            b.a0(OperateMode.APPLY, b.b);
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
            b.a0(OperateMode.EDIT, b.b);
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final ljk q() {
        return new w49();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final pe6 r() {
        q8h q8h = this.d;
        Intrinsics.checkNotNullExpressionValue(q8h, "mPictureContext");
        return new y49(q8h, this.f, this);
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
