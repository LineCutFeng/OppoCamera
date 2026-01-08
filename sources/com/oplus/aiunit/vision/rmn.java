package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import androidx.core.graphics.ColorUtils;
import com.coui.appcompat.theme.COUIThemeUtils;
import com.oplus.gallery.foundation.ui.R$attr;
import com.oplus.tbl.exoplayer2.extractor.ts.PsExtractor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ViewSelectModeExt.kt */
/* loaded from: classes10.dex */
public final class rmn {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f9540a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: ViewSelectModeExt.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(rmn.d(false, true, false, 8));
        }
    }

    public static final boolean a(int i) {
        if ((i & PsExtractor.VIDEO_STREAM_MASK) != 0) {
            return true;
        }
        return false;
    }

    public static final boolean b(int i) {
        if ((i & 15) != 0) {
            return true;
        }
        return false;
    }

    public static final ColorDrawable c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ColorDrawable(ColorUtils.setAlphaComponent(COUIThemeUtils.getThemeAttrColor(context, R$attr.gColorBackgroundWithCard), 178));
    }

    public static int d(boolean z, boolean z2, boolean z3, int i) {
        if ((i & 2) != 0) {
            z2 = true;
        }
        if ((i & 4) != 0) {
            z3 = false;
        }
        int i2 = z2 ? 1 : 0;
        int i3 = z2 ? 1 : 0;
        int i4 = z2 ? 1 : 0;
        int i5 = z ? 1 : 0;
        int i6 = z3 ? 1 : 0;
        int i7 = z3 ? 1 : 0;
        int i8 = z3 ? 1 : 0;
        return i5 | (i2 << 4) | (i6 << 8) | 0;
    }
}
