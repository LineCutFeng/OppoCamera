package com.oplus.gallery.basebiz.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.MainThread;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewGroupKt;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MainTabToolbar.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010(\u001a\u00020'\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)\u0012\b\b\u0002\u0010+\u001a\u00020\u0006¢\u0006\u0004\b,\u0010-J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007R\u001b\u0010\u000e\u001a\u00020\t8FX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0011\u001a\u00020\t8FX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\rR\u001b\u0010\u0014\u001a\u00020\t8FX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0013\u0010\rR\u001b\u0010\u0018\u001a\u00020\u00018BX\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0016\u0010\u0017R#\u0010\u001e\u001a\n \u001a*\u0004\u0018\u00010\u00190\u00198BX\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u000b\u001a\u0004\b\u001c\u0010\u001dR#\u0010!\u001a\n \u001a*\u0004\u0018\u00010\u00190\u00198BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u000b\u001a\u0004\b \u0010\u001dR#\u0010&\u001a\n \u001a*\u0004\u0018\u00010\"0\"8BX\u0002¢\u0006\f\n\u0004\b#\u0010\u000b\u001a\u0004\b$\u0010%¨\u0006."}, d2 = {"Lcom/oplus/gallery/basebiz/widget/MainTabToolbar;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "visible", "", "setTitleShadowVisible", "", "gravity", "setButtonsGravity", "Lcom/oplus/gallery/basebiz/widget/BlurButtonWrapperView;", com.baidu.mapauto.auth.net.a.b, "Lkotlin/Lazy;", "getCancelButtonWrapperView", "()Lcom/oplus/gallery/basebiz/widget/BlurButtonWrapperView;", "cancelButtonWrapperView", "b", "getSearchButtonWrapperView", "searchButtonWrapperView", "c", "getOverflowButtonWrapperView", "overflowButtonWrapperView", "d", "getContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", TtmlNode.RUBY_CONTAINER, "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "e", "getTitleView", "()Landroid/widget/TextView;", "titleView", "f", "getSubTitleView", "subTitleView", "Landroid/widget/FrameLayout;", "g", "getButtonLayout", "()Landroid/widget/FrameLayout;", "buttonLayout", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMainTabToolbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainTabToolbar.kt\ncom/oplus/gallery/basebiz/widget/MainTabToolbar\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,203:1\n1313#2,2:204\n260#3:206\n262#3,2:207\n*S KotlinDebug\n*F\n+ 1 MainTabToolbar.kt\ncom/oplus/gallery/basebiz/widget/MainTabToolbar\n*L\n124#1:204,2\n152#1:206\n155#1:207,2\n*E\n"})
/* loaded from: classes8.dex */
public final class MainTabToolbar extends ConstraintLayout {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f13515a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public int h;

    /* compiled from: MainTabToolbar.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<FrameLayout> {
        final /* synthetic */ MainTabToolbar this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(MainTabToolbar mainTabToolbar) {
            super(0);
            this.this$0 = mainTabToolbar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final FrameLayout invoke() {
            return (FrameLayout) this.this$0.findViewById(R$id.fl_buttons);
        }
    }

    /* compiled from: MainTabToolbar.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<BlurButtonWrapperView> {
        final /* synthetic */ MainTabToolbar this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(MainTabToolbar mainTabToolbar) {
            super(0);
            this.this$0 = mainTabToolbar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final BlurButtonWrapperView invoke() {
            return (BlurButtonWrapperView) this.this$0.findViewById(R$id.cancelButtonWrapperView);
        }
    }

    /* compiled from: MainTabToolbar.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<ConstraintLayout> {
        final /* synthetic */ MainTabToolbar this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(MainTabToolbar mainTabToolbar) {
            super(0);
            this.this$0 = mainTabToolbar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ConstraintLayout invoke() {
            return (ConstraintLayout) this.this$0.findViewById(R$id.container);
        }
    }

    /* compiled from: MainTabToolbar.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<BlurButtonWrapperView> {
        final /* synthetic */ MainTabToolbar this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(MainTabToolbar mainTabToolbar) {
            super(0);
            this.this$0 = mainTabToolbar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final BlurButtonWrapperView invoke() {
            return (BlurButtonWrapperView) this.this$0.findViewById(R$id.overflowButtonWrapperView);
        }
    }

    /* compiled from: MainTabToolbar.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<BlurButtonWrapperView> {
        final /* synthetic */ MainTabToolbar this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(MainTabToolbar mainTabToolbar) {
            super(0);
            this.this$0 = mainTabToolbar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final BlurButtonWrapperView invoke() {
            return (BlurButtonWrapperView) this.this$0.findViewById(R$id.searchButtonWrapperView);
        }
    }

    /* compiled from: MainTabToolbar.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<TextView> {
        final /* synthetic */ MainTabToolbar this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(MainTabToolbar mainTabToolbar) {
            super(0);
            this.this$0 = mainTabToolbar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            return (TextView) this.this$0.findViewById(R$id.toolbarSubTitle);
        }
    }

    /* compiled from: MainTabToolbar.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<TextView> {
        final /* synthetic */ MainTabToolbar this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(MainTabToolbar mainTabToolbar) {
            super(0);
            this.this$0 = mainTabToolbar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            return (TextView) this.this$0.findViewById(R$id.toolbarTitle);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MainTabToolbar(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void c(MainTabToolbar mainTabToolbar, int i, int i2) {
        mainTabToolbar.getContainer().setPaddingRelative(i, mainTabToolbar.getContainer().getPaddingTop(), i2, mainTabToolbar.getContainer().getPaddingBottom());
    }

    public static void d(MainTabToolbar mainTabToolbar, int i) {
        if (mainTabToolbar.getSubTitleView().getCurrentTextColor() != i) {
            mainTabToolbar.getSubTitleView().setTextColor(i);
        }
    }

    public static void e(MainTabToolbar mainTabToolbar, float f2) {
        boolean z;
        if (mainTabToolbar.getSubTitleView().getTextSize() == f2) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            mainTabToolbar.getSubTitleView().setTextSize(0, f2);
        }
    }

    public static void f(MainTabToolbar mainTabToolbar, String str) {
        if (!mainTabToolbar.getSubTitleView().getText().equals(str)) {
            mainTabToolbar.getSubTitleView().setText(str);
        }
    }

    public static void g(MainTabToolbar mainTabToolbar, boolean z) {
        boolean z2;
        TextView subTitleView = mainTabToolbar.getSubTitleView();
        Intrinsics.checkNotNullExpressionValue(subTitleView, "<get-subTitleView>(...)");
        int i = 0;
        if (subTitleView.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 != z) {
            TextView subTitleView2 = mainTabToolbar.getSubTitleView();
            Intrinsics.checkNotNullExpressionValue(subTitleView2, "<get-subTitleView>(...)");
            if (!z) {
                i = 8;
            }
            subTitleView2.setVisibility(i);
        }
    }

    private final FrameLayout getButtonLayout() {
        return (FrameLayout) this.g.getValue();
    }

    private final ConstraintLayout getContainer() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ConstraintLayout) value;
    }

    private final TextView getSubTitleView() {
        return (TextView) this.f.getValue();
    }

    private final TextView getTitleView() {
        return (TextView) this.e.getValue();
    }

    public static void h(MainTabToolbar mainTabToolbar, String str) {
        if (!mainTabToolbar.getTitleView().getText().equals(str)) {
            mainTabToolbar.getTitleView().setText(str);
        }
    }

    public static void i(MainTabToolbar mainTabToolbar, int i) {
        if (mainTabToolbar.h != i) {
            if (i == 0) {
                mainTabToolbar.getTitleView().setTextSize(2, 28.0f);
            } else if (i == 1) {
                mainTabToolbar.getTitleView().setTextSize(2, 20.0f);
            }
            mainTabToolbar.h = i;
        }
    }

    public static void j(MainTabToolbar mainTabToolbar, int i) {
        if (mainTabToolbar.getTitleView().getCurrentTextColor() != i) {
            mainTabToolbar.getTitleView().setTextColor(i);
        }
    }

    public final List<View> a(boolean z) {
        TextView titleView = getTitleView();
        Intrinsics.checkNotNullExpressionValue(titleView, "<get-titleView>(...)");
        TextView subTitleView = getSubTitleView();
        Intrinsics.checkNotNullExpressionValue(subTitleView, "<get-subTitleView>(...)");
        List<View> mutableListOf = CollectionsKt.mutableListOf(titleView, subTitleView);
        if (z) {
            mutableListOf.add(getCancelButtonWrapperView());
        } else {
            mutableListOf.add(getOverflowButtonWrapperView());
            mutableListOf.add(getSearchButtonWrapperView());
        }
        return mutableListOf;
    }

    public final List<View> b(boolean z) {
        TextView titleView = getTitleView();
        Intrinsics.checkNotNullExpressionValue(titleView, "<get-titleView>(...)");
        TextView subTitleView = getSubTitleView();
        Intrinsics.checkNotNullExpressionValue(subTitleView, "<get-subTitleView>(...)");
        List<View> mutableListOf = CollectionsKt.mutableListOf(titleView, subTitleView);
        if (z) {
            mutableListOf.add(getOverflowButtonWrapperView());
            mutableListOf.add(getSearchButtonWrapperView());
        } else {
            mutableListOf.add(getCancelButtonWrapperView());
        }
        return mutableListOf;
    }

    public final BlurButtonWrapperView getCancelButtonWrapperView() {
        Object value = this.f13515a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (BlurButtonWrapperView) value;
    }

    public final BlurButtonWrapperView getOverflowButtonWrapperView() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (BlurButtonWrapperView) value;
    }

    public final BlurButtonWrapperView getSearchButtonWrapperView() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (BlurButtonWrapperView) value;
    }

    @MainThread
    public final void setButtonsGravity(int i) {
        ConstraintLayout.LayoutParams layoutParams;
        int i2;
        FrameLayout buttonLayout = getButtonLayout();
        Intrinsics.checkNotNullExpressionValue(buttonLayout, "<get-buttonLayout>(...)");
        for (View view : ViewGroupKt.getChildren(buttonLayout)) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            ((FrameLayout.LayoutParams) layoutParams2).gravity = 8388613 | i;
        }
        ViewGroup.LayoutParams layoutParams3 = getButtonLayout().getLayoutParams();
        if (layoutParams3 instanceof ConstraintLayout.LayoutParams) {
            layoutParams = (ConstraintLayout.LayoutParams) layoutParams3;
        } else {
            layoutParams = null;
        }
        if (layoutParams != null) {
            if (i == 48) {
                i2 = -1;
            } else {
                i2 = R$id.toolbarTitle;
            }
            layoutParams.bottomToBottom = i2;
        }
    }

    public final void setTitleShadowVisible(boolean z) {
        boolean z2;
        float f2 = 6.0f;
        boolean z3 = true;
        int i = 0;
        if (getTitleView().getShadowRadius() == 6.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 || !z) {
            if (getTitleView().getShadowRadius() != 0.0f) {
                z3 = false;
            }
            if (!z3 || z) {
                TextView titleView = getTitleView();
                if (!z) {
                    f2 = 0.0f;
                }
                if (z) {
                    i = getContext().getColor(R$color.base_album_tab_title_shadow);
                }
                titleView.setShadowLayer(f2, 0.0f, 0.0f, i);
            }
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MainTabToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MainTabToolbar(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MainTabToolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f13515a = LazyKt.lazy(new b(this));
        this.b = LazyKt.lazy(new e(this));
        this.c = LazyKt.lazy(new d(this));
        this.d = LazyKt.lazy(new c(this));
        this.e = LazyKt.lazy(new g(this));
        this.f = LazyKt.lazy(new f(this));
        this.g = LazyKt.lazy(new a(this));
        View.inflate(context, R$layout.layout_main_tab_toolbar, this);
        this.h = -1;
    }
}
