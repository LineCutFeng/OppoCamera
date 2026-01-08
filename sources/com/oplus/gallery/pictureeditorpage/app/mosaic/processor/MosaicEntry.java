package com.oplus.gallery.pictureeditorpage.app.mosaic.processor;

import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.w90;
import com.oplus.gallery.photoeditor.editingvvm.adjustment.EffectConfig$ValueType;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class MosaicEntry {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f15302a = new ArrayList();

    /* loaded from: classes10.dex */
    public enum BrushState {
        INIT,
        START,
        ADD,
        HOLD,
        FINISH
    }

    /* loaded from: classes10.dex */
    public enum Pattern {
        PIXEL("mask", "mosaic", 0.1f, new float[]{1.0f, 1.0f, 1.0f}, new float[]{0.5f, 0.5f, 0.5f}, new float[]{0.5f, 0.5f, 0.5f}, new float[]{0.0f, 0.0f, 0.0f}, new float[]{0.14f, 0.25f, 0.5f}),
        BLUR("mask", "blur", 0.0f, new float[]{1.0f, 1.0f, 1.0f}, new float[]{0.5f, 0.5f, 0.5f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{0.0f, 0.0f, 0.0f}, new float[]{0.14f, 0.25f, 0.5f}),
        DOT(MasterWatermarkJsonReader.ElementChild.PAINT, "dot", 0.24f, new float[]{1.0f, 1.0f, 1.0f}, new float[]{0.5f, 0.5f, 0.5f}, new float[]{0.5f, 0.5f, 0.5f}, new float[]{0.0f, 0.0f, 0.0f}, new float[]{0.15f, 0.25f, 0.56f}),
        BURNISHED(MasterWatermarkJsonReader.ElementChild.PAINT, "stroke_3", 0.0f, new float[]{1.0f, 1.0f, 1.0f}, new float[]{0.15f, 0.15f, 0.15f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{0.8f, 0.8f, 0.8f}, new float[]{0.1f, 0.2f, 0.3f}),
        POLKA_DOT(MasterWatermarkJsonReader.ElementChild.PAINT, "polka_dot", 0.0f, new float[]{0.0f, 0.0f, 0.0f}, new float[]{0.0f, 0.0f, 0.0f}, new float[]{0.0f, 0.0f, 0.0f}, new float[]{0.0f, 0.0f, 0.0f}, new float[]{0.0f, 0.0f, 0.0f}),
        CAMOUFLAGE(MasterWatermarkJsonReader.ElementChild.PAINT, "camouflage", 0.0f, new float[]{0.0f, 0.0f, 0.0f}, new float[]{0.0f, 0.0f, 0.0f}, new float[]{0.0f, 0.0f, 0.0f}, new float[]{0.0f, 0.0f, 0.0f}, new float[]{0.0f, 0.0f, 0.0f});
        
        private final String mBrushMode;
        private final float[] mFlowBuf;
        private final float[] mHardnessBuf;
        private final float mMosaicSize;
        private final String mPattern;
        private final float[] mRandomizeBuf;
        private final float[] mSizeBuf;
        private final float[] mSpacingBuf;

        Pattern(String str, String str2, float f, float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, float[] fArr5) {
            this.mBrushMode = str;
            this.mPattern = str2;
            this.mMosaicSize = f;
            this.mFlowBuf = fArr;
            this.mSpacingBuf = fArr2;
            this.mHardnessBuf = fArr3;
            this.mRandomizeBuf = fArr4;
            this.mSizeBuf = fArr5;
        }

        private float getValue(float[] fArr, int i) {
            float f = fArr[2];
            float f2 = fArr[0];
            return (((f - f2) / 100.0f) * ((float) i)) + f2;
        }

        public String getBrushMode() {
            return this.mBrushMode;
        }

        public float getFlow() {
            float[] fArr = this.mFlowBuf;
            if (fArr == null || fArr.length <= 2) {
                kg8.I("MosaicEntry", "getFlow, error value!");
                return 0.0f;
            }
            float f = fArr[1];
            EffectConfig$ValueType effectConfig$ValueType = EffectConfig$ValueType.TYPE_1;
            return w90.b(f, effectConfig$ValueType.minValue(), effectConfig$ValueType.maxValue());
        }

        public float getHardness() {
            float[] fArr = this.mHardnessBuf;
            if (fArr == null || fArr.length <= 2) {
                kg8.I("MosaicEntry", "getHardness, error value!");
                return 0.0f;
            }
            float f = fArr[1];
            EffectConfig$ValueType effectConfig$ValueType = EffectConfig$ValueType.TYPE_1;
            return w90.b(f, effectConfig$ValueType.minValue(), effectConfig$ValueType.maxValue());
        }

        public float getMosaicSize() {
            return this.mMosaicSize;
        }

        public String getPattern() {
            return this.mPattern;
        }

        public float getRandomize() {
            float[] fArr = this.mRandomizeBuf;
            if (fArr == null || fArr.length <= 2) {
                kg8.I("MosaicEntry", "getRandomize, error value!");
                return 0.0f;
            }
            float f = fArr[1];
            EffectConfig$ValueType effectConfig$ValueType = EffectConfig$ValueType.TYPE_1;
            return w90.b(f, effectConfig$ValueType.minValue(), effectConfig$ValueType.maxValue());
        }

        public float getSize(int i) {
            float[] fArr = this.mSizeBuf;
            if (fArr == null || fArr.length <= 2) {
                kg8.I("MosaicEntry", "getSize, error value!");
                return 0.0f;
            }
            float value = getValue(fArr, i);
            EffectConfig$ValueType effectConfig$ValueType = EffectConfig$ValueType.TYPE_1;
            return w90.b(value, effectConfig$ValueType.minValue(), effectConfig$ValueType.maxValue());
        }

        public float getSpacing() {
            float[] fArr = this.mSpacingBuf;
            if (fArr == null || fArr.length <= 2) {
                kg8.I("MosaicEntry", "getSpacing, error value!");
                return 0.0f;
            }
            float f = fArr[1];
            EffectConfig$ValueType effectConfig$ValueType = EffectConfig$ValueType.TYPE_1;
            return w90.b(f, effectConfig$ValueType.minValue(), effectConfig$ValueType.maxValue());
        }
    }

    /* loaded from: classes10.dex */
    public static class a {
    }
}
