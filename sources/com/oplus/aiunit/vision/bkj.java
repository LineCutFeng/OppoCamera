package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.coui.appcompat.scrollview.COUINestedScrollView;
import com.coui.appcompat.scrollview.COUIScrollView;
import com.oplus.dmp.sdk.IInitCallback;
import com.oplus.dmp.sdk.InitConfig;
import com.oplus.dmp.sdk.SearchManager;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.ui.dialog.SpringFestivalWatermarkGuideFragment;
import com.oplus.gallery.standard_lib.ui.SuitableSizeTextView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class bkj implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2412a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bkj(int i, Object obj, Object obj2, Object obj3) {
        this.f2412a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        TextView textView;
        TextView textView2;
        ImageView imageView;
        COUIScrollView cOUIScrollView;
        int i6;
        Resources resources;
        Resources resources2;
        Resources resources3;
        int i7 = this.f2412a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i7) {
            case 0:
                ((SearchManager) obj3).lambda$init$0((InitConfig) obj2, (IInitCallback) obj);
                return;
            default:
                SpringFestivalWatermarkGuideFragment springFestivalWatermarkGuideFragment = (SpringFestivalWatermarkGuideFragment) obj3;
                View view = (View) obj2;
                Resources resources4 = (Resources) obj;
                int i8 = SpringFestivalWatermarkGuideFragment.G;
                Intrinsics.checkNotNullParameter(springFestivalWatermarkGuideFragment, "this$0");
                Intrinsics.checkNotNullParameter(view, "$view");
                Context context = springFestivalWatermarkGuideFragment.getContext();
                if (context == null || (resources3 = context.getResources()) == null) {
                    i = 0;
                } else {
                    i = resources3.getDimensionPixelSize(R$dimen.base_multiple_page_guides_text_field_max_size);
                }
                Context context2 = springFestivalWatermarkGuideFragment.getContext();
                if (context2 == null || (resources2 = context2.getResources()) == null) {
                    i2 = 0;
                } else {
                    i2 = resources2.getDimensionPixelSize(R$dimen.base_multiple_page_guides_text_desc_margin_top);
                }
                Context context3 = springFestivalWatermarkGuideFragment.getContext();
                if (context3 == null || (resources = context3.getResources()) == null) {
                    i3 = 0;
                } else {
                    i3 = resources.getDimensionPixelSize(R$dimen.base_multiple_page_guides_text_field_padding_bottom);
                }
                SuitableSizeTextView suitableSizeTextView = springFestivalWatermarkGuideFragment.E;
                if (suitableSizeTextView != null) {
                    i4 = suitableSizeTextView.getHeight();
                } else {
                    i4 = 0;
                }
                SuitableSizeTextView suitableSizeTextView2 = springFestivalWatermarkGuideFragment.F;
                if (suitableSizeTextView2 != null) {
                    i5 = suitableSizeTextView2.getHeight();
                } else {
                    i5 = 0;
                }
                int coerceAtMost = RangesKt.coerceAtMost(i4 + i5 + i2 + i3, i);
                View findViewById = view.findViewById(R$id.divider_line);
                Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
                View findViewById2 = view.findViewById(R$id.page_title);
                COUINestedScrollView cOUINestedScrollView = null;
                if (findViewById2 instanceof TextView) {
                    textView = (TextView) findViewById2;
                } else {
                    textView = null;
                }
                if (textView != null) {
                    textView.setText(resources4.getString(R$string.basebiz_spring_festival_watermark_guide_panel_title), TextView.BufferType.NORMAL);
                }
                View findViewById3 = view.findViewById(R$id.summary);
                if (findViewById3 instanceof TextView) {
                    textView2 = (TextView) findViewById3;
                } else {
                    textView2 = null;
                }
                if (textView2 != null) {
                    textView2.setText(resources4.getString(R$string.basebiz_spring_festival_watermark_guide_panel_description), TextView.BufferType.NORMAL);
                }
                View findViewById4 = view.findViewById(R$id.image_content);
                if (findViewById4 instanceof ImageView) {
                    imageView = (ImageView) findViewById4;
                } else {
                    imageView = null;
                }
                if (imageView != null) {
                    if (bq4.e("is_realme_brand", false, 6)) {
                        i6 = R$drawable.basebiz_realme_spring_festival_watermark_guide_panel_source;
                    } else if (bq4.e("is_oneplus_brand", false, 6)) {
                        i6 = R$drawable.basebiz_oneplus_spring_festival_watermark_guide_panel_source;
                    } else if (bq4.e("is_oppo_brand", false, 6)) {
                        i6 = R$drawable.basebiz_oppo_spring_festival_watermark_guide_panel_source;
                    } else {
                        i6 = R$drawable.basebiz_oppo_spring_festival_watermark_guide_panel_source;
                    }
                    imageView.setImageResource(i6);
                }
                View findViewById5 = view.findViewById(R$id.text_field);
                if (findViewById5 instanceof COUIScrollView) {
                    cOUIScrollView = (COUIScrollView) findViewById5;
                } else {
                    cOUIScrollView = null;
                }
                if (cOUIScrollView != null) {
                    ViewGroup.LayoutParams layoutParams = cOUIScrollView.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = coerceAtMost;
                        cOUIScrollView.setLayoutParams(layoutParams);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
                View findViewById6 = view.findViewById(R$id.scroll_container);
                if (findViewById6 instanceof COUINestedScrollView) {
                    cOUINestedScrollView = (COUINestedScrollView) findViewById6;
                }
                if (cOUINestedScrollView != null) {
                    cOUINestedScrollView.setOnScrollChangeListener(new m4l(cOUINestedScrollView, findViewById));
                    cOUINestedScrollView.postDelayed(new l8d(1, cOUINestedScrollView, findViewById), 500);
                    return;
                }
                return;
        }
    }
}
