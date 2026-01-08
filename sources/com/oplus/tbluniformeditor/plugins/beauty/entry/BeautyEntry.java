package com.oplus.tbluniformeditor.plugins.beauty.entry;

import androidx.annotation.NonNull;
import com.arcsoft.livebroadcast.ArcSpotlightBeautyGPU;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.kw5;

/* loaded from: classes2.dex */
public class BeautyEntry {
    public static final int BEAUTY_DEBLEMISH = 3;
    public static final int BEAUTY_DEPOUCH = 7;
    public static final int BEAUTY_ENLARGEMENT_EYE = 5;
    public static final int BEAUTY_EYE_BRIGHT = 6;
    public static final int BEAUTY_ONE_KEY_BEAUTY = 0;
    public static final int BEAUTY_SKIN_BRIGHT = 1;
    public static final int BEAUTY_SKIN_SOFTEN = 2;
    public static final int BEAUTY_SLENDER_FACE = 4;
    public static final int BEAUTY_TEETH_WHITE = 8;
    public static final float FLOAT_0 = 0.0f;
    public static final float FLOAT_100 = 100.0f;
    public static final int LEVEL_100 = 100;
    private BeautyState mBeautyState;
    private int mCurrentLevel;
    private int mCurrentProgress;
    private int mDefaultProgress;
    private int mIndex;
    private int mMaxProgress;
    private int mMiddleProgress;
    private int mMinProgress;
    private float mOneKeyBeautyMaxProgress;
    private int mPrevLevel;
    private BeautyType mType;

    /* loaded from: classes2.dex */
    public enum BeautyState {
        ENABLE,
        DISABLE
    }

    /* loaded from: classes2.dex */
    public enum BeautyType {
        ONE_KEY_BEAUTY(0, null, 0.0f, 100.0f, 50.0f, -1),
        ENLARGEMENT_EYE(5, ArcSpotlightBeautyGPU.BeautyFeatureGPU.EnlargementEye, 0.0f, 54.0f, 30.0f, 3),
        SKIN_SOFTEN(2, ArcSpotlightBeautyGPU.BeautyFeatureGPU.SkinSoften, 0.0f, 50.0f, 35.0f, 0),
        SKIN_BRIGHT(1, ArcSpotlightBeautyGPU.BeautyFeatureGPU.SkinBright, 0.0f, 60.0f, 36.0f, 1),
        DEPOUCH(7, ArcSpotlightBeautyGPU.BeautyFeatureGPU.Depouch, 0.0f, 100.0f, 60.0f, -1),
        EYE_BRIGHT(6, ArcSpotlightBeautyGPU.BeautyFeatureGPU.EyeBright, 0.0f, 100.0f, 50.0f, 4),
        SLENDER_FACE(4, ArcSpotlightBeautyGPU.BeautyFeatureGPU.SlenderFace, 0.0f, 65.0f, 35.0f, 2),
        TEETH_WHITE(8, ArcSpotlightBeautyGPU.BeautyFeatureGPU.TeethWhite, 0.0f, 86.0f, 53.0f, -1),
        DEBLEMISH(3, ArcSpotlightBeautyGPU.BeautyFeatureGPU.Deblemish, 0.0f, 100.0f, 50.0f, 5);
        
        private ArcSpotlightBeautyGPU.BeautyFeatureGPU mBeautyFeature;
        private float mMaxValue;
        private float mMiddleValue;
        private float mMinValue;
        private int mNativeFeedbackIndex;
        private int mOrder;

        BeautyType(int i, @NonNull ArcSpotlightBeautyGPU.BeautyFeatureGPU beautyFeatureGPU, float f, float f2, float f3, int i2) {
            if (f <= f3 && f <= f2 && f3 <= f2) {
                this.mOrder = i;
                this.mBeautyFeature = beautyFeatureGPU;
                this.mMinValue = f;
                this.mMaxValue = f2;
                this.mMiddleValue = f3;
                this.mNativeFeedbackIndex = i2;
            }
        }

        public ArcSpotlightBeautyGPU.BeautyFeatureGPU getBeautyFeature() {
            return this.mBeautyFeature;
        }

        public int getNativeFeedbackIndex() {
            return this.mNativeFeedbackIndex;
        }

        public int getOrder() {
            return this.mOrder;
        }
    }

    public BeautyEntry(@NonNull BeautyType beautyType, int i, int i2, int i3, int i4, float f) {
        if (i <= i3 && i <= i2 && i3 <= i2) {
            this.mType = beautyType;
            this.mMinProgress = i;
            this.mMaxProgress = i2;
            this.mMiddleProgress = i3;
            this.mDefaultProgress = i4;
            this.mCurrentProgress = i4;
            this.mOneKeyBeautyMaxProgress = f;
            this.mPrevLevel = i4;
            this.mBeautyState = BeautyState.ENABLE;
        }
    }

