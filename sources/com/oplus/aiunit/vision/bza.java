package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.oplus.gallery.business_lib.timeline.Level;
import com.oplus.gallery.business_lib.timeline.draw.BaseSlotDrawer;
import com.oplus.gallery.business_lib.timeline.draw.c;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: ImmersiveDayPresentation.kt */
@SourceDebugExtension({"SMAP\nImmersiveDayPresentation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImmersiveDayPresentation.kt\ncom/oplus/gallery/timelinepage/presentation/ImmersiveDayPresentation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,207:1\n1#2:208\n215#3,2:209\n*S KotlinDebug\n*F\n+ 1 ImmersiveDayPresentation.kt\ncom/oplus/gallery/timelinepage/presentation/ImmersiveDayPresentation\n*L\n130#1:209,2\n*E\n"})
/* loaded from: classes10.dex */
public class bza extends cw1<aza, c> {
    public boolean R;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bza(glb glb, LifecycleCoroutineScope lifecycleCoroutineScope) {
        super(glb, lifecycleCoroutineScope);
        Intrinsics.checkNotNullParameter(glb, "layoutConfig");
        Intrinsics.checkNotNullParameter(lifecycleCoroutineScope, "coroutineScope");
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [com.oplus.gallery.business_lib.timeline.layout.BaseLayouter] */
    @Override // com.oplus.aiunit.vision.jt1
    public final qna D(jt1<?> jt1, int i, int i2) {
        qna qna;
        Intrinsics.checkNotNullParameter(jt1, TypedValues.AttributesType.S_TARGET);
        BaseLayouter i3 = jt1.i();
        if (i == -1 && i2 == -1 && (i3 instanceof e72)) {
            return new i72((e72) i(), (e72) i3, o());
        }
        if (i == -100 || i2 == -100) {
            qna = new pne((e72) i(), jt1.i(), o());
        } else if (CollectionsKt.listOf((Object[]) new String[]{"PICKED_YEAR", "PICKED_MONTH", "PICKED_DAY"}).contains(jt1.i.f4628a)) {
            qna = new f4h(this, jt1, 0, false);
        } else if (i3 instanceof aza) {
            return new d72((aza) i(), (aza) i3, o());
        } else {
            if (i3 instanceof e72) {
                return new i72((e72) i(), (e72) i3, o());
            }
            qna = new awk(i(), jt1.i());
        }
        return qna;
    }

    @Override // com.oplus.aiunit.vision.cw1, com.oplus.aiunit.vision.jt1
    public final void E(boolean z) {
        super.E(z);
        this.R = z;
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final boolean K() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final boolean L() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.cw1, com.oplus.aiunit.vision.jt1
    public final void O(List<gam> list, mi5 mi5) {
        Intrinsics.checkNotNullParameter(list, "timeNodes");
        ((aza) i()).H0(0);
        super.O(list, mi5);
    }

    @Override // com.oplus.aiunit.vision.cw1
    public final int R(int i) {
        Level level;
        String str = this.i.f4628a;
        int hashCode = str.hashCode();
        if (hashCode == -304379175) {
            if (str.equals("DAY_MORE_COL")) {
                level = Level.DAY_MORE_COL;
            }
            level = Level.DAY;
        } else if (hashCode != 67452) {
            if (hashCode == 2004234013 && str.equals("DAY_LESS_COL")) {
                level = Level.DAY_LESS_COL;
            }
            level = Level.DAY;
        } else {
            if (str.equals("DAY")) {
                level = Level.DAY;
            }
            level = Level.DAY;
        }
        return bbm.e(level, o().getPaddingEnd() + o().getPaddingStart() + i);
    }

    /* Return type fixed from 'com.oplus.gallery.business_lib.timeline.draw.BaseSlotDrawer' to match base method */
    @Override // com.oplus.aiunit.vision.cw1
    public final c Y() {
        Context context = o().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c cVar = new c(context);
        this.d.add(cVar);
        return cVar;
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final void b() {
        boolean z;
        boolean z2;
        boolean z3;
        if (((aza) i()).X < 0) {
            z = true;
        } else {
            z = false;
        }
        if (!((aza) i()).z() || this.P) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!((aza) i()).y() || !this.P) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!z) {
            return;
        }
        if (z2 || z3) {
            int B0 = ((aza) i()).B0();
            aza aza = (aza) i();
            aza.H0(B0);
            BaseLayouter.Y(aza, true, 3);
            aza.v0();
            ((aza) i()).g(((aza) i()).S(), ((aza) i()).A);
            U().l = true;
            T().l = true;
            int i = (int) (((double) ((aza) i()).d.d) * 0.5d);
            IntRange C = U().C(((aza) i()).p, i, i);
            IntRange C2 = T().C(C);
            int i2 = ((aza) i()).B;
            U().B(((aza) i()).p, C, i2);
            T().B(((aza) i()).n, C2, i2);
            U().r(new mi5());
            T().r(new mi5());
            U().l = false;
            T().l = false;
        }
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final void w(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Z(canvas);
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final void y(Canvas canvas) {
        int i;
        int i2;
        int i3;
        RectF rectF;
        int i4;
        int i5;
        bza bza = this;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        qna qna = bza.n;
        Intrinsics.checkNotNull(qna, "null cannot be cast to non-null type com.oplus.gallery.business_lib.timeline.animation.BaseSwitchAnimation<*, *>");
        ow1 ow1 = (ow1) qna;
        canvas.save();
        int i6 = 0;
        V().m = false;
        if ((ow1 instanceof i72) || (ow1 instanceof d72) || (ow1 instanceof pne)) {
            for (Map.Entry<Integer, wii> entry : ow1.f.entrySet()) {
                int intValue = entry.getKey().intValue();
                wii value = entry.getValue();
                if (value.b < 0.05f || !(value instanceof i62)) {
                    break;
                }
                float width = value.e.width();
                i62 i62 = (i62) value;
                int e = i62.e();
                int i7 = bza.i.b;
                float e2 = ((width - ((float) ((i7 - 1) * e))) / ((float) i7)) + ((float) i62.e());
                float height = value.e.height() + ((float) bza.i.g);
                int k0 = ((aza) i()).k0(intValue);
                int g0 = ((aza) i()).g0(intValue);
                int i8 = bza.i.b;
                RectF rectF2 = value.e;
                int i9 = i6;
                while (i9 < k0) {
                    if (bza.P) {
                        i = (k0 - 1) - i9;
                    } else {
                        i = i9;
                    }
                    int i10 = i + g0;
                    if (i10 <= -1 || i10 >= ((aza) i()).b()) {
                        i3 = i9;
                        rectF = rectF2;
                        i4 = i8;
                        i2 = k0;
                    } else {
                        vam p = bza.p(i10);
                        if (bza.P) {
                            i5 = (i8 - k0) + i9 + ((aza) i()).X;
                        } else {
                            i5 = ((aza) i()).X + i9;
                        }
                        int i11 = (((aza) i()).d.b + i5) % ((aza) i()).d.b;
                        if (bza.R) {
                            i11 = (i8 - 1) - i11;
                        }
                        int i12 = ((i5 - ((aza) i()).d.b) + 1) / ((aza) i()).d.b;
                        RectF rectF3 = new RectF();
                        float f = (((float) i11) * e2) + rectF2.left;
                        rectF3.left = f;
                        rectF3.top = (((float) i12) * height) + rectF2.top;
                        rectF3.right = (rectF2.height() / RangesKt.coerceAtLeast(value.f, 0.001f)) + f;
                        rectF3.bottom = (rectF2.height() / RangesKt.coerceAtLeast(value.g, 0.001f)) + rectF3.top;
                        i3 = i9;
                        rectF = rectF2;
                        i4 = i8;
                        i2 = k0;
                        BaseSlotDrawer.g(V(), canvas, p, rectF3, bza.i.h, new BaseSlotDrawer.c(value.f, value.g, 12), new BaseSlotDrawer.b(value.b, 6), null, 64);
                    }
                    i9 = i3 + 1;
                    i8 = i4;
                    rectF2 = rectF;
                    k0 = i2;
                    i6 = 0;
                    bza = this;
                }
                bza = this;
            }
        } else {
            bza.S(canvas, null);
        }
        canvas.restore();
    }
}
