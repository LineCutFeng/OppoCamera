package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import com.coui.appcompat.textview.COUITextView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewExt.kt */
/* loaded from: classes11.dex */
public final class bmn {
    public static final void a(int i, COUITextView cOUITextView) {
        Intrinsics.checkNotNullParameter(cOUITextView, "<this>");
        ViewGroup.LayoutParams layoutParams = cOUITextView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMarginStart(i);
        marginLayoutParams.setMarginEnd(i);
        cOUITextView.setLayoutParams(marginLayoutParams);
    }
}
