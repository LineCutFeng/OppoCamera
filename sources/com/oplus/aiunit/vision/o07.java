package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EliminateClientManager.kt */
/* loaded from: classes10.dex */
public final class o07 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f7856a;
    public final Lazy b = LazyKt.lazy(new d(this));
    public final Lazy c = LazyKt.lazy(f.INSTANCE);
    public final Lazy d = LazyKt.lazy(new c(this));
    public final Lazy e = LazyKt.lazy(b.INSTANCE);
    public final Lazy f = LazyKt.lazy(new a(this));
    public final Lazy g = LazyKt.lazy(g.INSTANCE);
    public final Lazy h = LazyKt.lazy(new e(this));

    /* compiled from: EliminateClientManager.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<q07> {
        final /* synthetic */ o07 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(o07 o07) {
            super(0);
            this.this$0 = o07;
        }

        @Override // kotlin.jvm.functions.Function0
        public final q07 invoke() {
            return new q07(this.this$0.f7856a);
        }
    }

    /* compiled from: EliminateClientManager.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<bu4> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final bu4 invoke() {
            return new bu4();
        }
    }

    /* compiled from: EliminateClientManager.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<u7b> {
        final /* synthetic */ o07 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(o07 o07) {
            super(0);
            this.this$0 = o07;
        }

        @Override // kotlin.jvm.functions.Function0
        public final u7b invoke() {
            return new u7b(this.this$0.f7856a);
        }
    }

    /* compiled from: EliminateClientManager.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<pre> {
        final /* synthetic */ o07 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(o07 o07) {
            super(0);
            this.this$0 = o07;
        }

        @Override // kotlin.jvm.functions.Function0
        public final pre invoke() {
            return new pre(this.this$0.f7856a);
        }
    }

    /* compiled from: EliminateClientManager.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<ste> {
        final /* synthetic */ o07 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(o07 o07) {
            super(0);
            this.this$0 = o07;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ste invoke() {
            return new ste(this.this$0.f7856a);
        }
    }

    /* compiled from: EliminateClientManager.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<bnk> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final bnk invoke() {
            return new bnk();
        }
    }

    /* compiled from: EliminateClientManager.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<v57> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final v57 invoke() {
            return new v57();
        }
    }

    public o07(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f7856a = context;
    }
}
