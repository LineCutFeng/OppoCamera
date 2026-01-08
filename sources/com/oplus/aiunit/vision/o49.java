package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ClipRatio;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.OperateMode;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;

/* compiled from: GifSynthesisRatioUIController.kt */
/* loaded from: classes10.dex */
public final class o49 implements BaseRecyclerAdapter.a<sl6> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l49 f7884a;

    public o49(l49 l49) {
        this.f7884a = l49;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void H(View view, int i, sl6 sl6) {
        this.f7884a.getClass();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void J(View view, int i, sl6 sl6) {
        this.f7884a.getClass();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void i(View view, int i, sl6 sl6) {
        ClipRatio clipRatio;
        if (i == 0) {
            clipRatio = ClipRatio.RATIO_ORIGINAL;
        } else if (i == 1) {
            clipRatio = ClipRatio.RATIO_1X1;
        } else if (i == 2) {
            clipRatio = ClipRatio.RATIO_4X3;
        } else if (i == 3) {
            clipRatio = ClipRatio.RATIO_3X4;
        } else if (i == 4) {
            clipRatio = ClipRatio.RATIO_16X9;
        } else if (i != 5) {
            clipRatio = ClipRatio.RATIO_ORIGINAL;
        } else {
            clipRatio = ClipRatio.RATIO_9X16;
        }
        kg8.i("GifSynthesisRatioUIController", new n49(i, view, clipRatio), 2);
        GifSynthesisViewModel gifSynthesisViewModel = this.f7884a.C;
        if (gifSynthesisViewModel != null) {
            gifSynthesisViewModel.Z(OperateMode.EDIT, clipRatio);
        }
    }
}
