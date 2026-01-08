package com.coui.appcompat.state;

import android.util.SparseArray;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* loaded from: classes5.dex */
public class TextSizeProcessor extends Processor<Float, TextView> {
    public static final int KEY_SIZE_UNIT = 2;
    public static final int KEY_TEXT_SIZE = 1;

    /* loaded from: classes5.dex */
    public static class Builder {
        SparseArray<Float> mSparseArray = new SparseArray<>();
        int mState;
        TextView mView;

        public Builder(int i) {
            this.mState = i;
        }

        public TextSizeProcessor create() {
            return new TextSizeProcessor(this.mView, this.mState, this.mSparseArray);
        }

        public Builder setSizeType(float f) {
            this.mSparseArray.put(2, Float.valueOf(f));
            return this;
        }

        public Builder setTextSize(float f) {
            this.mSparseArray.put(1, Float.valueOf(f));
            return this;
        }

        public Builder with(TextView textView) {
            this.mView = textView;
            return this;
        }
    }

    @Target({ElementType.METHOD, ElementType.PARAMETER, ElementType.FIELD})
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes5.dex */
    public @interface TypedValue {
        public static final float DP = 1.0f;
        public static final float PX = 2.0f;
        public static final float SP = 0.0f;
    }

    private int getTypedValueByKeySizeUnit(float f) {
        if (f == 1.0f) {
            return 1;
        }
        if (f == 2.0f) {
            return 0;
        }
        return 2;
    }

    private TextSizeProcessor(@Nullable TextView textView, int i, @NonNull SparseArray<Float> sparseArray) {
        super(textView, i, sparseArray);
    }

    public void onProcess(TextView textView, int i, SparseArray<Float> sparseArray) {
        int i2 = 2;
        if (sparseArray.get(2) != null) {
            i2 = getTypedValueByKeySizeUnit(sparseArray.get(2).floatValue());
        }
        if (sparseArray.get(1) != null) {
            textView.setTextSize(i2, sparseArray.get(1).floatValue());
        }
    }
}
