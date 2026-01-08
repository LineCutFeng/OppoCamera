package com.oplus.aiunit.vision;

import android.graphics.PointF;
import androidx.core.util.Pools;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.clb;
import com.oplus.aiunit.vision.dlb;
import com.oplus.aiunit.vision.ehm;
import com.oplus.aiunit.vision.jcc;
import com.oplus.aiunit.vision.kbh;
import com.oplus.gallery.cobox.components.PlaybackState;
import com.oplus.gallery.cobox.solutions.LayoutOrientation;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PushAwayDraggingStrategy.kt */
@SourceDebugExtension({"SMAP\nPushAwayDraggingStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PushAwayDraggingStrategy.kt\ncom/oplus/gallery/cobox/systems/transform/PushAwayDraggingStrategy\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,415:1\n1#2:416\n1620#3,3:417\n1002#3,2:420\n350#3,7:422\n1864#3,3:429\n1002#3,2:432\n350#3,7:434\n1864#3,3:441\n*S KotlinDebug\n*F\n+ 1 PushAwayDraggingStrategy.kt\ncom/oplus/gallery/cobox/systems/transform/PushAwayDraggingStrategy\n*L\n211#1:417,3\n234#1:420,2\n240#1:422,7\n257#1:429,3\n283#1:432,2\n289#1:434,7\n306#1:441,3\n*E\n"})
/* loaded from: classes8.dex */
public class v8i extends pv5 {
    public final ArrayList m = new ArrayList();
    public final Pools.SimplePool<a> n = new Pools.SimplePool<>(10);

    /* compiled from: PushAwayDraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final ra7 f11139a;
        public final tii b;
        public final clb c;
        public final dlb d;

        public a(ra7 ra7, tii tii, clb clb, dlb dlb) {
            Intrinsics.checkNotNullParameter(ra7, Downloads.Impl.COLUMN_APP_DATA);
            Intrinsics.checkNotNullParameter(tii, "bound");
            Intrinsics.checkNotNullParameter(clb, "layout");
            this.f11139a = ra7;
            this.b = tii;
            this.c = clb;
            this.d = dlb;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f11139a, aVar.f11139a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = this.b.hashCode();
            int hashCode2 = (this.c.hashCode() + ((hashCode + (this.f11139a.hashCode() * 31)) * 31)) * 31;
            dlb dlb = this.d;
            if (dlb == null) {
                i = 0;
            } else {
                i = dlb.hashCode();
            }
            return hashCode2 + i;
        }

        public final String toString() {
            return "PositionedEntity(entity=" + this.f11139a + ", bound=" + this.b + ", layout=" + this.c + ", animating=" + this.d + ")";
        }
    }

    /* compiled from: PushAwayDraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11140a;

        static {
            int[] iArr = new int[LayoutOrientation.values().length];
            try {
                iArr[LayoutOrientation.Horizontal.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LayoutOrientation.Vertical.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LayoutOrientation.Unspecified.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f11140a = iArr;
        }
    }

    /* compiled from: PushAwayDraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function1<tii, Unit> {
        final /* synthetic */ dlb $draggableAnimating;
        final /* synthetic */ clb $draggableLayout;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(dlb dlb, clb clb) {
            super(1);
            this.$draggableAnimating = dlb;
            this.$draggableLayout = clb;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(tii tii) {
            invoke(tii);
            return Unit.INSTANCE;
        }

        public final void invoke(tii tii) {
            float f;
            float f2;
            float f3;
            float f4;
            Intrinsics.checkNotNullParameter(tii, "$this$animateLayout");
            dlb dlb = this.$draggableAnimating;
            if (dlb != null) {
                f = dlb.e;
            } else {
                f = this.$draggableLayout.c;
            }
            tii.O3(f);
            dlb dlb2 = this.$draggableAnimating;
            if (dlb2 != null) {
                f2 = dlb2.f;
            } else {
                f2 = this.$draggableLayout.d;
            }
            tii.L4(f2);
            dlb dlb3 = this.$draggableAnimating;
            if (dlb3 != null) {
                f3 = dlb3.g;
            } else {
                f3 = this.$draggableLayout.e;
            }
            tii.V3(f3);
            dlb dlb4 = this.$draggableAnimating;
            if (dlb4 != null) {
                f4 = dlb4.h;
            } else {
                f4 = this.$draggableLayout.f;
            }
            tii.M3(f4);
        }
    }

