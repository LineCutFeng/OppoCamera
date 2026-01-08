package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import com.oplus.gallery.collagepage.viewmodel.popout.SourceType;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PopoutProgressMocker.kt */
/* loaded from: classes8.dex */
public final class zih {

    /* renamed from: a  reason: collision with root package name */
    public final String f13016a;
    public final float b = 0.5f;
    public final Map<String, Float> c;
    public Function1<? super Float, Unit> d;
    public float e;
    public ValueAnimator f;

    public zih(String str) {
        Intrinsics.checkNotNullParameter(str, "srcType");
        this.f13016a = str;
        Float valueOf = Float.valueOf(0.0f);
        this.c = MapsKt.mutableMapOf(TuplesKt.to("ImageUploading", valueOf), TuplesKt.to("VideoUploading", valueOf), TuplesKt.to("ImageDownloading", valueOf), TuplesKt.to("VideoDownloading", valueOf));
    }

    public final float a(float f) {
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        String value = SourceType.LIVE_PHOTO.getValue();
        String str = this.f13016a;
        boolean areEqual = Intrinsics.areEqual(str, value);
        float f11 = 0.0f;
        Map<String, Float> map = this.c;
        float f12 = this.b;
        if (areEqual) {
            float f13 = (1.0f - f12) / ((float) 4);
            Float f14 = map.get("ImageUploading");
            if (f14 != null) {
                f8 = f14.floatValue();
            } else {
                f8 = 0.0f;
            }
            float f15 = f8 * f13;
            Float f16 = map.get("VideoUploading");
            if (f16 != null) {
                f9 = f16.floatValue();
            } else {
                f9 = 0.0f;
            }
            float f17 = f9 * f13;
            Float f18 = map.get("ImageDownloading");
            if (f18 != null) {
                f10 = f18.floatValue();
            } else {
                f10 = 0.0f;
            }
            float f19 = f10 * f13;
            Float f20 = map.get("VideoDownloading");
            if (f20 != null) {
                f11 = f20.floatValue();
            }
            f5 = f11 * f13;
            f6 = f15 + f17 + f + f19;
        } else {
            if (Intrinsics.areEqual(str, SourceType.VIDEO.getValue())) {
                f2 = (1.0f - f12) / ((float) 2);
                Float f21 = map.get("VideoUploading");
                if (f21 != null) {
                    f7 = f21.floatValue();
                } else {
                    f7 = 0.0f;
                }
                f4 = f7 * f2;
                Float f22 = map.get("VideoDownloading");
                if (f22 != null) {
                    f11 = f22.floatValue();
                }
            } else {
                f2 = (1.0f - f12) / ((float) 2);
                Float f23 = map.get("ImageUploading");
                if (f23 != null) {
                    f3 = f23.floatValue();
                } else {
                    f3 = 0.0f;
                }
                f4 = f3 * f2;
                Float f24 = map.get("ImageDownloading");
                if (f24 != null) {
                    f11 = f24.floatValue();
                }
            }
            f5 = f11 * f2;
            f6 = f4 + f;
        }
        return f6 + f5;
    }
}
