package com.oplus.gallery.business_lib.util.draganddrop.animation;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.core.math.MathUtils;
import androidx.fragment.app.FragmentActivity;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUIInEaseInterpolator;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplus.aiunit.vision.blb;
import com.oplus.aiunit.vision.c2n;
import com.oplus.aiunit.vision.ku5;
import com.oplus.aiunit.vision.kw5;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.wii;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.framework.abilities.draganddrop.R$color;
import com.oplus.gallery.framework.abilities.draganddrop.R$dimen;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: DragAnimationView.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0011\u0012J\u0014\u0010\u0005\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016R*\u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/oplus/gallery/business_lib/util/draganddrop/animation/DragAnimationView;", "Landroid/view/View;", "Lkotlin/Function0;", "", Constants.METHOD_CALLBACK, "setDropFirstFrameCallback", "", "getTag", "", "value", MapBundleKey.MapObjKey.OBJ_SS_ARROW_Z, Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getProgress", "()F", "setProgress", "(F)V", "progress", com.baidu.mapauto.auth.net.a.b, "b", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SuppressLint({"SuspiciousIndentation"})
@SourceDebugExtension({"SMAP\nDragAnimationView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragAnimationView.kt\ncom/oplus/gallery/business_lib/util/draganddrop/animation/DragAnimationView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,520:1\n1855#2,2:521\n1549#2:523\n1620#2,3:524\n*S KotlinDebug\n*F\n+ 1 DragAnimationView.kt\ncom/oplus/gallery/business_lib/util/draganddrop/animation/DragAnimationView\n*L\n102#1:521,2\n161#1:523\n161#1:524,3\n*E\n"})
/* loaded from: classes8.dex */
public final class DragAnimationView extends View {
    public static final COUIEaseInterpolator A = new COUIEaseInterpolator();
    public static final COUIMoveEaseInterpolator B = new COUIMoveEaseInterpolator();
    public static final COUIInEaseInterpolator C = new COUIInEaseInterpolator();

    /* renamed from: a  reason: collision with root package name */
    public final ku5 f13719a;
    public final int b;
    public final int c;
    public final Paint g;
    public final Paint h;
    public final Paint i;
    public final int j;
    public int l;
    public final int m;
    public final float n;
    public final Paint o;
    public final Paint p;
    public final float q;
    public final int x;
    public Function0<Unit> y;
    public float z;
    public final ArrayList<Bitmap> d = new ArrayList<>();
    public final ArrayList<a> e = new ArrayList<>();
    public final b f = new b();
    public final RectF u = new RectF();
    public final Rect v = new Rect();
    public float w = -1.0f;
    public final int k = getResources().getDimensionPixelSize(R$dimen.common_drag_shadow_count_bg_fillet_radius);
    public final int r = getResources().getDimensionPixelSize(R$dimen.common_drag_shadow_count_bg_base_padding);
    public final int t = getResources().getDimensionPixelSize(R$dimen.common_drag_shadow_count_bg_base_multi_number_one_width);
    public final int s = getResources().getDimensionPixelSize(R$dimen.common_drag_shadow_count_bg_base_one_number_width);