    /* compiled from: PushAwayDraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function1<tii, Unit> {
        final /* synthetic */ dlb $srcAnimating;
        final /* synthetic */ clb $srcLayout;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(dlb dlb, clb clb) {
            super(1);
            this.$srcAnimating = dlb;
            this.$srcLayout = clb;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(tii tii) {
            invoke(tii);
            return Unit.INSTANCE;
        }

        public final void invoke(tii tii) {
            float f;
            float f2;
            float f3;
            float f4;
            Intrinsics.checkNotNullParameter(tii, "$this$animateLayout");
            dlb dlb = this.$srcAnimating;
            if (dlb != null) {
                f = dlb.e;
            } else {
                f = this.$srcLayout.c;
            }
            tii.O3(f);
            dlb dlb2 = this.$srcAnimating;
            if (dlb2 != null) {
                f2 = dlb2.f;
            } else {
                f2 = this.$srcLayout.d;
            }
            tii.L4(f2);
            dlb dlb3 = this.$srcAnimating;
            if (dlb3 != null) {
                f3 = dlb3.g;
            } else {
                f3 = this.$srcLayout.e;
            }
            tii.V3(f3);
            dlb dlb4 = this.$srcAnimating;
            if (dlb4 != null) {
                f4 = dlb4.h;
            } else {
                f4 = this.$srcLayout.f;
            }
            tii.M3(f4);
        }
    }

    /* compiled from: PushAwayDraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function2<String, ra7, Unit> {
        public static final e INSTANCE = new e();

        public e() {
            super(2);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, ra7 ra7) {
            invoke(str, ra7);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, ra7 ra7) {
            Intrinsics.checkNotNullParameter(str, "name");
            Intrinsics.checkNotNullParameter(ra7, Downloads.Impl.COLUMN_APP_DATA);
            qkm qkm = (qkm) pz9.c(ra7, qkm.f);
            if (qkm != null) {
                qkm.c = false;
            }
        }
    }

    /* compiled from: PushAwayDraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function1<tii, Unit> {
        final /* synthetic */ dlb $draggableAnimating;
        final /* synthetic */ clb $draggableLayout;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(dlb dlb, clb clb) {
            super(1);
            this.$draggableAnimating = dlb;
            this.$draggableLayout = clb;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(tii tii) {
            invoke(tii);
            return Unit.INSTANCE;
        }

        public final void invoke(tii tii) {
            float f;
            float f2;
            float f3;
            float f4;
            Intrinsics.checkNotNullParameter(tii, "$this$animateLayout");
            dlb dlb = this.$draggableAnimating;
            if (dlb != null) {
                f = dlb.e;
            } else {
                f = this.$draggableLayout.c;
            }
            tii.O3(f);
            dlb dlb2 = this.$draggableAnimating;
            if (dlb2 != null) {
                f2 = dlb2.f;
            } else {
                f2 = this.$draggableLayout.d;
            }
            tii.L4(f2);
            dlb dlb3 = this.$draggableAnimating;
            if (dlb3 != null) {
                f3 = dlb3.g;
            } else {
                f3 = this.$draggableLayout.e;
            }
            tii.V3(f3);
            dlb dlb4 = this.$draggableAnimating;
            if (dlb4 != null) {
                f4 = dlb4.h;
            } else {
                f4 = this.$draggableLayout.f;
            }
            tii.M3(f4);
        }
    }

