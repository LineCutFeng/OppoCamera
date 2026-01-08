package com.oplus.gallery.videoeditorpage.video.business.filter;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.ew5;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$font;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.widget.adapter.VideoEditorFilterMenuAdapter;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorFilterSubUIController.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/videoeditorpage/video/business/filter/EditorFilterSubUIController$initAdapter$1", "Lcom/oplus/gallery/videoeditorpage/widget/adapter/VideoEditorFilterMenuAdapter;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class EditorFilterSubUIController$initAdapter$1 extends VideoEditorFilterMenuAdapter {
    public final /* synthetic */ EditorFilterSubUIController s;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorFilterSubUIController$initAdapter$1(EditorFilterSubUIController editorFilterSubUIController, Context context, ArrayList arrayList) {
        super(context, arrayList);
        this.s = editorFilterSubUIController;
        Intrinsics.checkNotNull(context);
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final int D(int i) {
        return R$layout.videoeditor_filter_menu_item;
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.adapter.VideoEditorFilterMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter
    /* renamed from: R */
    public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6) {
        AppCompatImageView appCompatImageView;
        int i2;
        Bitmap bitmap;
        int i3;
        Intrinsics.checkNotNullParameter(baseRecycleViewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(sl6, MapController.ITEM_LAYER_TAG);
        super.z(baseRecycleViewHolder, i, sl6);
        EditorMenuItemView T = T(baseRecycleViewHolder);
        if (T != null) {
            Typeface create = Typeface.create(T.getResources().getFont(R$font.d_din_pro_700_bold), 1);
            Intrinsics.checkNotNullExpressionValue(create, "create(...)");
            T.setCenterTextTypeface(create);
            View findViewById = baseRecycleViewHolder.findViewById(R$id.item_corner_ic);
            if (findViewById instanceof AppCompatImageView) {
                appCompatImageView = (AppCompatImageView) findViewById;
            } else {
                appCompatImageView = null;
            }
            if (appCompatImageView != null) {
                if (sl6.getMasterType() == 9 || sl6.getMasterType() == 10) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                appCompatImageView.setVisibility(i3);
            }
            T.setNormalDrawFlag(40);
            T.setSelectedDrawFlag(60);
            T.setDrawForegroundColor(!TextUtils.isEmpty(sl6.getCenterText()));
            T.setDrawCenterIcon(false);
            TextView textView = (TextView) baseRecycleViewHolder.findViewById(com.oplus.gallery.basebiz.R$id.base_editorMenuItem_item_tip);
            EditorFilterSubUIController editorFilterSubUIController = this.s;
            editorFilterSubUIController.getClass();
            if (textView != null) {
                if (sl6.getMasterType() != 0) {
                    textView.setVisibility(0);
                    switch (sl6.getMasterType()) {
                        case 1:
                            textView.setText(R$string.base_photo_edit_master);
                            break;
                        case 2:
                            textView.setText(R$string.picture3d_new_editor_text_filter_c_g_ssx04_2020);
                            break;
                        case 3:
                            textView.setText(R$string.base_photo_edit_cc_film);
                            break;
                        case 4:
                            textView.setText(R$string.base_photo_edit_nc_film);
                            break;
                        case 5:
                            textView.setText(R$string.base_photo_edit_nh_film);
                            break;
                        case 6:
                            textView.setText(R$string.base_photo_edit_c200_film);
                            break;
                        case 7:
                            textView.setText(R$string.base_photo_edit_e100_film);
                            break;
                        case 8:
                            textView.setText(R$string.base_photo_edit_classics_film);
                            break;
                        case 9:
                        case 10:
                            textView.setText(R$string.base_photo_edit_ccd);
                            break;
                        case 11:
                            textView.setText(R$string.base_photo_edit_800t_film);
                            break;
                        default:
                            textView.setVisibility(4);
                            break;
                    }
                } else {
                    textView.setVisibility(4);
                }
            }
            TextView U = U(baseRecycleViewHolder);
            if (U != null) {
                U.setVisibility(0);
            }
            if (i == editorFilterSubUIController.B.f15742a) {
                i2 = R$color.white;
            } else {
                i2 = R$color.videoeditor_filter_item_name_color;
            }
            Context context = this.d;
            if (U != null) {
                U.setTextColor(context.getColorStateList(i2));
            }
            if (i == 0) {
                Context context2 = zt4.f13129a;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = null;
                }
                bitmap = ew5.a(sl6.getIconResId(), context2);
            } else {
                bitmap = BitmapFactory.decodeResource(context.getResources(), sl6.getIconResId());
            }
            T.c(bitmap, null);
        }
    }
}
