package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$id;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ToolbarAnimationHelper.kt */
/* loaded from: classes8.dex */
public final class tim {

    /* renamed from: a  reason: collision with root package name */
    public final View f10364a;
    public final int b;
    public final a c;

    /* compiled from: ToolbarAnimationHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        public final int b;
        public final Function1<Float, Unit> c;

        /* renamed from: a  reason: collision with root package name */
        public final int f10365a = 0;
        public float d = 100.0f;
        public int e = Integer.MIN_VALUE;

        public a(int i, b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "progressChangeCallback");
            this.b = i;
            this.c = bVar;
        }
    }

    /* compiled from: ToolbarAnimationHelper.kt */
    @SourceDebugExtension({"SMAP\nToolbarAnimationHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ToolbarAnimationHelper.kt\ncom/oplus/gallery/business_lib/helper/ToolbarAnimationHelper$interpolator$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,103:1\n260#2:104\n329#2,4:105\n*S KotlinDebug\n*F\n+ 1 ToolbarAnimationHelper.kt\ncom/oplus/gallery/business_lib/helper/ToolbarAnimationHelper$interpolator$1\n*L\n43#1:104\n45#1:105,4\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<Float, Unit> {
        final /* synthetic */ tim this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(tim tim) {
            super(1);
            this.this$0 = tim;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Float f) {
            invoke(f.floatValue());
            return Unit.INSTANCE;
        }

        public final void invoke(float f) {
            if (this.this$0.f10364a.getVisibility() == 0) {
                this.this$0.f10364a.setAlpha(((Number) tgc.f(Float.valueOf(4.0f * f), Float.valueOf(0.0f), Float.valueOf(1.0f))).floatValue());
                tim tim = this.this$0;
                View view = tim.f10364a;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    int floatValue = (int) (((Number) tgc.f(Float.valueOf(1.0f - ((f - 0.25f) * 1.6f)), Float.valueOf(0.0f), Float.valueOf(1.0f))).floatValue() * ((float) tim.b));
                    marginLayoutParams.setMargins(floatValue, marginLayoutParams.topMargin, floatValue, marginLayoutParams.bottomMargin);
                    view.setLayoutParams(marginLayoutParams);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
        }
    }

    public tim(View view) {
        Intrinsics.checkNotNullParameter(view, "parent");
        Resources resources = view.getResources();
        View findViewById = view.findViewById(R$id.divider);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.f10364a = findViewById;
        this.b = resources.getDimensionPixelOffset(R$dimen.common_toolbar_divider_margin_horizontal);
        this.c = new a(resources.getDimensionPixelOffset(R$dimen.common_toolbar_large_title_margin_top_change_distance), new b(this));
    }

    public final void a(int i) {
        a aVar = this.c;
        if (aVar.e < 0) {
            aVar.e = i;
        }
        float f = aVar.d;
        int i2 = aVar.f10365a;
        int i3 = aVar.b;
        boolean z = false;
        if (i < i2 + i3) {
            f = ((Number) tgc.f(Integer.valueOf(i - i2), 0, Integer.valueOf(i3))).floatValue() / ((float) i3);
        } else if (f < 1.0f) {
            f = ((Number) tgc.f(Float.valueOf((((float) (i - aVar.e)) / ((float) i3)) + f), Float.valueOf(0.0f), Float.valueOf(1.0f))).floatValue();
        }
        if (f == aVar.d) {
            z = true;
        }
        if (!z) {
            aVar.d = f;
            aVar.c.invoke(Float.valueOf(f));
        }
        aVar.e = i;
    }
}