    /* compiled from: DragAnimationView.kt */
    /* loaded from: classes8.dex */
    public final class a extends wii {
        public float k = 1.0f;
        public final RectF l = new RectF();

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // com.oplus.aiunit.vision.wii
        public final void b(float f) {
            float f2;
            float f3;
            float f4;
            float f5;
            boolean z;
            RectF rectF = this.d;
            float width = rectF.width();
            float height = rectF.height();
            RectF rectF2 = this.l;
            COUIEaseInterpolator cOUIEaseInterpolator = DragAnimationView.A;
            DragAnimationView dragAnimationView = DragAnimationView.this;
            dragAnimationView.getClass();
            boolean e = DragAnimationView.e(rectF2);
            RectF rectF3 = this.c;
            if (e) {
                float f6 = (float) 2;
                f3 = (rectF2.width() / f6) + rectF2.left;
                f2 = (rectF2.height() / f6) + rectF2.top;
                float width2 = (rectF.width() / f6) + rectF.left;
                float height2 = (rectF.height() / f6) + rectF.top;
                f4 = rectF2.width();
                float height3 = rectF2.height();
                COUIMoveEaseInterpolator cOUIMoveEaseInterpolator = DragAnimationView.B;
                float interpolation = cOUIMoveEaseInterpolator.getInterpolation(f);
                float interpolation2 = cOUIMoveEaseInterpolator.getInterpolation(dragAnimationView.w);
                boolean z2 = false;
                if (interpolation2 == 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    f3 += ((interpolation - interpolation2) * (width2 - f3)) / (((float) 1) - interpolation2);
                }
                float interpolation3 = cOUIMoveEaseInterpolator.getInterpolation(f);
                float interpolation4 = cOUIMoveEaseInterpolator.getInterpolation(dragAnimationView.w);
                if (interpolation4 == 1.0f) {
                    z2 = true;
                }
                if (!z2) {
                    f2 += ((interpolation3 - interpolation4) * (height2 - f2)) / (((float) 1) - interpolation4);
                }
                f5 = height3;
            } else {
                float f7 = (float) 2;
                float width3 = (rectF3.width() / f7) + rectF3.left;
                float height4 = (rectF3.height() / f7) + rectF3.top;
                float width4 = (rectF.width() / f7) + rectF.left;
                float height5 = (rectF.height() / f7) + rectF.top;
                f4 = rectF3.width();
                f5 = rectF3.height();
                COUIMoveEaseInterpolator cOUIMoveEaseInterpolator2 = DragAnimationView.B;
                float a2 = kw5.a(width4, width3, cOUIMoveEaseInterpolator2.getInterpolation(f), width3);
                f2 = kw5.a(height5, height4, cOUIMoveEaseInterpolator2.getInterpolation(f), height4);
                f3 = a2;
            }
            COUIEaseInterpolator cOUIEaseInterpolator2 = DragAnimationView.A;
            float a3 = kw5.a(width, f4, cOUIEaseInterpolator2.getInterpolation(f), f4);
            float a4 = kw5.a(height, f5, cOUIEaseInterpolator2.getInterpolation(f), f5);
            RectF rectF4 = this.e;
            float f8 = (float) 2;
            float f9 = a3 / f8;
            rectF4.left = f3 - f9;
            float f10 = a4 / f8;
            rectF4.top = f2 - f10;
            rectF4.right = f3 + f9;
            rectF4.bottom = f2 + f10;
            this.f = a3 / RangesKt.coerceAtLeast(rectF3.width(), 1.0f);
            this.g = a4 / RangesKt.coerceAtLeast(rectF3.height(), 1.0f);
            float f11 = this.h;
            this.j = kw5.a(this.i, f11, f, f11);
            COUIInEaseInterpolator cOUIInEaseInterpolator = DragAnimationView.C;
            c(0.4f - (MathUtils.clamp(cOUIInEaseInterpolator.getInterpolation(f) * 2.25f, 0.0f, 1.0f) * -0.45000002f));
            this.k = ((Number) tgc.f(Float.valueOf((cOUIInEaseInterpolator.getInterpolation(f) * 0.85f) + 0.0f), Float.valueOf(0.0f), Float.valueOf(1.0f))).floatValue();
        }
    }

    /* compiled from: DragAnimationView.kt */
    /* loaded from: classes8.dex */
    public final class b extends wii {
        public float k = 1.0f;
        public float l = 1.0f;

        @Override // com.oplus.aiunit.vision.wii
        public final void b(float f) {
            float f2;
            COUIEaseInterpolator cOUIEaseInterpolator = DragAnimationView.A;
            float interpolation = cOUIEaseInterpolator.getInterpolation(f);
            float f3 = 0.0f;
            if (interpolation < 0.5555556f) {
                f2 = 0.0f;
            } else {
                f2 = 0.0f - (MathUtils.clamp(((interpolation * ((float) 450)) - ((float) 250)) / ((float) 200), 0.0f, 1.0f) * -1.0f);
            }
            this.k = ((Number) tgc.f(Float.valueOf(f2), Float.valueOf(0.0f), Float.valueOf(1.0f))).floatValue();
            float interpolation2 = cOUIEaseInterpolator.getInterpolation(f);
            if (interpolation2 >= 0.5555556f) {
                f3 = 0.9f - (MathUtils.clamp((interpolation2 * ((float) 450)) - ((float) 1), 0.0f, 1.0f) * -0.100000024f);
            }
            this.l = f3;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public DragAnimationView(FragmentActivity fragmentActivity, ku5 ku5, int i, int i2) {
        super(fragmentActivity, null, 0);
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        Intrinsics.checkNotNullParameter(ku5, "dragData");
        this.f13719a = ku5;
        this.b = i;
        this.c = i2;
        Paint paint = new Paint();
        this.g = paint;
        Paint paint2 = new Paint();
        this.h = paint2;
        Paint paint3 = new Paint();
        this.i = paint3;
        this.o = new Paint(paint2);
        this.p = new Paint(paint2);
        this.x = ku5.b.size();
        setForceDarkAllowed(false);
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL);
        Resources resources = getResources();
        int i3 = R$color.common_drag_shadow_count_bg_color;
        paint2.setColor(resources.getColor(i3, null));
        paint3.setAntiAlias(true);
        paint3.setStyle(Paint.Style.FILL);
        paint3.setColor(getResources().getColor(i3, null));
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        Resources resources2 = getResources();
        int i4 = R$dimen.common_drag_shadow_count_bg_offset;
        this.j = resources2.getDimensionPixelSize(i4);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.common_drag_shadow_count_bg_height);
        this.m = dimensionPixelSize;
        this.j = getResources().getDimensionPixelSize(i4);
        Paint paint4 = new Paint(paint2);
        this.o = paint4;
        float dimensionPixelSize2 = (float) getResources().getDimensionPixelSize(R$dimen.common_drag_shadow_count_text_size);
        this.q = dimensionPixelSize2;
        paint4.setTextSize(dimensionPixelSize2);
        paint4.setColor(-1);
        paint4.setTypeface(c2n.b());
        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
        paint4.setTextAlign(Paint.Align.CENTER);
        paint4.setFakeBoldText(true);
        Paint.FontMetrics fontMetrics = paint4.getFontMetrics();
        float f = fontMetrics.bottom;
        this.n = ((float) (dimensionPixelSize / 2)) + (((f - fontMetrics.top) / ((float) 2)) - f);
        Paint paint5 = new Paint(paint2);
        this.p = paint5;
        paint5.setColor(getResources().getColor(R$color.common_drag_layer_stroke, null));
        paint5.setStrokeWidth((float) getResources().getDimensionPixelSize(R$dimen.common_drag_shadow_photo_shadow_stroke));
        paint5.setStyle(Paint.Style.STROKE);
    }

