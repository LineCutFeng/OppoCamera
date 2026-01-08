package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.ViewGroup;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.aiunit.vision.ydn;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COUIWidgetExt.kt */
/* loaded from: classes11.dex */
public final class um2 {
    public static final void a(COUISeekBar cOUISeekBar, Context context, AppUiResponder.b bVar, int i) {
        int i2;
        ydn.a aVar;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(cOUISeekBar, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bVar, "currentAppUIConfig");
        ViewGroup.LayoutParams layoutParams = cOUISeekBar.getLayoutParams();
        if (layoutParams != null) {
            if (kw6.t(bVar) || yfj.v(context)) {
                Intrinsics.checkNotNullParameter(context, "context");
                int i5 = (int) ((((float) context.getResources().getDisplayMetrics().widthPixels) / context.getResources().getDisplayMetrics().density) + 0.5f);
                if (i5 < 600) {
                    aVar = ydn.a.T0;
                } else if (i5 < 840) {
                    aVar = ydn.a.T1;
                } else {
                    aVar = ydn.a.T2;
                }
                int[] iArr = ydn.b.f12520a;
                int i6 = iArr[aVar.ordinal()];
                if (i6 == 1 || i6 == 2) {
                    i3 = 4;
                } else if (i6 == 3) {
                    i3 = 6;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                int i7 = iArr[aVar.ordinal()];
                if (i7 == 1 || i7 == 2) {
                    i4 = 8;
                } else if (i7 == 3) {
                    i4 = 12;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                i2 = (int) ((((float) ((int) ((ydn.f(i5, i4, 0) * ((float) i3)) + ((float) ((i3 - 1) * 8))))) * context.getResources().getDisplayMetrics().density) + 0.5f);
            } else {
                i2 = context.getResources().getDimensionPixelSize(i);
            }
            layoutParams.width = i2;
        }
    }
}
