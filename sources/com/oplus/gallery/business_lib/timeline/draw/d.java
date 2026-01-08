package com.oplus.gallery.business_lib.timeline.draw;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.oplus.aiunit.vision.kq1;
import com.oplus.aiunit.vision.rmn;
import com.oplus.aiunit.vision.vam;
import com.oplus.aiunit.vision.vp1;
import com.oplus.aiunit.vision.zxk;
import com.oplus.gallery.business_lib.timeline.draw.BaseSlotDrawer;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineWithSortSlotDrawer.kt */
/* loaded from: classes8.dex */
public final class d extends c {
    public final Lazy o;

    /* compiled from: TimelineWithSortSlotDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<zxk> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final zxk invoke() {
            return new zxk(this.$context);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.o = LazyKt.lazy(new a(context));
    }

    @Override // com.oplus.gallery.business_lib.timeline.draw.c, com.oplus.gallery.business_lib.timeline.draw.BaseSlotDrawer
    public final void o(Canvas canvas, vam vam, RectF rectF, BaseSlotDrawer.b bVar, kq1 kq1) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        float f;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(rectF, "rect");
        Intrinsics.checkNotNullParameter(bVar, "alphaInfo");
        if (vam != null) {
            m().b = (int) rectF.width();
            m().c = (int) rectF.height();
            float f2 = bVar.f13641a;
            boolean z3 = false;
            ExtraMap extraMap = vam.f;
            if (extraMap != null) {
                z = extraMap.getBoolean("isImported", false);
            } else {
                z = false;
            }
            i(vam, canvas, f2, !z);
            boolean b = rmn.b(l());
            float f3 = bVar.b;
            if (b && rmn.a(l())) {
                if (extraMap != null) {
                    z2 = extraMap.getBoolean("isImported", false);
                } else {
                    z2 = false;
                }
                if (z2) {
                    m().d(canvas);
                }
                if (extraMap != null) {
                    i = extraMap.getInt("sortNumber", -1);
                } else {
                    i = -1;
                }
                if (i != -1) {
                    zxk q = m();
                    q.getClass();
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    canvas.drawRect(0.0f, 0.0f, (float) q.b, (float) q.c, q.P);
                    zxk q2 = m();
                    q2.getClass();
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    boolean z4 = q2.d;
                    float f4 = q2.d0;
                    float f5 = q2.c0;
                    if (z4) {
                        f = f4;
                    } else {
                        f = (((float) q2.b) - f5) - f4;
                    }
                    float f6 = (((float) q2.c) - f5) - f4;
                    RectF rectF2 = new RectF(f, f6, f + f5, f6 + f5);
                    Paint paint = q2.e0;
                    float f7 = q2.b0;
                    canvas.drawRoundRect(rectF2, f7, f7, paint);
                    Rect rect = new Rect();
                    String valueOf = String.valueOf(i);
                    Paint paint2 = q2.a0;
                    paint2.getTextBounds(valueOf, 0, valueOf.length(), rect);
                    float a2 = vp1.a(f5, (float) (rect.right - rect.left), 2.0f, f);
                    int i3 = rect.bottom;
                    canvas.drawText(valueOf, a2, (((f5 + ((float) (i3 - rect.top))) / 2.0f) + f6) - ((float) i3), paint2);
                } else {
                    zxk q3 = m();
                    String id = vam.getId();
                    q3.getClass();
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    Intrinsics.checkNotNullParameter(id, "id");
                    Drawable a3 = q3.L.a(id);
                    if (a3 != null) {
                        a3.setAlpha((int) (((float) 255) * f3));
                        a3.setState(b.E);
                        a3.jumpToCurrentState();
                        boolean z5 = q3.d;
                        int i4 = q3.C;
                        int i5 = q3.D;
                        if (z5) {
                            i2 = i5;
                        } else {
                            i2 = (q3.b - i4) - i5;
                        }
                        int i6 = (q3.c - i4) - i5;
                        a3.setBounds(i2, i6, i2 + i4, i4 + i6);
                        a3.draw(canvas);
                    }
                }
            }
            if ((l() & 983040) != 0) {
                z3 = true;
            }
            if (z3 && rmn.b(l())) {
                m().c(canvas, f3, this.k, kq1);
            }
        }
    }

    /* renamed from: q */
    public final zxk m() {
        return (zxk) this.o.getValue();
    }
}
