package com.oplus.gallery.photoeditor.editingvvm.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.oplus.aiunit.vision.g96;
import com.oplus.aiunit.vision.go6;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.rw6;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.zia;
import com.oplus.aiunit.vision.zt1;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorViewAlphaAnimViewHolder;
import com.oplus.gallery.business_lib.template.editor.data.CornerTipType;
import com.oplus.gallery.business_lib.template.editor.data.ItemStatus;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditingMenuAdapter.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/menu/EditingMenuAdapter;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/EditorMenuAdapter;", "Lcom/oplus/aiunit/vision/sl6;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nEditingMenuAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditingMenuAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/menu/EditingMenuAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,171:1\n1#2:172\n288#3,2:173\n*S KotlinDebug\n*F\n+ 1 EditingMenuAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/menu/EditingMenuAdapter\n*L\n162#1:173,2\n*E\n"})
/* loaded from: classes10.dex */
public class EditingMenuAdapter extends EditorMenuAdapter<sl6> {
    public final int q = this.d.getColor(R$color.picture3d_preview_menu_background_color);
    public final int r = this.d.getColor(R$color.picture3d_preview_menu_text_color);
    public final int s = this.d.getColor(com.oplus.gallery.basebiz.R$color.base_editor_menu_out_border_color_blue);
    public final int t = this.d.getColor(com.oplus.gallery.basebiz.R$color.base_editor_menu_item_downloading_color);
    public final float u = this.d.getResources().getFloat(R$dimen.base_editor_menu_state_disable_alpha);

    /* compiled from: EditingMenuAdapter.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14823a;

        static {
            int[] iArr = new int[CornerTipType.values().length];
            try {
                iArr[CornerTipType.BATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CornerTipType.RESTRICT_WATERMARK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14823a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditingMenuAdapter(Context context, List<? extends sl6> list) {
        super(context, list);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "data");
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public BaseRecycleViewHolder C(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "itemView");
        EditorViewAlphaAnimViewHolder editorViewAlphaAnimViewHolder = new EditorViewAlphaAnimViewHolder(view, new rw6(), new go6());
        V(editorViewAlphaAnimViewHolder);
        editorViewAlphaAnimViewHolder.i(editorViewAlphaAnimViewHolder);
        editorViewAlphaAnimViewHolder.m(this.u);
        return editorViewAlphaAnimViewHolder;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final int D(int i) {
        return R$layout.picture3d_editor_menu_item_preview_layout;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter
    /* renamed from: R */
    public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6) {
        COUIHintRedDot cOUIHintRedDot;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(baseRecycleViewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(sl6, MapController.ITEM_LAYER_TAG);
        super.z(baseRecycleViewHolder, i, sl6);
        View findViewById = baseRecycleViewHolder.findViewById(R$id.item_red_dot);
        zia zia = null;
        if (findViewById instanceof COUIHintRedDot) {
            cOUIHintRedDot = (COUIHintRedDot) findViewById;
        } else {
            cOUIHintRedDot = null;
        }
        ImageView imageView = (ImageView) baseRecycleViewHolder.findViewById(R$id.item_corner_marker);
        if (imageView != null) {
            if (sl6.isIconTopTipsShow()) {
                imageView.setVisibility(0);
                if (cOUIHintRedDot != null) {
                    cOUIHintRedDot.setVisibility(4);
                }
                int i4 = a.f14823a[sl6.getCornerTipType().ordinal()];
                if (i4 == 1) {
                    imageView.setImageResource(R$drawable.common_icon_bate_tips);
                } else if (i4 != 2) {
                    imageView.setVisibility(4);
                } else {
                    Drawable cornerDrawable = sl6.getCornerDrawable();
                    if (cornerDrawable != null) {
                        imageView.setImageDrawable(cornerDrawable);
                    }
                }
            } else {
                if (cOUIHintRedDot != null) {
                    if (sl6.isCornerTipsShow()) {
                        i3 = 0;
                    } else {
                        i3 = 4;
                    }
                    cOUIHintRedDot.setVisibility(i3);
                }
                imageView.setVisibility(4);
            }
        }
        EditorMenuItemView editorMenuItemView = (EditorMenuItemView) baseRecycleViewHolder.findViewById(com.oplus.gallery.basebiz.R$id.base_editorMenuItem_item_icon);
        TextView textView = (TextView) baseRecycleViewHolder.findViewById(com.oplus.gallery.basebiz.R$id.base_editorMenuItem_item_name);
        if (editorMenuItemView == null || textView == null) {
            kg8.o("EditingMenuAdapter", "bindData view is null, menuItemView:" + editorMenuItemView + ", nameTextView:" + textView, null);
            return;
        }
        textView.setTextColor(this.r);
        editorMenuItemView.setDrawBorder(false);
        ItemStatus status = sl6.getStatus();
        ItemStatus itemStatus = ItemStatus.LOADING;
        int i5 = this.t;
        Context context = this.d;
        if (status == itemStatus) {
            editorMenuItemView.setNormalDrawFlag(137);
            textView.setText(context.getString(R$string.common_downloading_progress, Integer.valueOf((int) (sl6.getLoadProgress() * ((float) 100)))));
            editorMenuItemView.setItemBackgroundColor(i5);
            editorMenuItemView.setProgress(sl6.getLoadProgress());
        } else if (status == ItemStatus.SCANNING) {
            editorMenuItemView.setNormalDrawFlag(137);
            textView.setText(context.getString(com.oplus.gallery.photoeditor.R$string.photoeditorpage_best_take_background_scanning, Integer.valueOf((int) (sl6.getLoadProgress() * ((float) 100)))));
            editorMenuItemView.setItemBackgroundColor(i5);
            editorMenuItemView.setProgress(sl6.getLoadProgress());
        } else {
            editorMenuItemView.setNormalDrawFlag(11);
            if (sl6.isSelected()) {
                i2 = this.s;
            } else {
                i2 = this.q;
            }
            editorMenuItemView.setItemBackgroundColor(i2);
            if (status == ItemStatus.INSTALLING) {
                textView.setText(R$string.common_installing);
            }
        }
        if (baseRecycleViewHolder instanceof zia) {
            zia = (zia) baseRecycleViewHolder;
        }
        if (zia != null) {
            zia.f(new g96(sl6, editorMenuItemView, this));
        }
        if (!sl6.isDisableStyle()) {
            zt1.b(baseRecycleViewHolder, 1);
        } else {
            zt1.b(baseRecycleViewHolder, 3);
        }
    }
}
