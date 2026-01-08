package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.nt5;
import com.oplus.aiunit.vision.o5n;
import com.oplus.aiunit.vision.rn;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CommonModelLoadingTemplate.kt */
@SourceDebugExtension({"SMAP\nCommonModelLoadingTemplate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonModelLoadingTemplate.kt\ncom/oplus/gallery/framework/abilities/download/template/CommonModelLoadingTemplate\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,196:1\n1855#2,2:197\n*S KotlinDebug\n*F\n+ 1 CommonModelLoadingTemplate.kt\ncom/oplus/gallery/framework/abilities/download/template/CommonModelLoadingTemplate\n*L\n164#1:197,2\n*E\n"})
/* loaded from: classes9.dex */
public abstract class hm4 extends b3d {
    public final tt7 h;
    public final tt7 i;
    public final tt7 j;
    public final tt7 k;
    public final tt7 l;
    public final tt7 m;
    public final tt7 n;
    public final tt7 o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r = LazyKt.lazy(new c(this));

    /* compiled from: CommonModelLoadingTemplate.kt */
    /* loaded from: classes9.dex */
    public interface a extends rn.a {
        void a();

        void b(c5i c5i);
    }

    /* compiled from: CommonModelLoadingTemplate.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<nt5> {
        final /* synthetic */ Context $context;
        final /* synthetic */ y1d $modelConfig;
        final /* synthetic */ hm4 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, hm4 hm4, y1d y1d) {
            super(0);
            this.$context = context;
            this.this$0 = hm4;
            this.$modelConfig = y1d;
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$0(hm4 hm4, long j, long j2, boolean z) {
            int i;
            Intrinsics.checkNotNullParameter(hm4, "this$0");
            if (j2 > 0) {
                i = (int) ((j * ((long) 100)) / j2);
            } else {
                i = 0;
            }
            hm4.getClass();
            hm4.g(new tn(i));
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$1(hm4 hm4, c5i c5i) {
            Intrinsics.checkNotNullParameter(hm4, "this$0");
            Intrinsics.checkNotNullParameter(c5i, "result");
            if (c5i.b) {
                hm4.g(lm4.INSTANCE);
                return;
            }
            hm4.getClass();
            Intrinsics.checkNotNullParameter(c5i, "result");
            hm4.g(new km4(c5i));
        }

        @Override // kotlin.jvm.functions.Function0
        public final nt5 invoke() {
            Context context = this.$context;
            String m = this.this$0.m();
            qpi qpi = this.$modelConfig.e;
            nt5.a aVar = new nt5.a(this.this$0.j, m, qpi != null ? qpi.d : null);
            boolean k = this.this$0.d.k();
            hm4 hm4 = this.this$0;
            return new nt5(context, aVar, k, new im4(hm4), new jm4(hm4), hm4.m());
        }
    }

    /* compiled from: CommonModelLoadingTemplate.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<o5n> {
        final /* synthetic */ hm4 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(hm4 hm4) {
            super(0);
            this.this$0 = hm4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final o5n invoke() {
            hm4 hm4 = this.this$0;
            return new o5n(new o5n.a(hm4.j, hm4.k, hm4.l, hm4.r(), this.this$0.i), this.this$0.m(), null, null, 28);
        }
    }

    /* compiled from: CommonModelLoadingTemplate.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<pt5> {
        final /* synthetic */ y1d $modelConfig;
        final /* synthetic */ hm4 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(hm4 hm4, y1d y1d) {
            super(0);
            this.this$0 = hm4;
            this.$modelConfig = y1d;
        }

        @Override // kotlin.jvm.functions.Function0
        public final pt5 invoke() {
            hm4 hm4 = this.this$0;
            tt7 tt7 = hm4.j;
            qpi qpi = this.$modelConfig.e;
            return new pt5(tt7, qpi != null ? qpi.c : null, hm4.m());
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hm4(Context context, y1d y1d, Function0<Boolean> function0) {
        super(context, y1d, function0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(y1d, "modelConfig");
        this.h = y1d.g;
        this.i = y1d.i();
        tt7 i = y1d.i();
        StringBuilder sb = new StringBuilder();
        String str = y1d.f12360a;
        this.j = new tt7(i.b, vdo.a(sb, str, ".zip"));
        this.k = new tt7(y1d.i().b, str);
        this.l = y1d.h();
        this.m = y1d.h;
        this.n = y1d.f();
        this.o = y1d.f();
        this.p = LazyKt.lazy(new b(context, this, y1d));
        this.q = LazyKt.lazy(new d(this, y1d));
    }

    @Override // com.oplus.aiunit.vision.b3d
    public final ArrayList<u5i> h() {
        return CollectionsKt.arrayListOf((nt5) this.p.getValue(), (pt5) this.q.getValue(), (o5n) this.r.getValue());
    }

    @Override // com.oplus.aiunit.vision.b3d
    public final void q() {
        for (tt7 tt7 : CollectionsKt.arrayListOf(this.h, this.i, this.m, s())) {
            if (!tt7.e() && !tt7.x()) {
                String c2 = c();
                kg8.o(c2, "onDownloadModelStart, it=" + que.b.a(tt7.f()) + ", mkdirs failed", null);
            }
        }
    }

    public tt7 r() {
        return this.o;
    }

    public tt7 s() {
        return this.n;
    }
}
