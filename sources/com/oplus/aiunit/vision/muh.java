package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.preview.PreviewSection;
import com.oplus.gallery.photoeditor.editingvvm.preview.f;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class muh implements tja {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PreviewSection f7339a;

    public /* synthetic */ muh(PreviewSection previewSection) {
        this.f7339a = previewSection;
    }

    @Override // com.oplus.aiunit.vision.tja
    public final void a(Integer num) {
        doj doj = PreviewSection.e0;
        PreviewSection previewSection = this.f7339a;
        Intrinsics.checkNotNullParameter(previewSection, "this$0");
        han.e(previewSection.j, "PreviewVM/PreviewRenderState", new f.a(num));
    }
}
