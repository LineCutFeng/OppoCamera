package com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized;

import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.dx1;
import com.oplus.aiunit.vision.oxn;
import com.oplus.aiunit.vision.pxn;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.bean.ItemType;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.widget.WatermarkPersonalizedEditTextItemView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkPersonalizedEditSection.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/oplus/gallery/photoeditor/editingvvm/watermarkpersonalized/WatermarkPersonalizedEditSection$initTextEditLayout$1", "Lcom/oplus/gallery/business_lib/template/editor/adapter/BaseRecyclerAdapter;", "Lcom/oplus/aiunit/vision/oxn;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class WatermarkPersonalizedEditSection$initTextEditLayout$1 extends BaseRecyclerAdapter<oxn> {
    public final /* synthetic */ WatermarkPersonalizedEditSection o;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public WatermarkPersonalizedEditSection$initTextEditLayout$1(List<oxn> list, WatermarkPersonalizedEditSection watermarkPersonalizedEditSection, BaseActivity baseActivity) {
        super(baseActivity, list);
        this.o = watermarkPersonalizedEditSection;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final int D(int i) {
        return R$layout.picture3d_editor_personalise_text_list_item;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder, int, com.oplus.aiunit.vision.fy1] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, oxn oxn) {
        String str;
        oxn oxn2 = oxn;
        Intrinsics.checkNotNullParameter(baseRecycleViewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(oxn2, MapController.ITEM_LAYER_TAG);
        View view = baseRecycleViewHolder.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.widget.WatermarkPersonalizedEditTextItemView");
        WatermarkPersonalizedEditTextItemView watermarkPersonalizedEditTextItemView = (WatermarkPersonalizedEditTextItemView) view;
        String str2 = oxn2.b;
        int i2 = WatermarkPersonalizedEditSection.i1;
        WatermarkPersonalizedEditSection watermarkPersonalizedEditSection = this.o;
        Context context = watermarkPersonalizedEditSection.h;
        String str3 = null;
        if (context != null) {
            str = context.getString(R$string.picture_editor_text_watermark_none);
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str2, str)) {
            ItemType itemType = ItemType.SIMPLE;
            Intrinsics.checkNotNullParameter(itemType, "<set-?>");
            oxn2.f8268a = itemType;
            String string = watermarkPersonalizedEditSection.h.getString(R$string.picture3d_editor_personalise_text_list_simple_item_description_string);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            oxn2.a(string);
        } else {
            ItemType itemType2 = ItemType.NORMAL;
            Intrinsics.checkNotNullParameter(itemType2, "<set-?>");
            oxn2.f8268a = itemType2;
        }
        watermarkPersonalizedEditTextItemView.setOnTouchListener(new dx1(1, watermarkPersonalizedEditSection, watermarkPersonalizedEditTextItemView));
        String str4 = watermarkPersonalizedEditSection.S0;
        Intrinsics.checkNotNullParameter(oxn2, MapController.ITEM_LAYER_TAG);
        Intrinsics.checkNotNullParameter(str4, "greetingTitle");
        int i3 = WatermarkPersonalizedEditTextItemView.b.f15129a[oxn2.f8268a.ordinal()];
        if (i3 == 1 || i3 == 2) {
            ItemType itemType3 = watermarkPersonalizedEditTextItemView.b;
            if (itemType3 == ItemType.NONE || itemType3 == ItemType.LOADING) {
                watermarkPersonalizedEditTextItemView.removeAllViews();
                LayoutInflater.from(watermarkPersonalizedEditTextItemView.getContext()).inflate(R$layout.picture3d_editor_personalise_text_list_normal_item, (ViewGroup) watermarkPersonalizedEditTextItemView, true);
                watermarkPersonalizedEditTextItemView.setBackground(watermarkPersonalizedEditTextItemView.f15128a);
                LinearLayout linearLayout = (LinearLayout) watermarkPersonalizedEditTextItemView.findViewById(R$id.ll_btn_area);
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
            }
            if (oxn2.f8268a == ItemType.SIMPLE) {
                TextView textView = (TextView) watermarkPersonalizedEditTextItemView.findViewById(R$id.tv_item_simple_description);
                RelativeLayout relativeLayout = (RelativeLayout) watermarkPersonalizedEditTextItemView.findViewById(R$id.rl_text_area);
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(8);
                }
                if (textView != null) {
                    textView.setVisibility(0);
                }
                if (textView != null) {
                    textView.setText(oxn2.c);
                }
                LinearLayout linearLayout2 = (LinearLayout) watermarkPersonalizedEditTextItemView.findViewById(R$id.ll_btn_area);
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(8);
                }
            } else {
                RelativeLayout relativeLayout2 = (RelativeLayout) watermarkPersonalizedEditTextItemView.findViewById(R$id.rl_text_area);
                if (relativeLayout2 != null) {
                    relativeLayout2.setVisibility(0);
                }
                TextView textView2 = (TextView) watermarkPersonalizedEditTextItemView.findViewById(R$id.tv_item_simple_description);
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                TextView textView3 = (TextView) watermarkPersonalizedEditTextItemView.findViewById(R$id.tv_item_title);
                if (textView3 != null) {
                    textView3.setText(oxn2.b);
                }
                TextView textView4 = (TextView) watermarkPersonalizedEditTextItemView.findViewById(R$id.tv_item_description);
                if (textView4 != null) {
                    textView4.setText(oxn2.c);
                }
                String str5 = oxn2.b;
                Context context2 = watermarkPersonalizedEditTextItemView.getContext();
                if (context2 != null) {
                    str3 = context2.getString(R$string.picture_editor_text_watermark_custom);
                }
                if (Intrinsics.areEqual(str5, str3)) {
                    LinearLayout linearLayout3 = (LinearLayout) watermarkPersonalizedEditTextItemView.findViewById(R$id.ll_btn_area);
                    if (linearLayout3 != null) {
                        linearLayout3.setVisibility(0);
                    }
                    ImageView imageView = (ImageView) watermarkPersonalizedEditTextItemView.findViewById(R$id.img_btn_edit);
                    if (imageView != null) {
                        imageView.setImageResource(R$drawable.photoedit_personalise_text_list_edit);
                    }
                } else if (Intrinsics.areEqual(str5, str4)) {
                    LinearLayout linearLayout4 = (LinearLayout) watermarkPersonalizedEditTextItemView.findViewById(R$id.ll_btn_area);
                    if (linearLayout4 != null) {
                        linearLayout4.setVisibility(0);
                    }
                    ImageView imageView2 = (ImageView) watermarkPersonalizedEditTextItemView.findViewById(R$id.img_btn_edit);
                    if (imageView2 != null) {
                        imageView2.setImageResource(R$drawable.photoedit_personalise_text_list_refresh_gray);
                    }
                } else {
                    LinearLayout linearLayout5 = (LinearLayout) watermarkPersonalizedEditTextItemView.findViewById(R$id.ll_btn_area);
                    if (linearLayout5 != null) {
                        linearLayout5.setVisibility(8);
                    }
                }
            }
        } else if (i3 == 3) {
            if (watermarkPersonalizedEditTextItemView.b != ItemType.LOADING) {
                watermarkPersonalizedEditTextItemView.removeAllViews();
                LayoutInflater.from(watermarkPersonalizedEditTextItemView.getContext()).inflate(R$layout.picture3d_editor_personalise_text_list_loading_item, (ViewGroup) watermarkPersonalizedEditTextItemView, true);
                int[] iArr = {WatermarkPersonalizedEditTextItemView.c, WatermarkPersonalizedEditTextItemView.d};
                float dimensionPixelSize = (float) watermarkPersonalizedEditTextItemView.getResources().getDimensionPixelSize(R$dimen.picture3d_editor_personalise_text_list_menu_bg_radius);
                float dimensionPixelSize2 = (float) watermarkPersonalizedEditTextItemView.getResources().getDimensionPixelSize(R$dimen.picture3d_editor_personalise_text_list_menu_bg_stroke);
                float f = dimensionPixelSize - dimensionPixelSize2;
                RoundRectShape roundRectShape = new RoundRectShape(new float[]{dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize}, new RectF(dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2), new float[]{f, f, f, f, f, f, f, f});
                pxn pxn = new pxn(iArr);
                ShapeDrawable shapeDrawable = new ShapeDrawable(roundRectShape);
                shapeDrawable.setShaderFactory(pxn);
                watermarkPersonalizedEditTextItemView.setBackground(shapeDrawable);
            }
            TextView textView5 = (TextView) watermarkPersonalizedEditTextItemView.findViewById(R$id.tv_loading_item_description);
            if (textView5 != null) {
                textView5.setText(oxn2.c);
            }
        }
        watermarkPersonalizedEditTextItemView.b = oxn2.f8268a;
    }
}
