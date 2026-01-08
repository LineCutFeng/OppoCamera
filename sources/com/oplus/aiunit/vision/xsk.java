package com.oplus.aiunit.vision;

import android.util.Size;
import android.util.SizeF;
import androidx.annotation.FloatRange;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SizeExt.kt */
/* loaded from: classes9.dex */
public final class xsk {

    /* compiled from: SizeExt.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ float $ratio;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f) {
            super(0);
            this.$ratio = f;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "clipMaxFitSize ratio is invalid :" + this.$ratio;
        }
    }

    /* compiled from: SizeExt.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ SizeF $this_clipMaxFitSize;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SizeF sizeF) {
            super(0);
            this.$this_clipMaxFitSize = sizeF;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "clipMaxFitSize src Size is invalid :" + this.$this_clipMaxFitSize;
        }
    }

    public static final SizeF a(SizeF sizeF, @FloatRange(from = 0.0d) float f) {
        boolean z;
        Intrinsics.checkNotNullParameter(sizeF, "<this>");
        if (f == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.P("SizeExt", null, new a(f), 2);
            return new SizeF(0.0f, 0.0f);
        } else if (sizeF.getHeight() <= 0.0f || sizeF.getWidth() <= 0.0f) {
            kg8.P("SizeExt", null, new b(sizeF), 2);
            return sizeF;
        } else {
            float width = sizeF.getWidth();
            float height = sizeF.getHeight();
            if (f < sizeF.getWidth() / sizeF.getHeight()) {
                width = height * f;
            } else {
                height = width / f;
            }
            return new SizeF(width, height);
        }
    }

    public static final boolean b(SizeF sizeF) {
        Intrinsics.checkNotNullParameter(sizeF, "<this>");
        if (Float.isNaN(sizeF.getWidth()) || Float.isNaN(sizeF.getHeight())) {
            return true;
        }
        return false;
    }

    public static final int c(Size size) {
        Intrinsics.checkNotNullParameter(size, "<this>");
        return Math.max(size.getWidth(), size.getHeight());
    }

    public static final int d(Size size) {
        Intrinsics.checkNotNullParameter(size, "<this>");
        return Math.min(size.getWidth(), size.getHeight());
    }

    public static final Size e(float f, Size size) {
        Intrinsics.checkNotNullParameter(size, "<this>");
        return new Size(tgc.x(((float) size.getWidth()) * f), tgc.x(f * ((float) size.getHeight())));
    }

    public static final Size f(Size size) {
        Intrinsics.checkNotNullParameter(size, "<this>");
        return new Size(size.getHeight(), size.getWidth());
    }

    public static final Size g(SizeF sizeF) {
        Intrinsics.checkNotNullParameter(sizeF, "<this>");
        return new Size((int) sizeF.getWidth(), (int) sizeF.getHeight());
    }

    public static final SizeF h(Size size) {
        Intrinsics.checkNotNullParameter(size, "<this>");
        return new SizeF((float) size.getWidth(), (float) size.getHeight());
    }
}
