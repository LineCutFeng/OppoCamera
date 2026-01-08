package com.oplus.gallery.pictureeditorpage.app.groupphoto;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.go6;
import com.oplus.aiunit.vision.kc9;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.rl6;
import com.oplus.aiunit.vision.sl6;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuItemBorderAnimViewHolder;
import com.oplus.gallery.photoeditor.R$drawable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GroupPhotoMenuAdapter.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/groupphoto/GroupPhotoMenuAdapter;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/EditorMenuAdapter;", "Lcom/oplus/aiunit/vision/sl6;", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nGroupPhotoMenuAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupPhotoMenuAdapter.kt\ncom/oplus/gallery/pictureeditorpage/app/groupphoto/GroupPhotoMenuAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,193:1\n1855#2,2:194\n*S KotlinDebug\n*F\n+ 1 GroupPhotoMenuAdapter.kt\ncom/oplus/gallery/pictureeditorpage/app/groupphoto/GroupPhotoMenuAdapter\n*L\n140#1:194,2\n*E\n"})
/* loaded from: classes10.dex */
public final class GroupPhotoMenuAdapter extends EditorMenuAdapter<sl6> {
    public final float q = (((float) Color.alpha(this.d.getColor(R$color.base_editor_menu_item_out_border_stroke_color))) * 1.0f) / ((float) 255);
    public final int r = this.d.getColor(R$color.base_editor_menu_item_mask);
    public final int s = this.d.getColor(com.oplus.gallery.photoeditor.R$color.picture3d_group_photo_enable_color);
    public final int t = this.d.getColor(com.oplus.gallery.photoeditor.R$color.picture3d_group_photo_disable_color);
    public final int u = this.d.getColor(com.oplus.gallery.photoeditor.R$color.picture3d_group_photo_item_background_color_cannot_select);
    public final int v = this.d.getColor(R$color.picture_editor_group_photo_icon_shadow_color);
    public final int w = this.d.getColor(R$color.picture_editor_group_photo_round_board_color);
    public final Drawable x = this.d.getDrawable(R$drawable.picture3d_editor_ic_group_photo_select_background);
    public final Drawable y = this.d.getDrawable(R$drawable.picture3d_editor_ic_group_photo_select_disable_background);
    public final int z = R$drawable.picture3d_editor_ic_group_photo_subtract_can_not_kick;

    public GroupPhotoMenuAdapter(Context context, ArrayList arrayList) {
        super(context, arrayList);
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final BaseRecycleViewHolder C(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "itemView");
        EditorMenuItemBorderAnimViewHolder editorMenuItemBorderAnimViewHolder = new EditorMenuItemBorderAnimViewHolder(view, new rl6(), new go6());
        V(editorMenuItemBorderAnimViewHolder);
        editorMenuItemBorderAnimViewHolder.v(true);
        editorMenuItemBorderAnimViewHolder.i(editorMenuItemBorderAnimViewHolder);
        editorMenuItemBorderAnimViewHolder.m(0.0f);
        editorMenuItemBorderAnimViewHolder.C(0.0f);
        editorMenuItemBorderAnimViewHolder.s(this.q);
        return editorMenuItemBorderAnimViewHolder;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final void I(int i, int i2, View view) {
        sl6 sl6;
        if (!e8k.g() && BaseRecyclerAdapter.H(i, this.c) && (sl6 = (sl6) this.c.get(i)) != null) {
            BaseRecyclerAdapter.a<T> aVar = this.f;
            if (aVar != 0) {
                aVar.i(view, i, sl6);
            }
            if (sl6.isSelectable()) {
                sl6.setSelected(!sl6.isSelected());
                Q(i);
                kg8.i("GroupPhotoMenuAdapter", new kc9(i, sl6), 2);
                if (sl6.isSelected()) {
                    BaseRecyclerAdapter.a<T> aVar2 = this.f;
                    if (aVar2 != 0) {
                        aVar2.J(view, i, sl6);
                        return;
                    }
                    return;
                }
                BaseRecyclerAdapter.a<T> aVar3 = this.f;
                if (aVar3 != 0) {
                    aVar3.H(view, i, sl6);
                }
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter
    /* renamed from: R */
    public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6) {
        int i2;
        Intrinsics.checkNotNullParameter(baseRecycleViewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(sl6, MapController.ITEM_LAYER_TAG);
        super.z(baseRecycleViewHolder, i, sl6);
        EditorMenuItemView editorMenuItemView = (EditorMenuItemView) baseRecycleViewHolder.findViewById(R$id.base_editorMenuItem_item_icon);
        TextView textView = (TextView) baseRecycleViewHolder.findViewById(R$id.base_editorMenuItem_item_name);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        textView.setMarqueeRepeatLimit(-1);
        textView.setSelected(true);
        textView.setText(sl6.getTextId());
        editorMenuItemView.setDrawBorder(true);
        editorMenuItemView.setForceDrawIconShadow(true);
        editorMenuItemView.setSelectedDrawFlag(275);
        editorMenuItemView.setRounderBorderColor(this.w);
        editorMenuItemView.setDefaultShadowColor(this.v);
        boolean isEnabled = editorMenuItemView.isEnabled();
        int i3 = this.t;
        if (isEnabled) {
            i2 = this.s;
        } else {
            i2 = i3;
        }
        boolean isSelected = sl6.isSelected();
        int i4 = this.u;
        if (isSelected) {
            if (sl6.isEnable()) {
                editorMenuItemView.setItemBackgroundDrawable(this.x);
            } else {
                editorMenuItemView.setItemBackgroundDrawable(this.y);
            }
        } else if (sl6.isEnable()) {
            editorMenuItemView.setItemBackgroundColor(this.r);
        } else {
            editorMenuItemView.setItemBackgroundColor(i4);
        }
        if (!sl6.isSelectable()) {
            editorMenuItemView.setIconResource(this.z);
            editorMenuItemView.setItemBackgroundColor(i4);
        } else {
            i3 = i2;
        }
        textView.setTextColor(i3);
    }

    public final void W(boolean z) {
        Iterable<sl6> iterable = this.c;
        Intrinsics.checkNotNullExpressionValue(iterable, "getData(...)");
        for (sl6 sl6 : iterable) {
            if (sl6 != null) {
                sl6.setEnable(z);
            }
        }
    }
}