    public int calcLevel() {
        boolean z;
        int i;
        float f;
        int i2 = this.mCurrentProgress;
        int i3 = this.mMiddleProgress;
        if (i2 < i3) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = this.mMinProgress;
        } else {
            i = i3;
        }
        if (!z) {
            i3 = this.mMaxProgress;
        }
        BeautyType beautyType = this.mType;
        float f2 = z ? beautyType.mMinValue : beautyType.mMiddleValue;
        float f3 = z ? this.mType.mMiddleValue : this.mType.mMaxValue;
        float f4 = -1.0f;
        if (i > i3) {
            cj0.f("MathUtil", "[clamp] fail: Max must be greater than Min", null);
            f = -1.0f;
        } else {
            if (i > i3) {
                cj0.f("MathUtil", "[clamp] fail: Max must be greater than Min", null);
                i2 = -1;
            } else if (i2 > i3) {
                i2 = i3;
            } else if (i2 < i) {
                i2 = i;
            }
            f = ((float) (i2 - i)) / ((float) (i3 - i));
        }
        if (f2 > f3) {
            cj0.f("MathUtil", "[clamp] fail: Max must be greater than Min", null);
        } else {
            f4 = kw5.a(f3, f2, f, f2);
        }
        int i4 = (int) f4;
        this.mCurrentLevel = i4;
        return i4;
    }

    public int calculateLinerValue(int i) {
        float f;
        float f2 = ((float) i) / 100.0f;
        float f3 = (this.mOneKeyBeautyMaxProgress / 100.0f) * this.mType.mMaxValue;
        if (0.0f > f3) {
            cj0.f("MathUtil", "[clamp] fail: Max must be greater than Min", null);
            f = -1.0f;
        } else {
            f = kw5.a(f3, 0.0f, f2, 0.0f);
        }
        return (int) f;
    }

    public BeautyEntry copy() {
        BeautyEntry beautyEntry = new BeautyEntry(this.mType, this.mMinProgress, this.mMaxProgress, this.mMiddleProgress, this.mDefaultProgress, this.mOneKeyBeautyMaxProgress);
        beautyEntry.setCurrentProgress(this.mCurrentProgress);
        beautyEntry.setCurrentLevel(this.mCurrentLevel);
        beautyEntry.setPrevLevel(this.mPrevLevel);
        beautyEntry.setBeautyState(this.mBeautyState);
        beautyEntry.setIndex(this.mIndex);
        return beautyEntry;
    }

    public BeautyState getBeautyState() {
        return this.mBeautyState;
    }

    public int getCurrentLevel() {
        return this.mCurrentLevel;
    }

    public int getCurrentProgress() {
        return this.mCurrentProgress;
    }

    public int getDefaultProgress() {
        return this.mDefaultProgress;
    }

    public int getDefaultValue() {
        return calculateLinerValue(this.mDefaultProgress);
    }

    public int getIndex() {
        return this.mIndex;
    }

    public int getMiddleProgress() {
        return this.mMiddleProgress;
    }

    public float getOneKeyBeautyMaxProgress() {
        return this.mOneKeyBeautyMaxProgress;
    }

    public int getOrder() {
        return this.mType.getOrder();
    }

    public int getPrevLevel() {
        return this.mPrevLevel;
    }

    public BeautyType getType() {
        return this.mType;
    }

    public boolean isActivated() {
        if (this.mBeautyState == BeautyState.DISABLE || !isModified()) {
            return false;
        }
        return true;
    }

    public boolean isModified() {
        if (this.mDefaultProgress != this.mCurrentProgress) {
            return true;
        }
        return false;
    }

    public void setBeautyState(BeautyState beautyState) {
        this.mBeautyState = beautyState;
    }

    public void setCurrentLevel(int i) {
        this.mCurrentLevel = i;
    }

    public void setCurrentProgress(int i) {
        this.mCurrentProgress = i;
    }

    public void setIndex(int i) {
        this.mIndex = i;
    }

    public void setPrevLevel(int i) {
        this.mPrevLevel = i;
    }

    public String toString() {
        return "BeautyEntry{mType=" + this.mType + ", mMinProgress=" + this.mMinProgress + ", mMaxProgress=" + this.mMaxProgress + ", mOneKeyBeautyMaxProgress=" + this.mOneKeyBeautyMaxProgress + ", mMiddleProgress=" + this.mMiddleProgress + ", mCurrentProgress=" + this.mCurrentProgress + ", mDefaultProgress=" + this.mDefaultProgress + ", mCurrentLevel=" + this.mCurrentLevel + ", mPrevLevel=" + this.mPrevLevel + ", mBeautyState=" + this.mBeautyState + '}';
    }
}
