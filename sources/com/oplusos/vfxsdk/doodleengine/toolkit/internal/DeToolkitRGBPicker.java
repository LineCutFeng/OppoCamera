package com.oplusos.vfxsdk.doodleengine.toolkit.internal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import com.oplus.aiunit.vision.ijm;
import com.oplus.aiunit.vision.mz4;
import com.oplusos.vfxsdk.doodleengine.R$attr;
import com.oplusos.vfxsdk.doodleengine.R$dimen;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DeToolkitRGBPicker.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ>\u0010\u000b\u001a\u00020\t26\u0010\n\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0002J\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0003R\"\u0010\u0013\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0017\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitRGBPicker;", "Landroid/view/View;", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "color", "", "isLightColor", "", "listener", "setOnColorSelectedListener", "setSelectedColor", "d", "I", "getSelectedRow", "()I", "setSelectedRow", "(I)V", "selectedRow", "e", "getSelectedColumn", "setSelectedColumn", "selectedColumn", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "paint_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nDeToolkitRGBPicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeToolkitRGBPicker.kt\ncom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitRGBPicker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Rect.kt\nandroidx/core/graphics/RectKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,349:1\n1864#2,2:350\n1864#2,2:352\n1866#2:358\n1866#2:359\n1864#2,2:361\n1864#2,3:363\n1866#2:366\n1864#2,2:367\n1864#2,3:369\n1866#2:372\n82#3:354\n93#3:355\n104#3:356\n115#3:357\n1#4:360\n*S KotlinDebug\n*F\n+ 1 DeToolkitRGBPicker.kt\ncom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitRGBPicker\n*L\n182#1:350,2\n183#1:352,2\n183#1:358\n182#1:359\n276#1:361,2\n277#1:363,3\n276#1:366\n300#1:367,2\n301#1:369,3\n300#1:372\n184#1:354\n184#1:355\n184#1:356\n184#1:357\n*E\n"})
/* loaded from: classes4.dex */
public final class DeToolkitRGBPicker extends View {

