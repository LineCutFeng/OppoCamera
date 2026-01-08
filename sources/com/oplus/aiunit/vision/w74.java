package com.oplus.aiunit.vision;

import android.view.View;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel;
import com.oplus.gallery.collagepage.viewmodel.details.bounds.b;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: CollageDetailsMenuBoundsViewBinder.kt */
/* loaded from: classes8.dex */
public final class w74 implements BaseRecyclerAdapter.a<oj1> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CollageDetailsMenuBoundsViewModel f11590a;

    public w74(CollageDetailsMenuBoundsViewModel collageDetailsMenuBoundsViewModel) {
        this.f11590a = collageDetailsMenuBoundsViewModel;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void H(View view, int i, oj1 oj1) {
        Intrinsics.checkNotNullParameter(oj1, MapController.ITEM_LAYER_TAG);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void J(View view, int i, oj1 oj1) {
        a84 a84;
        oj1 oj12 = oj1;
        Intrinsics.checkNotNullParameter(oj12, MapController.ITEM_LAYER_TAG);
        CollageDetailsMenuBoundsViewModel collageDetailsMenuBoundsViewModel = this.f11590a;
        MutableStateFlow<CollageDetailsMenuBoundsViewModel.c> mutableStateFlow = collageDetailsMenuBoundsViewModel.d;
        a84 a842 = mutableStateFlow.getValue().f13878a;
        if (a842 != null) {
            List<oj1> list = a842.f1824a;
            Intrinsics.checkNotNullParameter(list, "colorList");
            a84 = new a84(list, oj12.f8079a);
        } else {
            a84 = null;
        }
        CollageDetailsMenuBoundsViewModel.c value = mutableStateFlow.getValue();
        b bVar = value.b;
        value.getClass();
        mutableStateFlow.setValue(new CollageDetailsMenuBoundsViewModel.c(a84, bVar));
        collageDetailsMenuBoundsViewModel.c.setValue(mutableStateFlow.getValue());
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void i(View view, int i, oj1 oj1) {
        Intrinsics.checkNotNullParameter(oj1, MapController.ITEM_LAYER_TAG);
    }
}
