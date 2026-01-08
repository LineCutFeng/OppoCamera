package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.h81;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AssetsImpl.kt */
/* loaded from: classes8.dex */
public final class i81 extends Lambda implements Function3<String, b71, Boolean, Unit> {
    final /* synthetic */ Function0<Unit> $onAssetReady;
    final /* synthetic */ h81.a $record;
    final /* synthetic */ h81 this$0;

    /* compiled from: AssetsImpl.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<b71, Unit> {
        final /* synthetic */ Function0<Unit> $onAssetReady;
        final /* synthetic */ h81.a $record;
        final /* synthetic */ h81 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(h81 h81, h81.a aVar, Function0<Unit> function0) {
            super(1);
            this.this$0 = h81;
            this.$record = aVar;
            this.$onAssetReady = function0;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(b71 b71) {
            invoke(b71);
            return Unit.INSTANCE;
        }

        public final void invoke(b71 b71) {
            Function0<Unit> function0;
            Intrinsics.checkNotNullParameter(b71, "it");
            h81.c cVar = this.this$0.f4950a;
            h81.a aVar = this.$record;
            cVar.getClass();
            Intrinsics.checkNotNullParameter(aVar, "asset");
            Function1<? super b71, Unit> function1 = cVar.b;
            if (function1 != null) {
                function1.invoke(aVar);
                Unit unit = Unit.INSTANCE;
            }
            this.$onAssetReady.invoke();
            if (this.this$0.g() && (function0 = this.this$0.f4950a.k) != null) {
                function0.invoke();
                Unit unit2 = Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i81(h81 h81, h81.a aVar, Function0<Unit> function0) {
        super(3);
        this.this$0 = h81;
        this.$record = aVar;
        this.$onAssetReady = function0;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(String str, b71 b71, Boolean bool) {
        invoke(str, b71, bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(String str, b71 b71, boolean z) {
        Intrinsics.checkNotNullParameter(str, "uri");
        ReentrantReadWriteLock.WriteLock writeLock = this.this$0.c;
        h81.a aVar = this.$record;
        writeLock.lock();
        boolean z2 = false;
        boolean z3 = true;
        if (!z) {
            try {
                if (!aVar.d) {
                    aVar.g.set(b71);
                    z3 = false;
                    z2 = true;
                }
            } finally {
                writeLock.unlock();
            }
        }
        Unit unit = Unit.INSTANCE;
        if (z2) {
            h81 h81 = this.this$0;
            h81.c cVar = h81.f4950a;
            h81.a aVar2 = this.$record;
            a aVar3 = new a(h81, aVar2, this.$onAssetReady);
            cVar.getClass();
            Intrinsics.checkNotNullParameter(aVar2, "asset");
            Intrinsics.checkNotNullParameter(aVar3, "onReady");
            Function2<? super b71, ? super Function1<? super b71, Unit>, Unit> function2 = cVar.d;
            if (function2 != null) {
                function2.invoke(aVar2, aVar3);
            }
            h81.c cVar2 = this.this$0.f4950a;
            h81.a aVar4 = this.$record;
            cVar2.getClass();
            Intrinsics.checkNotNullParameter(aVar4, "asset");
            Function1<? super b71, Unit> function1 = cVar2.g;
            if (function1 != null) {
                function1.invoke(aVar4);
            }
        }
        if (z3 && b71 != null) {
            this.this$0.f4950a.m(b71);
        }
    }
}