    public static void a(RectF rectF, RectF rectF2) {
        rectF.left = rectF2.left;
        rectF.top = rectF2.top;
        rectF.right = rectF2.right;
        rectF.bottom = rectF2.bottom;
    }

    public static boolean e(RectF rectF) {
        boolean z;
        boolean z2;
        if (rectF.right - rectF.left == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (rectF.bottom - rectF.top == 0.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                return true;
            }
        }
        return false;
    }

    public final void b(Canvas canvas, int i) {
        RectF rectF;
        float f;
        float f2;
        ArrayList<a> arrayList = this.e;
        boolean e = e(arrayList.get(i).c);
        a aVar = arrayList.get(i);
        Intrinsics.checkNotNullExpressionValue(aVar, "get(...)");
        a aVar2 = aVar;
        RectF rectF2 = this.u;
        if (e) {
            rectF = aVar2.e;
        } else {
            rectF = aVar2.d;
        }
        a(rectF2, rectF);
        Paint paint = this.g;
        if (e) {
            f2 = (float) 255;
            f = aVar2.b;
        } else {
            f2 = (float) 255;
            f = arrayList.get(i).k;
        }
        paint.setAlpha((int) (f2 * f));
        int saveLayer = canvas.saveLayer(rectF2, null);
        canvas.drawRoundRect(rectF2, arrayList.get(i).j, arrayList.get(i).j, this.i);
        ArrayList<Bitmap> arrayList2 = this.d;
        canvas.drawBitmap(arrayList2.get(i), blb.a(arrayList2.get(i), rectF2, this.v), rectF2, paint);
        canvas.restoreToCount(saveLayer);
    }

    public final void c(Canvas canvas) {
        ku5 ku5 = this.f13719a;
        if (ku5.f6473a.size() > 1) {
            RectF rectF = this.e.get(this.x - 1).e;
            float f = rectF.right;
            int i = this.j;
            float f2 = f + ((float) i);
            float f3 = rectF.top - ((float) i);
            RectF rectF2 = this.u;
            b bVar = this.f;
            float f4 = bVar.l;
            rectF2.set(f2 - (((float) this.l) * f4), f3, f2, (((float) this.m) * f4) + f3);
            Paint paint = this.h;
            float f5 = (float) 255;
            paint.setAlpha((int) (bVar.k * f5));
            Paint paint2 = this.p;
            paint2.setAlpha((int) (f5 * bVar.k));
            if (ku5.f6473a.size() < 10) {
                canvas.drawArc(rectF2, 0.0f, 360.0f, false, paint);
                canvas.drawArc(rectF2, 0.0f, 360.0f, false, paint2);
            } else {
                int i2 = this.k;
                canvas.drawRoundRect(rectF2, (float) i2, (float) i2, paint);
                canvas.drawRoundRect(rectF2, (float) i2, (float) i2, paint2);
            }
            Paint paint3 = this.o;
            paint3.setTextSize(this.q * bVar.l);
            canvas.drawText(String.valueOf(ku5.f6473a.size()), f2 - (((float) this.l) / ((float) 2)), this.n + f3, paint3);
        }
    }

