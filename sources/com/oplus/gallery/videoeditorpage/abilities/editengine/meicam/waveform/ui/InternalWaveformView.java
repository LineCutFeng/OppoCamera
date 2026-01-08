package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.ui;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.core.content.ContextCompat;
import com.meicam.sdk.NvsUtils;
import com.meicam.sdk.NvsWaveformDataGenerator;
import com.oplus.aiunit.vision.cfi;
import com.oplus.aiunit.vision.cz6;
import com.oplus.aiunit.vision.e0m;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.xmm;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$styleable;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.WaveformDataCacheManager;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class InternalWaveformView extends View implements NvsWaveformDataGenerator.WaveformDataCallback {
    public ArrayList<Long> C;
    public Paint D;
    public final int d;
    public int e;
    public int f;
    public int g;
    public String h;
    public int m;
    public final int n;
    public NvsWaveformDataGenerator r;
    public float[] u;
    public int w;
    public long x;

    /* renamed from: a  reason: collision with root package name */
    public final RectF f15610a = new RectF();
    public final Rect b = new Rect();
    public final Paint c = new Paint();
    public long i = 0;
    public long j = 0;
    public long k = 0;
    public long l = 0;
    public boolean o = false;
    public long p = 0;
    public long q = 0;
    public boolean s = false;
    public long t = 0;
    public long v = 0;
    public int y = 0;
    public int z = 0;
    @ColorInt
    public int A = 0;
    @ColorInt
    public int B = 0;
    public boolean E = false;

    public InternalWaveformView(Context context) {
        super(context);
        NvsUtils.checkFunctionInMainThread();
        c();
    }

    public final long a() {
        long j = (long) (((double) this.j) * (((double) (this.l - this.k)) / ((double) this.i)));
        int width = getWidth();
        if (width <= 0) {
            return 1;
        }
        return Math.max((j + ((long) (width / 2))) / ((long) width), 1L);
    }

    public final void b() {
        if (!isInEditMode()) {
            long j = this.t;
            if (j != 0) {
                NvsWaveformDataGenerator nvsWaveformDataGenerator = this.r;
                if (nvsWaveformDataGenerator != null) {
                    nvsWaveformDataGenerator.cancelTask(j);
                }
                this.t = 0;
            }
        }
    }

    public final void c() {
        Context context = zt4.f13129a;
        if (context != null) {
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.dp_1);
            this.e = dimensionPixelSize;
            this.f = context.getResources().getDimensionPixelSize(R$dimen.dp_1_33) + dimensionPixelSize;
            this.g = context.getResources().getDimensionPixelSize(R$dimen.dp_26);
        }
        Paint.Style style = Paint.Style.FILL;
        Paint paint = this.c;
        paint.setStyle(style);
        paint.setAntiAlias(false);
        if (!isInEditMode()) {
            NvsWaveformDataGenerator nvsWaveformDataGenerator = new NvsWaveformDataGenerator();
            this.r = nvsWaveformDataGenerator;
            nvsWaveformDataGenerator.setWaveformDataCallback(this);
        }
        if (this.D == null) {
            Paint paint2 = new Paint();
            this.D = paint2;
            paint2.setAntiAlias(true);
            this.D.setTextSize(cz6.F.floatValue());
            this.D.setColor(-1);
        }
        this.E = ResourceUtils.e(getContext());
        this.y = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.editor_music_beat_select_diameter);
        this.z = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.editor_music_beat_un_select_diameter);
        this.A = ContextCompat.getColor(zt4.f13129a, R$color.color_8AFFFFFF);
        this.B = e0m.a(getContext());
        paint.setColor(this.m);
    }

    public final void d() {
        if (this.v <= 0) {
            this.s = true;
            b();
        } else if (a() != this.v) {
            this.s = true;
            b();
            invalidate();
        }
    }

    public String getAudioFilePath() {
        NvsUtils.checkFunctionInMainThread();
        return this.h;
    }

    public long getCurPoint() {
        return this.x;
    }

    public long getInPoint() {
        return this.p;
    }

    public long getOutPoint() {
        return this.q;
    }

    public int getSelectBeatDiameter() {
        return this.y;
    }

    public boolean getSingleChannelMode() {
        NvsUtils.checkFunctionInMainThread();
        return this.o;
    }

    public long getTrimIn() {
        NvsUtils.checkFunctionInMainThread();
        return this.k;
    }

    public long getTrimOut() {
        NvsUtils.checkFunctionInMainThread();
        return this.l;
    }

    public int getWaveformColor() {
        NvsUtils.checkFunctionInMainThread();
        return this.m;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.E = ResourceUtils.e(getContext());
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        b();
        NvsWaveformDataGenerator nvsWaveformDataGenerator = this.r;
        if (nvsWaveformDataGenerator != null) {
            nvsWaveformDataGenerator.setWaveformDataCallback(null);
            this.r.release();
            this.r = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float[] fArr;
        int length;
        float f;
        float f2;
        int i;
        int i2;
        int i3;
        NvsWaveformDataGenerator nvsWaveformDataGenerator;
        super.onDraw(canvas);
        if (!isInEditMode() && this.i > 0) {
            if (this.u == null && this.s && (nvsWaveformDataGenerator = this.r) != null) {
                this.s = false;
                this.t = nvsWaveformDataGenerator.generateWaveformData(this.h, a(), 0, 0, 0);
            }
            if (this.v > 0 && (fArr = this.u) != null && (length = fArr.length / 2) != 0) {
                Paint paint = this.c;
                paint.setColor(this.n);
                RectF rectF = this.f15610a;
                int i4 = this.d;
                float f3 = (float) i4;
                canvas.drawRoundRect(rectF, f3, f3, paint);
                paint.setColor(this.m);
                int width = getWidth();
                int i5 = this.y;
                int i6 = width - i5;
                int round = Math.round(((float) i5) / 2.0f);
                xmm xmm = xmm.f12190a;
                long j = this.i;
                Context context = zt4.f13129a;
                xmm.getClass();
                int g = (int) xmm.g(j, context);
                int g2 = (int) xmm.g(this.k, zt4.f13129a);
                int g3 = (int) xmm.g(this.l, zt4.f13129a);
                int i7 = g2;
                while (true) {
                    if (i7 >= g) {
                        break;
                    }
                    if (i7 % this.f == 0) {
                        if (i7 > g3) {
                            kg8.b("InternalWaveformView", 3, cfi.a("[drawWaveform] trimOutPosition= ", g3, " x= ", i7));
                            break;
                        }
                        int i8 = (int) (((long) ((((double) i7) / ((double) g)) * ((double) this.j))) / this.v);
                        if (i8 < length) {
                            boolean z = this.E;
                            int i9 = i7 - g2;
                            if (z) {
                                i9 = i6 - i9;
                            }
                            int i10 = i9 + round;
                            float[] fArr2 = this.u;
                            i2 = length;
                            float f4 = (float) this.g;
                            int i11 = i8 * 2;
                            i = g;
                            int i12 = ((int) (f4 * (1.0f - (fArr2[i11] / 2.0f)))) - ((int) ((1.0f - (fArr2[i11 + 1] / 2.0f)) * f4));
                            if (i12 < 2) {
                                i12 = 2;
                            }
                            int i13 = i12 / 2;
                            int i14 = ((this.y + i4) / 2) + (this.w / 2);
                            int i15 = i14 - i13;
                            int i16 = i14 + i13;
                            int i17 = this.e;
                            if (z) {
                                i3 = i10 - i17;
                            } else {
                                i3 = i17 + i10;
                            }
                            Rect rect = this.b;
                            rect.set(i10, i15, i3, i16);
                            canvas.drawRect(rect, paint);
                            i7++;
                            length = i2;
                            g = i;
                        }
                    }
                    i2 = length;
                    i = g;
                    i7++;
                    length = i2;
                    g = i;
                }
                rectF.set((float) round, (float) (this.y + i4), (float) (round + i6), (float) this.w);
                ArrayList<Long> arrayList = this.C;
                if (arrayList != null) {
                    float f5 = ((float) this.y) / 2.0f;
                    float f6 = ((float) this.z) / 2.0f;
                    Iterator<Long> it = arrayList.iterator();
                    while (it.hasNext()) {
                        Long next = it.next();
                        long j2 = (this.x - this.p) + this.k;
                        if (j2 < next.longValue() - 100000 || j2 > next.longValue() + 100000) {
                            this.D.setColor(this.A);
                            f = f6;
                        } else {
                            this.D.setColor(this.B);
                            f = f5;
                        }
                        xmm xmm2 = xmm.f12190a;
                        Context context2 = zt4.f13129a;
                        xmm2.getClass();
                        long g4 = xmm.g(next.longValue() - this.k, context2);
                        if (g4 <= ((long) i6)) {
                            if (ResourceUtils.e(getContext())) {
                                f2 = (float) (((long) getWidth()) - (g4 + ((long) round)));
                            } else {
                                f2 = (float) (g4 + ((long) round));
                            }
                            canvas.drawCircle(f2, f5, f, this.D);
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i) + this.y, View.MeasureSpec.getMode(i)), i2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        this.w = i2;
        kg8.b("InternalWaveformView", 3, cfi.a("[onSizeChanged]: w=", i, ", h=", i2));
        if (i3 != i) {
            d();
        }
        super.onSizeChanged(i, i2, i3, i4);
    }

    @Override // com.meicam.sdk.NvsWaveformDataGenerator.WaveformDataCallback
    public final void onWaveformDataReady(long j, String str, long j2, long j3, byte[] bArr, byte[] bArr2) {
        this.u = WaveformDataCacheManager.c("InternalWaveformView", str, j2, j3, bArr);
        this.v = j3;
        this.t = 0;
        invalidate();
    }

    public void setCurPoint(long j) {
        this.x = j;
        invalidate();
    }

    public void setInPoint(long j) {
        this.p = j;
    }

    public void setOutPoint(long j) {
        this.q = j;
    }

    public void setSingleChannelMode(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        if (z != this.o) {
            this.o = z;
            invalidate();
        }
    }

    public void setTrimIn(long j) {
        NvsUtils.checkFunctionInMainThread();
        long max = Math.max(j, 0L);
        if (max != this.k) {
            this.k = max;
            d();
        }
    }

    public void setTrimOut(long j) {
        NvsUtils.checkFunctionInMainThread();
        long min = Math.min(Math.max(j, this.k + 1), this.i);
        if (min != this.l) {
            this.l = min;
            d();
        }
    }

    public void setWaveformColor(int i) {
        NvsUtils.checkFunctionInMainThread();
        if (i != this.m) {
            this.m = i;
            invalidate();
        }
    }

    public InternalWaveformView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        NvsUtils.checkFunctionInMainThread();
        c();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.InternalWaveformView);
        try {
            this.m = obtainStyledAttributes.getColor(R$styleable.InternalWaveformView_waveformColor, ContextCompat.getColor(context, R$color.videoeditor_wave_beat));
            this.n = obtainStyledAttributes.getColor(R$styleable.InternalWaveformView_editWaveformBackground, ContextCompat.getColor(context, R$color.edit_waveform_background));
            this.d = obtainStyledAttributes.getDimensionPixelSize(R$styleable.InternalWaveformView_editorMusicBeatRadius, zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.editor_music_beat_radius));
            obtainStyledAttributes.close();
        } catch (Throwable th) {
            if (obtainStyledAttributes != null) {
                try {
                    obtainStyledAttributes.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public InternalWaveformView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        NvsUtils.checkFunctionInMainThread();
        c();
    }

    @Override // com.meicam.sdk.NvsWaveformDataGenerator.WaveformDataCallback
    public final void onWaveformDataGenerationFailed(long j, String str, long j2) {
    }
}
