package com.oplus.aiunit.vision;

import androidx.annotation.VisibleForTesting;
import androidx.core.math.MathUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: SlidingShowPagingManager.kt */
/* loaded from: classes10.dex */
public final class vtk {

    /* renamed from: a  reason: collision with root package name */
    public int f11414a;
    public int b;
    public int c;
    public com.oplus.gallery.framework.abilities.data.model.a<qlc> m;
    public Job o;
    public vei d = new vei(-1, -1);
    public vei e = new vei(-1, -1);
    public vei f = new vei(-1, -1);
    public vei g = new vei(-1, -1);
    public List<qlc> h = new ArrayList();
    public int i = -1;
    public Function1<? super Integer, Unit> j = e.INSTANCE;
    public Function1<? super vei, Unit> k = d.INSTANCE;
    public Function1<? super vei, Unit> l = f.INSTANCE;
    public Function1<? super Function1<? super Continuation<? super Unit>, ? extends Object>, ? extends Job> n = c.INSTANCE;
    public boolean p = true;
    public final Channel<a> q = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
    public final Flow<b> r = FlowKt.flow(new g(this, null));

    /* compiled from: SlidingShowPagingManager.kt */
    @VisibleForTesting
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final vei f11415a;
        public final vei b;
        public List<? extends qlc> c;
        public List<? extends qlc> d;
        public final vei e;
        public final vei f;
        public final vei g;

        public a(vei vei, vei vei2, List<? extends qlc> list, List<? extends qlc> list2) {
            Intrinsics.checkNotNullParameter(vei, "oldRange");
            Intrinsics.checkNotNullParameter(vei2, "newRange");
            Intrinsics.checkNotNullParameter(list, "insertToFirst");
            Intrinsics.checkNotNullParameter(list2, "insertToLast");
            this.f11415a = vei;
            this.b = vei2;
            this.c = list;
            this.d = list2;
            int i = vei2.f11210a;
            int i2 = vei2.b;
            int i3 = vei.f11210a;
            int i4 = vei.b;
            if (i > i3 && i2 > i4) {
                this.e = new vei(-1, -1);
                this.f = new vei(Integer.max(i4 + 1, i), i2);
                this.g = new vei(i, i4);
            } else if (i < i3 && i2 < i4) {
                this.e = new vei(i, Math.min(i3 - 1, i2));
                this.f = new vei(-1, -1);
                this.g = new vei(i3, i2);
            } else if (i <= i3 && i2 >= i4) {
                this.e = new vei(i, i3 - 1);
                this.f = new vei(i4 + 1, i2);
                this.g = new vei(i3, i4);
            } else if (i >= i3 && i2 <= i4) {
                this.e = new vei(-1, -1);
                this.f = new vei(-1, -1);
                this.g = new vei(i, i2);
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f11415a, aVar.f11415a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            return this.d.hashCode() + ra3.a(this.c, (hashCode + (this.f11415a.hashCode() * 31)) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ReloadInfo(oldRange=");
            sb.append(this.f11415a);
            sb.append(", newRange=");
            sb.append(this.b);
            sb.append(", insertToFirst=");
            sb.append(this.c);
            sb.append(", insertToLast=");
            return irl.a(sb, this.d, ')');
        }
    }

    /* compiled from: SlidingShowPagingManager.kt */
    @VisibleForTesting
    /* loaded from: classes10.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final long f11416a;
        public final int b;
        public final a c;

        public b(long j, int i, a aVar) {
            this.f11416a = j;
            this.b = i;
            this.c = aVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f11416a == bVar.f11416a && this.b == bVar.b && Intrinsics.areEqual(this.c, bVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int a2 = l65.a(this.b, Long.hashCode(this.f11416a) * 31, 31);
            a aVar = this.c;
            if (aVar == null) {
                i = 0;
            } else {
                i = aVar.hashCode();
            }
            return a2 + i;
        }

        public final String toString() {
            return "ReloadResult(version=" + this.f11416a + ", count=" + this.b + ", reloadInfo=" + this.c + ')';
        }
    }

    /* compiled from: SlidingShowPagingManager.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<Function1<? super Continuation<? super Unit>, ? extends Object>, CompletableJob> {
        public static final c INSTANCE = new c();

        public c() {
            super(1);
        }

        public final CompletableJob invoke(Function1<? super Continuation<? super Unit>, ? extends Object> function1) {
            Intrinsics.checkNotNullParameter(function1, "it");
            return JobKt.Job$default((Job) null, 1, (Object) null);
        }
    }

    /* compiled from: SlidingShowPagingManager.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<vei, Unit> {
        public static final d INSTANCE = new d();

        public d() {
            super(1);
        }

        public final void invoke(vei vei) {
            Intrinsics.checkNotNullParameter(vei, "it");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(vei vei) {
            invoke(vei);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SlidingShowPagingManager.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function1<Integer, Unit> {
        public static final e INSTANCE = new e();

        public e() {
            super(1);
        }

        public final void invoke(int i) {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SlidingShowPagingManager.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function1<vei, Unit> {
        public static final f INSTANCE = new f();

        public f() {
            super(1);
        }

        public final void invoke(vei vei) {
            Intrinsics.checkNotNullParameter(vei, "it");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(vei vei) {
            invoke(vei);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SlidingShowPagingManager.kt */
    @DebugMetadata(c = "com.oplus.gallery.slidingshow_page.viewmodel.SlidingShowPagingManager$reloadFlow$1", f = "SlidingShowPagingManager.kt", i = {0, 0, 1, 1}, l = {291, 294}, m = "invokeSuspend", n = {"$this$flow", "reloadInfo", "$this$flow", "reloadInfo"}, s = {"L$0", "L$1", "L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nSlidingShowPagingManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlidingShowPagingManager.kt\ncom/oplus/gallery/slidingshow_page/viewmodel/SlidingShowPagingManager$reloadFlow$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,499:1\n1#2:500\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class g extends SuspendLambda implements Function2<FlowCollector<? super b>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ vtk this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(vtk vtk, Continuation<? super g> continuation) {
            super(2, continuation);
            this.this$0 = vtk;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = new g(this.this$0, continuation);
            gVar.L$0 = obj;
            return gVar;
        }

        /* JADX WARNING: Can't wrap try/catch for region: R(17:61|13|(1:15)|16|19|(1:21)|22|63|23|(1:25)|26|29|(1:31)|32|(2:34|(1:36))(10:37|(1:39)|40|(3:42|(1:44)|45)|46|(1:48)|49|(3:51|(1:53)|54)|55|(1:57))|58|(0)) */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x0099, code lost:
            r0 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x009a, code lost:
            r11 = kotlin.Result.Companion;
            r0 = kotlin.Result.m99constructorimpl(kotlin.ResultKt.createFailure(r0));
         */
        /* JADX WARNING: Removed duplicated region for block: B:11:0x0047  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
            // Method dump skipped, instructions count: 384
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vtk.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(FlowCollector<? super b> flowCollector, Continuation<? super Unit> continuation) {
            return ((g) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final vei a(int i, int i2) {
        int i3 = this.i - 1;
        int clamp = MathUtils.clamp(i - (i2 / 2), 0, i3);
        int clamp2 = MathUtils.clamp((clamp + i2) - 1, 0, i3);
        if (clamp2 == i3) {
            clamp = MathUtils.clamp((clamp2 - i2) + 1, 0, i3);
        }
        return new vei(clamp, clamp2);
    }
}
