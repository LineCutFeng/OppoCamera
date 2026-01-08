package com.oplus.gallery.basebiz.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.tips.def.COUIDefaultTopTips;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$integer;
import com.support.appcompat.R$attr;
import com.support.snackbar.R$color;
import com.support.tips.R$dimen;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: FloatingTipsView.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/basebiz/widget/FloatingTipsView;", "Lcom/coui/appcompat/tips/def/COUIDefaultTopTips;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nFloatingTipsView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingTipsView.kt\ncom/oplus/gallery/basebiz/widget/FloatingTipsView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,76:1\n162#2,8:77\n*S KotlinDebug\n*F\n+ 1 FloatingTipsView.kt\ncom/oplus/gallery/basebiz/widget/FloatingTipsView\n*L\n42#1:77,8\n*E\n"})
/* loaded from: classes8.dex */
public final class FloatingTipsView extends COUIDefaultTopTips {

    /* renamed from: a  reason: collision with root package name */
    public final ResponsiveUIModel f13512a;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FloatingTipsView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        ResponsiveUIModel responsiveUIModel;
        super.onConfigurationChanged(configuration);
        if (configuration != null && (responsiveUIModel = this.f13512a) != null) {
            responsiveUIModel.onConfigurationChanged(configuration);
        }
    }

    @Override // com.coui.appcompat.cardview.COUICardView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ResponsiveUIModel responsiveUIModel = this.f13512a;
        if (responsiveUIModel != null) {
            int paddingEnd = getPaddingEnd() + getPaddingStart() + responsiveUIModel.calculateGridWidth(getResources().getInteger(R$integer.floating_tips_view_max_width_require_col_count));
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            if (paddingEnd > 0 && mode != 0) {
                i = View.MeasureSpec.makeMeasureSpec(RangesKt.coerceAtMost(paddingEnd, size), mode);
            }
        }
        super.onMeasure(i, i2);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FloatingTipsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ FloatingTipsView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FloatingTipsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ((ImageView) findViewById(R$id.image)).setVisibility(8);
        View findViewById = findViewById(R$id.title);
        Intrinsics.checkNotNull(findViewById);
        Resources resources = findViewById.getResources();
        int i2 = R$dimen.coui_toptips_view_btn_margin;
        findViewById.setPadding(resources.getDimensionPixelSize(i2), findViewById.getPaddingTop(), findViewById.getResources().getDimensionPixelSize(i2), findViewById.getPaddingBottom());
        setCardBackgroundColor(ContextCompat.getColor(context, R$color.coui_snack_bar_background));
        setTipsTextColor(COUIContextUtil.getAttrColor(getContext(), R$attr.couiColorPrimaryNeutral));
        this.f13512a = new ResponsiveUIModel(context, context.getResources().getDisplayMetrics().widthPixels, 0).chooseMargin(MarginType.MARGIN_LARGE);
    }
}
