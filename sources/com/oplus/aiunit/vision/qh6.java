package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.rh6;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorAnimViewHolder;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class qh6 implements ry0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ rh6.a f8992a;
    public final /* synthetic */ BaseRecycleViewHolder b;

    public /* synthetic */ qh6(rh6.a aVar, EditorAnimViewHolder editorAnimViewHolder) {
        this.f8992a = aVar;
        this.b = editorAnimViewHolder;
    }

    @Override // com.oplus.aiunit.vision.ry0
    public final void a(float f) {
        int i;
        rh6.a aVar = this.f8992a;
        aVar.getClass();
        EditorMenuItemView editorMenuItemView = (EditorMenuItemView) this.b.findViewById(R$id.base_editorMenuItem_item_icon);
        if (editorMenuItemView != null && (i = aVar.q) != 0) {
            editorMenuItemView.setItemBackgroundColor(kw6.d(f, i));
        }
    }
}
