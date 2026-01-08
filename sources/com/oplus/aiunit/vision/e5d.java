package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class e5d implements ry0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MosaicSection.c f3549a;
    public final /* synthetic */ EditorMenuItemView b;

    public /* synthetic */ e5d(MosaicSection.c cVar, EditorMenuItemView editorMenuItemView) {
        this.f3549a = cVar;
        this.b = editorMenuItemView;
    }

    @Override // com.oplus.aiunit.vision.ry0
    public final void a(float f) {
        MosaicSection.c cVar = this.f3549a;
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        int i = cVar.q;
        EditorMenuItemView editorMenuItemView = this.b;
        if (editorMenuItemView != null && i != 0) {
            editorMenuItemView.setItemBackgroundColor(kw6.d(f, i));
        }
    }
}
