package com.oplus.gallery.framework.abilities.hardware;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.h7a;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m7a;
import com.oplus.aiunit.vision.vw4;
import com.oplus.aiunit.vision.w4a;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HardwareScreenImpl.kt */
@VisibleForTesting(otherwise = 2)
/* loaded from: classes9.dex */
public final class a implements w4a {

    /* renamed from: a  reason: collision with root package name */
    public final h7a f14139a;
    public final IScreen.BrightnessMode b;
    public final Context c;
    public final Lazy d = LazyKt.lazy(new b(this));

    /* compiled from: HardwareScreenImpl.kt */
    /* renamed from: com.oplus.gallery.framework.abilities.hardware.a$a  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public /* synthetic */ class C0789a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14140a;

        static {
            int[] iArr = new int[IScreen.BrightnessMode.values().length];
            try {
                iArr[IScreen.BrightnessMode.CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IScreen.BrightnessMode.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IScreen.BrightnessMode.ENHANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f14140a = iArr;
        }
    }

    public a(m7a m7a, IScreen.BrightnessMode brightnessMode, Context context) {
        Intrinsics.checkNotNullParameter(brightnessMode, RequestParamConstant.RSP_KEY_MODE);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14139a = m7a;
        this.b = brightnessMode;
        this.c = context;
    }

    @Override // com.oplus.aiunit.vision.w4a
    public final void a() {
        kg8.e("AutoBrightnessAnimationBrightnessModeSwitcher", "[disableCameraBrightness]", null);
        vw4.a(c(false, IScreen.BrightnessMode.CAMERA));
    }

    @Override // com.oplus.aiunit.vision.w4a
    public final void b() {
        kg8.e("AutoBrightnessAnimationBrightnessModeSwitcher", "[enableCameraBrightness]", null);
        vw4.a(c(true, IScreen.BrightnessMode.CAMERA));
    }

    @VisibleForTesting(otherwise = 2)
    public final float c(boolean z, IScreen.BrightnessMode brightnessMode) {
        Number number;
        float f;
        Intrinsics.checkNotNullParameter(brightnessMode, "brightnessMode");
        int i = C0789a.f14140a[brightnessMode.ordinal()];
        if (i != 1) {
            int i2 = 16385;
            if (i == 2) {
                if (!z) {
                    i2 = 32769;
                }
                number = Integer.valueOf(i2);
            } else if (i == 3) {
                if (!z) {
                    i2 = 32771;
                }
                number = Integer.valueOf(i2);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            if (z) {
                f = 300.0f;
            } else {
                f = 500.0f;
            }
            number = Float.valueOf((f * ((float) ((Number) this.d.getValue()).intValue())) / 255.0f);
        }
        return number.floatValue();
    }

    @Override // com.oplus.aiunit.vision.w4a
    public final void disable() {
        kg8.e("AutoBrightnessAnimationBrightnessModeSwitcher", "[disable]", null);
        vw4.a(c(false, this.b));
    }

    @Override // com.oplus.aiunit.vision.w4a
    public final void enable() {
        kg8.e("AutoBrightnessAnimationBrightnessModeSwitcher", "[enable]", null);
        vw4.a(c(true, this.b));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a) || ((a) obj).b != this.b) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.b.hashCode() + (a.class.hashCode() * 31);
    }
}
