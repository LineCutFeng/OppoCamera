package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.gallery.basebiz.R$color;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ViewVisibilityAlphaAnimatorHelper.kt */
@SourceDebugExtension({"SMAP\nViewVisibilityAlphaAnimatorHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewVisibilityAlphaAnimatorHelper.kt\ncom/oplus/gallery/basebiz/helper/ViewVisibilityAlphaAnimatorHelper\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,194:1\n260#2:195\n260#2:196\n1#3:197\n*S KotlinDebug\n*F\n+ 1 ViewVisibilityAlphaAnimatorHelper.kt\ncom/oplus/gallery/basebiz/helper/ViewVisibilityAlphaAnimatorHelper\n*L\n79#1:195\n91#1:196\n*E\n"})
/* loaded from: classes8.dex */
public final class cnn {
    public static final PathInterpolator j = new PathInterpolator(0.0f, 0.0f, 0.1f, 1.0f);
    public static final PathInterpolator k = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);

    /* renamed from: a  reason: collision with root package name */
    public final View f2916a;
    public final Interpolator b;
    public final Long c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean g;
    public Float h;
    public Integer i;

    public cnn(TextView textView, PathInterpolator pathInterpolator, Long l) {
        Intrinsics.checkNotNullParameter(textView, TypedValues.AttributesType.S_TARGET);
        this.f2916a = textView;
        this.b = pathInterpolator;
        this.c = l;
    }

    public final void a(float f) {
        int i;
        Float f2 = this.h;
        View view = this.f2916a;
        nln.d(view, f, 0, f2, 2);
        if (!(view instanceof TextView)) {
            view = null;
        }
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) view;
        Integer num = this.i;
        if (num != null) {
            i = num.intValue();
        } else {
            i = R$color.base_white;
        }
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setTextColor(nln.b(context, i, f));
    }
}
