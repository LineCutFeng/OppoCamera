package com.oplus.aiunit.vision;

import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.coui.appcompat.chip.COUIChipGroup;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection;
import com.oplus.gallery.photoeditor.editingvvm.watermarkCamera.WatermarkCameraSection;
import com.oplus.gallery.videoeditorpage.video.business.transform.EditorTransformUIController;
import com.oplus.gallery.videoeditorpage.video.business.transform.EditorTransformVM;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class e84 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3574a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e84(Object obj, int i) {
        this.f3574a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f3574a;
        Object obj = this.b;
        switch (i) {
            case 0:
                Function0 function0 = (Function0) obj;
                Intrinsics.checkNotNullParameter(function0, "$onCancelClick");
                function0.invoke();
                return;
            case 1:
                EliminateSection eliminateSection = (EliminateSection) obj;
                doj doj = EliminateSection.g0;
                Intrinsics.checkNotNullParameter(eliminateSection, "this$0");
                if (!e8k.g()) {
                    eliminateSection.F0();
                    return;
                }
                return;
            case 2:
                WatermarkCameraSection watermarkCameraSection = (WatermarkCameraSection) obj;
                int i2 = WatermarkCameraSection.a1;
                Intrinsics.checkNotNullParameter(watermarkCameraSection, "this$0");
                COUIChipGroup cOUIChipGroup = watermarkCameraSection.t;
                if (cOUIChipGroup != null) {
                    cOUIChipGroup.check(view.getId());
                    return;
                }
                return;
            default:
                EditorTransformUIController editorTransformUIController = (EditorTransformUIController) obj;
                Intrinsics.checkNotNullParameter(editorTransformUIController, "this$0");
                editorTransformUIController.l0().n();
                EditorTransformVM m0 = editorTransformUIController.m0();
                if (!m0.E()) {
                    kg8.H("EditorTransformVM", 3, new lv6(m0));
                    return;
                }
                kg8.c("EditorTransformVM", 3, new mv6(m0));
                MutableLiveData<Boolean> mutableLiveData = m0.h;
                Boolean value = mutableLiveData.getValue();
                if (value != null) {
                    rsh rsh = (rsh) m0.c;
                    rsh.getClass();
                    kg8.c("PreviewAnimControllerImpl", 3, new tsh(true));
                    rsh.d.d();
                    mutableLiveData.setValue(Boolean.valueOf(!value.booleanValue()));
                }
                MutableLiveData<Double> mutableLiveData2 = m0.f;
                Double value2 = mutableLiveData2.getValue();
                if (value2 == null) {
                    value2 = Double.valueOf(0.0d);
                }
                mutableLiveData2.setValue(Double.valueOf(-value2.doubleValue()));
                return;
        }
    }
}
