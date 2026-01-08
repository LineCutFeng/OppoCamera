package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class swn implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WatermarkPersonalizedEditSection f10121a;
    public final /* synthetic */ ala b;

    public /* synthetic */ swn(WatermarkPersonalizedEditSection watermarkPersonalizedEditSection, ala ala) {
        this.f10121a = watermarkPersonalizedEditSection;
        this.b = ala;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean z;
        int i9 = WatermarkPersonalizedEditSection.i1;
        WatermarkPersonalizedEditSection watermarkPersonalizedEditSection = this.f10121a;
        Intrinsics.checkNotNullParameter(watermarkPersonalizedEditSection, "this$0");
        ala ala = this.b;
        Intrinsics.checkNotNullParameter(ala, "$sectionBus");
        if (i3 == i7 && i == i5 && i4 == i8 && i2 == i6) {
            z = false;
        } else {
            z = true;
        }
        if (z || watermarkPersonalizedEditSection.I0) {
            kg8.b("WatermarkPersonalizedEditSection", 3, "[OnLayoutChangeListener] preview layout changed forceUpdatePreviewRect: " + watermarkPersonalizedEditSection.I0 + ", previewRectNtf=" + watermarkPersonalizedEditSection.r + ' ');
            if (watermarkPersonalizedEditSection.J0) {
                watermarkPersonalizedEditSection.J0 = false;
                if (watermarkPersonalizedEditSection.C(ala.Y().k()) == WatermarkPersonalizedEditSection.i1) {
                    watermarkPersonalizedEditSection.t0(new lu0(2, watermarkPersonalizedEditSection, view), 50);
                } else {
                    watermarkPersonalizedEditSection.R0(new RectF(new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())));
                }
            } else {
                watermarkPersonalizedEditSection.R0(new RectF(new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())));
            }
            watermarkPersonalizedEditSection.I0 = false;
        }
    }
}
