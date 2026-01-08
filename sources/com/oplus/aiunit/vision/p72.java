package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.oplus.gallery.sharepage.widget.RoundLinearLayout;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BlurEffectHelp.kt */
/* loaded from: classes10.dex */
public final class p72 implements View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q72 f8365a;
    public final /* synthetic */ ViewGroup b;

    public p72(q72 q72, RoundLinearLayout roundLinearLayout) {
        this.f8365a = q72;
        this.b = roundLinearLayout;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Intrinsics.checkNotNullParameter(view, "v");
        kg8.b("BlurEffectHelp", 3, "onViewAttachedToWindow: ");
        Context context = view.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        if (!((Activity) context).isInMultiWindowMode()) {
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            this.f8365a.a(context2, this.b);
            return;
        }
        kg8.b("BlurEffectHelp", 3, "onViewAttachedToWindow: not add blurDrawable when in multiWindowMode");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Intrinsics.checkNotNullParameter(view, "v");
        kg8.b("BlurEffectHelp", 3, "onViewDetachedFromWindow: ");
        this.b.removeOnAttachStateChangeListener(this);
        q72 q72 = this.f8365a;
        o72 o72 = q72.d;
        if (o72 != null) {
            ((WindowManager) q72.b.getValue()).removeCrossWindowBlurEnabledListener(o72);
        }
    }
}
