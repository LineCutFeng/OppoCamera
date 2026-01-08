package com.oplus.gallery.photoeditor.editingvvm.filter;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.sl6;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$font;
import com.oplus.gallery.photoeditor.R$layout;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FilterSection.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/oplus/gallery/photoeditor/editingvvm/filter/FilterSection$initViews$3", "Lcom/oplus/gallery/business_lib/template/editor/adapter/EditorMenuAdapter;", "Lcom/oplus/aiunit/vision/sl6;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class FilterSection$initViews$3 extends EditorMenuAdapter<sl6> {
    public final /* synthetic */ FilterSection q;

    /* compiled from: FilterSection.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ sl6 $item;
        final /* synthetic */ BaseRecycleViewHolder $viewHolder;
        final /* synthetic */ FilterSection$initViews$3 this$0;
        final /* synthetic */ FilterSection this$1;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(FilterSection$initViews$3 filterSection$initViews$3, BaseRecycleViewHolder baseRecycleViewHolder, FilterSection filterSection, sl6 sl6) {
            super(0);
            this.this$0 = filterSection$initViews$3;
            this.$viewHolder = baseRecycleViewHolder;
            this.this$1 = filterSection;
            this.$item = sl6;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            FilterSection$initViews$3 filterSection$initViews$3 = this.this$0;
            BaseRecycleViewHolder baseRecycleViewHolder = this.$viewHolder;
            filterSection$initViews$3.getClass();
            TextView textView = (TextView) baseRecycleViewHolder.findViewById(R$id.base_editorMenuItem_item_tip);
            FilterSection filterSection = this.this$1;
            sl6 sl6 = this.$item;
            doj doj = FilterSection.x;
            filterSection.getClass();
            if (textView != null) {
                if (sl6.getMasterType() != 0) {
                    boolean e = bq4.e("feature_is_support_hassel_device", false, 6);
                    BaseActivity baseActivity = filterSection.f;
                    if (e) {
                        textView.setBackgroundTintList(ContextCompat.getColorStateList(baseActivity, R$color.filter_list_item_in_use_tips_background_hassel));
                    } else {
                        textView.setBackgroundTintList(ContextCompat.getColorStateList(baseActivity, R$color.filter_list_item_in_use_tips_background_not_hassel));
                    }
                    textView.setVisibility(0);
                    switch (sl6.getMasterType()) {
                        case 1:
                            textView.setText(R$string.base_photo_edit_master);
                            break;
                        case 2:
                            textView.setText(com.oplus.gallery.photoeditor.R$string.picture3d_new_editor_text_filter_c_g_ssx04_2020);
                            break;
                        case 3:
                            textView.setText(com.oplus.gallery.photoeditor.R$string.base_photo_edit_cc_film);
                            break;
                        case 4:
                            textView.setText(com.oplus.gallery.photoeditor.R$string.base_photo_edit_nc_film);
                            break;
                        case 5:
                            textView.setText(com.oplus.gallery.photoeditor.R$string.base_photo_edit_nh_film);
                            break;
                        case 6:
                            textView.setText(com.oplus.gallery.photoeditor.R$string.base_photo_edit_c200_film);
                            break;
                        case 7:
                            textView.setText(com.oplus.gallery.photoeditor.R$string.base_photo_edit_e100_film);
                            break;
                        case 8:
                            textView.setText(com.oplus.gallery.photoeditor.R$string.base_photo_edit_classics_film);
                            break;
                        case 9:
                        case 10:
                            textView.setText(com.oplus.gallery.photoeditor.R$string.base_photo_edit_ccd);
                            break;
                        case 11:
                            textView.setText(com.oplus.gallery.photoeditor.R$string.base_photo_edit_800t_film);
                            break;
                        default:
                            textView.setVisibility(4);
                            break;
                    }
                } else {
                    textView.setVisibility(4);
                }
            }
            this.this$0.U(this.$viewHolder).setVisibility(0);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public FilterSection$initViews$3(List<? extends sl6> list, FilterSection filterSection, Context context) {
        super(context, list);
        this.q = filterSection;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final int D(int i) {
        return R$layout.picture3d_editor_filter_menu_item_layout;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter
    /* renamed from: R */
    public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6) {
        TextView textView;
        Typeface font;
        Intrinsics.checkNotNullParameter(baseRecycleViewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(sl6, MapController.ITEM_LAYER_TAG);
        super.z(baseRecycleViewHolder, i, sl6);
        EditorMenuItemView editorMenuItemView = (EditorMenuItemView) baseRecycleViewHolder.findViewById(R$id.base_editorMenuItem_item_icon);
        doj doj = FilterSection.x;
        FilterSection filterSection = this.q;
        Resources resources = filterSection.g;
        if (!(resources == null || (font = resources.getFont(R$font.d_din_pro_700_bold)) == null)) {
            Typeface create = Typeface.create(font, 1);
            Intrinsics.checkNotNullExpressionValue(create, "create(...)");
            editorMenuItemView.setCenterTextTypeface(create);
        }
        editorMenuItemView.setNormalDrawFlag(40);
        editorMenuItemView.setSelectedDrawFlag(60);
        editorMenuItemView.setDrawForegroundColor(!TextUtils.isEmpty(sl6.getCenterText()));
        editorMenuItemView.setDrawCenterIcon(false);
        View findViewById = baseRecycleViewHolder.findViewById(com.oplus.gallery.photoeditor.R$id.item_tips);
        AppCompatImageView appCompatImageView = null;
        if (findViewById instanceof TextView) {
            textView = (TextView) findViewById;
        } else {
            textView = null;
        }
        if (textView != null) {
            if (sl6.isCornerTipsShow()) {
                textView.setVisibility(0);
            } else {
                textView.setVisibility(4);
            }
        }
        View findViewById2 = baseRecycleViewHolder.findViewById(com.oplus.gallery.photoeditor.R$id.item_corner_ic);
        if (findViewById2 instanceof AppCompatImageView) {
            appCompatImageView = (AppCompatImageView) findViewById2;
        }
        if (appCompatImageView != null) {
            if (sl6.getMasterType() == 9 || sl6.getMasterType() == 10) {
                if (bq4.e("feature_is_support_hassel_device", false, 6)) {
                    appCompatImageView.setImageResource(R$drawable.ic_item_corner_hassel);
                } else {
                    appCompatImageView.setImageResource(R$drawable.ic_item_corner_not_hassel);
                }
                appCompatImageView.setVisibility(0);
            } else {
                appCompatImageView.setVisibility(8);
            }
        }
        Bitmap image = sl6.getImage();
        if (image != null) {
            editorMenuItemView.c(image, new a(this, baseRecycleViewHolder, filterSection, sl6));
        }
    }
}
