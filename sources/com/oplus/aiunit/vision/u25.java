package com.oplus.aiunit.vision;

import com.android.providers.downloads.Downloads;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: DTTravelApi.kt */
@DebugMetadata(c = "com.oplus.gallery.foundation.travel.DTTravelApi$generateLocationAndTimeMap$1", f = "DTTravelApi.kt", i = {0, 0, 0, 0}, l = {Downloads.Impl.STATUS_DEVICE_NOT_FOUND_ERROR}, m = "invokeSuspend", n = {"iterator", "result", "value", "startTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
/* loaded from: classes9.dex */
public final class u25 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<String, List<Pair<? extends Long, ? extends Long>>>>, Object> {
    final /* synthetic */ Map<String, List<Pair<Long, Long>>> $map;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ t25 this$0;

    /* compiled from: DTTravelApi.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Map<String, List<Pair<Long, Long>>> $map;
        final /* synthetic */ Map<String, List<Pair<Long, Long>>> $result;
        final /* synthetic */ long $startTime;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.Map<java.lang.String, ? extends java.util.List<kotlin.Pair<java.lang.Long, java.lang.Long>>> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Map<String, ? extends List<Pair<Long, Long>>> map, Map<String, List<Pair<Long, Long>>> map2, long j) {
            super(0);
            this.$map = map;
            this.$result = map2;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("generateLocationAndTimeMap, original size:");
            q62.b(this.$map, sb, ", result size:");
            q62.b(this.$result, sb, ", cost time:");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.Map<java.lang.String, ? extends java.util.List<kotlin.Pair<java.lang.Long, java.lang.Long>>> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u25(Map<String, ? extends List<Pair<Long, Long>>> map, t25 t25, Continuation<? super u25> continuation) {
        super(2, continuation);
        this.$map = map;
        this.this$0 = t25;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new u25(this.$map, this.this$0, continuation);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<String, List<Pair<? extends Long, ? extends Long>>>> continuation) {
        return invoke(coroutineScope, (Continuation<? super Map<String, List<Pair<Long, Long>>>>) continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.util.Map] */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x00a8  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x00aa  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x00ad  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00cb  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r14.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x0029
            if (r1 != r3) goto L_0x0021
            long r4 = r14.J$0
            java.lang.Object r1 = r14.L$2
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r6 = r14.L$1
            java.util.Map r6 = (java.util.Map) r6
            java.lang.Object r7 = r14.L$0
            java.util.Iterator r7 = (java.util.Iterator) r7
            kotlin.ResultKt.throwOnFailure(r15)
            r13 = r1
            r1 = r6
            goto L_0x00a0
        L_0x0021:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L_0x0029:
            kotlin.ResultKt.throwOnFailure(r15)
            long r4 = java.lang.System.currentTimeMillis()
            java.util.Map<java.lang.String, java.util.List<kotlin.Pair<java.lang.Long, java.lang.Long>>> r15 = r14.$map
            java.util.Set r15 = r15.entrySet()
            java.util.Iterator r15 = r15.iterator()
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
        L_0x003f:
            boolean r6 = r15.hasNext()
            if (r6 == 0) goto L_0x00cb
            java.lang.Object r6 = r15.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r7 = r6.getKey()
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            java.lang.String r8 = "_"
            java.lang.String[] r8 = new java.lang.String[]{r8}
            java.util.List r7 = kotlin.text.StringsKt.G(r7, r8)
            java.lang.Object r7 = r7.get(r2)
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            java.lang.String r8 = "/"
            java.lang.String[] r8 = new java.lang.String[]{r8}
            java.util.List r7 = kotlin.text.StringsKt.G(r7, r8)
            java.lang.Object r6 = r6.getValue()
            r13 = r6
            java.util.List r13 = (java.util.List) r13
            com.oplus.aiunit.vision.t25 r6 = r14.this$0
            java.lang.Object r8 = r7.get(r3)
            java.lang.String r8 = (java.lang.String) r8
            double r8 = java.lang.Double.parseDouble(r8)
            java.lang.Object r7 = r7.get(r2)
            java.lang.String r7 = (java.lang.String) r7
            double r10 = java.lang.Double.parseDouble(r7)
            r12 = 0
            r14.L$0 = r15
            r14.L$1 = r1
            r14.L$2 = r13
            r14.J$0 = r4
            r14.label = r3
            r7 = r8
            r9 = r10
            r11 = r12
            r12 = r14
            java.lang.Object r6 = r6.a(r7, r9, r11, r12)
            if (r6 != r0) goto L_0x009e
            return r0
        L_0x009e:
            r7 = r15
            r15 = r6
        L_0x00a0:
            java.lang.String r15 = (java.lang.String) r15
            int r6 = r15.length()
            if (r6 <= 0) goto L_0x00aa
            r6 = r3
            goto L_0x00ab
        L_0x00aa:
            r6 = r2
        L_0x00ab:
            if (r6 == 0) goto L_0x00c8
            boolean r6 = r1.containsKey(r15)
            if (r6 == 0) goto L_0x00c5
            java.lang.Object r15 = r1.get(r15)
            java.util.List r15 = (java.util.List) r15
            if (r15 == 0) goto L_0x00c8
            java.util.Collection r13 = (java.util.Collection) r13
            boolean r15 = r15.addAll(r13)
            kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r15)
            goto L_0x00c8
        L_0x00c5:
            r1.put(r15, r13)
        L_0x00c8:
            r15 = r7
            goto L_0x003f
        L_0x00cb:
            com.oplus.aiunit.vision.u25$a r15 = new com.oplus.aiunit.vision.u25$a
            java.util.Map<java.lang.String, java.util.List<kotlin.Pair<java.lang.Long, java.lang.Long>>> r14 = r14.$map
            r15.<init>(r14, r1, r4)
            java.lang.String r14 = "DTTravelApi"
            r0 = 3
            com.oplus.aiunit.vision.kg8.c(r14, r0, r15)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.u25.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<String, List<Pair<Long, Long>>>> continuation) {
        return ((u25) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