    /* renamed from: a  reason: collision with root package name */
    public final Paint f16286a;
    public final Paint b;
    public final Paint c;
    public int d;
    public int e;
    public Integer f;
    public final int g;
    public final int h;
    public final List<List<Integer>> i;
    public boolean j;
    public float k;
    public float l;
    public float m;
    public float n;
    public final Path o;
    public final Path p;
    public final Path q;
    public final Path r;
    public final Path s;
    public Function2<? super Integer, ? super Boolean, Unit> t;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DeToolkitRGBPicker(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final RectF a(int i, int i2) {
        float f = this.k;
        float f2 = this.l;
        float f3 = this.m;
        return new RectF((((float) i2) * f) + f2, (((float) i) * f) + f3, (((float) (i2 + 1)) * f) + f2, (((float) (i + 1)) * f) + f3);
    }

    public final int getSelectedColumn() {
        return this.e;
    }

    public final int getSelectedRow() {
        return this.d;
    }

    @Override // android.view.View
    @VisibleForTesting(otherwise = 4)
    public final void onDraw(Canvas canvas) {
        Paint paint;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        int i5;
        boolean z2;
        boolean z3;
        int i6;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        List<List<Integer>> list = this.i;
        Iterator<T> it = list.iterator();
        boolean z4 = false;
        int i7 = 0;
        while (true) {
            boolean hasNext = it.hasNext();
            paint = this.f16286a;
            i = this.h;
            i2 = this.g;
            if (!hasNext) {
                break;
            }
            Object next = it.next();
            int i8 = i7 + 1;
            if (i7 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            int i9 = 0;
            for (Object obj : (List) next) {
                int i10 = i9 + 1;
                if (i9 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                int intValue = ((Number) obj).intValue();
                RectF a2 = a(i7, i9);
                float f = a2.left;
                float f2 = a2.top;
                float f3 = a2.right;
                float f4 = a2.bottom;
                if ((i7 == 0 && i9 == 0) || ((i7 == 0 && i9 == i - 1) || ((i7 == i2 - 1 && i9 == 0) || (i7 == i6 && i9 == i - 1)))) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    paint.setColor(intValue);
                    canvas.drawRect(f, f2, f3, f4, paint);
                }
                i9 = i10;
            }
            i7 = i8;
        }
        paint.setColor(list.get(0).get(0).intValue());
        Path path = this.o;
        canvas.drawPath(path, paint);
        int i11 = i - 1;
        paint.setColor(list.get(0).get(i11).intValue());
        Path path2 = this.p;
        canvas.drawPath(path2, paint);
        int i12 = i2 - 1;
        paint.setColor(list.get(i12).get(i11).intValue());
        Path path3 = this.q;
        canvas.drawPath(path3, paint);
        paint.setColor(list.get(i12).get(0).intValue());
        Path path4 = this.r;
        canvas.drawPath(path4, paint);
        Paint paint2 = this.b;
        if ((getContext().getResources().getConfiguration().uiMode & 48) == 32) {
            i3 = ViewCompat.MEASURED_STATE_MASK;
        } else {
            i3 = -1;
        }
        paint2.setColor(i3);
        Paint paint3 = this.c;
        if ((getContext().getResources().getConfiguration().uiMode & 48) == 32) {
            i4 = 620756991;
        } else {
            i4 = 603979776;
        }
        paint3.setColor(i4);
        canvas.drawPath(this.s, paint3);
        int i13 = this.d;
        int i14 = this.e;
        if (i13 < 0 || i13 >= i2) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (i14 < 0 || i14 >= i) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                z4 = true;
            }
        }
        if (!z4) {
            return;
        }
        if (i13 == 0 && i14 == 0) {
            canvas.drawPath(path, paint2);
        } else if (i13 == 0 && i14 == i11) {
            canvas.drawPath(path2, paint2);
        } else {
            if (i13 == i12) {
                i5 = 1;
                if (i14 == i - 1) {
                    canvas.drawPath(path3, paint2);
                    return;
                }
            } else {
                i5 = 1;
            }
            if (i13 == i2 - i5 && i14 == 0) {
                canvas.drawPath(path4, paint2);
                return;
            }
            RectF a3 = a(i13, i14);
            float f5 = (-paint2.getStrokeWidth()) / ((float) 2);
            a3.inset(f5, f5);
            canvas.drawRect(a3, paint2);
        }
    }

