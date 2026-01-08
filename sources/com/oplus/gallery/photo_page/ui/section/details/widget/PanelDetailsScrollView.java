package com.oplus.gallery.photo_page.ui.section.details.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.core.content.ContextCompat;
import com.coui.appcompat.scrollview.COUIScrollView;
import com.oplus.aiunit.vision.zpa;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.R$drawable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: PanelDetailsScrollView.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001b\u0010\b\u001a\u00020\u00038BX\u0002¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/details/widget/PanelDetailsScrollView;", "Lcom/coui/appcompat/scrollview/COUIScrollView;", "Lcom/oplus/aiunit/vision/zpa;", "", "c", "Lkotlin/Lazy;", "getMaskHeight", "()I", "maskHeight", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPanelDetailsScrollView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PanelDetailsScrollView.kt\ncom/oplus/gallery/photo_page/ui/section/details/widget/PanelDetailsScrollView\n+ 2 Canvas.kt\nandroidx/core/graphics/CanvasKt\n*L\n1#1,73:1\n47#2,8:74\n*S KotlinDebug\n*F\n+ 1 PanelDetailsScrollView.kt\ncom/oplus/gallery/photo_page/ui/section/details/widget/PanelDetailsScrollView\n*L\n56#1:74,8\n*E\n"})
/* loaded from: classes9.dex */
public final class PanelDetailsScrollView extends COUIScrollView implements zpa {

    /* renamed from: a  reason: collision with root package name */
    public Drawable f14367a;
    public boolean b;
    public final Lazy c;

    /* compiled from: PanelDetailsScrollView.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.$context.getResources().getDimensionPixelSize(R$dimen.photopage_detail_content_mask_height));
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PanelDetailsScrollView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final int getMaskHeight() {
        return ((Number) this.c.getValue()).intValue();
    }

    @Override // com.oplus.aiunit.vision.zpa
    public final void a(boolean z) {
        Drawable drawable;
        if (this.b != z) {
            this.b = z;
            if (z) {
                drawable = ContextCompat.getDrawable(getContext(), R$drawable.photo_detail_panel_mask_night);
            } else {
                drawable = ContextCompat.getDrawable(getContext(), R$drawable.photo_detail_panel_mask);
            }
            this.f14367a = drawable;
            if (drawable != null) {
                drawable.setBounds(0, 0, getWidth(), RangesKt.coerceAtMost(getMaskHeight(), getHeight() - getPaddingBottom()));
            }
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.draw(canvas);
        if (getScrollY() > 0 && this.f14367a != null) {
            int save = canvas.save();
            canvas.translate(0.0f, (float) getScrollY());
            try {
                Drawable drawable = this.f14367a;
                if (drawable != null) {
                    drawable.draw(canvas);
                }
            } finally {
                canvas.restoreToCount(save);
            }
        }
    }

    @Override // com.coui.appcompat.scrollview.COUIScrollView, android.widget.ScrollView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Drawable drawable = this.f14367a;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), RangesKt.coerceAtMost(getMaskHeight(), getHeight() - getPaddingBottom()));
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PanelDetailsScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PanelDetailsScrollView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PanelDetailsScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14367a = ContextCompat.getDrawable(context, R$drawable.photo_detail_panel_mask_night);
        this.b = true;
        this.c = LazyKt.lazy(new a(context));
    }
}
