package com.oplus.aiunit.vision;

import android.graphics.PointF;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.clb;
import com.oplus.aiunit.vision.dlb;
import com.oplus.aiunit.vision.ehm;
import com.oplus.aiunit.vision.jcc;
import com.oplus.aiunit.vision.kbh;
import com.oplus.gallery.cobox.components.PlaybackState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ReplaceDraggingStrategy.kt */
@SourceDebugExtension({"SMAP\nReplaceDraggingStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReplaceDraggingStrategy.kt\ncom/oplus/gallery/cobox/systems/transform/ReplaceDraggingStrategy\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,338:1\n1#2:339\n*E\n"})
/* loaded from: classes8.dex */
public class jui extends pv5 {

    /* compiled from: ReplaceDraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<tii, Unit> {
        final /* synthetic */ dlb $draggableAnimating;
        final /* synthetic */ clb $draggableLayout;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(dlb dlb, clb clb) {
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

    /* compiled from: ReplaceDraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<tii, Unit> {
        final /* synthetic */ dlb $srcAnimating;
        final /* synthetic */ clb $srcLayout;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(dlb dlb, clb clb) {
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

    /* compiled from: ReplaceDraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function1<tii, Unit> {
        public static final c INSTANCE = new c();

        public c() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(tii tii) {
            invoke(tii);
            return Unit.INSTANCE;
        }

        public final void invoke(tii tii) {
            Intrinsics.checkNotNullParameter(tii, "$this$updateLayout");
            tii.O3(0.0f);
            tii.V3(-1.0f);
            tii.L4(0.0f);
            tii.M3(-1.0f);
        }
    }

    /* compiled from: ReplaceDraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function2<String, ra7, Unit> {
        public static final d INSTANCE = new d();

        public d() {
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

    /* compiled from: ReplaceDraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function1<tii, Unit> {
        final /* synthetic */ dlb $draggableAnimating;
        final /* synthetic */ clb $draggableLayout;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(dlb dlb, clb clb) {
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

    /* compiled from: ReplaceDraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function1<tii, Unit> {
        final /* synthetic */ PointF $pointInLayout;
        final /* synthetic */ float $srcLayoutHeight;
        final /* synthetic */ float $srcLayoutWidth;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(PointF pointF, float f, float f2) {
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
            tii.V3((this.$srcLayoutWidth / 2.0f) + this.$pointInLayout.x);
            tii.L4(this.$pointInLayout.y - (this.$srcLayoutHeight / 2.0f));
            tii.M3((this.$srcLayoutHeight / 2.0f) + this.$pointInLayout.y);
        }
    }

    /* compiled from: ReplaceDraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function2<String, ra7, Unit> {
        public static final g INSTANCE = new g();

        public g() {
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

    /* compiled from: ReplaceDraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function1<tii, Unit> {
        final /* synthetic */ dlb $draggableAnimating;
        final /* synthetic */ clb $draggableLayout;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(dlb dlb, clb clb) {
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

    /* compiled from: ReplaceDraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function1<tii, Unit> {
        final /* synthetic */ dlb $dropAnimating;
        final /* synthetic */ clb $dropLayout;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(dlb dlb, clb clb) {
            super(1);
            this.$dropAnimating = dlb;
            this.$dropLayout = clb;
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
            dlb dlb = this.$dropAnimating;
            if (dlb != null) {
                f = dlb.e;
            } else {
                f = this.$dropLayout.c;
            }
            tii.O3(f);
            dlb dlb2 = this.$dropAnimating;
            if (dlb2 != null) {
                f2 = dlb2.f;
            } else {
                f2 = this.$dropLayout.d;
            }
            tii.L4(f2);
            dlb dlb3 = this.$dropAnimating;
            if (dlb3 != null) {
                f3 = dlb3.g;
            } else {
                f3 = this.$dropLayout.e;
            }
            tii.V3(f3);
            dlb dlb4 = this.$dropAnimating;
            if (dlb4 != null) {
                f4 = dlb4.h;
            } else {
                f4 = this.$dropLayout.f;
            }
            tii.M3(f4);
        }
    }

    /* compiled from: ReplaceDraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function1<tii, Unit> {
        public static final j INSTANCE = new j();

        public j() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(tii tii) {
            invoke(tii);
            return Unit.INSTANCE;
        }

        public final void invoke(tii tii) {
            Intrinsics.checkNotNullParameter(tii, "$this$updateLayout");
            tii.O3(0.0f);
            tii.V3(-1.0f);
            tii.L4(0.0f);
            tii.M3(-1.0f);
        }
    }

    /* compiled from: ReplaceDraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function2<String, ra7, Unit> {
        public static final k INSTANCE = new k();

        public k() {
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

    /* compiled from: ReplaceDraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function1<tii, Unit> {
        final /* synthetic */ clb $srcLayout;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(clb clb) {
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

    /* compiled from: ReplaceDraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function1<tii, Unit> {
        final /* synthetic */ float $draggingLayoutHeight;
        final /* synthetic */ float $draggingLayoutWidth;
        final /* synthetic */ PointF $pointInLayout;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(PointF pointF, float f, float f2) {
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
            tii.V3((this.$draggingLayoutWidth / 2.0f) + this.$pointInLayout.x);
            tii.L4(this.$pointInLayout.y - (this.$draggingLayoutHeight / 2.0f));
            tii.M3((this.$draggingLayoutHeight / 2.0f) + this.$pointInLayout.y);
        }
    }

    /* compiled from: ReplaceDraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function2<String, ra7, Unit> {
        public static final n INSTANCE = new n();

        public n() {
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
            Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(ra7, Downloads.Impl.COLUMN_APP_DATA);
            qkm qkm = (qkm) pz9.c(ra7, qkm.f);
            if (qkm != null) {
                qkm.c = false;
            }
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
                jcc.b = null;
                jcc.c = null;
                jcc.f = this.c.invoke().floatValue();
                a(x44, this.d.invoke().floatValue(), this.b.invoke().floatValue());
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
                b(x44, new a((dlb) pz9.c(ra7, aVar4), (clb) pz9.b(ra7, aVar3)), new b((dlb) pz9.c(x44, aVar4), (clb) pz9.b(x44, aVar3)));
                h(ra7, c.INSTANCE);
            }
            qa7 qa72 = (qa7) this.h.invoke();
            if (qa72 != null) {
                qa72.a(d.INSTANCE);
            }
            gv5.b = null;
        }
    }

    @Override // com.oplus.aiunit.vision.pv5
    public final void d(ra7 ra7, float f2, float f3) {
        String str;
        qa7 qa7;
        x44 x44;
        qkm qkm;
        Intrinsics.checkNotNullParameter(ra7, "draggingEntity");
        ra7 ra72 = this.f8701a;
        if (ra72 != null && (str = ((gv5) pz9.b(ra72, gv5.d)).b) != null && (qa7 = (qa7) this.h.invoke()) != null && (x44 = qa7.get(str)) != null) {
            clb.a aVar = clb.t;
            clb clb = (clb) pz9.b(x44, aVar);
            b(ra72, new e((dlb) pz9.c(ra72, dlb.r), (clb) pz9.b(ra72, aVar)), new f((PointF) this.i.invoke(Float.valueOf(f2), Float.valueOf(f3)), clb.e - clb.c, clb.f - clb.d));
            qa7 qa72 = (qa7) this.h.invoke();
            if (qa72 != null) {
                qa72.a(g.INSTANCE);
            }
            ra7 ra73 = (ra7) this.k.invoke(Float.valueOf(f2), Float.valueOf(f3));
            if (ra73 != null && (qkm = (qkm) pz9.c(ra73, qkm.f)) != null) {
                qkm.c = true;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pv5
    public final void e(ra7 ra7, ra7 ra72) {
        x44 x44;
        Intrinsics.checkNotNullParameter(ra7, "draggingEntity");
        Intrinsics.checkNotNullParameter(ra72, "dropEntity");
        gv5 gv5 = (gv5) pz9.b(ra7, gv5.d);
        String str = gv5.b;
        if (str != null) {
            boolean z = !Intrinsics.areEqual(ra7.getName(), str);
            qa7 qa7 = (qa7) this.h.invoke();
            if (!(qa7 == null || (x44 = qa7.get(str)) == null)) {
                jcc.a aVar = jcc.l;
                jcc jcc = (jcc) pz9.b(ra7, aVar);
                jcc jcc2 = (jcc) pz9.b(x44, aVar);
                jcc jcc3 = (jcc) pz9.b(ra72, aVar);
                jcc2.b = jcc3.b;
                jcc2.c = jcc3.c;
                jcc2.f = jcc3.f;
                jcc2.h = false;
                jcc2.g = false;
                jcc2.i = false;
                jcc2.j = false;
                jcc3.b = jcc.b;
                jcc3.c = jcc.c;
                jcc3.h = false;
                jcc3.g = false;
                jcc3.i = false;
                jcc3.j = false;
                jcc.b = null;
                jcc.c = null;
                jcc.f = this.c.invoke().floatValue();
                a(x44, this.c.invoke().floatValue(), this.b.invoke().floatValue());
                a(ra72, this.d.invoke().floatValue(), this.b.invoke().floatValue());
                kbh.a aVar2 = kbh.g;
                kbh kbh = (kbh) pz9.b(ra7, aVar2);
                kbh kbh2 = (kbh) pz9.b(x44, aVar2);
                kbh kbh3 = (kbh) pz9.b(ra72, aVar2);
                kbh2.d(kbh3.b);
                kbh2.c(kbh3.c);
                kbh2.b(kbh3.d);
                kbh3.d(kbh.b);
                kbh3.c(kbh.c);
                kbh3.b(kbh.d);
                kbh.d(PlaybackState.Pause);
                ehm.b bVar = ehm.b.f3695a;
                Intrinsics.checkNotNullParameter(bVar, "<set-?>");
                kbh.c = bVar;
                Intrinsics.checkNotNullParameter(bVar, "<set-?>");
                kbh.d = bVar;
                clb.a aVar3 = clb.t;
                dlb.a aVar4 = dlb.r;
                b(ra72, new h((dlb) pz9.c(ra7, aVar4), (clb) pz9.b(ra7, aVar3)), new i((dlb) pz9.c(ra72, aVar4), (clb) pz9.b(ra72, aVar3)));
                h(ra7, j.INSTANCE);
            }
            qa7 qa72 = (qa7) this.h.invoke();
            if (qa72 != null) {
                qa72.a(k.INSTANCE);
            }
            gv5.b = null;
            if (z) {
                this.l.invoke();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pv5
    public final boolean f(ra7 ra7, float f2, float f3, boolean z) {
        Intrinsics.checkNotNullParameter(ra7, "srcEntity");
        if (z || Intrinsics.areEqual(ra7, this.k.invoke(Float.valueOf(f2), Float.valueOf(f3)))) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.pv5
    public final void g(ra7 ra7, float f2, float f3) {
        Intrinsics.checkNotNullParameter(ra7, "srcEntity");
        ra7 ra72 = this.f8701a;
        if (ra72 != null) {
            ((gv5) pz9.b(ra72, gv5.d)).b = ra7.getName();
        }
        ra7 ra73 = this.f8701a;
        qkm qkm = null;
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
            b(ra74, new l(clb2), new m((PointF) this.i.invoke(Float.valueOf(f2), Float.valueOf(f3)), clb2.e - clb2.c, clb2.f - clb2.d));
            ((pt4) pz9.b(ra74, pt4.n)).j = Float.NaN;
        }
        ra7 ra75 = this.f8701a;
        if (ra75 != null) {
            kbh.a aVar3 = kbh.g;
            kbh kbh = (kbh) pz9.b(ra75, aVar3);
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
        qa7 qa7 = (qa7) this.h.invoke();
        if (qa7 != null) {
            qa7.a(n.INSTANCE);
        }
        ra7 ra76 = (ra7) this.k.invoke(Float.valueOf(f2), Float.valueOf(f3));
        if (ra76 != null) {
            qkm = (qkm) pz9.c(ra76, qkm.f);
        }
        if (qkm != null) {
            qkm.c = true;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h(com.oplus.aiunit.vision.ra7 r8, kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.tii, kotlin.Unit> r9) {
        /*
            r7 = this;
            com.oplus.aiunit.vision.tii r0 = new com.oplus.aiunit.vision.tii
            r0.<init>()
            r9.invoke(r0)
            com.oplus.aiunit.vision.clb$a r9 = com.oplus.aiunit.vision.clb.t
            com.oplus.aiunit.vision.nn4 r8 = com.oplus.aiunit.vision.pz9.b(r8, r9)
            com.oplus.aiunit.vision.clb r8 = (com.oplus.aiunit.vision.clb) r8
            float r9 = r8.c
            float[] r0 = r0.f8797a
            r1 = 0
            r2 = r0[r1]
            int r9 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            r3 = 1
            if (r9 != 0) goto L_0x001e
            r9 = r3
            goto L_0x001f
        L_0x001e:
            r9 = r1
        L_0x001f:
            r4 = 3
            r5 = 2
            if (r9 == 0) goto L_0x004d
            float r9 = r8.d
            r6 = r0[r3]
            int r9 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r9 != 0) goto L_0x002d
            r9 = r3
            goto L_0x002e
        L_0x002d:
            r9 = r1
        L_0x002e:
            if (r9 == 0) goto L_0x004d
            float r9 = r8.e
            r6 = r0[r5]
            int r9 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r9 != 0) goto L_0x003a
            r9 = r3
            goto L_0x003b
        L_0x003a:
            r9 = r1
        L_0x003b:
            if (r9 == 0) goto L_0x004d
            float r9 = r8.f
            r6 = r0[r4]
            int r9 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r9 != 0) goto L_0x0047
            r9 = r3
            goto L_0x0048
        L_0x0047:
            r9 = r1
        L_0x0048:
            if (r9 != 0) goto L_0x004b
            goto L_0x004d
        L_0x004b:
            r9 = r1
            goto L_0x004e
        L_0x004d:
            r9 = r3
        L_0x004e:
            if (r9 == 0) goto L_0x008a
            r8.c = r2
            r9 = r0[r3]
            r8.d = r9
            r9 = r0[r5]
            r8.e = r9
            r9 = r0[r4]
            r8.f = r9
            kotlin.jvm.functions.Function0<? extends com.oplus.aiunit.vision.k38> r7 = r7.f
            java.lang.Object r7 = r7.invoke()
            com.oplus.aiunit.vision.k38 r7 = (com.oplus.aiunit.vision.k38) r7
            r9 = r0[r1]
            float r1 = r7.b()
            float r9 = r9 / r1
            r8.g = r9
            r9 = r0[r3]
            float r1 = r7.a()
            float r9 = r9 / r1
            r8.h = r9
            r9 = r0[r5]
            float r1 = r7.b()
            float r9 = r9 / r1
            r8.i = r9
            r9 = r0[r4]
            float r7 = r7.a()
            float r9 = r9 / r7
            r8.j = r9
        L_0x008a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jui.h(com.oplus.aiunit.vision.ra7, kotlin.jvm.functions.Function1):void");
    }
}
