package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorAnimViewHolder;
import com.oplus.gallery.pictureeditorpage.app.blur.b;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class af6 implements ry0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b.a f1908a;
    public final /* synthetic */ BaseRecycleViewHolder b;

    public /* synthetic */ af6(b.a aVar, EditorAnimViewHolder editorAnimViewHolder) {
        this.f1908a = aVar;
        this.b = editorAnimViewHolder;
    }

    @Override // com.oplus.aiunit.vision.ry0
    public final void a(float f) {
        int i;
        b.a aVar = this.f1908a;
        aVar.getClass();
        EditorMenuItemView editorMenuItemView = (EditorMenuItemView) this.b.findViewById(R$id.base_editorMenuItem_item_icon);
        if (editorMenuItemView != null && (i = aVar.q) != 0) {
            editorMenuItemView.setItemBackgroundColor(kw6.d(f, i));
        }
    }
}
