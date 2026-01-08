package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class htn implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WatermarkMasterSection f5225a;
    public final /* synthetic */ ala b;

    public /* synthetic */ htn(WatermarkMasterSection watermarkMasterSection, ala ala) {
        this.f5225a = watermarkMasterSection;
        this.b = ala;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean z;
        int i9 = WatermarkMasterSection.F0;
        WatermarkMasterSection watermarkMasterSection = this.f5225a;
        Intrinsics.checkNotNullParameter(watermarkMasterSection, "this$0");
        ala ala = this.b;
        Intrinsics.checkNotNullParameter(ala, "$sectionBus");
        if (!watermarkMasterSection.R) {
            if (i3 == i7 && i == i5 && i4 == i8 && i2 == i6) {
                z = false;
            } else {
                z = true;
            }
            if (z || watermarkMasterSection.S) {
                watermarkMasterSection.S = false;
                if (watermarkMasterSection.U) {
                    watermarkMasterSection.U = false;
                    if (watermarkMasterSection.C(ala.Y().k()) == WatermarkMasterSection.F0) {
                        watermarkMasterSection.t0(new Runnable(i, i2, i3, i4) { // from class: com.oplus.aiunit.vision.jtn
                            public final /* synthetic */ int b;
                            public final /* synthetic */ int c;
                            public final /* synthetic */ int d;
                            public final /* synthetic */ int e;

                            {
                                this.b = r2;
                                this.c = r3;
                                this.d = r4;
                                this.e = r5;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = WatermarkMasterSection.F0;
                                WatermarkMasterSection watermarkMasterSection2 = WatermarkMasterSection.this;
                                Intrinsics.checkNotNullParameter(watermarkMasterSection2, "this$0");
                                watermarkMasterSection2.L0(new RectF(new Rect(this.b, this.c, this.d, this.e)));
                            }
                        }, 50);
                    } else {
                        watermarkMasterSection.L0(new RectF(new Rect(i, i2, i3, i4)));
                    }
                } else {
                    watermarkMasterSection.L0(new RectF(new Rect(i, i2, i3, i4)));
                }
            }
        }
    }
}
