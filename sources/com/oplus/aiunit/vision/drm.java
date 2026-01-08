package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.capsuleview.view.CapsuleView;
import com.oplus.gallery.photoeditor.editingvvm.transform.TransformSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransformSection.kt */
/* loaded from: classes10.dex */
public final class drm implements a03 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TransformSection f3392a;

    public drm(TransformSection transformSection) {
        this.f3392a = transformSection;
    }

    @Override // com.oplus.aiunit.vision.a03
    public final void a(View view) {
        Intrinsics.checkNotNullParameter(view, "v");
        TransformSection transformSection = this.f3392a;
        transformSection.f0(view, null);
        doj doj = TransformSection.g0;
        transformSection.A0().a();
    }

    @Override // com.oplus.aiunit.vision.a03
    public final void b(CapsuleView capsuleView) {
        Intrinsics.checkNotNullParameter(capsuleView, "v");
        doj doj = TransformSection.g0;
        this.f3392a.u0(capsuleView);
    }
}