    @Override // android.view.View
    @VisibleForTesting(otherwise = 4)
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = this.h;
        float width = ((float) ((getWidth() - getPaddingStart()) - getPaddingEnd())) / ((float) i5);
        int i6 = this.g;
        this.k = Math.min(width, ((float) ((getHeight() - getPaddingTop()) - getPaddingBottom())) / ((float) i6));
        float f = (float) 2;
        float width2 = (((float) getWidth()) - (this.k * ((float) i5))) / f;
        this.l = width2;
        if (width2 <= 0.0f) {
            this.l = 0.0f;
        }
        float f2 = this.k;
        float a2 = mz4.a((float) i6, f2, (float) getHeight(), f);
        this.m = a2;
        if (a2 <= 0.0f) {
            this.m = 0.0f;
        }
        this.n = f2 / f;
        Path path = this.o;
        path.reset();
        RectF a3 = a(0, 0);
        float f3 = this.n;
        path.addRoundRect(a3, new float[]{f3, f3, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CW);
        Path path2 = this.p;
        path2.reset();
        int i7 = i5 - 1;
        RectF a4 = a(0, i7);
        float f4 = this.n;
        path2.addRoundRect(a4, new float[]{0.0f, 0.0f, f4, f4, 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CW);
        Path path3 = this.q;
        path3.reset();
        int i8 = i6 - 1;
        RectF a5 = a(i8, i7);
        float f5 = this.n;
        path3.addRoundRect(a5, new float[]{0.0f, 0.0f, 0.0f, 0.0f, f5, f5, 0.0f, 0.0f}, Path.Direction.CW);
        Path path4 = this.r;
        path4.reset();
        RectF a6 = a(i8, 0);
        float f6 = this.n;
        path4.addRoundRect(a6, new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f6, f6}, Path.Direction.CW);
        Path path5 = this.s;
        path5.reset();
        float f7 = this.l;
        float f8 = this.m;
        float f9 = this.k;
        RectF rectF = new RectF(f7, f8, (((float) i5) * f9) + f7, (((float) i6) * f9) + f8);
        float f10 = this.n;
        path5.addRoundRect(rectF, new float[]{f10, f10, f10, f10, f10, f10, f10, f10}, Path.Direction.CW);
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x005f  */
    @Override // android.view.View
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r0 = r7.getActionMasked()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0011
            r3 = 2
            if (r0 == r3) goto L_0x0011
            goto L_0x005c
        L_0x0011:
            float r0 = r7.getY()
            float r3 = r6.m
            float r0 = r0 - r3
            float r3 = r6.k
            float r0 = r0 / r3
            double r3 = (double) r0
            double r3 = java.lang.Math.floor(r3)
            float r0 = (float) r3
            int r0 = (int) r0
            float r7 = r7.getX()
            float r3 = r6.l
            float r7 = r7 - r3
            float r3 = r6.k
            float r7 = r7 / r3
            double r3 = (double) r7
            double r3 = java.lang.Math.floor(r3)
            float r7 = (float) r3
            int r7 = (int) r7
            if (r0 < 0) goto L_0x003b
            int r3 = r6.g
            if (r0 >= r3) goto L_0x003b
            r3 = r1
            goto L_0x003c
        L_0x003b:
            r3 = r2
        L_0x003c:
            if (r3 == 0) goto L_0x004b
            if (r7 < 0) goto L_0x0046
            int r3 = r6.h
            if (r7 >= r3) goto L_0x0046
            r3 = r1
            goto L_0x0047
        L_0x0046:
            r3 = r2
        L_0x0047:
            if (r3 == 0) goto L_0x004b
            r3 = r1
            goto L_0x004c
        L_0x004b:
            r3 = r2
        L_0x004c:
            if (r3 == 0) goto L_0x005c
            int r3 = r6.d
            if (r0 != r3) goto L_0x0056
            int r3 = r6.e
            if (r7 == r3) goto L_0x005c
        L_0x0056:
            r6.d = r0
            r6.e = r7
            r7 = r1
            goto L_0x005d
        L_0x005c:
            r7 = r2
        L_0x005d:
            if (r7 == 0) goto L_0x0089
            kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Boolean, kotlin.Unit> r7 = r6.t
            if (r7 == 0) goto L_0x0086
            java.util.List<java.util.List<java.lang.Integer>> r0 = r6.i
            int r3 = r6.d
            java.lang.Object r0 = r0.get(r3)
            java.util.List r0 = (java.util.List) r0
            int r3 = r6.e
            java.lang.Object r0 = r0.get(r3)
            int r3 = r6.d
            r4 = 5
            if (r3 != 0) goto L_0x007c
            int r5 = r6.e
            if (r5 < r4) goto L_0x007e
        L_0x007c:
            if (r3 < r4) goto L_0x007f
        L_0x007e:
            r2 = r1
        L_0x007f:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r7.invoke(r0, r2)
        L_0x0086:
            r6.invalidate()
        L_0x0089:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitRGBPicker.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setOnColorSelectedListener(Function2<? super Integer, ? super Boolean, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "listener");
        this.t = function2;
    }

