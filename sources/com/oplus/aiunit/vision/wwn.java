package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditSection;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditUiBeanId;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class wwn implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WatermarkPersonalizedEditSection f11891a;

    public /* synthetic */ wwn(WatermarkPersonalizedEditSection watermarkPersonalizedEditSection) {
        this.f11891a = watermarkPersonalizedEditSection;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = WatermarkPersonalizedEditSection.i1;
        WatermarkPersonalizedEditSection watermarkPersonalizedEditSection = this.f11891a;
        Intrinsics.checkNotNullParameter(watermarkPersonalizedEditSection, "this$0");
        gmd<Unit> gmd = watermarkPersonalizedEditSection.q;
        if (gmd != null) {
            gmd.a(new rxn(WatermarkPersonalizedEditUiBeanId.RESET, 67108862));
        }
    }
}