    /* compiled from: PushAwayDraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function1<tii, Unit> {
        final /* synthetic */ PointF $pointInLayout;
        final /* synthetic */ float $srcLayoutHeight;
        final /* synthetic */ float $srcLayoutWidth;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(PointF pointF, float f, float f2) {
            super(1);
            this.$pointInLayout = pointF;
            this.$srcLayoutWidth = f;
            this.$srcLayoutHeight = f2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(tii tii) {
            invoke(tii);
            return Unit.INSTANCE;
        }

        public final void invoke(tii tii) {
            Intrinsics.checkNotNullParameter(tii, "$this$animateLayout");
            tii.O3(this.$pointInLayout.x - (this.$srcLayoutWidth / 2.0f));
            tii.L4(this.$pointInLayout.y - (this.$srcLayoutHeight / 2.0f));
            tii.V3((this.$srcLayoutWidth / 2.0f) + this.$pointInLayout.x);
            tii.M3((this.$srcLayoutHeight / 2.0f) + this.$pointInLayout.y);
        }
    }

    /* compiled from: PushAwayDraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function1<tii, Unit> {
        final /* synthetic */ clb $srcLayout;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(clb clb) {
            super(1);
            this.$srcLayout = clb;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(tii tii) {
            invoke(tii);
            return Unit.INSTANCE;
        }

        public final void invoke(tii tii) {
            Intrinsics.checkNotNullParameter(tii, "$this$animateLayout");
            tii.O3(this.$srcLayout.c);
            tii.L4(this.$srcLayout.d);
            tii.V3(this.$srcLayout.e);
            tii.M3(this.$srcLayout.f);
        }
    }

    /* compiled from: PushAwayDraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function1<tii, Unit> {
        final /* synthetic */ float $draggingLayoutHeight;
        final /* synthetic */ float $draggingLayoutWidth;
        final /* synthetic */ PointF $pointInLayout;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(PointF pointF, float f, float f2) {
            super(1);
            this.$pointInLayout = pointF;
            this.$draggingLayoutWidth = f;
            this.$draggingLayoutHeight = f2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(tii tii) {
            invoke(tii);
            return Unit.INSTANCE;
        }

        public final void invoke(tii tii) {
            Intrinsics.checkNotNullParameter(tii, "$this$animateLayout");
            tii.O3(this.$pointInLayout.x - (this.$draggingLayoutWidth / 2.0f));
            tii.L4(this.$pointInLayout.y - (this.$draggingLayoutHeight / 2.0f));
            tii.V3((this.$draggingLayoutWidth / 2.0f) + this.$pointInLayout.x);
            tii.M3((this.$draggingLayoutHeight / 2.0f) + this.$pointInLayout.y);
        }
    }

