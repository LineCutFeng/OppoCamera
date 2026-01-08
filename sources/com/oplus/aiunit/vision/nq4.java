package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ConfigInitializer.kt */
/* loaded from: classes9.dex */
public final class nq4 {

    /* renamed from: a  reason: collision with root package name */
    public final y6o f7716a;
    public final ar4 b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public long f;

    /* compiled from: ConfigInitializer.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<jq4> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final jq4 invoke() {
            return new jq4(this.$context);
        }
    }

    /* compiled from: ConfigInitializer.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<o0d> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final o0d invoke() {
            return new o0d(this.$context);
        }
    }

    /* compiled from: ConfigInitializer.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<ebn> {
        final /* synthetic */ Context $context;
        final /* synthetic */ nq4 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, nq4 nq4) {
            super(0);
            this.$context = context;
            this.this$0 = nq4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ebn invoke() {
            return new ebn(this.$context, this.this$0.f7716a);
        }
    }

    public nq4(Context context, y6o y6o, ar4 ar4) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(y6o, "parser");
        Intrinsics.checkNotNullParameter(ar4, "configTree");
        this.f7716a = y6o;
        this.b = ar4;
        this.c = LazyKt.lazy(new a(context));
        this.d = LazyKt.lazy(new c(context, this));
        this.e = LazyKt.lazy(new b(context));
    }
}
