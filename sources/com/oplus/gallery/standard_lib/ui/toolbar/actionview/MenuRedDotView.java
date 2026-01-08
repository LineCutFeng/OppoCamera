package com.oplus.gallery.standard_lib.ui.toolbar.actionview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.oplus.gallery.foundation.ui.R$dimen;
import com.oplus.gallery.foundation.ui.R$drawable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MenuRedDotView.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aB\u001b\b\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0019\u0010\u001dB#\b\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u000f¢\u0006\u0004\b\u0019\u0010\u001fR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001d\u0010\u000e\u001a\u0004\u0018\u00010\t8BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000f8BX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0016\u001a\u00020\u000f8BX\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0015\u0010\u0012¨\u0006 "}, d2 = {"Lcom/oplus/gallery/standard_lib/ui/toolbar/actionview/MenuRedDotView;", "Landroidx/appcompat/widget/AppCompatImageView;", "", com.baidu.mapauto.auth.net.a.b, "Z", "isRedDotVisible", "()Z", "setRedDotVisible", "(Z)V", "Landroid/graphics/drawable/Drawable;", "b", "Lkotlin/Lazy;", "getMRedDotDrawable", "()Landroid/graphics/drawable/Drawable;", "mRedDotDrawable", "", "c", "getMSize", "()I", "mSize", "d", "getMRedDotSize", "mRedDotSize", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class MenuRedDotView extends AppCompatImageView {

    /* renamed from: a  reason: collision with root package name */
    public boolean f15564a;
    public final Lazy b = LazyKt.lazy(new a(this));
    public final Lazy c = LazyKt.lazy(new c(this));
    public final Lazy d = LazyKt.lazy(new b(this));

    /* compiled from: MenuRedDotView.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Drawable> {
        final /* synthetic */ MenuRedDotView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(MenuRedDotView menuRedDotView) {
            super(0);
            this.this$0 = menuRedDotView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            return this.this$0.getContext().getDrawable(R$drawable.common_popup_list_window_item_red_dot);
        }
    }

    /* compiled from: MenuRedDotView.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        final /* synthetic */ MenuRedDotView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(MenuRedDotView menuRedDotView) {
            super(0);
            this.this$0 = menuRedDotView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getContext().getResources().getDimensionPixelSize(R$dimen.common_menu_item_red_dot_wh));
        }
    }

    /* compiled from: MenuRedDotView.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Integer> {
        final /* synthetic */ MenuRedDotView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(MenuRedDotView menuRedDotView) {
            super(0);
            this.this$0 = menuRedDotView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getContext().getResources().getDimensionPixelSize(R$dimen.common_toolbar_menu_item_wh));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public MenuRedDotView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        setScaleType(ImageView.ScaleType.CENTER);
    }

    private final Drawable getMRedDotDrawable() {
        return (Drawable) this.b.getValue();
    }

    private final int getMRedDotSize() {
        return ((Number) this.d.getValue()).intValue();
    }

    private final int getMSize() {
        return ((Number) this.c.getValue()).intValue();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable mRedDotDrawable;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.f15564a && (mRedDotDrawable = getMRedDotDrawable()) != null) {
            mRedDotDrawable.setBounds(getMSize() - getMRedDotSize(), 0, getMSize(), getMRedDotSize());
            mRedDotDrawable.draw(canvas);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(getMSize(), getMSize());
    }

    public final void setRedDotVisible(boolean z) {
        this.f15564a = z;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public MenuRedDotView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        setScaleType(ImageView.ScaleType.CENTER);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public MenuRedDotView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        setScaleType(ImageView.ScaleType.CENTER);
    }
}
