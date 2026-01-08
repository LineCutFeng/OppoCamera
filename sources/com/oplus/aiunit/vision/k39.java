package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.OperateMode;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.PlayOrder;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;

/* compiled from: GifSynthesisPlayOrderUIController.kt */
/* loaded from: classes10.dex */
public final class k39 implements BaseRecyclerAdapter.a<sl6> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h39 f6139a;

    public k39(h39 h39) {
        this.f6139a = h39;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void H(View view, int i, sl6 sl6) {
        this.f6139a.getClass();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void J(View view, int i, sl6 sl6) {
        this.f6139a.getClass();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void i(View view, int i, sl6 sl6) {
        PlayOrder playOrder;
        if (i == 0) {
            playOrder = PlayOrder.ORDER_POSITIVE;
        } else if (i == 1) {
            playOrder = PlayOrder.ORDER_REVERSE;
        } else if (i != 2) {
            playOrder = PlayOrder.ORDER_POSITIVE;
        } else {
            playOrder = PlayOrder.ORDER_FETCH;
        }
        kg8.i("GifSynthesisPlayOrderUIController", new j39(i, playOrder), 2);
        GifSynthesisViewModel gifSynthesisViewModel = this.f6139a.C;
        if (gifSynthesisViewModel != null) {
            gifSynthesisViewModel.b0(OperateMode.EDIT, playOrder);
        }
    }
}
