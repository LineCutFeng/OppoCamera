package com.oplus.gallery.pictureeditorpage.base.processor.beauty;

import com.arcsoft.livebroadcast.ArcSpotlightBeautyGPU;
import com.oplus.aiunit.vision.kw5;
import com.oplus.aiunit.vision.lg2;
import com.oplus.gallery.photoeditor.editingvvm.adjustment.EffectConfig$ProgressType;
import com.oplus.gallery.photoeditor.editingvvm.adjustment.EffectConfig$ValueType;

/* loaded from: classes10.dex */
public final class BeautyEntry {

    /* renamed from: a  reason: collision with root package name */
    public final BeautyType f15319a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final String g;
    public final float h;
    public final boolean i;
    public int j;
    public int k;
    public int l;
    public BeautyState m;
    public final String n;

    /* loaded from: classes10.dex */
    public enum BeautyState {
        ENABLE,
        DISABLE
    }

    /* JADX WARN: Init of enum EYE_BRIGHT can be incorrect */
    /* JADX WARN: Init of enum DEBLEMISH can be incorrect */
    /* loaded from: classes10.dex */
    public enum BeautyType {
        ONE_KEY_BEAUTY(null, 0.0f, 100.0f, 50.0f, -1),
        ENLARGEMENT_EYE(ArcSpotlightBeautyGPU.BeautyFeatureGPU.EnlargementEye, 0.0f, 54.0f, 30.0f, 3),
        SKIN_SOFTEN(ArcSpotlightBeautyGPU.BeautyFeatureGPU.SkinSoften, 0.0f, 50.0f, 35.0f, 0),
        SKIN_BRIGHT(ArcSpotlightBeautyGPU.BeautyFeatureGPU.SkinBright, 0.0f, 60.0f, 36.0f, 1),
        DEPOUCH(ArcSpotlightBeautyGPU.BeautyFeatureGPU.Depouch, 0.0f, 100.0f, 60.0f, -1),
        EYE_BRIGHT(r12, r1.minValue(), r1.maxValue(), 50.0f, 4),
        SLENDER_FACE(ArcSpotlightBeautyGPU.BeautyFeatureGPU.SlenderFace, 0.0f, 65.0f, 35.0f, 2),
        TEETH_WHITE(ArcSpotlightBeautyGPU.BeautyFeatureGPU.TeethWhite, 0.0f, 86.0f, 53.0f, -1),
        DEBLEMISH(ArcSpotlightBeautyGPU.BeautyFeatureGPU.Deblemish, r1.minValue(), r1.maxValue(), 50.0f, 5);
        
        private final ArcSpotlightBeautyGPU.BeautyFeatureGPU mBeautyFeature;
        private final float mMaxValue;
        private final float mMiddleValue;
        private final float mMinValue;
        private final int mNativeFeedbackIndex;

        static {
            ArcSpotlightBeautyGPU.BeautyFeatureGPU beautyFeatureGPU = ArcSpotlightBeautyGPU.BeautyFeatureGPU.EyeBright;
            EffectConfig$ValueType effectConfig$ValueType = EffectConfig$ValueType.TYPE_100;
        }

        BeautyType(ArcSpotlightBeautyGPU.BeautyFeatureGPU beautyFeatureGPU, float f, float f2, float f3, int i) {
            this.mBeautyFeature = beautyFeatureGPU;
            this.mMinValue = f;
            this.mMaxValue = f2;
            this.mMiddleValue = f3;
            this.mNativeFeedbackIndex = i;
        }

        public ArcSpotlightBeautyGPU.BeautyFeatureGPU getBeautyFeature() {
            return this.mBeautyFeature;
        }

        public int getNativeFeedbackIndex() {
            return this.mNativeFeedbackIndex;
        }
    }

    public BeautyEntry(BeautyType beautyType, int i, int i2, int i3, int i4, float f) {
        this.f15319a = null;
        this.g = "";
        this.f15319a = beautyType;
        this.f = c(beautyType);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.j = i4;
        this.h = f;
        this.l = i4;
        this.m = BeautyState.ENABLE;
        if (beautyType == BeautyType.ONE_KEY_BEAUTY) {
            this.i = false;
        } else {
            this.i = true;
        }
    }