    public final ArrayList<RectF> d(float f, float f2) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.common_drag_shadow_photo_padding);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.common_drag_shadow_system_y_padding);
        ArrayList<RectF> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            int i2 = this.x;
            if (i >= i2) {
                return arrayList;
            }
            int i3 = this.b;
            Float b2 = blb.b(i, i2, i3);
            float floatValue = (blb.c(i, i2, this.c).floatValue() + ((float) (((i2 - 1) - i) * dimensionPixelSize))) - ((float) dimensionPixelSize2);
            float f3 = (float) 2;
            float floatValue2 = f - (b2.floatValue() / f3);
            float f4 = (f2 - (((float) i3) / f3)) + floatValue;
            Intrinsics.checkNotNull(b2);
            arrayList.add(new RectF(floatValue2, f4, b2.floatValue() + floatValue2, b2.floatValue() + f4));
            i++;
        }
    }

    public final void f() {
        this.w = -1.0f;
        ArrayList<a> arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList.get(i).l.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    public final float getProgress() {
        return this.z;
    }

    @Override // android.view.View
    public String getTag() {
        return "DragAnimationView";
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    @android.annotation.SuppressLint({"DrawAllocation"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onDraw(android.graphics.Canvas r7) {
        /*
            r6 = this;
            int r0 = r6.x
            java.util.ArrayList<android.graphics.Bitmap> r1 = r6.d
            java.lang.String r2 = "canvas"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r2)
            r2 = 0
            kotlin.Result$Companion r3 = kotlin.Result.Companion     // Catch: all -> 0x004c
            super.onDraw(r7)     // Catch: all -> 0x004c
            int r3 = r1.size()     // Catch: all -> 0x004c
            if (r3 <= r0) goto L_0x0027
            int r3 = r1.size()     // Catch: all -> 0x004c
            r4 = r0
            r5 = r2
        L_0x001b:
            if (r4 >= r3) goto L_0x0028
            int r5 = r5 + 1
            r6.b(r7, r4)     // Catch: all -> 0x0025
            int r4 = r4 + 1
            goto L_0x001b
        L_0x0025:
            r6 = move-exception
            goto L_0x0049
        L_0x0027:
            r5 = r2
        L_0x0028:
            r3 = r2
        L_0x0029:
            if (r2 >= r0) goto L_0x0033
            int r3 = r3 + 1
            r6.b(r7, r2)     // Catch: all -> 0x0047
            int r2 = r2 + 1
            goto L_0x0029
        L_0x0033:
            r6.c(r7)     // Catch: all -> 0x0047
            kotlin.jvm.functions.Function0<kotlin.Unit> r7 = r6.y     // Catch: all -> 0x0047
            if (r7 == 0) goto L_0x003d
            r7.invoke()     // Catch: all -> 0x0047
        L_0x003d:
            r7 = 0
            r6.y = r7     // Catch: all -> 0x0047
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0047
            java.lang.Object r6 = kotlin.Result.m99constructorimpl(r6)     // Catch: all -> 0x0047
            goto L_0x005a
        L_0x0047:
            r6 = move-exception
            r2 = r3
        L_0x0049:
            r7 = r2
            r2 = r5
            goto L_0x004e
        L_0x004c:
            r6 = move-exception
            r7 = r2
        L_0x004e:
            kotlin.Result$Companion r3 = kotlin.Result.Companion
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            java.lang.Object r6 = kotlin.Result.m99constructorimpl(r6)
            r3 = r7
            r5 = r2
        L_0x005a:
            java.lang.Throwable r6 = kotlin.Result.m102exceptionOrNullimpl(r6)
            if (r6 == 0) goto L_0x0088
            java.lang.String r7 = "onDraw drawerLayerCount:"
            java.lang.String r2 = " layerCount:"
            java.lang.String r4 = " drawerBitmapLayerCount:"
            java.lang.StringBuilder r7 = com.oplus.aiunit.vision.bl2.a(r7, r3, r2, r0, r4)
            r7.append(r5)
            java.lang.String r0 = " bitmapList.size:"
            r7.append(r0)
            int r0 = r1.size()
            r7.append(r0)
            java.lang.String r0 = " error!"
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            java.lang.String r0 = "DragAnimationView"
            com.oplus.aiunit.vision.kg8.o(r0, r7, r6)
        L_0x0088:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.util.draganddrop.animation.DragAnimationView.onDraw(android.graphics.Canvas):void");
    }

    public final void setDropFirstFrameCallback(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, Constants.METHOD_CALLBACK);
        this.y = function0;
    }

    public final void setProgress(float f) {
        this.z = f;
        for (a aVar : this.e) {
            aVar.d(f);
        }
        this.f.d(f);
    }
}
