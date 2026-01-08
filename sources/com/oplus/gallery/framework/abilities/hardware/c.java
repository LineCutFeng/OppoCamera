package com.oplus.gallery.framework.abilities.hardware;

import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.vw4;
import com.oplus.aiunit.vision.w4a;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HardwareScreenImpl.kt */
@VisibleForTesting(otherwise = 2)
/* loaded from: classes9.dex */
public final class c implements w4a {

    /* renamed from: a  reason: collision with root package name */
    public final IScreen.BrightnessMode f14144a;

    /* compiled from: HardwareScreenImpl.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14145a;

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
            f14145a = iArr;
        }
    }

    public c(IScreen.BrightnessMode brightnessMode) {
        Intrinsics.checkNotNullParameter(brightnessMode, RequestParamConstant.RSP_KEY_MODE);
        this.f14144a = brightnessMode;
    }

    @Override // com.oplus.aiunit.vision.w4a
    public final void a() {
        kg8.e("BackLightOptimizeBrightnessModeSwitcher", "[disableCameraBrightness]", null);
        vw4.a(c(false, IScreen.BrightnessMode.CAMERA));
    }

    @Override // com.oplus.aiunit.vision.w4a
    public final void b() {
        kg8.e("BackLightOptimizeBrightnessModeSwitcher", "[enableCameraBrightness]", null);
        vw4.a(c(true, IScreen.BrightnessMode.CAMERA));
    }

    @VisibleForTesting(otherwise = 2)
    public final float c(boolean z, IScreen.BrightnessMode brightnessMode) {
        Intrinsics.checkNotNullParameter(brightnessMode, "brightnessMode");
        int i = a.f14145a[brightnessMode.ordinal()];
        int i2 = 2;
        if (i != 1) {
            if (i == 2) {
                if (!z) {
                    i2 = 32769;
                }
                i2 = 16385;
            } else if (i == 3) {
                if (!z) {
                    i2 = 32771;
                }
                i2 = 16385;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else if (!z) {
            i2 = 5;
        }
        return (float) i2;
    }

    @Override // com.oplus.aiunit.vision.w4a
    public final void disable() {
        kg8.e("BackLightOptimizeBrightnessModeSwitcher", "[disable]", null);
        vw4.a(c(false, this.f14144a));
    }

    @Override // com.oplus.aiunit.vision.w4a
    public final void enable() {
        kg8.e("BackLightOptimizeBrightnessModeSwitcher", "[enable]", null);
        vw4.a(c(true, this.f14144a));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c) || ((c) obj).f14144a != this.f14144a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f14144a.hashCode() + (c.class.hashCode() * 31);
    }
}
