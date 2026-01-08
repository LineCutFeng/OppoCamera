package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import androidx.core.view.ViewCompat;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* compiled from: TextDrawable.kt */
@SuppressLint({"RestrictedApi"})
@SourceDebugExtension({"SMAP\nTextDrawable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextDrawable.kt\ncom/oplus/gallery/standard_lib/graphics/drawable/TextDrawable\n+ 2 Delegates.kt\nkotlin/properties/Delegates\n*L\n1#1,82:1\n33#2,3:83\n33#2,3:86\n*S KotlinDebug\n*F\n+ 1 TextDrawable.kt\ncom/oplus/gallery/standard_lib/graphics/drawable/TextDrawable\n*L\n43#1:83,3\n48#1:86,3\n*E\n"})
/* loaded from: classes10.dex */
public final class rvl extends Drawable {
    public static final /* synthetic */ KProperty<Object>[] c = {it1.a(rvl.class, "textSize", "getTextSize()F", 0), it1.a(rvl.class, "textColor", "getTextColor()I", 0)};

    /* renamed from: a  reason: collision with root package name */
    public final TextPaint f9653a;
    public final String b;

    /* compiled from: Delegates.kt */
    @SourceDebugExtension({"SMAP\nDelegates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delegates.kt\nkotlin/properties/Delegates$observable$1\n+ 2 TextDrawable.kt\ncom/oplus/gallery/standard_lib/graphics/drawable/TextDrawable\n*L\n1#1,73:1\n44#2,3:74\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends ObservableProperty<Float> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ rvl f9654a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Float f, rvl rvl) {
            super(f);
            this.f9654a = rvl;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, Float f, Float f2) {
            Intrinsics.checkNotNullParameter(kProperty, "property");
            float floatValue = f2.floatValue();
            f.floatValue();
            rvl rvl = this.f9654a;
            rvl.f9653a.setTextSize(floatValue);
            rvl.invalidateSelf();
        }
    }

    /* compiled from: Delegates.kt */
    @SourceDebugExtension({"SMAP\nDelegates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delegates.kt\nkotlin/properties/Delegates$observable$1\n+ 2 TextDrawable.kt\ncom/oplus/gallery/standard_lib/graphics/drawable/TextDrawable\n*L\n1#1,73:1\n49#2,3:74\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b extends ObservableProperty<Integer> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ rvl f9655a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Integer num, rvl rvl) {
            super(num);
            this.f9655a = rvl;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, Integer num, Integer num2) {
            Intrinsics.checkNotNullParameter(kProperty, "property");
            int intValue = num2.intValue();
            num.intValue();
            rvl rvl = this.f9655a;
            rvl.f9653a.setColor(intValue);
            rvl.invalidateSelf();
        }
    }

    public rvl() {
        this("", 36.0f, ViewCompat.MEASURED_STATE_MASK);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Rect rect = new Rect();
        TextPaint textPaint = this.f9653a;
        String str = this.b;
        textPaint.getTextBounds(str, 0, str.length(), rect);
        canvas.drawText(str, ((float) (getBounds().width() - rect.width())) / 2.0f, ((float) (rect.height() + getBounds().height())) / 2.0f, textPaint);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f9653a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.f9653a.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f9653a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public rvl(String str, float f, int i) {
        Intrinsics.checkNotNullParameter(str, "text");
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(f);
        textPaint.setColor(i);
        this.f9653a = textPaint;
        this.b = str;
        Delegates delegates = Delegates.INSTANCE;
        new a(Float.valueOf(f), this);
        new b(Integer.valueOf(i), this);
    }
}
