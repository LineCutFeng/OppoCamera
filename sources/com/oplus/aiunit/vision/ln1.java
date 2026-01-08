package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.aiunit.vision.x9d;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import java.util.ArrayDeque;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: BaseBlockSwitchAnimation.kt */
/* loaded from: classes10.dex */
public abstract class ln1 extends ow1<e72, e72> {
    public final b g;
    public final c h;
    public final x9d i = new x9d();
    public float j;

    /* compiled from: BaseBlockSwitchAnimation.kt */
    /* loaded from: classes10.dex */
    public static class a extends ValueAnimator {

        /* renamed from: a  reason: collision with root package name */
        public float f6839a = Float.MIN_VALUE;

        public a() {
            setFloatValues(0.0f, 0.0f);
            setInterpolator(new COUIEaseInterpolator());
        }

        public final void a(float f, long j) {
            boolean z;
            if (f == this.f6839a) {
                z = true;
            } else {
                z = false;
            }
            if (!z || getDuration() != j) {
                Object animatedValue = getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                ((Float) animatedValue).floatValue();
                this.f6839a = f;
                Object animatedValue2 = getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                setFloatValues(((Float) animatedValue2).floatValue(), f);
                setDuration(j);
                start();
            }
        }
    }

    /* compiled from: BaseBlockSwitchAnimation.kt */
    @SourceDebugExtension({"SMAP\nBaseBlockSwitchAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseBlockSwitchAnimation.kt\ncom/oplus/gallery/timelinepage/animation/BaseBlockSwitchAnimation$alphaAnimator$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,274:1\n215#2,2:275\n*S KotlinDebug\n*F\n+ 1 BaseBlockSwitchAnimation.kt\ncom/oplus/gallery/timelinepage/animation/BaseBlockSwitchAnimation$alphaAnimator$1\n*L\n37#1:275,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b extends a {
        public b(ln1 ln1, TimelineView timelineView) {
            addUpdateListener(new mn1(ln1, timelineView));
        }
    }

    /* compiled from: BaseBlockSwitchAnimation.kt */
    @SourceDebugExtension({"SMAP\nBaseBlockSwitchAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseBlockSwitchAnimation.kt\ncom/oplus/gallery/timelinepage/animation/BaseBlockSwitchAnimation$alphaNodeAnimator$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,274:1\n215#2,2:275\n*S KotlinDebug\n*F\n+ 1 BaseBlockSwitchAnimation.kt\ncom/oplus/gallery/timelinepage/animation/BaseBlockSwitchAnimation$alphaNodeAnimator$1\n*L\n48#1:275,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class c extends a {
        public c(ln1 ln1, TimelineView timelineView) {
            addUpdateListener(new nn1(ln1, timelineView));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ln1(e72 e72, e72 e722, TimelineView timelineView) {
        super(e72, e722, false, 4);
        Intrinsics.checkNotNullParameter(e72, "selfLayouter");
        Intrinsics.checkNotNullParameter(e722, "targetLayouter");
        Intrinsics.checkNotNullParameter(timelineView, "timelineView");
        this.g = new b(this, timelineView);
        this.h = new c(this, timelineView);
    }

    @Override // com.oplus.aiunit.vision.ow1
    public void a(int i, int i2, bhh bhh) {
        Intrinsics.checkNotNullParameter(bhh, "pivot");
        boolean z = this.d;
        b bVar = this.g;
        if (z && c()) {
            bVar.a(1.0f, 0);
        } else if (!this.d && c()) {
            bVar.a(0.0f, 0);
        }
    }

    public final void f(float f) {
        boolean z;
        x9d x9d = this.i;
        if (Math.abs(x9d.f12018a - x9d.d) > 0.05f) {
            int i = (f > 0.15f ? 1 : (f == 0.15f ? 0 : -1));
            boolean z2 = true;
            float f2 = 0.0f;
            c cVar = this.h;
            if (i > 0) {
                if (x9d.b > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    long abs = (long) (Math.abs(f - 1.0f) / x9d.a());
                    if (!this.d) {
                        f2 = 1.0f;
                    }
                    if (!(tgc.j(cVar.f6839a, f2, 1.0E-7f))) {
                        cVar.a(f2, RangesKt.coerceAtMost(abs, 1000L));
                        return;
                    } else if ((cVar.getDuration() - cVar.getCurrentPlayTime()) - ((long) 50) > abs) {
                        cVar.a(f2, abs);
                        return;
                    } else {
                        return;
                    }
                }
            }
            if (f < 0.85f) {
                if (x9d.b <= 0.0f) {
                    z2 = false;
                }
                if (!z2) {
                    long abs2 = (long) (Math.abs(f - 0.0f) / x9d.a());
                    if (this.d) {
                        f2 = 1.0f;
                    }
                    if (!(tgc.j(cVar.f6839a, f2, 1.0E-7f))) {
                        cVar.a(f2, RangesKt.coerceAtMost(abs2, 1000L));
                    } else if ((cVar.getDuration() - cVar.getCurrentPlayTime()) - ((long) 50) > abs2) {
                        cVar.a(f2, abs2);
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int, boolean] */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int g() {
        /*
            r4 = this;
            T extends com.oplus.gallery.business_lib.timeline.layout.BaseLayouter r0 = r4.b
            r1 = r0
            com.oplus.aiunit.vision.e72 r1 = (com.oplus.aiunit.vision.e72) r1
            boolean r1 = r1.j0()
            F extends com.oplus.gallery.business_lib.timeline.layout.BaseLayouter r4 = r4.f8249a
            r2 = r4
            com.oplus.aiunit.vision.e72 r2 = (com.oplus.aiunit.vision.e72) r2
            boolean r2 = r2.j0()
            com.oplus.aiunit.vision.e72 r0 = (com.oplus.aiunit.vision.e72) r0
            kotlin.ranges.IntRange r0 = r0.l
            int r0 = r0.getLast()
            int r0 = r0 - r1
            r3 = r4
            com.oplus.aiunit.vision.e72 r3 = (com.oplus.aiunit.vision.e72) r3
            kotlin.ranges.IntRange r3 = r3.l
            int r3 = r3.getLast()
            int r3 = r3 - r2
            com.oplus.aiunit.vision.e72 r4 = (com.oplus.aiunit.vision.e72) r4
            boolean r4 = r4.f
            if (r4 == 0) goto L_0x002d
            int r1 = r1 - r2
            goto L_0x002f
        L_0x002d:
            int r1 = r0 - r3
        L_0x002f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ln1.g():int");
    }

    public final float h() {
        if (!c()) {
            return 1.0f;
        }
        float f = this.j;
        if (f > 0.0f && f < 1.0f) {
            Object animatedValue = this.g.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            return ((Float) animatedValue).floatValue();
        } else if (this.d) {
            return 1.0f - f;
        } else {
            return f;
        }
    }

    public final float i() {
        float f = this.j;
        if (f > 0.0f && f < 1.0f) {
            Object animatedValue = this.h.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            return ((Float) animatedValue).floatValue();
        } else if (this.d) {
            return 1.0f - f;
        } else {
            return f;
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r7v0, types: [int, boolean] */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean j(int r12, int r13) {
        /*
            r11 = this;
            F extends com.oplus.gallery.business_lib.timeline.layout.BaseLayouter r0 = r11.f8249a
            r1 = r0
            com.oplus.aiunit.vision.e72 r1 = (com.oplus.aiunit.vision.e72) r1
            boolean r1 = r1.y()
            r2 = 0
            T extends com.oplus.gallery.business_lib.timeline.layout.BaseLayouter r11 = r11.b
            if (r1 != 0) goto L_0x0017
            r1 = r11
            com.oplus.aiunit.vision.e72 r1 = (com.oplus.aiunit.vision.e72) r1
            boolean r1 = r1.y()
            if (r1 == 0) goto L_0x00c4
        L_0x0017:
            r1 = r0
            com.oplus.aiunit.vision.e72 r1 = (com.oplus.aiunit.vision.e72) r1
            boolean r1 = r1.B()
            if (r1 == 0) goto L_0x00c4
            r1 = r11
            com.oplus.aiunit.vision.e72 r1 = (com.oplus.aiunit.vision.e72) r1
            boolean r1 = r1.B()
            if (r1 == 0) goto L_0x00c4
            com.oplus.aiunit.vision.e72 r11 = (com.oplus.aiunit.vision.e72) r11
            com.oplus.aiunit.vision.e72 r0 = (com.oplus.aiunit.vision.e72) r0
            com.oplus.aiunit.vision.glb r1 = r11.d
            int r1 = r1.b
            com.oplus.aiunit.vision.glb r3 = r0.d
            int r3 = r3.b
            int r1 = r1 - r3
            int r3 = -r1
            boolean r4 = r0.f
            if (r4 == 0) goto L_0x0042
            kotlin.ranges.IntRange r4 = r11.m
            int r4 = r4.getFirst()
            goto L_0x0048
        L_0x0042:
            kotlin.ranges.IntRange r4 = r11.m
            int r4 = r4.getLast()
        L_0x0048:
            boolean r5 = r0.f
            if (r5 == 0) goto L_0x0053
            kotlin.ranges.IntRange r5 = r0.m
            int r5 = r5.getFirst()
            goto L_0x0059
        L_0x0053:
            kotlin.ranges.IntRange r5 = r0.m
            int r5 = r5.getLast()
        L_0x0059:
            boolean r6 = r11.j0()
            boolean r7 = r0.j0()
            kotlin.ranges.IntRange r8 = r11.l
            int r8 = r8.getLast()
            int r8 = r8 - r6
            kotlin.ranges.IntRange r9 = r0.l
            int r9 = r9.getLast()
            int r9 = r9 - r7
            boolean r10 = r0.f
            if (r10 == 0) goto L_0x0075
            int r12 = r12 - r6
            goto L_0x0077
        L_0x0075:
            int r12 = r8 - r12
        L_0x0077:
            if (r10 == 0) goto L_0x007b
            int r13 = r13 - r7
            goto L_0x007d
        L_0x007b:
            int r13 = r9 - r13
        L_0x007d:
            kotlin.ranges.IntRange r11 = r11.p
            int r6 = r11.getFirst()
            int r11 = r11.getLast()
            r7 = 1
            if (r4 > r11) goto L_0x008e
            if (r6 > r4) goto L_0x008e
            r11 = r7
            goto L_0x008f
        L_0x008e:
            r11 = r2
        L_0x008f:
            if (r11 == 0) goto L_0x009b
            if (r13 <= r12) goto L_0x009b
            int r11 = r13 - r12
            if (r11 < r1) goto L_0x0099
            if (r11 <= r8) goto L_0x009b
        L_0x0099:
            r11 = r7
            goto L_0x009c
        L_0x009b:
            r11 = r2
        L_0x009c:
            kotlin.ranges.IntRange r0 = r0.p
            int r1 = r0.getFirst()
            int r0 = r0.getLast()
            if (r5 > r0) goto L_0x00ac
            if (r1 > r5) goto L_0x00ac
            r0 = r7
            goto L_0x00ad
        L_0x00ac:
            r0 = r2
        L_0x00ad:
            if (r0 == 0) goto L_0x00b8
            if (r12 <= r13) goto L_0x00b8
            int r12 = r12 - r13
            if (r12 < r3) goto L_0x00b6
            if (r12 <= r9) goto L_0x00b8
        L_0x00b6:
            r12 = r7
            goto L_0x00b9
        L_0x00b8:
            r12 = r2
        L_0x00b9:
            if (r11 != 0) goto L_0x00c0
            if (r12 == 0) goto L_0x00be
            goto L_0x00c0
        L_0x00be:
            r11 = r2
            goto L_0x00c1
        L_0x00c0:
            r11 = r7
        L_0x00c1:
            if (r11 == 0) goto L_0x00c4
            r2 = r7
        L_0x00c4:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ln1.j(int, int):boolean");
    }

    public abstract void k(float f);

    @Override // com.oplus.aiunit.vision.ow1, com.oplus.aiunit.vision.qna
    public final void setProgress(float f) {
        boolean z;
        float f2 = 0.0f;
        float floatValue = ((Number) tgc.f(Float.valueOf(f), Float.valueOf(0.0f), Float.valueOf(1.0f))).floatValue();
        this.j = floatValue;
        x9d x9d = this.i;
        x9d.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        float f3 = floatValue - x9d.f12018a;
        float abs = Math.abs(f3) / ((float) (currentTimeMillis - x9d.c));
        x9d.a aVar = x9d.e;
        ArrayDeque<Float> arrayDeque = aVar.f12019a;
        arrayDeque.addLast(Float.valueOf(abs));
        if (arrayDeque.size() > 3) {
            arrayDeque.removeFirst();
        }
        aVar.b = CollectionsKt___CollectionsKt.sumOfFloat(arrayDeque);
        x9d.f12018a = floatValue;
        if (x9d.b * f3 <= 0.0f) {
            x9d.d = floatValue;
        }
        x9d.b = f3;
        x9d.c = currentTimeMillis;
        if (c() && Math.abs(x9d.f12018a - x9d.d) > 0.05f) {
            float f4 = this.j;
            int i = (f4 > 0.15f ? 1 : (f4 == 0.15f ? 0 : -1));
            boolean z2 = true;
            b bVar = this.g;
            if (i > 0) {
                if (x9d.b > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    long abs2 = (long) (Math.abs(f4 - 1.0f) / x9d.a());
                    if (!this.d) {
                        f2 = 1.0f;
                    }
                    if (!(tgc.j(bVar.f6839a, f2, 1.0E-7f))) {
                        bVar.a(f2, RangesKt.coerceAtMost(abs2, 1000L));
                    } else if ((bVar.getDuration() - bVar.getCurrentPlayTime()) - ((long) 50) > abs2) {
                        bVar.a(f2, abs2);
                    }
                }
            }
            if (f4 < 0.85f) {
                if (x9d.b <= 0.0f) {
                    z2 = false;
                }
                if (!z2) {
                    long abs3 = (long) (Math.abs(f4 - 0.0f) / x9d.a());
                    if (this.d) {
                        f2 = 1.0f;
                    }
                    if (!(tgc.j(bVar.f6839a, f2, 1.0E-7f))) {
                        bVar.a(f2, RangesKt.coerceAtMost(abs3, 1000L));
                    } else if ((bVar.getDuration() - bVar.getCurrentPlayTime()) - ((long) 50) > abs3) {
                        bVar.a(f2, abs3);
                    }
                }
            }
        }
        k(this.j);
    }
}
