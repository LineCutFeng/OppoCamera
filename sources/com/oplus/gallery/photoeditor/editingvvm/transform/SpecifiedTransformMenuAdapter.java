package com.oplus.gallery.photoeditor.editingvvm.transform;

import android.widget.TextView;
import com.oplus.aiunit.vision.sl6;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SpecifiedTransformMenuAdapter.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/transform/SpecifiedTransformMenuAdapter;", "Lcom/oplus/gallery/photoeditor/editingvvm/transform/TransformMenuAdapter;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSpecifiedTransformMenuAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpecifiedTransformMenuAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/transform/SpecifiedTransformMenuAdapter\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,39:1\n262#2,2:40\n*S KotlinDebug\n*F\n+ 1 SpecifiedTransformMenuAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/transform/SpecifiedTransformMenuAdapter\n*L\n34#1:40,2\n*E\n"})
/* loaded from: classes10.dex */
public final class SpecifiedTransformMenuAdapter extends TransformMenuAdapter {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SpecifiedTransformMenuAdapter(BaseActivity baseActivity) {
        super(baseActivity, CollectionsKt.emptyList());
        Intrinsics.checkNotNullParameter(baseActivity, "context");
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.transform.TransformMenuAdapter, com.oplus.gallery.photoeditor.widget.adapter.EditorSwitchMenuAdapter
    public final void X(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6, EditorMenuItemView editorMenuItemView) {
        Intrinsics.checkNotNullParameter(editorMenuItemView, "menuItemView");
        super.X(baseRecycleViewHolder, i, sl6, editorMenuItemView);
        editorMenuItemView.setNormalDrawFlag(editorMenuItemView.getNormalDrawFlag() | 16);
        TextView textView = (TextView) baseRecycleViewHolder.findViewById(R$id.base_editorMenuItem_item_name);
        Intrinsics.checkNotNullExpressionValue(textView, "getNameTextView(...)");
        textView.setVisibility(8);
        if (sl6.getTextColor() != 0) {
            editorMenuItemView.setTextColor(sl6.getTextColor());
        }
    }
}
