package com.oplus.gallery.videoeditorpage.video.business.exportolive;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.oplus.aiunit.vision.jl2;
import com.oplus.gallery.videoeditorpage.R$dimen;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: VideoOliveCoverView.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002R$\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t8F@FX\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/exportolive/VideoOliveCoverView;", "Landroid/view/View;", "", "getSelectBoxHeight", "", "getCurrentTime", "boxCount", "", "setSelectBoxWidth", "", "value", "getShowTrimTime", "()Z", "setShowTrimTime", "(Z)V", "showTrimTime", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nVideoOliveCoverView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoOliveCoverView.kt\ncom/oplus/gallery/videoeditorpage/video/business/exportolive/VideoOliveCoverView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,471:1\n1#2:472\n*E\n"})
/* loaded from: classes11.dex */
public final class VideoOliveCoverView extends View {
    public static final /* synthetic */ int Q = 0;
    public long A;
    public ValueAnimator B;
    public int C;
    public final Paint D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int O;
    public int P;

    /* renamed from: a  reason: collision with root package name */
    public int f15740a;
    public float b;
    public int c;
    public int d;
    public int e;
    public Bitmap f;
    public Rect g;
    public final Paint h;
    public final Paint i;
    public int j;
    public int k;
    public int l;
    public int m;
    public RectF n;
    public final Paint o;
    public boolean p;
    public String q;
    public long r;
    public int s;
    public int t;
    public RectF u;
    public int v;
    public int w;
    public Bitmap x;
    public Rect y;
    public final Paint z;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VideoOliveCoverView(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a(long j, long j2, boolean z, int i) {
        if (j2 <= 3000) {
            int i2 = this.e;
            this.G = -(i + i2);
            this.H = (i2 / 2) + (this.d - i) + i2;
        } else if (j < 1500) {
            int i3 = this.d;
            int i4 = (int) ((((float) i3) / 3.0f) * (((float) j) / 1000.0f));
            int i5 = this.e;
            this.G = -(i4 + i5);
            this.H = (i3 - i4) + i5;
        } else if (1500 + j > j2) {
            int i6 = this.d;
            int i7 = (int) ((((float) i6) / 3.0f) * (((float) (j2 - j)) / 1000.0f));
            int i8 = this.e;
            this.G = -((i6 - i7) + i8);
            this.H = i7 + i8;
        } else {
            int i9 = this.d;
            int i10 = this.e;
            this.G = -((i9 / 2) + i10);
            this.H = (i9 / 2) + i10;
        }
        if (z) {
            invalidate();
        }
    }

    public final long getCurrentTime() {
        return this.A;
    }

    public final int getSelectBoxHeight() {
        return this.f15740a;
    }

    public final boolean getShowTrimTime() {
        return this.p;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.B;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Bitmap bitmap = this.x;
        if (bitmap != null) {
            bitmap.recycle();
        }
        Bitmap bitmap2 = this.f;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Integer num;
        int i;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int i2 = 0;
        if (this.p) {
            Paint paint = this.z;
            paint.setAlpha(this.C);
            Bitmap bitmap = this.x;
            if (bitmap != null) {
                num = Integer.valueOf(bitmap.getWidth());
            } else {
                num = null;
            }
            int i3 = this.c;
            if (num != null) {
                i = num.intValue();
            } else {
                i = 0;
            }
            float f = ((float) (i3 - i)) / 2.0f;
            float f2 = (float) this.v;
            if (num != null) {
                i2 = num.intValue();
            }
            RectF rectF = new RectF(f, f2, ((float) i2) + f, (float) (this.v + this.w));
            Bitmap bitmap2 = this.x;
            if (bitmap2 != null) {
                canvas.drawBitmap(bitmap2, this.y, rectF, paint);
                return;
            }
            return;
        }
        Paint paint2 = this.D;
        paint2.setAlpha(this.C);
        canvas.drawCircle((float) (this.c / 2), (float) this.F, (float) this.E, paint2);
        Paint paint3 = this.i;
        paint3.setAlpha(RangesKt.coerceIn(this.j, 0, 100));
        int i4 = this.c / 2;
        int i5 = this.O * 3;
        int i6 = this.G + i4 + i5;
        int i7 = (i4 + this.H) - i5;
        Resources resources = getResources();
        int i8 = R$dimen.video_edit_olive_trim_margin_top;
        int dimensionPixelSize = resources.getDimensionPixelSize(i8) + ((int) this.b);
        int selectBoxHeight = (((int) this.b) * 2) + getSelectBoxHeight() + dimensionPixelSize;
        canvas.drawRect(new Rect(0, dimensionPixelSize, i6, selectBoxHeight), paint3);
        canvas.drawRect(new Rect(i7, dimensionPixelSize, this.c, selectBoxHeight), paint3);
        Paint paint4 = this.h;
        paint4.setAlpha(this.C);
        int i9 = this.c / 2;
        int i10 = this.O * 2;
        int i11 = this.G + i9 + i10;
        int i12 = (i9 + this.H) - i10;
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(i8) + this.P;
        Rect rect = new Rect(i11, dimensionPixelSize2, i12, (((int) this.b) * 2) + getSelectBoxHeight() + dimensionPixelSize2 + this.O);
        Bitmap bitmap3 = this.f;
        if (bitmap3 != null) {
            canvas.drawBitmap(bitmap3, this.g, rect, paint4);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.c = View.MeasureSpec.getSize(i);
        super.onMeasure(i, i2);
    }

    public final void setSelectBoxWidth(int i) {
        this.d = this.f15740a * i;
        invalidate();
    }

    public final void setShowTrimTime(boolean z) {
        this.p = z;
        ValueAnimator valueAnimator = this.B;
        if (valueAnimator != null) {
            if (!valueAnimator.isRunning()) {
                valueAnimator = null;
            }
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
        ofInt.setDuration(300L);
        ofInt.addUpdateListener(new jl2(this, 4));
        ofInt.start();
        this.B = ofInt;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VideoOliveCoverView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VideoOliveCoverView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public VideoOliveCoverView(android.content.Context r11, android.util.AttributeSet r12, int r13, int r14) {
        /*
        // Method dump skipped, instructions count: 508
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.exportolive.VideoOliveCoverView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
