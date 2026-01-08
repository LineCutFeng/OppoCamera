package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ewn;
import com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewMosaicSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class huh implements ewn.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PreviewMosaicSection f5233a;

    public /* synthetic */ huh(PreviewMosaicSection previewMosaicSection) {
        this.f5233a = previewMosaicSection;
    }

    @Override // com.oplus.aiunit.vision.ewn.a
    public final void onUpdate() {
        PreviewMosaicSection previewMosaicSection = this.f5233a;
        Intrinsics.checkNotNullParameter(previewMosaicSection, "this$0");
        kg8.e("PreviewMosaicSection", "withoutWatermarkListener. onUpdate", null);
        previewMosaicSection.m();
    }
}
