package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import com.meicam.sdk.NvsWaveformDataGenerator;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$drawable;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.WaveformDataCacheManager;
import com.oplus.gallery.videoeditorpage.video.business.track.view.ClipView;
import com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: MusicClipView.java */
/* loaded from: classes11.dex */
public final class zdd extends com.oplus.gallery.videoeditorpage.video.business.track.view.a {
    public static final int D;
    public static final int H;
    public float d;
    public float e;
    public Paint f;
    public Paint g;
    public NvsWaveformDataGenerator h;
    public boolean i = true;
    public long j = 0;
    public float[] k;
    public long l;
    public long m;
    public Rect n;
    public long o;
    public long p;
    public int q;
    public float r;
    public Path s;
    public Paint t;
    public RectF u;
    public Path v;
    public Bitmap w;
    public float x;
    public static final int y = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.dp_14);
    public static final int z = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.dp_1_5);
    public static final int A = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.dp_2_5);
    public static final int B = zt4.f13129a.getColor(R$color.color_DBB9F2);
    public static final int C = zt4.f13129a.getColor(R$color.edit_waveform_color);
    public static final int E = (int) (((float) zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.editor_time_line_filter_clip_text_size)) / zt4.f13129a.getResources().getConfiguration().fontScale);
    public static final int F = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.editor_time_line_filter_clip_text_margin_left_and_right);
    public static final int G = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.videoeditor_song_logo_margin);
    public static final int I = zt4.f13129a.getColor(R$color.text_in_clip_background);
    public static final int J = zt4.f13129a.getColor(R$color.fade_area_background);
    public static final int K = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.editor_time_line_caption_clip_icon_width);
    public static final int L = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.videoeditor_song_wave_logo_padding);
    public static final int M = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.videoeditor_song_wave_corner_radius);

    static {
        int dimensionPixelSize = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.dp_1);
        D = dimensionPixelSize;
        H = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.dp_1_33) + dimensionPixelSize;
    }

    public zdd() {
        Bitmap decodeResource = BitmapFactory.decodeResource(zt4.f13129a.getResources(), R$drawable.ic_music_logo, null);
        this.w = decodeResource;
        this.w = v52.a(decodeResource, K);
    }

    @Override // com.oplus.aiunit.vision.g6a
    public final void a() {
        long j = this.j;
        if (j != 0) {
            NvsWaveformDataGenerator nvsWaveformDataGenerator = this.h;
            if (nvsWaveformDataGenerator != null) {
                nvsWaveformDataGenerator.cancelTask(j);
            }
            this.j = 0;
        }
        NvsWaveformDataGenerator nvsWaveformDataGenerator2 = this.h;
        if (nvsWaveformDataGenerator2 != null) {
            nvsWaveformDataGenerator2.setWaveformDataCallback(null);
            this.h.release();
            this.h = null;
        }
    }

    @Override // com.oplus.aiunit.vision.g6a
    public final void b(ClipViewWrapper clipViewWrapper, String str, long j, long j2) {
        if (!TextUtils.isEmpty(str)) {
            vp1.d("[refreshUi] trimInAdjusted=", j, "MusicClipView", 3);
            if (j >= 0 && j2 >= 0) {
                this.o = j;
                this.p = j2;
                if (this.h == null) {
                    NvsWaveformDataGenerator nvsWaveformDataGenerator = new NvsWaveformDataGenerator();
                    this.h = nvsWaveformDataGenerator;
                    nvsWaveformDataGenerator.setWaveformDataCallback(new a(clipViewWrapper));
                }
                WaveformDataCacheManager.a b = WaveformDataCacheManager.b(str);
                if (b != null) {
                    this.k = b.b;
                    this.l = b.c;
                    this.m = b.d;
                } else {
                    long audioFileSampleCount = this.h.getAudioFileSampleCount(str);
                    if (audioFileSampleCount > 0) {
                        this.m = audioFileSampleCount;
                    } else {
                        return;
                    }
                }
                float[] fArr = this.k;
                if ((fArr == null || fArr.length == 0) && clipViewWrapper != null) {
                    clipViewWrapper.b();
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.g6a
    public final void c(Canvas canvas, ClipViewWrapper clipViewWrapper) {
        float[] fArr;
        int length;
        boolean z2;
        int i;
        float[] fArr2;
        nc3 nc3;
        ArrayList<Long> arrayList;
        mpc mpc;
        int i2;
        NvsWaveformDataGenerator nvsWaveformDataGenerator;
        long j;
        int i3 = C;
        canvas.drawColor(i3);
        nc3 relativeData = clipViewWrapper.getRelativeData();
        if (relativeData.i() > 0) {
            if (this.q == 0) {
                xmm.f12190a.getClass();
                this.q = (int) (((float) canvas.getWidth()) / xmm.d);
            }
            String str = relativeData.g;
            if (this.k == null && this.i && (nvsWaveformDataGenerator = this.h) != null) {
                this.i = false;
                int i4 = this.q;
                long b = (long) (((double) this.m) * (((double) relativeData.b()) / ((double) relativeData.i())));
                if (i4 <= 0) {
                    j = 1;
                } else {
                    j = Math.max((b + ((long) (i4 / 2))) / ((long) i4), 1L);
                }
                this.j = nvsWaveformDataGenerator.generateWaveformData(str, j, 0, 0, 0);
            }
            if (this.l > 0 && (fArr = this.k) != null && (length = fArr.length / 2) != 0) {
                mpc mpc2 = (mpc) relativeData.i;
                ArrayList<Long> y2 = mpc2.y(mpc2.q);
                int width = canvas.getWidth();
                int height = canvas.getHeight();
                Rect rect = this.n;
                if (rect == null) {
                    this.n = new Rect();
                } else {
                    rect.setEmpty();
                }
                if (this.f == null) {
                    Paint paint = new Paint();
                    this.f = paint;
                    paint.setStyle(Paint.Style.FILL);
                    this.f.setAntiAlias(false);
                    this.f.setColor(B);
                    this.f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
                }
                xmm xmm = xmm.f12190a;
                long i5 = relativeData.i();
                Context context = zt4.f13129a;
                xmm.getClass();
                int e = (int) xmm.e(i5, context);
                int height2 = canvas.getHeight();
                int e2 = (int) xmm.e(this.o, zt4.f13129a);
                int e3 = (int) xmm.e(this.p, zt4.f13129a);
                int i6 = e2;
                while (true) {
                    z2 = this.f15828a;
                    if (i6 >= e) {
                        break;
                    }
                    if (i6 % H != 0) {
                        i2 = i3;
                        nc3 = relativeData;
                        mpc = mpc2;
                        arrayList = y2;
                    } else if (i6 > e3) {
                        kg8.b("MusicClipView", 3, cfi.a("[drawWaveform] trimOutPosition= ", e3, " x= ", i6));
                        break;
                    } else {
                        i2 = i3;
                        nc3 = relativeData;
                        mpc = mpc2;
                        arrayList = y2;
                        int i7 = (int) (((long) ((((double) i6) / ((double) e)) * ((double) this.m))) / this.l);
                        if (i7 < length) {
                            int i8 = i6 - e2;
                            if (z2) {
                                i8 = width - i8;
                            }
                            float[] fArr3 = this.k;
                            float f = (float) y;
                            int i9 = i7 * 2;
                            int i10 = (int) ((1.0f - ((fArr3[i9] + 1.0f) / 2.0f)) * f);
                            int i11 = height2 / 2;
                            int i12 = i10 - ((int) ((1.0f - ((fArr3[i9 + 1] + 1.0f) / 2.0f)) * f));
                            int i13 = (height2 - i12) / 2;
                            int i14 = (i12 + height2) / 2;
                            if (i13 == i14) {
                                i13 = i11 - 1;
                                i14 = i11 + 1;
                            }
                            this.n.set(i8, i13, D + i8, i14);
                            canvas.drawRect(this.n, this.f);
                        }
                    }
                    i6++;
                    relativeData = nc3;
                    i3 = i2;
                    mpc2 = mpc;
                    y2 = arrayList;
                }
                Paint paint2 = this.g;
                int i15 = E;
                if (paint2 == null) {
                    Paint paint3 = new Paint();
                    this.g = paint3;
                    paint3.setAntiAlias(true);
                    this.g.setTextSize((float) i15);
                    this.g.setColor(-1);
                }
                if (y2 != null) {
                    Iterator<Long> it = y2.iterator();
                    while (it.hasNext()) {
                        long longValue = it.next().longValue() - this.o;
                        if (longValue >= 0) {
                            xmm xmm2 = xmm.f12190a;
                            Context context2 = zt4.f13129a;
                            xmm2.getClass();
                            long e4 = xmm.e(longValue, context2);
                            long j2 = (long) width;
                            if (e4 <= j2) {
                                if (z2) {
                                    e4 = j2 - e4;
                                }
                                this.g.setColor(i3);
                                float f2 = (float) e4;
                                canvas.drawCircle(f2, ((float) canvas.getHeight()) / 2.0f, (float) A, this.g);
                                this.g.setColor(-1);
                                canvas.drawCircle(f2, ((float) canvas.getHeight()) / 2.0f, (float) z, this.g);
                            }
                        }
                    }
                }
                if (this.u == null) {
                    this.u = new RectF();
                }
                this.u.setEmpty();
                if (this.v == null) {
                    this.v = new Path();
                }
                this.v.reset();
                if (this.t == null) {
                    Paint paint4 = new Paint();
                    this.t = paint4;
                    paint4.setColor(J);
                    this.t.setStyle(Paint.Style.FILL);
                    this.t.setStrokeWidth(2.0f);
                    this.t.setAntiAlias(true);
                    this.t.setDither(true);
                }
                long j3 = mpc2.f;
                long j4 = mpc2.g;
                xmm xmm3 = xmm.f12190a;
                Context context3 = zt4.f13129a;
                xmm3.getClass();
                long e5 = xmm.e(j3 * 2, context3);
                long e6 = xmm.e(j4 * 2, zt4.f13129a);
                if (z2) {
                    e5 = e6;
                    e6 = e5;
                }
                float f3 = (float) e5;
                float f4 = (float) height;
                this.u.set(0.0f, 0.0f, f3, f4);
                this.v.arcTo(this.u, 180.0f, 90.0f);
                float f5 = (float) (((long) width) - e6);
                this.v.lineTo(f5, 0.0f);
                this.u.setEmpty();
                this.u.set(f5, 0.0f, (float) width, f4);
                this.v.arcTo(this.u, 270.0f, 90.0f);
                this.v.arcTo(this.u, 0.0f, 90.0f);
                this.v.lineTo(f3, f4);
                this.u.setEmpty();
                this.u.set(0.0f, 0.0f, f3, f4);
                this.v.arcTo(this.u, 90.0f, 90.0f);
                this.v.close();
                this.v.setFillType(Path.FillType.INVERSE_WINDING);
                canvas.drawPath(this.v, this.t);
                String str2 = relativeData.l;
                if (str2 != null) {
                    int i16 = L;
                    int i17 = K;
                    int i18 = i16 + i17;
                    if (Float.compare(this.d, 0.0f) == 0) {
                        Paint.FontMetrics fontMetrics = this.g.getFontMetrics();
                        float f6 = fontMetrics.descent;
                        float f7 = fontMetrics.ascent;
                        this.d = f6 - f7;
                        this.e = Math.abs(f7);
                    }
                    this.g.setTextSize((float) i15);
                    this.r = this.g.measureText(str2);
                    float f8 = this.d;
                    int i19 = G;
                    this.x = f8 + ((float) (i19 << 1));
                    if (this.s == null) {
                        this.s = new Path();
                    }
                    this.g.setColor(I);
                    this.s.reset();
                    int width2 = canvas.getWidth();
                    if (z2) {
                        i = width2;
                    } else {
                        i = 0;
                    }
                    float f9 = ((float) i18) + this.r;
                    int i20 = F;
                    int round = Math.round(f9 + ((float) (i20 << 1)));
                    if (z2) {
                        round = width2 - round;
                    }
                    int i21 = M;
                    if (z2) {
                        float f10 = (float) ClipView.g;
                        float f11 = (float) i21;
                        fArr2 = new float[]{0.0f, 0.0f, f10, f10, 0.0f, 0.0f, f11, f11};
                    } else {
                        float f12 = (float) ClipView.g;
                        float f13 = (float) i21;
                        fArr2 = new float[]{f12, f12, 0.0f, 0.0f, f13, f13, 0.0f, 0.0f};
                    }
                    this.s.addRoundRect((float) i, 0.0f, (float) round, this.x, fArr2, Path.Direction.CW);
                    canvas.drawPath(this.s, this.g);
                    this.g.setColor(-1);
                    int width3 = canvas.getWidth();
                    Bitmap bitmap = this.w;
                    if (bitmap != null) {
                        float f14 = (float) (i19 * 2);
                        if (z2) {
                            i16 = width3 - i18;
                        }
                        canvas.drawBitmap(bitmap, (float) i16, f14, this.g);
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        this.g.setTextSize((float) i17);
                        float f15 = this.e + ((float) i19);
                        int i22 = i20 + i18;
                        float measureText = this.g.measureText(str2);
                        if (z2) {
                            i22 = Math.round(((float) (width3 - i22)) - measureText);
                        }
                        canvas.drawText(str2, (float) i22, f15, this.g);
                    }
                }
            }
        }
    }

    /* compiled from: MusicClipView.java */
    /* loaded from: classes11.dex */
    public class a implements NvsWaveformDataGenerator.WaveformDataCallback {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ClipViewWrapper f12954a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(ClipViewWrapper clipViewWrapper) {
            this.f12954a = clipViewWrapper;
        }

        @Override // com.meicam.sdk.NvsWaveformDataGenerator.WaveformDataCallback
        public final void onWaveformDataReady(long j, String str, long j2, long j3, byte[] bArr, byte[] bArr2) {
            float[] c = WaveformDataCacheManager.c("MusicClipView", str, j2, j3, bArr);
            zdd zdd = zdd.this;
            zdd.k = c;
            zdd.l = j3;
            zdd.j = 0;
            ClipViewWrapper clipViewWrapper = this.f12954a;
            if (clipViewWrapper != null) {
                clipViewWrapper.b();
            }
        }

        @Override // com.meicam.sdk.NvsWaveformDataGenerator.WaveformDataCallback
        public final void onWaveformDataGenerationFailed(long j, String str, long j2) {
        }
    }
}
