package com.oplus.gallery.business_lib.timeline.draw;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.annotation.ColorInt;
import androidx.core.util.Pools;
import androidx.core.view.ViewCompat;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: TextDrawable.kt */
@SourceDebugExtension({"SMAP\nTextDrawable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextDrawable.kt\ncom/oplus/gallery/business_lib/timeline/draw/TextDrawable\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,425:1\n1#2:426\n*E\n"})
/* loaded from: classes8.dex */
public final class a extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    public final TextPaint f13648a;
    public StaticLayout b;
    public CharSequence c;
    public Layout.Alignment d;
    public final float e;
    public final float f;
    public final TextUtils.TruncateAt g;
    public int h;
    public final int i;
    public ColorStateList j;

    /* compiled from: TextDrawable.kt */
    /* renamed from: com.oplus.gallery.business_lib.timeline.draw.a$a  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0674a {
        public static final Pools.SynchronizedPool<C0674a> k = new Pools.SynchronizedPool<>(3);

        /* renamed from: a  reason: collision with root package name */
        public int f13649a;
        public Typeface d;
        public float h;
        public CharSequence b = "";
        public float c = 15.0f;
        public float e = 1.0f;
        public Layout.Alignment f = Layout.Alignment.ALIGN_NORMAL;
        public float g = 1.0f;
        public TextUtils.TruncateAt i = TextUtils.TruncateAt.END;
        public int j = Integer.MAX_VALUE;

        /* compiled from: TextDrawable.kt */
        /* renamed from: com.oplus.gallery.business_lib.timeline.draw.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0675a {
            public static C0674a a(CharSequence charSequence, int i) {
                Intrinsics.checkNotNullParameter(charSequence, "text");
                C0674a acquire = C0674a.k.acquire();
                if (acquire == null) {
                    acquire = new C0674a();
                }
                acquire.f13649a = i;
                Intrinsics.checkNotNullParameter(charSequence, "<set-?>");
                acquire.b = charSequence;
                acquire.c = 15.0f;
                acquire.d = null;
                acquire.e = 1.0f;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                Intrinsics.checkNotNullParameter(alignment, "<set-?>");
                acquire.f = alignment;
                acquire.g = 1.0f;
                acquire.h = 0.0f;
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                Intrinsics.checkNotNullParameter(truncateAt, "<set-?>");
                acquire.i = truncateAt;
                acquire.j = Integer.MAX_VALUE;
                return acquire;
            }
        }
    }

    public a() {
        this.f13648a = new TextPaint(5);
        this.c = "";
        this.d = Layout.Alignment.ALIGN_NORMAL;
        this.e = 1.0f;
        this.g = TextUtils.TruncateAt.END;
        this.i = Integer.MAX_VALUE;
        ColorStateList valueOf = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        this.j = valueOf;
    }

    public final int a() {
        Paint.FontMetricsInt fontMetricsInt = this.f13648a.getFontMetricsInt();
        return fontMetricsInt.bottom - fontMetricsInt.top;
    }

    public final int b() {
        return RangesKt.coerceAtMost((int) ((float) Math.ceil((double) this.f13648a.measureText(this.c.toString()))), this.h);
    }

    public final void c() {
        int i;
        TextPaint textPaint = this.f13648a;
        int i2 = this.i;
        if (i2 == 1 || (i = this.h) <= 0) {
            CharSequence charSequence = this.c;
            if (charSequence instanceof Spanned) {
                StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, Integer.MAX_VALUE, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                Iterator<Integer> it = RangesKt.until(0, staticLayout.getLineCount()).iterator();
                if (it.hasNext()) {
                    IntIterator intIterator = (IntIterator) it;
                    float lineWidth = staticLayout.getLineWidth(intIterator.nextInt());
                    while (it.hasNext()) {
                        lineWidth = Math.max(lineWidth, staticLayout.getLineWidth(intIterator.nextInt()));
                    }
                    i = (int) lineWidth;
                } else {
                    throw new NoSuchElementException();
                }
            } else {
                i = (int) ((float) Math.ceil((double) Layout.getDesiredWidth(charSequence, textPaint)));
            }
        }
        CharSequence charSequence2 = this.c;
        this.b = StaticLayout.Builder.obtain(charSequence2, 0, charSequence2.length(), textPaint, i).setAlignment(this.d).setLineSpacing(this.f, this.e).setEllipsize(this.g).setEllipsizedWidth(this.h).setMaxLines(i2).setIncludePad(false).build();
        invalidateSelf();
    }

    public final void d(@ColorInt int i) {
        ColorStateList valueOf = ColorStateList.valueOf(i);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        Intrinsics.checkNotNullParameter(valueOf, "colorStateList");
        this.j = valueOf;
        int[] state = getState();
        Intrinsics.checkNotNullExpressionValue(state, "getState(...)");
        int colorForState = this.j.getColorForState(state, ViewCompat.MEASURED_STATE_MASK);
        TextPaint textPaint = this.f13648a;
        if (textPaint.getColor() != colorForState) {
            textPaint.setColor(colorForState);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        TextPaint textPaint = this.f13648a;
        float centerY = ((float) getBounds().centerY()) - ((textPaint.descent() - textPaint.ascent()) / ((float) 2));
        int save = canvas.save();
        canvas.translate((float) getBounds().left, centerY);
        StaticLayout staticLayout = this.b;
        if (staticLayout != null) {
            staticLayout.draw(canvas);
        }
        canvas.restoreToCount(save);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f13648a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.f13648a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        if (this.f13648a.getAlpha() < 255) {
            return -3;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return this.j.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "bounds");
        super.onBoundsChange(rect);
        if (rect.width() != this.h) {
            this.h = rect.width();
            c();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "state");
        int colorForState = this.j.getColorForState(iArr, ViewCompat.MEASURED_STATE_MASK);
        TextPaint textPaint = this.f13648a;
        if (textPaint.getColor() == colorForState) {
            return false;
        }
        textPaint.setColor(colorForState);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        TextPaint textPaint = this.f13648a;
        if (textPaint.getAlpha() != i) {
            textPaint.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        TextPaint textPaint = this.f13648a;
        if (textPaint.getColorFilter() != colorFilter) {
            textPaint.setColorFilter(colorFilter);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public a(C0674a aVar) {
        this();
        Intrinsics.checkNotNullParameter(aVar, "builder");
        TextPaint textPaint = this.f13648a;
        textPaint.setTextSize(aVar.c);
        textPaint.setTypeface(aVar.d);
        textPaint.density = aVar.e;
        this.c = aVar.b;
        this.h = aVar.f13649a;
        Layout.Alignment alignment = aVar.f;
        Intrinsics.checkNotNullParameter(alignment, "align");
        if (this.d != alignment) {
            this.d = alignment;
            c();
        }
        this.f = aVar.h;
        this.e = aVar.g;
        this.g = aVar.i;
        this.i = aVar.j;
        c();
    }
}