    public static int c(BeautyType beautyType) {
        if (beautyType == BeautyType.ONE_KEY_BEAUTY) {
            return 0;
        }
        if (beautyType == BeautyType.ENLARGEMENT_EYE) {
            return 5;
        }
        if (beautyType == BeautyType.SKIN_SOFTEN) {
            return 2;
        }
        if (beautyType == BeautyType.SKIN_BRIGHT) {
            return 1;
        }
        if (beautyType == BeautyType.DEPOUCH) {
            return 7;
        }
        if (beautyType == BeautyType.EYE_BRIGHT) {
            return 6;
        }
        if (beautyType == BeautyType.SLENDER_FACE) {
            return 4;
        }
        if (beautyType == BeautyType.TEETH_WHITE) {
            return 8;
        }
        if (beautyType == BeautyType.DEBLEMISH) {
            return 3;
        }
        return -1;
    }

    public final int a(int i) {
        float f = ((float) i) / 100.0f;
        float maxValue = EffectConfig$ValueType.TYPE_100.maxValue();
        BeautyType beautyType = this.f15319a;
        if (beautyType != null) {
            maxValue = beautyType.mMaxValue * (this.h / 100.0f);
        }
        return (int) kw5.a(maxValue, 0.0f, f, 0.0f);
    }

    public final BeautyEntry b() {
        BeautyEntry beautyEntry;
        BeautyType beautyType = this.f15319a;
        if (beautyType == null) {
            beautyEntry = new BeautyEntry(this.f, this.b, this.c, this.d, this.g, this.n, this.i);
        } else {
            beautyEntry = new BeautyEntry(beautyType, this.b, this.c, this.d, this.e, this.h);
        }
        beautyEntry.j = this.j;
        beautyEntry.k = this.k;
        beautyEntry.l = this.l;
        beautyEntry.m = this.m;
        return beautyEntry;
    }

    public final boolean d() {
        if (this.m == BeautyState.DISABLE || !e()) {
            return false;
        }
        return true;
    }

    public final boolean e() {
        if (this.e != this.j) {
            return true;
        }
        return false;
    }

    public final void f() {
        boolean z;
        int i;
        int i2 = this.j;
        int i3 = this.d;
        if (i2 < i3) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = this.b;
        } else {
            i = i3;
        }
        if (!z) {
            i3 = this.c;
        }
        EffectConfig$ValueType effectConfig$ValueType = EffectConfig$ValueType.TYPE_100;
        float minValue = effectConfig$ValueType.minValue();
        float maxValue = effectConfig$ValueType.maxValue();
        BeautyType beautyType = this.f15319a;
        if (beautyType != null) {
            minValue = z ? beautyType.mMinValue : beautyType.mMiddleValue;
            maxValue = z ? beautyType.mMiddleValue : beautyType.mMaxValue;
        }
        if (i2 > i3) {
            i2 = i3;
        } else if (i2 < i) {
            i2 = i;
        }
        this.k = (int) kw5.a(maxValue, minValue, ((float) (i2 - i)) / ((float) (i3 - i)), minValue);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BeautyEntry{mType=");
        sb.append(this.f15319a);
        sb.append(", mOrder=");
        sb.append(this.f);
        sb.append(", mMinProgress=");
        sb.append(this.b);
        sb.append(", mMaxProgress=");
        sb.append(this.c);
        sb.append(", mOneKeyBeautyMaxProgress=");
        sb.append(this.h);
        sb.append(", mMiddleProgress=");
        sb.append(this.d);
        sb.append(", mCurrentProgress=");
        sb.append(this.j);
        sb.append(", mDefaultProgress=");
        sb.append(this.e);
        sb.append(", mHintTextKey=");
        sb.append(this.g);
        sb.append(", mCurrentLevel=");
        sb.append(this.k);
        sb.append(", mPrevLevel=");
        sb.append(this.l);
        sb.append(", mBeautyState=");
        sb.append(this.m);
        sb.append(", mIsSingleItem=");
        return lg2.c(sb, this.i, '}');
    }

    public BeautyEntry(int i, int i2, int i3, int i4, String str, String str2, boolean z) {
        this.f15319a = null;
        this.g = "";
        this.f = i;
        if (z) {
            this.b = i2;
            this.c = i3;
            this.d = i4;
        } else {
            EffectConfig$ProgressType effectConfig$ProgressType = EffectConfig$ProgressType.TYPE_POSITIVE_100;
            this.b = effectConfig$ProgressType.minProgress();
            this.c = effectConfig$ProgressType.maxProgress();
            this.d = effectConfig$ProgressType.middleProgress();
        }
        int minProgress = EffectConfig$ProgressType.TYPE_POSITIVE_100.minProgress();
        this.e = minProgress;
        this.g = str;
        this.j = minProgress;
        this.l = minProgress;
        this.m = BeautyState.ENABLE;
        this.i = z;
        this.n = str2;
    }
}