    public final void setSelectedColor(int i) {
        int i2 = 0;
        for (Object obj : this.i) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            int i4 = 0;
            for (Object obj2 : (List) obj) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (ijm.c(((Number) obj2).intValue()) == ijm.c(i)) {
                    this.d = i2;
                    this.e = i4;
                    requestFocus();
                    invalidate();
                    return;
                }
                i4 = i5;
            }
            i2 = i3;
        }
        this.f = Integer.valueOf(i);
        this.e = -2;
        this.d = -2;
        invalidate();
    }

    public final void setSelectedColumn(int i) {
        this.e = i;
    }

    public final void setSelectedRow(int i) {
        this.d = i;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DeToolkitRGBPicker(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ DeToolkitRGBPicker(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DeToolkitRGBPicker(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        int i2;
        Intrinsics.checkNotNullParameter(context, "context");
        context.getResources().getDimensionPixelSize(R$dimen.de_toolkit_color_picker_grid_rect_size);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.de_toolkit_color_picker_grid_rect_stroke_size);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        this.f16286a = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth((float) dimensionPixelSize);
        paint2.setAntiAlias(true);
        this.b = paint2;
        Paint paint3 = new Paint();
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setAntiAlias(true);
        paint3.setStrokeWidth((float) context.getResources().getDimensionPixelSize(R$dimen.de_toolkit_color_picker_outline_stroke_size));
        this.c = paint3;
        this.g = 10;
        this.h = 12;
        this.i = CollectionsKt.mutableListOf(CollectionsKt.mutableListOf(-1, -1315861, -2697514, -4013374, -5395027, -6710887, -8026747, -9408400, -10724260, -12105913, -13421773, Integer.valueOf((int) ViewCompat.MEASURED_STATE_MASK)), CollectionsKt.mutableListOf(-16566453, -16770218, -15661764, -13761220, -12908518, -10746624, -10871552, -11062528, -11059968, -10067712, -11577852, -14270960), CollectionsKt.mutableListOf(-16757403, -16765317, -15070383, -12251560, -11268055, -8253440, -8771072, -8697088, -8890112, -7567872, -9406964, -13084904), CollectionsKt.mutableListOf(-16748914, -16760153, -13956745, -10413956, -8906178, -4908544, -5423872, -5674752, -5867264, -4015104, -6642677, -11634136), CollectionsKt.mutableListOf(-16741196, -16755499, -13165933, -8773474, -6806448, -1957632, -2535168, -2981631, -3040512, -791551, -4009965, -9987022), CollectionsKt.mutableListOf(-16670504, -16751874, -11590477, -6804805, -4576163, -48614, -38912, -21760, -13824, -700, -2560969, -9061313), CollectionsKt.mutableListOf(-16725249, -12809985, -10604565, -4311053, -1688709, -40883, -31161, -84929, -79042, -67735, -1839516, -6892705), CollectionsKt.mutableListOf(-11085057, -9132289, -7909377, -2860801, -1150562, -29824, -23171, -80010, -75402, -1901, -1379953, -5120885), CollectionsKt.mutableListOf(-7018753, -5716225, -5074945, -1731841, -21561, -19026, -80469, -9816, -6743, -582, -920137, -3348300), CollectionsKt.mutableListOf(-3411970, -2891265, -2373121, -1127681, -9755, -9512, -7211, -70702, -69420, -289, -656933, -2167339));
        if (attributeSet != null) {
            int attributeCount = attributeSet.getAttributeCount();
            i2 = 0;
            for (int i3 = 0; i3 < attributeCount; i3++) {
                if (attributeSet.getAttributeNameResource(i3) == R$attr.sizeMode) {
                    i2 = attributeSet.getAttributeIntValue(i3, 0);
                }
            }
        } else {
            i2 = 0;
        }
        if (i2 == 1) {
            this.b.setStrokeWidth(context.getResources().getDimension(R$dimen.de_toolkit_color_picker_grid_rect_stroke_small_size));
        }
        setForceDarkAllowed(false);
        this.k = -1.0f;
        this.n = -1.0f;
        this.o = new Path();
        this.p = new Path();
        this.q = new Path();
        this.r = new Path();
        this.s = new Path();
    }
}
