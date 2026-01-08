package com.oplus.aiunit.vision;

import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.foundation.ui.widget.GallerySeekbar;
import com.oplus.gallery.videoeditorpage.video.business.adjust.AdjustBeanId;
import com.oplus.gallery.videoeditorpage.video.business.adjust.AdjustVM;
import com.oplus.gallery.videoeditorpage.video.business.adjust.AdjustmentMenuAdapter;
import com.oplus.gallery.videoeditorpage.video.business.adjust.EditorAdjustSubUIController;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: EditorAdjustSubUIController.kt */
/* loaded from: classes11.dex */
public final class ib6 implements BaseRecyclerAdapter.a<sl6> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditorAdjustSubUIController f5415a;

    public ib6(EditorAdjustSubUIController editorAdjustSubUIController) {
        this.f5415a = editorAdjustSubUIController;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void H(View view, int i, sl6 sl6) {
        sl6.setCenterText("");
        AdjustmentMenuAdapter adjustmentMenuAdapter = this.f5415a.F;
        if (adjustmentMenuAdapter != null) {
            adjustmentMenuAdapter.Q(i);
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void J(View view, int i, sl6 sl6) {
        AdjustmentMenuAdapter adjustmentMenuAdapter = this.f5415a.F;
        if (adjustmentMenuAdapter != null) {
            adjustmentMenuAdapter.Q(i);
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void i(View view, int i, sl6 sl6) {
        boolean z;
        jv jvVar;
        jv jvVar2;
        sl6 sl62 = sl6;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(sl62, MapController.ITEM_LAYER_TAG);
        EditorAdjustSubUIController editorAdjustSubUIController = this.f5415a;
        GallerySeekbar gallerySeekbar = editorAdjustSubUIController.G;
        if (gallerySeekbar != null) {
            gallerySeekbar.stopPhysicsMove();
        }
        AdjustVM n0 = editorAdjustSubUIController.n0();
        AdjustmentMenuAdapter adjustmentMenuAdapter = editorAdjustSubUIController.F;
        Intrinsics.checkNotNull(adjustmentMenuAdapter, "null cannot be cast to non-null type com.oplus.gallery.videoeditorpage.video.business.adjust.AdjustmentMenuAdapter");
        int i2 = adjustmentMenuAdapter.H;
        n0.getClass();
        Intrinsics.checkNotNullParameter(sl62, MapController.ITEM_LAYER_TAG);
        if (n0.h) {
            kg8.c("AdjustVM", 3, qv.INSTANCE);
            z = false;
        } else {
            kg8.c("AdjustVM", 3, new rv(i));
            fv fvVar = n0.g;
            fvVar.s = i;
            jv jvVar3 = null;
            boolean booleanValue = ((Boolean) fv.e(fvVar, null, 3).getSecond()).booleanValue();
            MutableLiveData<jv> mutableLiveData = n0.f;
            jv value = mutableLiveData.getValue();
            sl62.setOldLoadProgress(n0.g.f(i));
            sl62.setLoadProgress(n0.g.f(i));
            fv fvVar2 = n0.g;
            if (fvVar2.t == fvVar2.s) {
                sl62.setDisableStyle(booleanValue);
                sl62.setIconColorAnimEnable(true);
                if (booleanValue) {
                    sl62.setCenterText("");
                }
                fv fvVar3 = n0.g;
                fvVar3.j(fvVar3.s, null);
                sl62.setOldLoadProgress(n0.g.f(i));
                sl62.setLoadProgress(n0.g.f(i));
                if (value != null) {
                    value.a(AdjustBeanId.RESTORE_AUTO_ADJUST_BUTTON);
                    value.c = i;
                    value.f = sl62;
                    jvVar2 = value;
                } else {
                    jvVar2 = null;
                }
                mutableLiveData.setValue(jvVar2);
                if (n0.g.s == 0) {
                    boolean z2 = !booleanValue;
                    n0.B(z2);
                    n0.h = true;
                    Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(n0), null, null, new uv(z2, new Ref.ObjectRef(), new Ref.ObjectRef(), n0, null), 3, null);
                } else {
                    n0.B(n0.E());
                    n0.A(i, n0.E());
                }
            }
            if (value != null) {
                value.f = sl62;
                value.a(AdjustBeanId.UPDATE_ITEM_VIEW);
                jvVar = value;
            } else {
                jvVar = null;
            }
            mutableLiveData.setValue(jvVar);
            n0.g.s = i;
            if (value != null) {
                value.a(AdjustBeanId.UPDATE_SEEK_BAR);
                value.c = i;
                value.b = n0.g;
                jvVar3 = value;
            }
            mutableLiveData.setValue(jvVar3);
            fv fvVar4 = n0.g;
            fvVar4.t = fvVar4.s;
            z = true;
        }
        if (z) {
            editorAdjustSubUIController.o0();
        }
    }
}
