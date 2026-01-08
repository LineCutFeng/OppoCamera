package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.h81;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AssetsImpl.kt */
/* loaded from: classes8.dex */
public final class j81 extends Lambda implements Function3<String, b71, Boolean, Unit> {
    final /* synthetic */ Function0<Unit> $onAssetReady;
    final /* synthetic */ com.oplus.gallery.cobox.systemdependencies.asset.a $options;
    final /* synthetic */ h81.a $record;
    final /* synthetic */ c81 $source;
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
    public j81(h81 h81, h81.a aVar, c81 c81, com.oplus.gallery.cobox.systemdependencies.asset.a aVar2, Function0<Unit> function0) {
        super(3);
        this.this$0 = h81;
        this.$record = aVar;
        this.$source = c81;
        this.$options = aVar2;
        this.$onAssetReady = function0;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(String str, b71 b71, Boolean bool) {
        invoke(str, b71, bool.booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x003d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(java.lang.String r7, com.oplus.aiunit.vision.b71 r8, boolean r9) {
        /*
            r6 = this;
            java.lang.String r0 = "<set-?>"
            java.lang.String r1 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            com.oplus.aiunit.vision.h81 r7 = r6.this$0
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r7 = r7.c
            com.oplus.aiunit.vision.h81$a r1 = r6.$record
            com.oplus.aiunit.vision.c81 r2 = r6.$source
            com.oplus.gallery.cobox.systemdependencies.asset.a r3 = r6.$options
            r7.lock()
            r4 = 1
            r5 = 0
            if (r9 != 0) goto L_0x0031
            boolean r9 = r1.d     // Catch: all -> 0x002f
            if (r9 != 0) goto L_0x0031
            java.util.concurrent.atomic.AtomicReference<com.oplus.aiunit.vision.b71> r9 = r1.g     // Catch: all -> 0x002f
            java.lang.Object r9 = r9.getAndSet(r8)     // Catch: all -> 0x002f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)     // Catch: all -> 0x002f
            r1.f4951a = r2     // Catch: all -> 0x002f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)     // Catch: all -> 0x002f
            r1.b = r3     // Catch: all -> 0x002f
            r0 = r5
            goto L_0x0034
        L_0x002f:
            r6 = move-exception
            goto L_0x0091
        L_0x0031:
            r9 = 0
            r0 = r4
            r4 = r5
        L_0x0034:
            r1.e = r5     // Catch: all -> 0x002f
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: all -> 0x002f
            r7.unlock()
            if (r4 == 0) goto L_0x0078
            com.oplus.aiunit.vision.h81 r7 = r6.this$0
            com.oplus.aiunit.vision.h81$c r1 = r7.f4950a
            com.oplus.aiunit.vision.h81$a r2 = r6.$record
            com.oplus.aiunit.vision.j81$a r3 = new com.oplus.aiunit.vision.j81$a
            kotlin.jvm.functions.Function0<kotlin.Unit> r5 = r6.$onAssetReady
            r3.<init>(r7, r2, r5)
            r1.getClass()
            java.lang.String r7 = "asset"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r7)
            java.lang.String r7 = "onReady"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r7)
            kotlin.jvm.functions.Function2<? super com.oplus.aiunit.vision.b71, ? super kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.b71, kotlin.Unit>, kotlin.Unit> r7 = r1.d
            if (r7 == 0) goto L_0x005f
            r7.invoke(r2, r3)
        L_0x005f:
            com.oplus.aiunit.vision.h81 r7 = r6.this$0
            com.oplus.aiunit.vision.h81$c r7 = r7.f4950a
            r1 = r9
            com.oplus.aiunit.vision.b71 r1 = (com.oplus.aiunit.vision.b71) r1
            com.oplus.aiunit.vision.h81$a r2 = r6.$record
            r7.getClass()
            java.lang.String r3 = "newAsset"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r3)
            kotlin.jvm.functions.Function2<? super com.oplus.aiunit.vision.b71, ? super com.oplus.aiunit.vision.b71, kotlin.Unit> r7 = r7.i
            if (r7 == 0) goto L_0x0078
            r7.invoke(r1, r2)
        L_0x0078:
            if (r4 == 0) goto L_0x0085
            if (r9 == 0) goto L_0x0085
            com.oplus.aiunit.vision.h81 r7 = r6.this$0
            com.oplus.aiunit.vision.h81$c r7 = r7.f4950a
            com.oplus.aiunit.vision.b71 r9 = (com.oplus.aiunit.vision.b71) r9
            r7.m(r9)
        L_0x0085:
            if (r0 == 0) goto L_0x0090
            if (r8 == 0) goto L_0x0090
            com.oplus.aiunit.vision.h81 r6 = r6.this$0
            com.oplus.aiunit.vision.h81$c r6 = r6.f4950a
            r6.m(r8)
        L_0x0090:
            return
        L_0x0091:
            r7.unlock()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.j81.invoke(java.lang.String, com.oplus.aiunit.vision.b71, boolean):void");
    }
}
