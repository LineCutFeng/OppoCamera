package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.gallery.photoeditor.editingvvm.transform.TransformSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class arm implements qpm {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TransformSection f2048a;

    public /* synthetic */ arm(TransformSection transformSection) {
        this.f2048a = transformSection;
    }

    @Override // com.oplus.aiunit.vision.qpm
    public final void a(Matrix matrix) {
        doj doj = TransformSection.g0;
        TransformSection transformSection = this.f2048a;
        Intrinsics.checkNotNullParameter(transformSection, "this$0");
        Intrinsics.checkNotNullParameter(matrix, "it");
        if (han.b(transformSection.j, "TransformVM/ExitAction") != null) {
            kg8.b("TransformSection", 5, "[finalTransformChangeListener] ignore this action");
            return;
        }
        transformSection.S0();
        transformSection.J0();
    }
}
