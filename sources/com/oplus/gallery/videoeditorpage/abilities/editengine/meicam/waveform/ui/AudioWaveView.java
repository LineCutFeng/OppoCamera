package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.meicam.sdk.NvsWaveformDataGenerator;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.xmm;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.WaveformDataCacheManager;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.ui.AudioWaveView;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import java.lang.ref.WeakReference;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.Job;

/* loaded from: classes11.dex */
public class AudioWaveView extends View {
    public static final /* synthetic */ int B = 0;
    public Job A;

    /* renamed from: a  reason: collision with root package name */
    public Paint f15607a;
    public Paint b;
    public float[] c;
    public Rect d;
    public long e;
    public long f;
    public long g;
    public long h;
    public NvsWaveformDataGenerator i;
    public String j;
    public float k;
    public float l;
    public int m;
    public int n;
    public int o;
    public long p;
    public int q;
    public LinearInterpolator r;
    public ValueAnimator s;
    public b t;
    public boolean u;
    public int v;
    public int w;
    public int x;
    public DashPathEffect y;
    @NonNull
    public AVController.PlaybackState z;

    /* loaded from: classes11.dex */
    public interface a {
    }

    /* loaded from: classes11.dex */
    public class c implements View.OnTouchListener {

        /* renamed from: a  reason: collision with root package name */
        public int f15608a = 0;
        public float b;
        public boolean c;

        public c() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:18:0x007e, code lost:
            if (r12 != 3) goto L_0x00ad;
         */
        @Override // android.view.View.OnTouchListener
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final boolean onTouch(android.view.View r11, android.view.MotionEvent r12) {
            /*
                r10 = this;
                com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.ui.AudioWaveView r0 = com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.ui.AudioWaveView.this
                float[] r1 = r0.c
                java.lang.String r2 = "AudioWaveView"
                r3 = 3
                r4 = 0
                if (r1 != 0) goto L_0x0010
                java.lang.String r10 = "onTouch mLeftWaveformData null"
                com.oplus.aiunit.vision.kg8.b(r2, r3, r10)
                return r4
            L_0x0010:
                float r1 = r12.getX()
                int r1 = (int) r1
                int r5 = r10.f15608a
                if (r5 != 0) goto L_0x0023
                r10.f15608a = r1
                int r11 = r11.getScrollX()
                float r11 = (float) r11
                r10.b = r11
                return r4
            L_0x0023:
                int r1 = r1 - r5
                float r5 = r10.b
                float r1 = (float) r1
                float r5 = r5 - r1
                int r1 = (int) r5
                boolean r5 = r0.u
                if (r5 == 0) goto L_0x0042
                int r5 = r0.o
                int r6 = r0.n
                int r5 = java.lang.Math.min(r5, r6)
                int r6 = r0.o
                int r7 = r0.n
                int r6 = java.lang.Math.max(r6, r7)
                int r1 = kotlin.ranges.RangesKt.coerceIn(r1, r5, r6)
                goto L_0x0056
            L_0x0042:
                int r5 = r0.n
                int r6 = r0.o
                int r5 = java.lang.Math.min(r5, r6)
                int r6 = r0.n
                int r7 = r0.o
                int r6 = java.lang.Math.max(r6, r7)
                int r1 = kotlin.ranges.RangesKt.coerceIn(r1, r5, r6)
            L_0x0056:
                float r5 = r0.a(r1)
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                java.lang.String r7 = "onTouch mMaxScrollX:"
                r6.<init>(r7)
                int r7 = r0.o
                java.lang.String r8 = ",dstX:"
                java.lang.String r9 = ",scrollPercent:"
                com.oplus.aiunit.vision.u61.b(r6, r7, r8, r1, r9)
                r6.append(r5)
                java.lang.String r6 = r6.toString()
                com.oplus.aiunit.vision.kg8.b(r2, r3, r6)
                int r12 = r12.getAction()
                r2 = 1
                if (r12 == r2) goto L_0x0095
                r6 = 2
                if (r12 == r6) goto L_0x0081
                if (r12 == r3) goto L_0x0095
                goto L_0x00ad
            L_0x0081:
                r0.b()
                r10.c = r2
                int r10 = r11.getScrollY()
                r11.scrollTo(r1, r10)
                com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.ui.AudioWaveView$b r10 = r0.t
                if (r10 == 0) goto L_0x00ad
                r10.u0(r5)
                goto L_0x00ad
            L_0x0095:
                int r12 = r11.getScrollY()
                r11.scrollTo(r1, r12)
                com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.ui.AudioWaveView$b r11 = r0.t
                if (r11 == 0) goto L_0x00a9
                boolean r12 = r10.c
                if (r12 == 0) goto L_0x00a9
                long r0 = r0.p
                r11.C1(r5, r0)
            L_0x00a9:
                r10.f15608a = r4
                r10.c = r4
            L_0x00ad:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.ui.AudioWaveView.c.onTouch(android.view.View, android.view.MotionEvent):boolean");
        }
    }

    /* loaded from: classes11.dex */
    public static class d implements NvsWaveformDataGenerator.WaveformDataCallback {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<AudioWaveView> f15609a;

        public d(WeakReference<AudioWaveView> weakReference) {
            this.f15609a = weakReference;
        }

        @Override // com.meicam.sdk.NvsWaveformDataGenerator.WaveformDataCallback
        public final void onWaveformDataGenerationFailed(long j, String str, long j2) {
            kg8.j(3, "AudioWaveView", "onWaveformDataGenerationFailed audioFilePath:" + str + ",taskId:" + j);
        }

        @Override // com.meicam.sdk.NvsWaveformDataGenerator.WaveformDataCallback
        public final void onWaveformDataReady(long j, String str, long j2, long j3, byte[] bArr, byte[] bArr2) {
            AudioWaveView audioWaveView = this.f15609a.get();
            if (audioWaveView != null) {
                audioWaveView.c = WaveformDataCacheManager.c("AudioWaveView", str, j2, j3, bArr);
                audioWaveView.f = j3;
                audioWaveView.e = j2;
                audioWaveView.h = j2;
                kg8.b("AudioWaveView", 3, String.format("[onWaveformDataReady]:%d,samplesPerGroup:%d,audioSampleCount:%d", Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(j2)));
                audioWaveView.invalidate();
            }
        }
    }

    public AudioWaveView(Context context) {
        this(context, null);
    }

    public final float a(int i) {
        float f;
        int i2;
        if (this.u) {
            f = (float) (this.n - i);
            i2 = this.q;
        } else {
            f = (float) (i - this.n);
            i2 = this.q;
        }
        return f / ((float) i2);
    }

    public final void b() {
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.s.cancel();
        }
    }

