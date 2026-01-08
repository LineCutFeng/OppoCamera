package com.meicam.sdk;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.meicam.sdk.NvsWaveformDataGenerator;

/* loaded from: classes6.dex */
public class NvsWaveformView extends View implements NvsWaveformDataGenerator.WaveformDataCallback {
    private String m_audioFilePath;
    private byte[] m_leftWaveformData;
    private byte[] m_rightWaveformData;
    private NvsWaveformDataGenerator m_waveformDataGenerator;
    private long m_audioFileDuration = 0;
    private long m_audioFileSampleCount = 0;
    private long m_trimIn = 0;
    private long m_trimOut = 0;
    private int m_waveformColor = ViewCompat.MEASURED_STATE_MASK;
    private boolean m_singleChannelMode = false;
    private boolean m_needUpdateWaveformData = false;
    private long m_currentTaskId = 0;
    private long m_samplesPerGroup = 0;

    public NvsWaveformView(Context context) {
        super(context);
        NvsUtils.checkFunctionInMainThread();
        init();
    }

    private float GetFloatWaveformDataValue(byte b) {
        return ((float) b) / 128.0f;
    }

    private long calcExpectedSamplesPerGroup() {
        long j = (long) (((double) this.m_audioFileSampleCount) * (((double) (this.m_trimOut - this.m_trimIn)) / ((double) this.m_audioFileDuration)));
        int width = getWidth();
        if (width <= 0) {
            return 1;
        }
        return Math.max((j + ((long) (width / 2))) / ((long) width), 1L);
    }

    private void cancelCurrentTask() {
        if (!isInEditMode()) {
            long j = this.m_currentTaskId;
            if (j != 0) {
                NvsWaveformDataGenerator nvsWaveformDataGenerator = this.m_waveformDataGenerator;
                if (nvsWaveformDataGenerator != null) {
                    nvsWaveformDataGenerator.cancelTask(j);
                }
                this.m_currentTaskId = 0;
            }
        }
    }

    private void init() {
        if (!isInEditMode()) {
            NvsWaveformDataGenerator nvsWaveformDataGenerator = new NvsWaveformDataGenerator();
            this.m_waveformDataGenerator = nvsWaveformDataGenerator;
            nvsWaveformDataGenerator.setWaveformDataCallback(this);
        }
        setBackgroundColor(-1);
    }

    private void validateWaveformData() {
        if (this.m_samplesPerGroup <= 0) {
            this.m_needUpdateWaveformData = true;
            cancelCurrentTask();
        } else if (calcExpectedSamplesPerGroup() != this.m_samplesPerGroup) {
            this.m_needUpdateWaveformData = true;
            cancelCurrentTask();
            invalidate();
        }
    }

    public String getAudioFilePath() {
        NvsUtils.checkFunctionInMainThread();
        return this.m_audioFilePath;
    }

    public boolean getSingleChannelMode() {
        NvsUtils.checkFunctionInMainThread();
        return this.m_singleChannelMode;
    }

    public long getTrimIn() {
        NvsUtils.checkFunctionInMainThread();
        return this.m_trimIn;
    }

    public long getTrimOut() {
        NvsUtils.checkFunctionInMainThread();
        return this.m_trimOut;
    }

