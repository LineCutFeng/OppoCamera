package com.oplus.gallery.videoeditorpage.widget.ringtone;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.HandlerThread;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.oplus.aiunit.vision.d3c;
import com.oplus.aiunit.vision.kk;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$drawable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class GalleryVideoTrimTouchView extends View {
    public RectF P;
    public RectF Q;
    public NinePatch S;
    public NinePatch T;
    public Bitmap U;
    public Rect V;
    public b W;
    public GestureDetector b0;
    public float c0;
    public float d0;
    public int e0;
    public float f;
    public float g;
    public float h;
    public int q;
    public float r;
    public float t;
    public int u;

    /* renamed from: a  reason: collision with root package name */
    public final Paint f15917a = new Paint();
    public final Paint b = new Paint();
    public final Paint c = new Paint();
    public final Paint d = new Paint();
    public int e = 0;
    public float i = 0.0f;
    public float j = 0.0f;
    public float k = -1.0f;
    public float l = 0.0f;
    public int m = 0;
    public boolean n = true;
    public boolean o = false;
    public int p = 0;
    public long s = 0;
    public boolean v = false;
    public int w = 0;
    public int x = 0;
    public int y = 0;
    public int z = 0;
    public int A = 0;
    public int B = 0;
    public int C = 0;
    public int D = 0;
    public String E = "";
    public int F = 0;
    public int G = 0;
    public int H = 0;
    public int O = 0;
    public int R = 0;
    public boolean a0 = false;
    public final a f0 = new a();

    /* loaded from: classes11.dex */
    public interface b {
        void a(float f);

        void b(float f);

        void c(float f);

        void d();

        void e();

        void f();
    }

    public GalleryVideoTrimTouchView(Context context) {
        super(context);
        e();
    }

    private float getWidthWithoutDefaultGap() {
        return ((float) this.p) - this.d0;
    }

    public final void a(boolean z) {
        if (!this.o && z) {
            Context context = getContext();
            VibratorUtils.EffectType effectType = VibratorUtils.EffectType.VIBRATE_TYPE_WEAK;
            HandlerThread handlerThread = VibratorUtils.b;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(effectType, "type");
            VibratorUtils.d(context, effectType, false);
        }
        this.o = z;
    }

    public boolean b() {
        if (this.m > 0) {
            return true;
        }
        return false;
    }

    public void c(float f) {
        boolean z;
        if (!this.n || f < this.i || f > this.j) {
            z = false;
        } else {
            this.m = 3;
            z = true;
        }
        float f2 = this.i;
        float f3 = this.f;
        if (f >= f2 - (f3 * 2.0f) && f <= (f3 * 2.0f) + f2) {
            if (!z) {
                this.m = 1;
                this.n = false;
            } else if (f <= f2 + f3) {
                this.m = 1;
                this.n = false;
                return;
            } else {
                this.m = 3;
            }
        }
        float f4 = this.j;
        if (f >= f4 - (f3 * 2.0f) && f <= (2.0f * f3) + f4) {
            if (!z) {
                this.m = 2;
                this.n = false;
            } else if (f < f4 - f3) {
                this.m = 3;
            } else {
                this.m = 2;
                this.n = false;
            }
        }
    }

    public int d(boolean z) {
        return this.e;
    }

    public final void e() {
        this.b0 = new GestureDetector(getContext(), this.f0);
        this.u = getResources().getDimensionPixelSize(R$dimen.videoeditor_trim_auto_move_gap);
        this.z = getResources().getDimensionPixelSize(R$dimen.videoeditor_trim_time_view_height);
        this.A = getResources().getDimensionPixelSize(R$dimen.videoeditor_trim_time_view_width);
        this.x = getResources().getDimensionPixelSize(R$dimen.videoeditor_trim_time_offset);
        this.y = getResources().getDimensionPixelSize(R$dimen.videoeditor_trim_time_line_offset);
        this.C = getResources().getDimensionPixelSize(R$dimen.videoeditor_trim_time_rectangle_width);
        this.B = getResources().getDimensionPixelSize(R$dimen.videoeditor_trim_time_rectangle_height);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.videoeditor_trim_time_view_bottom_padding);
        this.D = dimensionPixelSize;
        this.H = this.z + dimensionPixelSize;
        this.O = getResources().getDimensionPixelSize(R$dimen.videoeditor_trim_time_radius);
        this.F = getResources().getDimensionPixelSize(R$dimen.videoeditor_trim_time_text_width_padding);
        this.G = getResources().getDimensionPixelSize(R$dimen.videoeditor_trim_time_text_height_padding);
        this.e0 = getResources().getDimensionPixelSize(R$dimen.videoeditor_trim_time_rectangle_gap);
        this.P = new RectF(0.0f, 0.0f, (float) this.A, (float) this.z);
        int i = this.z;
        this.Q = new RectF(0.0f, (float) i, (float) this.C, (float) (i + this.B));
        int color = getResources().getColor(R$color.videoeditor_trim_time_background, null);
        Paint paint = this.b;
        paint.setColor(color);
        paint.setAntiAlias(true);
        int color2 = getResources().getColor(R$color.videoeditor_trim_time_hint_textcolor, null);
        Paint paint2 = this.c;
        paint2.setColor(color2);
        paint2.setTextSize((float) getResources().getDimensionPixelSize(R$dimen.videoeditor_video_editor_suitable_text_size));
        paint2.setAntiAlias(true);
        paint2.setTextAlign(Paint.Align.LEFT);
        this.R = getResources().getDimensionPixelSize(R$dimen.dp_46);
        int color3 = getContext().getColor(com.oplus.gallery.basebiz.R$color.videoeditor_video_editor_background_color_edit);
        Paint paint3 = this.f15917a;
        paint3.setColor(color3);
        paint3.setAntiAlias(true);
        paint3.setAlpha(180);
        Bitmap decodeResource = BitmapFactory.decodeResource(getResources(), R$drawable.videoeditor_editor_trim_normal);
        Bitmap decodeResource2 = BitmapFactory.decodeResource(getResources(), R$drawable.videoeditor_editor_trim_press);
        this.S = new NinePatch(decodeResource, decodeResource.getNinePatchChunk(), null);
        this.T = new NinePatch(decodeResource2, decodeResource2.getNinePatchChunk(), null);
        this.U = BitmapFactory.decodeResource(getResources(), R$drawable.videoeditor_trim_play_pos);
        this.V = new Rect(0, 0, this.U.getWidth(), this.U.getHeight());
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.videoeditor_trim_window_width);
        this.q = dimensionPixelSize2;
        Resources resources = getResources();
        int i2 = R$dimen.videoeditor_trim_pos_with_window_offset;
        this.f = (float) (resources.getDimensionPixelSize(i2) + dimensionPixelSize2);
        int i3 = this.q;
        this.d0 = (float) (getResources().getDimensionPixelSize(R$dimen.videoeditor_trim_pos_with_window_min_gap) + ((getResources().getDimensionPixelSize(i2) + i3) * 2));
        this.w = getResources().getDimensionPixelSize(R$dimen.videoeditor_trim_thumbnail_height);
        this.e = getContext().getResources().getDimensionPixelSize(R$dimen.videoeditor_trim_to_padding_of_border);
    }

    public boolean f() {
        if (this.i <= 0.0f) {
            float f = this.j;
            if ((f == 0.0f || f >= ((float) this.p)) && !this.o) {
                return false;
            }
        }
        return true;
    }

    public boolean g() {
        return true;
    }

    public float getCurrentPlayPos() {
        return this.k;
    }

    public float getLeftBorderPosPercent() {
        if (this.p != 0) {
            return this.i / getMaxTrimContentWidth();
        }
        return -1.0f;
    }

    public float getMaxTrimContentWidth() {
        return ((float) this.p) - this.r;
    }

    public int getPlayPositionGap() {
        return 0;
    }

    public int getRightBorderLimit() {
        return this.p;
    }

    public float getRightBorderPosPercent() {
        if (this.p != 0) {
            return (this.j - this.r) / getMaxTrimContentWidth();
        }
        return -1.0f;
    }

    public int getTrimWindowWidth() {
        return this.q + this.e;
    }

    public final void h(String str) {
        if (!(str == null || this.E == null || str.length() == this.E.length())) {
            float f = this.P.left + ((float) this.x) + ((float) (this.A / 2));
            this.A = (int) (this.c.measureText(str) + ((float) (this.F * 2)));
            i(f);
        }
        this.E = str;
    }

    public final void i(float f) {
        RectF rectF = this.P;
        int i = this.A;
        float f2 = (f - ((float) (i / 2))) - ((float) this.x);
        rectF.left = f2;
        rectF.right = ((float) i) + f2;
        this.Q.left = (rectF.width() / 2.0f) + f2 + ((float) this.y);
        RectF rectF2 = this.Q;
        rectF2.right = rectF2.left + ((float) this.C);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = (this.i > 0.0f ? 1 : (this.i == 0.0f ? 0 : -1));
        Paint paint = this.f15917a;
        if (i >= 0) {
            int i2 = this.H;
            int i3 = this.H;
            int height = this.U.getHeight();
            int i4 = this.w;
            canvas.drawRect(new RectF((float) d(true), (float) kk.b(this.U.getHeight(), this.w, 2, i2), this.i + ((float) this.e) + 12.0f, (float) (((height - i4) / 2) + i3 + i4)), paint);
        }
        if (this.j <= ((float) getRightBorderLimit())) {
            int i5 = this.H;
            float d = (float) (d(false) + getRightBorderLimit());
            int i6 = this.H;
            int height2 = this.U.getHeight();
            int i7 = this.w;
            canvas.drawRect(new RectF((this.j + ((float) this.e)) - 12.0f, (float) kk.b(this.U.getHeight(), this.w, 2, i5), d, (float) (((height2 - i7) / 2) + i6 + i7)), paint);
        }
        float f = this.i + ((float) this.e);
        int i8 = this.H;
        float f2 = this.j + ((float) this.e);
        int i9 = this.H;
        int height3 = this.U.getHeight();
        int i10 = this.R;
        RectF rectF = new RectF(f, (float) kk.b(this.U.getHeight(), this.R, 2, i8), f2, (float) (((height3 - i10) / 2) + i9 + i10));
        if (f()) {
            this.T.draw(canvas, rectF);
        } else {
            this.S.draw(canvas, rectF);
        }
        if (this.v) {
            RectF rectF2 = this.P;
            float f3 = (float) this.O;
            Paint paint2 = this.b;
            canvas.drawRoundRect(rectF2, f3, f3, paint2);
            canvas.drawRect(this.Q, paint2);
            String str = this.E;
            RectF rectF3 = this.P;
            canvas.drawText(str, rectF3.left + ((float) this.F), (rectF3.top + ((float) this.z)) - ((float) this.G), this.c);
        }
        if (this.n) {
            canvas.drawBitmap(this.U, this.V, new RectF((this.k - ((float) (this.U.getWidth() / 2))) + ((float) this.e) + ((float) getPlayPositionGap()), (float) (this.H + this.e0), this.k + ((float) (this.U.getWidth() / 2)) + ((float) this.e) + ((float) getPlayPositionGap()), (float) ((this.V.height() + this.H) - this.e0)), this.d);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0025, code lost:
        if (r2 != 3) goto L_0x03c4;
     */
    @Override // android.view.View
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        /*
        // Method dump skipped, instructions count: 969
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.widget.ringtone.GalleryVideoTrimTouchView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setShowPlayPosition(boolean z) {
        this.n = z;
        postInvalidate();
    }

    public void setTrimPositionChangeListener(b bVar) {
        this.W = bVar;
    }

    public GalleryVideoTrimTouchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        e();
    }

    /* loaded from: classes11.dex */
    public class a implements GestureDetector.OnGestureListener {
        public a() {
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
            boolean z;
            StringBuilder sb = new StringBuilder("onLongPress() mCurrentTouchIndex = ");
            GalleryVideoTrimTouchView galleryVideoTrimTouchView = GalleryVideoTrimTouchView.this;
            d3c.a(sb, galleryVideoTrimTouchView.m, "GalleryVideoTrimTouchView", null);
            if (galleryVideoTrimTouchView.W != null) {
                if (galleryVideoTrimTouchView.m == 3 && !galleryVideoTrimTouchView.a0) {
                    float x = motionEvent.getX();
                    float f = galleryVideoTrimTouchView.k;
                    float f2 = galleryVideoTrimTouchView.f * 2.0f;
                    if (x < f - f2 || x > f2 + f) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        galleryVideoTrimTouchView.c0 = galleryVideoTrimTouchView.l;
                        galleryVideoTrimTouchView.W.f();
                        galleryVideoTrimTouchView.a0 = true;
                        galleryVideoTrimTouchView.postInvalidate();
                        galleryVideoTrimTouchView.c0 *= 0.96f;
                    }
                }
                int i = galleryVideoTrimTouchView.m;
                if (i == 1 && !galleryVideoTrimTouchView.a0) {
                    float leftBorderPosPercent = galleryVideoTrimTouchView.getLeftBorderPosPercent();
                    galleryVideoTrimTouchView.c0 = leftBorderPosPercent;
                    galleryVideoTrimTouchView.l = leftBorderPosPercent;
                    galleryVideoTrimTouchView.W.f();
                    galleryVideoTrimTouchView.a0 = true;
                    galleryVideoTrimTouchView.postInvalidate();
                } else if (i == 2 && !galleryVideoTrimTouchView.a0) {
                    float rightBorderPosPercent = galleryVideoTrimTouchView.getRightBorderPosPercent();
                    galleryVideoTrimTouchView.c0 = rightBorderPosPercent;
                    galleryVideoTrimTouchView.l = rightBorderPosPercent;
                    galleryVideoTrimTouchView.W.f();
                    galleryVideoTrimTouchView.a0 = true;
                    galleryVideoTrimTouchView.postInvalidate();
                }
                galleryVideoTrimTouchView.c0 *= 0.96f;
            }
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final void onShowPress(MotionEvent motionEvent) {
        }
    }

    public GalleryVideoTrimTouchView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        e();
    }
}
