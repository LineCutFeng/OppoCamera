package com.oplus.aiunit.vision;

import android.view.View;
import com.coui.appcompat.chip.COUIChipGroup;
import com.oplus.gallery.photoeditor.editingvvm.watermarkCamera.WatermarkCameraSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class f84 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4030a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f84(Object obj, int i) {
        this.f4030a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f4030a;
        Object obj = this.b;
        switch (i) {
            case 0:
                Function0 function0 = (Function0) obj;
                Intrinsics.checkNotNullParameter(function0, "$onDoneClick");
                function0.invoke();
                return;
            case 1:
                prk prk = (prk) obj;
                Intrinsics.checkNotNullParameter(prk, "this$0");
                prk.b();
                return;
            default:
                WatermarkCameraSection watermarkCameraSection = (WatermarkCameraSection) obj;
                int i2 = WatermarkCameraSection.a1;
                Intrinsics.checkNotNullParameter(watermarkCameraSection, "this$0");
                COUIChipGroup cOUIChipGroup = watermarkCameraSection.t;
                if (cOUIChipGroup != null) {
                    cOUIChipGroup.check(view.getId());
                    return;
                }
                return;
        }
    }
}
