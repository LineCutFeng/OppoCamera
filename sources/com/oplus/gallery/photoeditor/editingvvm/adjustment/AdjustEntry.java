package com.oplus.gallery.photoeditor.editingvvm.adjustment;

import android.text.TextUtils;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kw5;
import com.oplus.tbluniformeditor.plugins.adjustment.data.Const;

/* loaded from: classes10.dex */
public final class AdjustEntry {

    /* renamed from: a  reason: collision with root package name */
    public final AdjustAttr f14690a;
    public final int b;
    public final int c;
    public final int d;
    public int g;
    public final int e = 0;
    public int f = 0;
    public AdjustState h = AdjustState.ENABLE;

    /* loaded from: classes10.dex */
    public enum AdjustAttr {
        AUTO_ENHANCE(0, Const.KEY_ADJUSTMENT_AUTO, 0.0f, 1.0f, 0.5f),
        EXPOSURE(1, Const.KEY_ADJUSTMENT_EXPOSURE, -0.48f, 0.7f, 0.0f),
        HIGHLIGHTS(3, Const.KEY_ADJUSTMENT_HIGHLIGHT, -0.82f, 1.0f, 0.0f),
        VIBRANCE(9, Const.KEY_ADJUSTMENT_VIBRANCE, -1.0f, 1.0f, 0.0f),
        SATURATION(8, Const.KEY_ADJUSTMENT_SATURATION, -1.0f, 1.0f, 0.0f),
        BLACK_POINT(7, Const.KEY_ADJUSTMENT_BLACKPOINT, -1.0f, 1.0f, 0.0f),
        DENOISE(14, Const.KEY_ADJUSTMENT_DENOISE, -1.0f, 1.0f, 0.0f),
        SHADOWS(4, Const.KEY_ADJUSTMENT_SHADOW, -0.3f, 0.72f, 0.0f),
        CONTRAST(5, Const.KEY_ADJUSTMENT_CONTRAST, -1.0f, 0.6f, 0.0f),
        BRIGHTNESS(6, Const.KEY_ADJUSTMENT_BRIGHTNESS, -0.56f, 0.39f, 0.0f),
        TEMPERATURE(10, Const.KEY_ADJUSTMENT_TEMPERATURE, -0.7f, 0.72f, 0.0f),
        TINT(11, Const.KEY_ADJUSTMENT_TINT, -0.53f, 0.7f, 0.0f),
        SHARPEN(12, Const.KEY_ADJUSTMENT_SHARPEN, 0.0f, 0.6f, 0.5f),
        CLARITY(13, Const.KEY_ADJUSTMENT_DEFINITION, 0.0f, 0.62f, 0.5f),
        VIGNETTE_AMOUNT(15, Const.KEY_ADJUSTMENT_VIGNETTE, -0.46f, 0.8f, 0.0f),
        BRILLIANCE(2, Const.KEY_ADJUSTMENT_BRILLIANCE, -1.0f, 1.0f, 0.0f);
        
        private final String mAttrName;
        private final float mMaxValue;
        private final float mMiddleValue;
        private final float mMinValue;
        private final int mOrder;

        AdjustAttr(int i, String str, float f, float f2, float f3) {
            this.mOrder = i;
            this.mAttrName = str;
            this.mMinValue = f;
            this.mMaxValue = f2;
            this.mMiddleValue = f3;
        }

        public String getName() {
            return this.mAttrName;
        }

        public int getOrder() {
            return this.mOrder;
        }
    }

    /* loaded from: classes10.dex */
    public enum AdjustState {
        DISABLE,
        ENABLE
    }

    public AdjustEntry(AdjustAttr adjustAttr, int i, int i2, int i3) {
        this.f14690a = adjustAttr;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public static boolean e(AdjustEntry adjustEntry) {
        if (adjustEntry == null || TextUtils.isEmpty(adjustEntry.b())) {
            kg8.n("AdjustEntry", "currentEntry is null or entryName is empty.");
            return false;
        }
        String b = adjustEntry.b();
        b.getClass();
        char c = 65535;
        switch (b.hashCode()) {
            case -1948483023:
                if (b.equals(Const.KEY_ADJUSTMENT_BRIGHTNESS)) {
                    c = 0;
                    break;
                }
                break;
            case -1734804780:
                if (b.equals(Const.KEY_ADJUSTMENT_HIGHLIGHT)) {
                    c = 1;
                    break;
                }
                break;
            case -1701953185:
                if (b.equals(Const.KEY_ADJUSTMENT_BRILLIANCE)) {
                    c = 2;
                    break;
                }
                break;
            case -1283559438:
                if (b.equals(Const.KEY_ADJUSTMENT_VIBRANCE)) {
                    c = 3;
                    break;
                }
                break;
            case -20329753:
                if (b.equals(Const.KEY_ADJUSTMENT_EXPOSURE)) {
                    c = 4;
                    break;
                }
                break;
            case 75907793:
                if (b.equals(Const.KEY_ADJUSTMENT_BLACKPOINT)) {
                    c = 5;
                    break;
                }
                break;
            case 501125339:
                if (b.equals(Const.KEY_ADJUSTMENT_TINT)) {
                    c = 6;
                    break;
                }
                break;
            case 515161856:
                if (b.equals(Const.KEY_ADJUSTMENT_SHADOW)) {
                    c = 7;
                    break;
                }
                break;
            case 1338728674:
                if (b.equals(Const.KEY_ADJUSTMENT_CONTRAST)) {
                    c = '\b';
                    break;
                }
                break;
            case 1430072212:
                if (b.equals(Const.KEY_ADJUSTMENT_TEMPERATURE)) {
                    c = '\t';
                    break;
                }
                break;
            case 1467830706:
                if (b.equals(Const.KEY_ADJUSTMENT_SATURATION)) {
                    c = '\n';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case '\b':
            case '\t':
            case '\n':
                return true;
            default:
                return false;
        }
    }

    public final float a(int i) {
        boolean z;
        int i2;
        int i3 = this.d;
        if (i < i3) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i2 = this.b;
        } else {
            i2 = i3;
        }
        if (!z) {
            i3 = this.c;
        }
        AdjustAttr adjustAttr = this.f14690a;
        float f = z ? adjustAttr.mMinValue : adjustAttr.mMiddleValue;
        float f2 = z ? adjustAttr.mMiddleValue : adjustAttr.mMaxValue;
        if (i > i3) {
            i = i3;
        } else if (i < i2) {
            i = i2;
        }
        return kw5.a(f2, f, ((float) (i - i2)) / ((float) (i3 - i2)), f);
    }

    public final String b() {
        return this.f14690a.getName();
    }

    public final int c() {
        return this.f14690a.getOrder();
    }

    public final void d(int i) {
        int i2 = this.c;
        if (i > i2 || i < (i2 = this.b)) {
            i = i2;
        }
        this.f = i;
    }

    public final String toString() {
        return "AdjustAttr.toString name = " + this.f14690a.getName() + " defaultProgress = " + this.e + " currProgress = " + this.f + " mMinProgress = " + this.b + " mMaxProgress = " + this.c + " getValue " + a(this.f);
    }
}