    @Override // com.oplus.aiunit.vision.pv5
    public final void c(ra7 ra7) {
        x44 x44;
        Intrinsics.checkNotNullParameter(ra7, "draggingEntity");
        gv5 gv5 = (gv5) pz9.b(ra7, gv5.d);
        String str = gv5.b;
        if (str != null) {
            qa7 qa7 = (qa7) this.h.invoke();
            if (!(qa7 == null || (x44 = qa7.get(str)) == null)) {
                jcc.a aVar = jcc.l;
                jcc jcc = (jcc) pz9.b(ra7, aVar);
                jcc jcc2 = (jcc) pz9.b(x44, aVar);
                jcc2.b = jcc.b;
                jcc2.c = jcc.c;
                jcc2.f = this.b.invoke().floatValue();
                jcc.b = null;
                jcc.c = null;
                jcc.f = this.c.invoke().floatValue();
                ((pt4) pz9.b(x44, pt4.n)).j = Float.NaN;
                kbh.a aVar2 = kbh.g;
                kbh kbh = (kbh) pz9.b(ra7, aVar2);
                kbh kbh2 = (kbh) pz9.b(x44, aVar2);
                kbh2.d(kbh.b);
                kbh2.c(kbh.c);
                kbh2.b(kbh.d);
                kbh.d(PlaybackState.Pause);
                ehm.b bVar = ehm.b.f3695a;
                Intrinsics.checkNotNullParameter(bVar, "<set-?>");
                kbh.c = bVar;
                Intrinsics.checkNotNullParameter(bVar, "<set-?>");
                kbh.d = bVar;
                clb.a aVar3 = clb.t;
                dlb.a aVar4 = dlb.r;
                b(x44, new c((dlb) pz9.c(ra7, aVar4), (clb) pz9.b(ra7, aVar3)), new d((dlb) pz9.c(x44, aVar4), (clb) pz9.b(x44, aVar3)));
            }
            qa7 qa72 = (qa7) this.h.invoke();
            if (qa72 != null) {
                qa72.a(e.INSTANCE);
            }
            gv5.b = null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v18, resolved type: androidx.core.util.Pools$SimplePool<com.oplus.aiunit.vision.v8i$a> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x0235  */
    @Override // com.oplus.aiunit.vision.pv5
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d(com.oplus.aiunit.vision.ra7 r13, float r14, float r15) {
        /*
        // Method dump skipped, instructions count: 571
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.v8i.d(com.oplus.aiunit.vision.ra7, float, float):void");
    }

    @Override // com.oplus.aiunit.vision.pv5
    public final void e(ra7 ra7, ra7 ra72) {
        Intrinsics.checkNotNullParameter(ra7, "draggingEntity");
        Intrinsics.checkNotNullParameter(ra72, "dropEntity");
        c(ra7);
    }

    @Override // com.oplus.aiunit.vision.pv5
    public final boolean f(ra7 ra7, float f2, float f3, boolean z) {
        Intrinsics.checkNotNullParameter(ra7, "srcEntity");
        return z;
    }

    @Override // com.oplus.aiunit.vision.pv5
    public final void g(ra7 ra7, float f2, float f3) {
        Intrinsics.checkNotNullParameter(ra7, "srcEntity");
        ra7 ra72 = this.f8701a;
        if (ra72 != null) {
            ((gv5) pz9.b(ra72, gv5.d)).b = ra7.getName();
        }
        ra7 ra73 = this.f8701a;
        if (ra73 != null) {
            jcc.a aVar = jcc.l;
            jcc jcc = (jcc) pz9.b(ra73, aVar);
            jcc jcc2 = (jcc) pz9.b(ra7, aVar);
            jcc.b = jcc2.b;
            jcc.c = jcc2.c;
            jcc.f = this.d.invoke().floatValue();
            jcc2.b = null;
            jcc2.c = null;
            jcc2.f = this.c.invoke().floatValue();
        }
        ra7 ra74 = this.f8701a;
        if (ra74 != null) {
            clb.a aVar2 = clb.t;
            clb clb = (clb) pz9.b(ra74, aVar2);
            clb clb2 = (clb) pz9.b(ra7, aVar2);
            b(ra74, new h(clb2), new i((PointF) this.i.invoke(Float.valueOf(f2), Float.valueOf(f3)), clb2.e - clb2.c, clb2.f - clb2.d));
        }
        ra7 ra75 = this.f8701a;
        if (ra75 != null) {
            ((pt4) pz9.b(ra75, pt4.n)).j = Float.NaN;
        }
        ra7 ra76 = this.f8701a;
        if (ra76 != null) {
            kbh.a aVar3 = kbh.g;
            kbh kbh = (kbh) pz9.b(ra76, aVar3);
            kbh kbh2 = (kbh) pz9.b(ra7, aVar3);
            kbh.d(kbh2.b);
            kbh.c(kbh2.c);
            kbh.b(kbh2.d);
            kbh2.d(PlaybackState.Pause);
            ehm.b bVar = ehm.b.f3695a;
            Intrinsics.checkNotNullParameter(bVar, "<set-?>");
            kbh2.c = bVar;
            Intrinsics.checkNotNullParameter(bVar, "<set-?>");
            kbh2.d = bVar;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00c9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Integer h(java.util.ArrayList r5, com.oplus.aiunit.vision.v8i.a r6, float r7, float r8) {
        /*
            r4 = this;
            kotlin.jvm.functions.Function0<? extends com.oplus.gallery.cobox.solutions.LayoutOrientation> r4 = r4.g
            java.lang.Object r4 = r4.invoke()
            com.oplus.gallery.cobox.solutions.LayoutOrientation r4 = (com.oplus.gallery.cobox.solutions.LayoutOrientation) r4
            int[] r0 = com.oplus.aiunit.vision.v8i.b.f11140a
            int r4 = r4.ordinal()
            r4 = r0[r4]
            com.oplus.aiunit.vision.tii r6 = r6.b
            r0 = -1
            r1 = 0
            r2 = 1
            r3 = 0
            if (r4 == r2) goto L_0x0079
            r7 = 2
            if (r4 == r7) goto L_0x001d
            goto L_0x00d4
        L_0x001d:
            float r4 = r6.q1()
            int r4 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r4 <= 0) goto L_0x0047
            int r4 = kotlin.collections.CollectionsKt.getLastIndex(r5)
        L_0x0029:
            if (r0 >= r4) goto L_0x006b
            java.lang.Object r6 = r5.get(r4)
            com.oplus.aiunit.vision.v8i$a r6 = (com.oplus.aiunit.vision.v8i.a) r6
            com.oplus.aiunit.vision.tii r6 = r6.b
            float r6 = r6.q1()
            int r6 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r6 <= 0) goto L_0x0040
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto L_0x0062
        L_0x0040:
            int r4 = r4 + -1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            goto L_0x0029
        L_0x0047:
            int r4 = r5.size()
            r6 = r1
        L_0x004c:
            if (r6 >= r4) goto L_0x006b
            java.lang.Object r7 = r5.get(r6)
            com.oplus.aiunit.vision.v8i$a r7 = (com.oplus.aiunit.vision.v8i.a) r7
            com.oplus.aiunit.vision.tii r7 = r7.b
            float r7 = r7.q1()
            int r7 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            if (r7 >= 0) goto L_0x0064
            java.lang.Integer r4 = java.lang.Integer.valueOf(r6)
        L_0x0062:
            r3 = r4
            goto L_0x006b
        L_0x0064:
            int r6 = r6 + 1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
            goto L_0x004c
        L_0x006b:
            if (r3 == 0) goto L_0x00d4
            int r4 = r3.intValue()
            int r5 = kotlin.collections.CollectionsKt.getLastIndex(r5)
            kotlin.ranges.RangesKt.coerceIn(r4, r1, r5)
            goto L_0x00d4
        L_0x0079:
            float r4 = r6.a1()
            int r4 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r4 <= 0) goto L_0x00a3
            int r4 = kotlin.collections.CollectionsKt.getLastIndex(r5)
        L_0x0085:
            if (r0 >= r4) goto L_0x00c7
            java.lang.Object r6 = r5.get(r4)
            com.oplus.aiunit.vision.v8i$a r6 = (com.oplus.aiunit.vision.v8i.a) r6
            com.oplus.aiunit.vision.tii r6 = r6.b
            float r6 = r6.a1()
            int r6 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            if (r6 <= 0) goto L_0x009c
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto L_0x00be
        L_0x009c:
            int r4 = r4 + -1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            goto L_0x0085
        L_0x00a3:
            int r4 = r5.size()
            r6 = r1
        L_0x00a8:
            if (r6 >= r4) goto L_0x00c7
            java.lang.Object r8 = r5.get(r6)
            com.oplus.aiunit.vision.v8i$a r8 = (com.oplus.aiunit.vision.v8i.a) r8
            com.oplus.aiunit.vision.tii r8 = r8.b
            float r8 = r8.a1()
            int r8 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r8 >= 0) goto L_0x00c0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r6)
        L_0x00be:
            r3 = r4
            goto L_0x00c7
        L_0x00c0:
            int r6 = r6 + 1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
            goto L_0x00a8
        L_0x00c7:
            if (r3 == 0) goto L_0x00d4
            int r4 = r3.intValue()
            int r5 = kotlin.collections.CollectionsKt.getLastIndex(r5)
            kotlin.ranges.RangesKt.coerceIn(r4, r1, r5)
        L_0x00d4:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.v8i.h(java.util.ArrayList, com.oplus.aiunit.vision.v8i$a, float, float):java.lang.Integer");
    }
}
