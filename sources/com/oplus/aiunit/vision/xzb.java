package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import android.util.Size;
import android.util.SizeF;
import android.view.SurfaceControl;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: LogUtil.java */
/* loaded from: classes.dex */
public final class xzb {

    /* renamed from: a  reason: collision with root package name */
    public static Context f12334a;

    public static void a(String str, String str2, String str3) {
        Log.e("AndesCryptoKit", str + EventType.EventAssociationExtra.JOINT + str2 + EventType.EventAssociationExtra.JOINT + str3);
    }

    public static final RectF b(RectF rectF, RectF rectF2) {
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(rectF, "<this>");
        Intrinsics.checkNotNullParameter(rectF2, "canvasRect");
        float centerX = rectF2.centerX();
        float centerY = rectF2.centerY();
        if ((rectF.width() * 1.0f) / rectF.height() > (rectF2.width() * 1.0f) / rectF2.height()) {
            f = rectF2.width() * 1.0f;
            f2 = ((rectF.height() * f) * 1.0f) / rectF.width();
        } else {
            f2 = rectF2.height() * 1.0f;
            f = ((rectF.width() * f2) * 1.0f) / rectF.height();
        }
        float f3 = (float) 2;
        float f4 = f / f3;
        float f5 = f2 / f3;
        return new RectF(centerX - f4, centerY - f5, centerX + f4, centerY + f5);
    }

    public static Context c() {
        return f12334a;
    }

    public static final RectF d(float f, RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "<this>");
        float width = rectF.width();
        float height = rectF.height();
        SizeF a2 = xsk.a(new SizeF(width, height), f);
        float width2 = a2.getWidth();
        float height2 = a2.getHeight();
        float f2 = ((width - width2) * 0.5f) + rectF.left;
        float f3 = ((height - height2) * 0.5f) + rectF.top;
        return new RectF(f2, f3, width2 + f2, height2 + f3);
    }

    public static final int e(SurfaceControl surfaceControl) {
        if (surfaceControl == null) {
            return 0;
        }
        return surfaceControl.hashCode();
    }

    public static final boolean f(RectF rectF) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(rectF, "<this>");
        if (Float.isNaN(rectF.left) || Float.isNaN(rectF.top) || Float.isNaN(rectF.width()) || Float.isNaN(rectF.height())) {
            return false;
        }
        if (rectF.width() == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return false;
        }
        if (rectF.height() == 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            return true;
        }
        return false;
    }

    public static final RectF g(RectF rectF, float f) {
        Intrinsics.checkNotNullParameter(rectF, "<this>");
        float centerX = rectF.centerX();
        float centerY = rectF.centerY();
        float f2 = (float) 2;
        float width = (rectF.width() * f) / f2;
        float height = (rectF.height() * f) / f2;
        return new RectF(centerX - width, centerY - height, centerX + width, centerY + height);
    }

    public static final Rect h(Rect rect, float f) {
        Intrinsics.checkNotNullParameter(rect, "<this>");
        return new Rect(MathKt.roundToInt(((float) rect.left) * f), MathKt.roundToInt(((float) rect.top) * f), MathKt.roundToInt(((float) rect.right) * f), MathKt.roundToInt(((float) rect.bottom) * f));
    }

    public static final RectF i(Size size, RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "<this>");
        Intrinsics.checkNotNullParameter(size, "containerSize");
        if (xsk.d(size) <= 0) {
            return null;
        }
        float width = (float) (size.getWidth() / 2);
        float f = (rectF.right - width) / width;
        float height = (float) (size.getHeight() / 2);
        return new RectF((rectF.left - width) / width, (height - rectF.top) / height, f, (height - rectF.bottom) / height);
    }
}
