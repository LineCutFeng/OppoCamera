package com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.oplus.aiunit.vision.bt7;
import com.oplus.aiunit.vision.tyl;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkSeriesTitleAdapter.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/adapter/WatermarkSeriesTitleAdapter;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/BaseRecyclerAdapter;", "Lcom/oplus/aiunit/vision/tyl;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nWatermarkSeriesTitleAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkSeriesTitleAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/adapter/WatermarkSeriesTitleAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,66:1\n1#2:67\n*E\n"})
/* loaded from: classes10.dex */
public final class WatermarkSeriesTitleAdapter extends BaseRecyclerAdapter<tyl> {
    public final Context o;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public WatermarkSeriesTitleAdapter(Context context, ArrayList arrayList) {
        super(context, arrayList);
        Intrinsics.checkNotNullParameter(arrayList, "data");
        this.o = context;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final int D(int i) {
        return R$layout.picture3d_editor_watermark_master_series_title_item;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    /* renamed from: K */
    public final BaseRecycleViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        BaseRecycleViewHolder K = super.onCreateViewHolder(viewGroup, i);
        Intrinsics.checkNotNullExpressionValue(K, "onCreateViewHolder(...)");
        bt7.a(null, K.itemView, new COUIPressFeedbackHelper(K.itemView, 0));
        return K;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder, int, com.oplus.aiunit.vision.fy1] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, tyl tyl) {
        TextView textView;
        Float f;
        Float f2;
        ViewGroup.LayoutParams layoutParams;
        int i2;
        int i3;
        Resources resources;
        String str;
        tyl tyl2 = tyl;
        LinearLayout.LayoutParams layoutParams2 = null;
        if (baseRecycleViewHolder != null) {
            textView = (TextView) baseRecycleViewHolder.findViewById(R$id.series_title_item_tv);
        } else {
            textView = null;
        }
        Context context = this.o;
        if (textView != null) {
            int textId = tyl2.getTextId();
            if (context != null) {
                str = context.getString(textId);
            } else {
                str = null;
            }
            textView.setText(str);
        }
        if (context == null || (resources = context.getResources()) == null) {
            f = null;
        } else {
            f = Float.valueOf(resources.getDimension(R$dimen.picture3d_editor_watermark_master_series_title_margin_horizontal));
        }
        if (i == 0) {
            f2 = Float.valueOf(0.0f);
        } else {
            f2 = f;
        }
        boolean z = true;
        if (i == getItemCount() - 1) {
            f = Float.valueOf(0.0f);
        }
        if (textView != null) {
            layoutParams = textView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        }
        if (layoutParams2 != null) {
            if (f2 != null) {
                i2 = (int) f2.floatValue();
            } else {
                i2 = 0;
            }
            if (f != null) {
                i3 = (int) f.floatValue();
            } else {
                i3 = 0;
            }
            layoutParams2.setMargins(i2, 0, i3, 0);
        }
        if (textView != null) {
            textView.setLayoutParams(layoutParams2);
        }
        if (!tyl2.isSelected()) {
            z = false;
        }
        if (z) {
            if (context != null && textView != null) {
                textView.setTextColor(ContextCompat.getColor(context, R$color.picture3d_editor_watermark_series_title_text_high_light_color));
            }
        } else if (context != null && textView != null) {
            textView.setTextColor(ContextCompat.getColor(context, R$color.picture3d_editor_watermark_series_title_text_color));
        }
    }
}
