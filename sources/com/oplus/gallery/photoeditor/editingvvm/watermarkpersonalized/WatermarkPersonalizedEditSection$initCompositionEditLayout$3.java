package com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.ixn;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.pwn;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkPersonalizedEditSection.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/oplus/gallery/photoeditor/editingvvm/watermarkpersonalized/WatermarkPersonalizedEditSection$initCompositionEditLayout$3", "Lcom/oplus/gallery/business_lib/template/editor/adapter/BaseRecyclerAdapter;", "Lcom/oplus/aiunit/vision/pwn;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class WatermarkPersonalizedEditSection$initCompositionEditLayout$3 extends BaseRecyclerAdapter<pwn> {
    public final /* synthetic */ int o;
    public final /* synthetic */ WatermarkPersonalizedEditSection p;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public WatermarkPersonalizedEditSection$initCompositionEditLayout$3(List<pwn> list, int i, WatermarkPersonalizedEditSection watermarkPersonalizedEditSection, BaseActivity baseActivity) {
        super(baseActivity, list);
        this.o = i;
        this.p = watermarkPersonalizedEditSection;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final int D(int i) {
        int i2 = WatermarkPersonalizedEditSection.i1;
        int i3 = WatermarkPersonalizedEditSection.i1;
        int i4 = this.o;
        if (i4 == i3) {
            return R$layout.picture3d_editor_personalise_wartermark_position_list_item;
        }
        boolean z = true;
        if (!(i4 == WatermarkPersonalizedEditSection.j1 || i4 == WatermarkPersonalizedEditSection.k1)) {
            z = false;
        }
        if (z) {
            return R$layout.picture3d_editor_personalise_wartermark_position_list_land_medium_item;
        }
        return R$layout.picture3d_editor_personalise_wartermark_position_list_item;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final void I(int i, int i2, View view) {
        boolean z;
        int i3 = WatermarkPersonalizedEditSection.i1;
        Boolean bool = (Boolean) han.b(this.p.j, "WatermarkPersonalizedEditVM/AddWatermarkUnderway");
        if (bool != null) {
            z = bool.booleanValue();
        } else {
            z = false;
        }
        if (e8k.g() || z) {
            kg8.c("WatermarkPersonalizedEditSection", 3, new ixn(z));
        } else {
            super.I(i, i2, view);
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder, int, com.oplus.aiunit.vision.fy1] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, pwn pwn) {
        pwn pwn2 = pwn;
        Intrinsics.checkNotNullParameter(baseRecycleViewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(pwn2, MapController.ITEM_LAYER_TAG);
        View view = baseRecycleViewHolder.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) view;
        ImageView imageView = (ImageView) frameLayout.findViewById(R$id.iv_rounded_corners_ring);
        ImageView imageView2 = (ImageView) frameLayout.findViewById(R$id.iv_watermark_position);
        if (pwn2.isSelected()) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        imageView2.setImageBitmap(pwn2.f8724a);
    }
}
