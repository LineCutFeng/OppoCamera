package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.ImageQualityEnhanceSection;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.capsuleview.view.CapsuleView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageQualityEnhanceSection.kt */
/* loaded from: classes10.dex */
public final class jva implements a03 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImageQualityEnhanceSection f6063a;

    public jva(ImageQualityEnhanceSection imageQualityEnhanceSection) {
        this.f6063a = imageQualityEnhanceSection;
    }

    @Override // com.oplus.aiunit.vision.a03
    public final void a(View view) {
        Intrinsics.checkNotNullParameter(view, "v");
        ImageQualityEnhanceSection imageQualityEnhanceSection = this.f6063a;
        imageQualityEnhanceSection.f0(view, null);
        imageQualityEnhanceSection.s.a();
    }

    @Override // com.oplus.aiunit.vision.a03
    public final void b(CapsuleView capsuleView) {
        Intrinsics.checkNotNullParameter(capsuleView, "v");
        doj doj = ImageQualityEnhanceSection.C;
        this.f6063a.u0(capsuleView);
    }
}
