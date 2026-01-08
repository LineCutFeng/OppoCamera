package com.oplus.gallery.photoeditor.widget.layout;

import android.content.Context;
import android.text.Html;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.oplus.aiunit.vision.bq4;
import com.oplus.gallery.foundation.util.brandconfig.ProductBrand;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.standard_lib.ui.SuitableSizeTextView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIWatermarkView.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/photoeditor/widget/layout/AIWatermarkView;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAIWatermarkView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIWatermarkView.kt\ncom/oplus/gallery/photoeditor/widget/layout/AIWatermarkView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1#2:62\n*E\n"})
/* loaded from: classes10.dex */
public final class AIWatermarkView extends RelativeLayout {
    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIWatermarkView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIWatermarkView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        String str;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.picture3d_editor_ai_repair_watermark_view, (ViewGroup) this, true).setId(R$id.editor_ai_watermark_root_view);
        setBackgroundColor(0);
        String i2 = bq4.i("product_brand", null);
        SuitableSizeTextView suitableSizeTextView = (SuitableSizeTextView) findViewById(R$id.editor_repair_watermark_tv);
        if (suitableSizeTextView != null) {
            if (bq4.e("is_region_cn", false, 6)) {
                str = "";
            } else {
                if (Intrinsics.areEqual(i2, ProductBrand.ONEPLUS_BRAND.getBrand())) {
                    i = R$string.picture3d_editor_text_generic_ai_generation_hint_oneplus_new;
                } else if (Intrinsics.areEqual(i2, ProductBrand.REALME_BRAND.getBrand())) {
                    i = R$string.picture3d_editor_text_generic_ai_generation_hint_realme_next;
                } else {
                    i = R$string.picture3d_editor_text_generic_ai_generation_hint_oppo;
                }
                str = getResources().getString(i);
                Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
            }
            suitableSizeTextView.setText(Html.fromHtml(str, 0));
        }
    }
}