    public final void c(float f) {
        b();
        if (this.u) {
            setScrollX((int) (((float) this.n) - (((float) this.q) * f)));
        } else {
            setScrollX((int) ((((float) this.q) * f) + ((float) this.n)));
        }
        b bVar = this.t;
        if (bVar != null) {
            bVar.u0(f);
        }
    }

    public final void d() {
        int i;
        kg8.b("AudioWaveView", 3, "[startProgress]");
        if (this.p <= 0 || this.q <= 0) {
            kg8.l("AudioWaveView", 3, "[startProgress] mDuration:" + this.p + ",mWaveWidth:" + this.q, null);
            return;
        }
        int scrollX = getScrollX();
        if (this.u) {
            i = scrollX - this.o;
        } else {
            i = this.o - scrollX;
        }
        if (this.s != null) {
            b();
            this.s.removeAllUpdateListeners();
            this.s = null;
        }
        long longValue = ((Long) tgc.f(Long.valueOf((((long) Math.abs(i)) / (((long) this.q) / this.p)) * ((long) 1000)), 0L, Long.valueOf((long) SDKConfig.ACCOUNT_INTERVAL_TIME))).longValue();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, (float) i);
        this.s = ofFloat;
        ofFloat.setDuration(longValue);
        this.s.setInterpolator(this.r);
        this.s.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(scrollX) { // from class: com.oplus.aiunit.vision.jd1
            public final /* synthetic */ int b;

            {
                this.b = r2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i2;
                int i3 = AudioWaveView.B;
                AudioWaveView audioWaveView = AudioWaveView.this;
                audioWaveView.getClass();
                Float f = (Float) valueAnimator.getAnimatedValue();
                boolean z = audioWaveView.u;
                int i4 = this.b;
                if (z) {
                    i2 = i4 - f.intValue();
                } else {
                    i2 = i4 + f.intValue();
                }
                float a2 = audioWaveView.a(i2);
                AudioWaveView.b bVar = audioWaveView.t;
                if (bVar != null) {
                    bVar.u0(a2);
                }
                audioWaveView.scrollTo(i2, audioWaveView.getScrollY());
            }
        });
        if (this.u) {
            this.s.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(scrollX) { // from class: com.oplus.aiunit.vision.kd1
                public final /* synthetic */ int b;

                {
                    this.b = r2;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    int i2 = AudioWaveView.B;
                    AudioWaveView audioWaveView = AudioWaveView.this;
                    audioWaveView.getClass();
                    int intValue = this.b - ((Float) valueAnimator.getAnimatedValue()).intValue();
                    float a2 = audioWaveView.a(intValue);
                    AudioWaveView.b bVar = audioWaveView.t;
                    if (bVar != null) {
                        bVar.u0(a2);
                    }
                    audioWaveView.scrollTo(intValue, audioWaveView.getScrollY());
                }
            });
        } else {
            this.s.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(scrollX) { // from class: com.oplus.aiunit.vision.ld1
                public final /* synthetic */ int b;

                {
                    this.b = r2;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    int i2 = AudioWaveView.B;
                    AudioWaveView audioWaveView = AudioWaveView.this;
                    audioWaveView.getClass();
                    int intValue = ((Float) valueAnimator.getAnimatedValue()).intValue() + this.b;
                    float a2 = audioWaveView.a(intValue);
                    AudioWaveView.b bVar = audioWaveView.t;
                    if (bVar != null) {
                        bVar.u0(a2);
                    }
                    audioWaveView.scrollTo(intValue, audioWaveView.getScrollY());
                }
            });
        }
        this.s.start();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0017, code lost:
        if (r0 != 3) goto L_0x0059;
     */
    @Override // android.view.View
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            float[] r0 = r7.c
            if (r0 != 0) goto L_0x0009
            boolean r7 = super.dispatchTouchEvent(r8)
            return r7
        L_0x0009:
            int r0 = r8.getAction()
            r1 = 1
            if (r0 == 0) goto L_0x005e
            r2 = 0
            if (r0 == r1) goto L_0x0057
            r3 = 2
            if (r0 == r3) goto L_0x001a
            r1 = 3
            if (r0 == r1) goto L_0x0057
            goto L_0x0059
        L_0x001a:
            float r0 = r8.getRawX()
            float r4 = r7.k
            float r0 = r0 - r4
            float r0 = java.lang.Math.abs(r0)
            float r4 = r8.getRawY()
            float r5 = r7.l
            float r4 = r4 - r5
            float r4 = java.lang.Math.abs(r4)
            r5 = 1065353216(0x3f800000, float:1.0)
            int r6 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r6 >= 0) goto L_0x003b
            int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r5 >= 0) goto L_0x003b
            return r2
        L_0x003b:
            int r5 = r7.m
            if (r5 != 0) goto L_0x0059
            int r8 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r8 >= 0) goto L_0x004d
            r7.m = r1
            android.view.ViewParent r7 = r7.getParent()
            r7.requestDisallowInterceptTouchEvent(r2)
            return r2
        L_0x004d:
            android.view.ViewParent r8 = r7.getParent()
            r8.requestDisallowInterceptTouchEvent(r1)
            r7.m = r3
            return r1
        L_0x0057:
            r7.m = r2
        L_0x0059:
            boolean r7 = super.dispatchTouchEvent(r8)
            return r7
        L_0x005e:
            float r0 = r8.getRawX()
            r7.k = r0
            float r8 = r8.getRawY()
            r7.l = r8
            android.view.ViewParent r7 = r7.getParent()
            r7.requestDisallowInterceptTouchEvent(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.ui.AudioWaveView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getVisibility() == 0 && this.z == AVController.PlaybackState.STARTED) {
            d();
        } else {
            b();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        long j = this.g;
        if (j != 0) {
            NvsWaveformDataGenerator nvsWaveformDataGenerator = this.i;
            if (nvsWaveformDataGenerator != null) {
                nvsWaveformDataGenerator.cancelTask(j);
            }
            this.g = 0;
        }
        NvsWaveformDataGenerator nvsWaveformDataGenerator2 = this.i;
        if (nvsWaveformDataGenerator2 != null) {
            nvsWaveformDataGenerator2.setWaveformDataCallback(null);
            this.i.release();
            this.i = null;
        }
        if (this.s != null) {
            b();
            this.s.removeAllUpdateListeners();
            this.s = null;
        }
        Job job = this.A;
        if (job != null) {
            job.cancel((CancellationException) null);
            this.A = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(@NonNull Canvas canvas) {
        long j;
        super.onDraw(canvas);
        int i = this.x / 2;
        if (this.c == null) {
            this.f15607a.setStrokeWidth(getResources().getDimension(R$dimen.dp_1));
            this.f15607a.setPathEffect(this.y);
            float f = (float) i;
            canvas.drawLine(0.0f, f, (float) this.q, f, this.f15607a);
            return;
        }
        this.f15607a.setColor(-1);
        this.y = null;
        this.f15607a.setPathEffect(null);
        if (this.e == 0) {
            kg8.b("AudioWaveView", 3, "onDraw mSampleCount not init");
            return;
        }
        int length = this.c.length / 2;
        int i2 = this.q;
        Rect rect = this.d;
        if (rect == null) {
            this.d = new Rect();
        } else {
            rect.setEmpty();
        }
        int max = Math.max(getScrollX(), 0);
        if (max > 0) {
            long j2 = (((long) (max / i2)) * this.e) / this.f;
            while (j2 % 7 != 0) {
                j2--;
            }
            max = (int) ((j2 / this.e) * ((long) i2) * this.f);
        }
        int i3 = max % 7;
        Paint paint = this.b;
        boolean z = false;
        float f2 = 0.0f;
        float f3 = 0.0f;
        for (int min = Math.min(i2, ogj.g + max); max < min; min = min) {
            double d2 = ((double) max) / ((double) i2);
            if (this.u) {
                j = (long) ((1.0d - d2) * ((double) this.e));
            } else {
                j = (long) (d2 * ((double) this.e));
            }
            int i4 = (int) (j / this.f);
            int scrollX = max - getScrollX();
            if (!z && scrollX > (-this.n)) {
                paint = this.f15607a;
                z = true;
            }
            if (i4 < length) {
                float[] fArr = this.c;
                int i5 = i4 * 2;
                f2 += 1.0f - (fArr[i5 + 1] / 2.0f);
                f3 = (1.0f - (fArr[i5] / 2.0f)) + f3;
                i3++;
                if (i3 == 7) {
                    int i6 = this.w;
                    int i7 = ((int) (((float) i6) * (f3 / 7.0f))) - ((int) (((float) i6) * (f2 / 7.0f)));
                    int i8 = this.v;
                    if (i7 < i8) {
                        i7 = i8;
                    }
                    int i9 = i7 / 2;
                    this.d.set(max, i - i9, max + 3, i9 + i);
                    canvas.drawRect(this.d, paint);
                    f2 = 0.0f;
                    f3 = 0.0f;
                    i3 = 0;
                    max++;
                }
            }
            max++;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.x = i2;
    }

    public void setCurrentState(@NonNull AVController.PlaybackState playbackState) {
        this.z = playbackState;
    }

    public void setDuration(long j) {
        if (j <= 0) {
            kg8.G(3, "AudioWaveView", "setDuration invalid audio duration :" + j);
            return;
        }
        this.p = j;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        xmm.f12190a.getClass();
        int g = (int) xmm.g(xmm.c * j, zt4.f13129a);
        this.q = g;
        int i = ogj.g;
        layoutParams.width = Math.max(g, i);
        setLayoutParams(layoutParams);
        Resources resources = getContext().getResources();
        if (this.u) {
            int dimension = this.q - (i - ((int) resources.getDimension(R$dimen.videoeditor_song_duration_txt_width)));
            this.n = dimension;
            this.o = dimension - this.q;
        } else {
            this.o = this.q + this.n;
        }
        kg8.b("AudioWaveView", 3, "setDuration width:" + layoutParams.width + ",duration:" + j);
    }

    public void setOnWaveScrollListener(b bVar) {
        this.t = bVar;
    }

    public AudioWaveView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AudioWaveView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = 0;
        this.f = 0;
        this.g = 0;
        this.m = 0;
        this.o = 0;
        this.p = 0;
        this.q = 0;
        this.v = 0;
        this.z = AVController.PlaybackState.IDLE;
        this.u = ResourceUtils.e(getContext());
        setOnTouchListener(new c());
        Resources resources = getContext().getResources();
        float dimension = resources.getDimension(R$dimen.videoeditor_song_wave_dash_width);
        this.y = new DashPathEffect(new float[]{dimension, dimension}, 0.0f);
        Paint paint = new Paint();
        this.f15607a = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f15607a.setAntiAlias(false);
        this.f15607a.setColor(ContextCompat.getColor(getContext(), R$color.white_80));
        this.f15607a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        if (!this.u) {
            this.n = -((int) resources.getDimension(R$dimen.videoeditor_song_duration_txt_width));
            c(0.0f);
        }
        this.r = new LinearInterpolator();
        int color = ContextCompat.getColor(getContext(), R$color.white_20);
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.b.setAntiAlias(false);
        this.b.setColor(color);
        this.w = getContext().getResources().getDimensionPixelSize(R$dimen.videoeditor_music_list_wave_max_height);
        this.v = getContext().getResources().getDimensionPixelSize(R$dimen.videoeditor_song_wave_min_height);
    }

    /* loaded from: classes11.dex */
    public interface b {
        void C1(float f, long j);

        default float r1() {
            return 0.0f;
        }

        default void u0(float f) {
        }
    }

    public void setOnRenderWaveListener(a aVar) {
    }
}