    public int getWaveformColor() {
        NvsUtils.checkFunctionInMainThread();
        return this.m_waveformColor;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        cancelCurrentTask();
        NvsWaveformDataGenerator nvsWaveformDataGenerator = this.m_waveformDataGenerator;
        if (nvsWaveformDataGenerator != null) {
            nvsWaveformDataGenerator.setWaveformDataCallback(null);
            this.m_waveformDataGenerator.release();
            this.m_waveformDataGenerator = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        byte[] bArr;
        int i;
        Rect rect;
        Paint paint;
        int i2;
        NvsWaveformDataGenerator nvsWaveformDataGenerator;
        super.onDraw(canvas);
        if (!isInEditMode() && this.m_audioFileDuration > 0) {
            if (this.m_needUpdateWaveformData && (nvsWaveformDataGenerator = this.m_waveformDataGenerator) != null) {
                this.m_needUpdateWaveformData = false;
                this.m_currentTaskId = nvsWaveformDataGenerator.generateWaveformData(this.m_audioFilePath, calcExpectedSamplesPerGroup(), 0, 0, 0);
            }
            if (this.m_samplesPerGroup > 0 && (bArr = this.m_leftWaveformData) != null) {
                int length = bArr.length / 2;
                byte[] bArr2 = this.m_rightWaveformData;
                if (bArr2 == null || this.m_singleChannelMode) {
                    i = 0;
                } else {
                    i = bArr2.length / 2;
                }
                if (length != 0) {
                    int width = getWidth();
                    int height = getHeight();
                    if (i != 0) {
                        height /= 2;
                    }
                    Rect rect2 = new Rect();
                    Paint paint2 = new Paint();
                    paint2.setStyle(Paint.Style.FILL);
                    paint2.setAntiAlias(false);
                    paint2.setColor(this.m_waveformColor);
                    Color.alpha(this.m_waveformColor);
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
                    long j = this.m_trimIn;
                    long j2 = this.m_audioFileDuration;
                    int i3 = i;
                    long j3 = this.m_audioFileSampleCount;
                    Rect rect3 = rect2;
                    Paint paint3 = paint2;
                    long j4 = (long) ((((double) j) / ((double) j2)) * ((double) j3));
                    long j5 = (long) ((((double) (this.m_trimOut - j)) / ((double) j2)) * ((double) j3));
                    if (j5 != 0) {
                        int i4 = 0;
                        while (i4 < width) {
                            int i5 = (int) ((((long) ((((double) i4) / ((double) width)) * ((double) j5))) + j4) / this.m_samplesPerGroup);
                            if (i5 < length) {
                                float f = (float) height;
                                int i6 = i5 * 2;
                                rect = rect3;
                                rect.set(i4, (int) ((1.0f - ((GetFloatWaveformDataValue(this.m_leftWaveformData[i6 + 1]) + 1.0f) / 2.0f)) * f), i4 + 1, (int) ((1.0f - ((GetFloatWaveformDataValue(this.m_leftWaveformData[i6]) + 1.0f) / 2.0f)) * f));
                                paint = paint3;
                                canvas.drawRect(rect, paint);
                            } else {
                                rect = rect3;
                                paint = paint3;
                            }
                            if (i5 < i3) {
                                float f2 = (float) height;
                                int i7 = i5 * 2;
                                i2 = length;
                                rect.set(i4, ((int) ((1.0f - ((GetFloatWaveformDataValue(this.m_rightWaveformData[i7 + 1]) + 1.0f) / 2.0f)) * f2)) + height, i4 + 1, ((int) ((1.0f - ((GetFloatWaveformDataValue(this.m_rightWaveformData[i7]) + 1.0f) / 2.0f)) * f2)) + height);
                                canvas.drawRect(rect, paint);
                            } else {
                                i2 = length;
                            }
                            i4++;
                            paint3 = paint;
                            i3 = i3;
                            rect3 = rect;
                            length = i2;
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i3 != i) {
            validateWaveformData();
        }
        super.onSizeChanged(i, i2, i3, i4);
    }

    @Override // com.meicam.sdk.NvsWaveformDataGenerator.WaveformDataCallback
    public void onWaveformDataReady(long j, String str, long j2, long j3, byte[] bArr, byte[] bArr2) {
        this.m_leftWaveformData = bArr;
        this.m_rightWaveformData = bArr2;
        this.m_samplesPerGroup = j3;
        this.m_currentTaskId = 0;
        invalidate();
    }

    public void setAudioFilePath(String str) {
        NvsUtils.checkFunctionInMainThread();
        String str2 = this.m_audioFilePath;
        if (str2 == null || !str2.equals(str)) {
            if (str == null) {
                this.m_audioFilePath = null;
                this.m_audioFileSampleCount = 0;
            } else {
                NvsWaveformDataGenerator nvsWaveformDataGenerator = this.m_waveformDataGenerator;
                if (nvsWaveformDataGenerator != null) {
                    long audioFileDuration = nvsWaveformDataGenerator.getAudioFileDuration(str);
                    long audioFileSampleCount = this.m_waveformDataGenerator.getAudioFileSampleCount(str);
                    if (audioFileDuration > 0 && audioFileSampleCount > 0) {
                        this.m_audioFilePath = str;
                        this.m_audioFileDuration = audioFileDuration;
                        this.m_audioFileSampleCount = audioFileSampleCount;
                        this.m_trimIn = 0;
                        this.m_trimOut = audioFileDuration;
                        this.m_needUpdateWaveformData = true;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            cancelCurrentTask();
            invalidate();
        }
    }

    public void setSingleChannelMode(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        if (z != this.m_singleChannelMode) {
            this.m_singleChannelMode = z;
            invalidate();
        }
    }

    public void setTrimIn(long j) {
        NvsUtils.checkFunctionInMainThread();
        long max = Math.max(j, 0L);
        if (max != this.m_trimIn) {
            this.m_trimIn = max;
            validateWaveformData();
        }
    }

    public void setTrimOut(long j) {
        NvsUtils.checkFunctionInMainThread();
        long min = Math.min(Math.max(j, this.m_trimIn + 1), this.m_audioFileDuration);
        if (min != this.m_trimOut) {
            this.m_trimOut = min;
            validateWaveformData();
        }
    }

    public void setWaveformColor(int i) {
        NvsUtils.checkFunctionInMainThread();
        if (i != this.m_waveformColor) {
            this.m_waveformColor = i;
            invalidate();
        }
    }

    public NvsWaveformView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        NvsUtils.checkFunctionInMainThread();
        init();
    }

    public NvsWaveformView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        NvsUtils.checkFunctionInMainThread();
        init();
    }

    public NvsWaveformView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        NvsUtils.checkFunctionInMainThread();
        init();
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
    }

    @Override // com.meicam.sdk.NvsWaveformDataGenerator.WaveformDataCallback
    public void onWaveformDataGenerationFailed(long j, String str, long j2) {
    }
}
