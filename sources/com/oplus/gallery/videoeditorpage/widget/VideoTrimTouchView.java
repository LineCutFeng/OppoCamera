package com.oplus.gallery.videoeditorpage.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$drawable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoTrimTouchView.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0017B'\b\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\t\u001a\u00020\u00068BX\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068BX\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0011\u0010\u000f\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/widget/VideoTrimTouchView;", "Landroid/view/View;", "Lcom/oplus/gallery/videoeditorpage/widget/VideoTrimTouchView$a;", "listener", "", "setTrimPositionChangeListener", "", "getLeftBorderPosPercent", "()F", "leftBorderPosPercent", "getRightBorderPosPercent", "rightBorderPosPercent", "", "getTrimSpaceMargin", "()I", "trimSpaceMargin", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", com.baidu.mapauto.auth.net.a.b, "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class VideoTrimTouchView extends View {
    public final int A;
    public final RectF B;
    public final RectF C;
    public final int D;
    public final NinePatch E;
    public final NinePatch F;
    public final Bitmap G;
    public final int H;
    public int O;
    public a P;
    public long Q;

    /* renamed from: a  reason: collision with root package name */
    public final Paint f15905a;
    public final Paint b;
    public final Paint c;
    public final int d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public int k;
    public final int l;
    public boolean m;
    public boolean n;
    public boolean o;
    public int p;
    public final int q;
    public final int r;
    public final int s;
    public int t;
    public final int u;
    public final int v;
    public String w;
    public final int x;
    public final int y;
    public final int z;

    /* compiled from: VideoTrimTouchView.kt */
    /* loaded from: classes11.dex */
    public interface a {
        void a(float f);

        void b(float f);

        void c(float f);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VideoTrimTouchView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final float getLeftBorderPosPercent() {
        int i = this.p;
        if (i != 0) {
            return this.g / ((float) i);
        }
        return -1.0f;
    }

    private final float getRightBorderPosPercent() {
        int i = this.p;
        if (i != 0) {
            return (this.h - ((float) (this.H * 2))) / ((float) i);
        }
        return -1.0f;
    }

    public final float a() {
        float leftBorderPosPercent = getLeftBorderPosPercent();
        getRightBorderPosPercent();
        return leftBorderPosPercent;
    }

    public final long b(long j) {
        return j + ((long) Math.floor((double) ((((float) this.Q) * getLeftBorderPosPercent()) + 0.5f)));
    }

    public final long c(long j) {
        return j + ((long) Math.floor((double) ((((float) this.Q) * getRightBorderPosPercent()) + 0.5f)));
    }

    public final void d(String str) {
        if (str != null) {
            if (str.length() != this.w.length()) {
                float f = (((float) this.t) / 2.0f) + this.B.left + ((float) this.r);
                this.t = (int) (this.c.measureText(str) + ((float) (this.x * 2)));
                e(f);
            }
            this.w = str;
        }
    }

    public final void e(float f) {
        RectF rectF = this.B;
        int i = this.t;
        float f2 = (f - (((float) i) / 2.0f)) - ((float) this.r);
        rectF.left = f2;
        rectF.right = ((float) i) + f2;
        RectF rectF2 = this.C;
        rectF2.left = (rectF.width() / ((float) 2)) + f2;
        rectF2.right = rectF2.left + ((float) this.u);
    }

    public final int getTrimSpaceMargin() {
        return this.H + this.d;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int i = (this.g > 0.0f ? 1 : (this.g == 0.0f ? 0 : -1));
        Paint paint = this.f15905a;
        int i2 = this.z;
        Bitmap bitmap = this.G;
        int i3 = this.d;
        int i4 = this.q;
        if (i >= 0) {
            float f = (float) i2;
            canvas.drawRect(new RectF(0.0f, (((float) (bitmap.getHeight() - i4)) / 2.0f) + f, this.g + ((float) i3) + ((float) 12), (((float) (bitmap.getHeight() - i4)) / 2.0f) + f + ((float) i4)), paint);
        }
        if (this.h <= ((float) this.O)) {
            float f2 = (float) i2;
            canvas.drawRect(new RectF((this.h + ((float) i3)) - ((float) 12), (((float) (bitmap.getHeight() - i4)) / 2.0f) + f2, (float) ((i3 * 2) + this.O), (((float) (bitmap.getHeight() - i4)) / 2.0f) + f2 + ((float) i4)), paint);
        }
        float f3 = (float) i3;
        float f4 = (float) i2;
        int height = bitmap.getHeight();
        int i5 = this.D;
        RectF rectF = new RectF(this.g + f3, (((float) (height - i5)) / 2.0f) + f4, this.h + f3, (((float) (bitmap.getHeight() - i5)) / 2.0f) + f4 + ((float) i5));
        if (this.o) {
            this.F.draw(canvas, rectF);
        } else {
            this.E.draw(canvas, rectF);
        }
        if (this.n) {
            RectF rectF2 = this.B;
            float f5 = (float) this.A;
            Paint paint2 = this.b;
            canvas.drawRoundRect(rectF2, f5, f5, paint2);
            canvas.drawRect(this.C, paint2);
            canvas.drawText(this.w, rectF2.left + ((float) this.x), (rectF2.top + ((float) this.s)) - ((float) this.y), this.c);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x001e, code lost:
        if (r0 != 3) goto L_0x01d7;
     */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x01dc A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x01cf  */
    @Override // android.view.View
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r13) {
        /*
        // Method dump skipped, instructions count: 477
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.widget.VideoTrimTouchView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setTrimPositionChangeListener(a aVar) {
        this.P = aVar;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VideoTrimTouchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ VideoTrimTouchView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VideoTrimTouchView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.f15905a = paint;
        Paint paint2 = new Paint();
        this.b = paint2;
        Paint paint3 = new Paint();
        this.c = paint3;
        this.m = true;
        this.w = "";
        this.B = new RectF();
        this.C = new RectF();
        this.l = getResources().getDimensionPixelSize(R$dimen.videoeditor_trim_auto_move_gap);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.videoeditor_trim_time_view_height);
        this.s = dimensionPixelSize;
        this.t = getResources().getDimensionPixelSize(R$dimen.videoeditor_trim_time_view_width);
        this.r = getResources().getDimensionPixelSize(R$dimen.videoeditor_trim_time_offset);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.videoeditor_trim_time_rectangle_width);
        this.u = dimensionPixelSize2;
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(R$dimen.videoeditor_trim_time_rectangle_height);
        int dimensionPixelSize4 = getResources().getDimensionPixelSize(R$dimen.videoeditor_trim_time_view_bottom_padding);
        this.v = dimensionPixelSize4;
        this.z = dimensionPixelSize4 + dimensionPixelSize;
        this.A = getResources().getDimensionPixelSize(R$dimen.videoeditor_trim_time_radius);
        this.x = getResources().getDimensionPixelSize(R$dimen.videoeditor_trim_time_text_width_padding);
        this.y = getResources().getDimensionPixelSize(R$dimen.videoeditor_trim_time_text_height_padding);
        float f = (float) dimensionPixelSize;
        this.B = new RectF(0.0f, 0.0f, (float) this.t, f);
        this.C = new RectF(0.0f, f, (float) dimensionPixelSize2, (float) (dimensionPixelSize + dimensionPixelSize3));
        paint2.setColor(getResources().getColor(R$color.videoeditor_trim_time_background, null));
        paint2.setAntiAlias(true);
        paint3.setColor(getResources().getColor(R$color.videoeditor_trim_time_hint_textcolor, null));
        paint3.setTextSize((float) getResources().getDimensionPixelSize(R$dimen.videoeditor_video_editor_suitable_text_size));
        paint3.setAntiAlias(true);
        paint3.setTextAlign(Paint.Align.LEFT);
        this.D = getResources().getDimensionPixelSize(R$dimen.videoeditor_trim_frame_view_height);
        paint.setColor(context.getColor(com.oplus.gallery.basebiz.R$color.videoeditor_video_editor_background_color_edit));
        paint.setAntiAlias(true);
        paint.setAlpha(180);
        Bitmap decodeResource = BitmapFactory.decodeResource(getResources(), R$drawable.videoeditor_editor_trim_normal);
        Bitmap decodeResource2 = BitmapFactory.decodeResource(getResources(), R$drawable.videoeditor_editor_trim_press);
        this.E = new NinePatch(decodeResource, decodeResource.getNinePatchChunk(), null);
        this.F = new NinePatch(decodeResource2, decodeResource2.getNinePatchChunk(), null);
        Bitmap decodeResource3 = BitmapFactory.decodeResource(getResources(), R$drawable.videoeditor_trim_play_pos);
        Intrinsics.checkNotNullExpressionValue(decodeResource3, "decodeResource(...)");
        this.G = decodeResource3;
        this.H = getResources().getDimensionPixelSize(R$dimen.videoeditor_trim_window_width);
        this.q = getResources().getDimensionPixelSize(R$dimen.videoeditor_trim_thumbnail_height);
        this.d = context.getResources().getDimensionPixelSize(R$dimen.videoeditor_trim_to_padding_of_border);
    }
}
