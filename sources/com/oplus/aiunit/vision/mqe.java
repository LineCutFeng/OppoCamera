package com.oplus.aiunit.vision;

import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.dmp.sdk.search.SearchProtocol;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* compiled from: PagingPipeline.kt */
/* loaded from: classes9.dex */
public final class mqe<KEY, DATA> {
    public xah<KEY, DATA> e;

    /* renamed from: a  reason: collision with root package name */
    public final are<KEY, DATA> f7286a = new are<>();
    public final eub<KEY, DATA> b = new eub<>();
    public final gj5<KEY, DATA> c = new gj5<>();
    public final xmd<KEY, DATA> d = new xmd<>();
    public final AtomicBoolean f = new AtomicBoolean(false);

    /* compiled from: PagingPipeline.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ zsb<KEY, DATA> $request;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(zsb<KEY, DATA> zsb) {
            super(0);
            this.$request = zsb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[process] process finished : " + this.$request.a();
        }
    }

    /* compiled from: PagingPipeline.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ zsb<KEY, DATA> $request;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(zsb<KEY, DATA> zsb) {
            super(0);
            this.$request = zsb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[process] failed to process , cause paging is closed , request : " + this.$request.a();
        }
    }

    /* compiled from: PagingPipeline.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ zsb<KEY, DATA> $request;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(zsb<KEY, DATA> zsb) {
            super(0);
            this.$request = zsb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[process] process begin : " + this.$request.a();
        }
    }

    /* compiled from: PagingPipeline.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ xah<KEY, DATA> $context;
        final /* synthetic */ mqe<KEY, DATA> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(mqe<KEY, DATA> mqe, xah<KEY, DATA> xah) {
            super(0);
            this.this$0 = mqe;
            this.$context = xah;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            IntRange intRange;
            IntRange intRange2;
            zsb<KEY, DATA> zsb;
            zsb<KEY, DATA> zsb2;
            are<KEY, DATA> are = this.this$0.f7286a;
            xah<KEY, DATA> xah = this.$context;
            are.getClass();
            Intrinsics.checkNotNullParameter(xah, "context");
            if (are.f2045a.get()) {
                roe.b.a("Paging.PagingStage", null, qqe.INSTANCE);
                return;
            }
            roe roe = roe.b;
            roe.b("Paging.PagingStage", null, new rqe(xah));
            boolean isEmpty = xah.f12033a.f.isEmpty();
            zsb<KEY, DATA> zsb3 = xah.f12033a;
            if (isEmpty) {
                int i = zsb3.e;
                if (i == -1) {
                    roe.a("Paging.PagingStage", null, new zqe(i));
                } else {
                    iqe<KEY, DATA> iqe = zsb3.b;
                    IntRange a2 = are.a(i, iqe.f5603a.f5178a, iqe.b.a());
                    Intrinsics.checkNotNullParameter(a2, "<set-?>");
                    zsb3.f = a2;
                }
            }
            boolean z = !zsb3.g.isEmpty();
            boolean z2 = !zsb3.h.isEmpty();
            iqe<KEY, DATA> iqe2 = zsb3.b;
            if (!z || !z2) {
                IntRange intRange3 = zsb3.f;
                if (intRange3.isEmpty()) {
                    roe.a("Paging.PagingStage", null, tqe.INSTANCE);
                } else {
                    xah<KEY, DATA> xah2 = xah.c;
                    IntRange intRange4 = (xah2 == null || (zsb2 = xah2.f12033a) == null) ? null : zsb2.g;
                    IntRange intRange5 = (xah2 == null || (zsb = xah2.f12033a) == null) ? null : zsb.h;
                    int a3 = iqe2.b.a();
                    boolean z3 = (!(intRange3.getFirst() - (intRange4 != null ? intRange4.getFirst() : 0) < 50) || !(intRange4 == null || intRange4.isEmpty() || intRange4.getFirst() > 0)) && (!((intRange4 != null ? intRange4.getLast() : 0) - intRange3.getLast() < 50) || !(intRange4 == null || intRange4.isEmpty() || intRange4.getLast() < a3 + -1));
                    boolean z4 = intRange4 != null && intRange4.getLast() < a3;
                    boolean z5 = intRange5 != null && intRange5.getLast() < a3;
                    if (!z4 || !z5 || !z3) {
                        int i2 = zsb3.e;
                        if (i2 == -1) {
                            roe.a("Paging.PagingStage", null, new vqe(i2));
                        } else {
                            hqe hqe = iqe2.f5603a;
                            IntRange a4 = are.a(i2, hqe.b, a3);
                            Intrinsics.checkNotNullParameter(a4, "<set-?>");
                            zsb3.g = a4;
                            IntRange a5 = are.a(i2, hqe.c, a3);
                            Intrinsics.checkNotNullParameter(a5, "<set-?>");
                            zsb3.h = a5;
                        }
                    } else if (intRange4 != null) {
                        Intrinsics.checkNotNullParameter(intRange4, "<set-?>");
                        zsb3.g = intRange4;
                        if (intRange5 != null) {
                            Intrinsics.checkNotNullParameter(intRange5, "<set-?>");
                            zsb3.h = intRange5;
                            roe.b("Paging.PagingStage", null, new uqe(intRange3, intRange4, intRange5, a3));
                        }
                    }
                }
            }
            IntRange intRange6 = zsb3.f;
            if (intRange6.isEmpty()) {
                roe.a("Paging.PagingStage", null, wqe.INSTANCE);
            } else {
                IntRange intRange7 = zsb3.g;
                if (intRange7.isEmpty()) {
                    roe.a("Paging.PagingStage", null, xqe.INSTANCE);
                } else {
                    IntRange intRange8 = zsb3.h;
                    if (intRange8.isEmpty()) {
                        roe.a("Paging.PagingStage", null, yqe.INSTANCE);
                    } else {
                        z55<DATA> z55 = zsb3.i;
                        if (z55 == null || (intRange = z55.c) == null) {
                            intRange = IntRange.Companion.getEMPTY();
                        }
                        int i3 = iqe2.f5603a.d;
                        if (intRange.isEmpty()) {
                            int last = (intRange6.getLast() + intRange6.getFirst()) / 2;
                            int i4 = i3 / 2;
                            int min = Math.min(i4, last - intRange8.getFirst());
                            int min2 = Math.min(i4, intRange8.getLast() - last);
                            int i5 = last - min;
                            int i6 = last + min2;
                            if (!(i3 % 2 == 0 || min == min2)) {
                                i6++;
                            }
                            intRange2 = new IntRange(Math.max(intRange8.getFirst(), i5), Math.min(intRange8.getLast(), i6));
                        } else if (!e3b.c(intRange, intRange6)) {
                            intRange2 = are.b(intRange, intRange6, intRange8, i3);
                        } else if (!e3b.c(intRange, intRange7)) {
                            intRange2 = are.b(intRange, intRange7, intRange8, i3);
                        } else if (!e3b.c(intRange, intRange8)) {
                            intRange2 = are.b(intRange, intRange8, intRange8, i3);
                        } else {
                            intRange2 = IntRange.Companion.getEMPTY();
                        }
                        Intrinsics.checkNotNullParameter(intRange2, "<set-?>");
                        xah.b = intRange2;
                    }
                }
            }
            roe.b("Paging.PagingStage", null, new sqe(xah));
        }
    }

    /* compiled from: PagingPipeline.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<Unit> {
        final /* synthetic */ xah<KEY, DATA> $context;
        final /* synthetic */ mqe<KEY, DATA> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(mqe<KEY, DATA> mqe, xah<KEY, DATA> xah) {
            super(0);
            this.this$0 = mqe;
            this.$context = xah;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:41:0x0128, code lost:
            if (r6 != null) goto L_0x012b;
         */
        /* JADX WARNING: Removed duplicated region for block: B:40:0x0120  */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke() {
            /*
            // Method dump skipped, instructions count: 417
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.mqe.e.invoke():void");
        }
    }

    /* compiled from: PagingPipeline.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[process] skip process , cause data loaded is null";
        }
    }

    /* compiled from: PagingPipeline.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[process] skip process,cause data range & version not changed & isFocusHint = false}";
        }
    }

    /* compiled from: PagingPipeline.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<Unit> {
        final /* synthetic */ xah<KEY, DATA> $context;
        final /* synthetic */ mqe<KEY, DATA> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(mqe<KEY, DATA> mqe, xah<KEY, DATA> xah) {
            super(0);
            this.this$0 = mqe;
            this.$context = xah;
        }

        /* JADX WARNING: Removed duplicated region for block: B:119:0x02cf  */
        /* JADX WARNING: Removed duplicated region for block: B:145:0x0381  */
        /* JADX WARNING: Removed duplicated region for block: B:164:0x0401  */
        /* JADX WARNING: Removed duplicated region for block: B:170:0x0411 A[ADDED_TO_REGION] */
        /* JADX WARNING: Removed duplicated region for block: B:178:0x0299 A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:181:0x0274 A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:185:0x02d2 A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:66:0x0165  */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke() {
            /*
            // Method dump skipped, instructions count: 1093
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.mqe.h.invoke():void");
        }
    }

    /* compiled from: PagingPipeline.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[process] skip process , cause result is null";
        }
    }

    /* compiled from: PagingPipeline.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<Unit> {
        final /* synthetic */ xah<KEY, DATA> $context;
        final /* synthetic */ mqe<KEY, DATA> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(mqe<KEY, DATA> mqe, xah<KEY, DATA> xah) {
            super(0);
            this.this$0 = mqe;
            this.$context = xah;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            xmd<KEY, DATA> xmd = this.this$0.d;
            xah<KEY, DATA> xah = this.$context;
            xmd.getClass();
            Intrinsics.checkNotNullParameter(xah, "context");
            if (xmd.f12186a.get()) {
                roe.b.a("Paging.NotifyingStage", null, tmd.INSTANCE);
                return;
            }
            roe roe = roe.b;
            roe.b("Paging.NotifyingStage", null, new umd(xah));
            m55<KEY, DATA> m55 = xah.d;
            if (m55 == null) {
                roe.a("Paging.NotifyingStage", null, vmd.INSTANCE);
                return;
            }
            iqe<KEY, DATA> iqe = xah.f12033a.b;
            iqe.d.execute(new pmd(xah, xmd, m55, iqe.f));
        }
    }

    public final void a(zsb<KEY, DATA> zsb) {
        zsb<KEY, DATA> zsb2;
        String str;
        z55<DATA> z55;
        IntRange intRange;
        IntRange intRange2;
        Long l;
        Long l2;
        zsb<KEY, DATA> zsb3;
        Intrinsics.checkNotNullParameter(zsb, SearchProtocol.ARG_REQUEST);
        if (this.f.get()) {
            roe.b.a("Paging.PagingPipeline", null, new b(zsb));
            return;
        }
        roe roe = roe.b;
        roe.b("Paging.PagingPipeline", null, new c(zsb));
        xah<KEY, DATA> xah = new xah<>(zsb);
        xah.c = this.e;
        qi8.b("Paging.PagingPipeline.pagingStage.process." + xah.a(), new d(this, xah));
        qi8.b("Paging.PagingPipeline.loadingStage.process." + xah.a(), new e(this, xah));
        zsb<KEY, DATA> zsb4 = xah.f12033a;
        if (zsb4.i == null) {
            roe.a("Paging.PagingPipeline", null, f.INSTANCE);
            return;
        }
        xah<KEY, DATA> xah2 = xah.c;
        if (xah2 != null) {
            zsb2 = xah2.f12033a;
        } else {
            zsb2 = null;
        }
        if (zsb2 != null) {
            str = zsb2.c;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(zsb4.c, str)) {
            z55 = zsb4.j;
        } else {
            xah<KEY, DATA> xah3 = xah.c;
            if (xah3 == null || (zsb3 = xah3.f12033a) == null) {
                z55 = null;
            } else {
                z55 = zsb3.i;
            }
        }
        z55<DATA> z552 = zsb4.i;
        if (z552 != null) {
            intRange = z552.c;
        } else {
            intRange = null;
        }
        if (z55 != null) {
            intRange2 = z55.c;
        } else {
            intRange2 = null;
        }
        boolean areEqual = Intrinsics.areEqual(intRange, intRange2);
        if (z552 != null) {
            l = Long.valueOf(z552.f12846a);
        } else {
            l = null;
        }
        if (z55 != null) {
            l2 = Long.valueOf(z55.f12846a);
        } else {
            l2 = null;
        }
        boolean areEqual2 = Intrinsics.areEqual(l, l2);
        boolean z = zsb4.f13122a.e;
        if (!areEqual || !areEqual2 || z) {
            qi8.b("Paging.PagingPipeline.diffStage.process." + xah.a(), new h(this, xah));
            if (xah.d == null) {
                roe.a("Paging.PagingPipeline", null, i.INSTANCE);
                return;
            }
            qi8.b("Paging.PagingPipeline.notifyingStage.process." + xah.a(), new j(this, xah));
            this.e = xah;
            xah.c = null;
            roe.b("Paging.PagingPipeline", null, new a(zsb));
            return;
        }
        g gVar = g.INSTANCE;
        roe.getClass();
        Intrinsics.checkNotNullParameter("Paging.PagingPipeline", TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(gVar, "msgBlock");
        roe.f6003a.b(null, gVar);
    }
}
