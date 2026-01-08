package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIBestTakeVM.kt */
@SourceDebugExtension({"SMAP\nAIBestTakeVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIBestTakeVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeVM$emitOptimizingCmd$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2043:1\n1603#2,9:2044\n1855#2:2053\n1856#2:2055\n1612#2:2056\n1855#2,2:2057\n1549#2:2059\n1620#2,3:2060\n1#3:2054\n*S KotlinDebug\n*F\n+ 1 AIBestTakeVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeVM$emitOptimizingCmd$1\n*L\n1343#1:2044,9\n1343#1:2053\n1343#1:2055\n1343#1:2056\n1344#1:2057,2\n1351#1:2059\n1351#1:2060,3\n1343#1:2054\n*E\n"})
/* loaded from: classes10.dex */
public final class f7 extends Lambda implements Function1<Object, Unit> {
    final /* synthetic */ Function1<List<rb>, Unit> $callback;

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ List<rb> $jsonToList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<rb> list) {
            super(0);
            this.$jsonToList = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "emitOptimizingCmd result jsonToList = " + this.$jsonToList;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.util.List<com.oplus.aiunit.vision.rb>, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f7(Function1<? super List<rb>, Unit> function1) {
        super(1);
        this.$callback = function1;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:42:0x005c */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r6v1. Raw type applied. Possible types: kotlin.jvm.functions.Function1<java.util.List<com.oplus.aiunit.vision.rb>, kotlin.Unit>, kotlin.jvm.functions.Function1 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.util.ArrayList] */
    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: int : 0x0074: INVOKE  (r5v0 int A[REMOVE]) = (r3v3 com.oplus.aiunit.vision.rb) type: VIRTUAL call: com.oplus.aiunit.vision.rb.d():int), (wrap: char : ?: SGET   org.apache.commons.codec.language.Soundex.SILENT_MARKER char), (wrap: int : 0x0080: INVOKE  (r5v2 int A[REMOVE]) = (r3v3 com.oplus.aiunit.vision.rb) type: VIRTUAL call: com.oplus.aiunit.vision.rb.c():int)] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // kotlin.jvm.functions.Function1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(java.lang.Object r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof java.util.Map
            r1 = 0
            if (r0 == 0) goto L_0x0008
            java.util.Map r7 = (java.util.Map) r7
            goto L_0x0009
        L_0x0008:
            r7 = r1
        L_0x0009:
            if (r7 == 0) goto L_0x0012
            java.lang.String r0 = "key_best_take_optimizing_output_json"
            java.lang.Object r0 = r7.get(r0)
            goto L_0x0013
        L_0x0012:
            r0 = r1
        L_0x0013:
            boolean r2 = r0 instanceof java.util.List
            if (r2 == 0) goto L_0x001a
            java.util.List r0 = (java.util.List) r0
            goto L_0x001b
        L_0x001a:
            r0 = r1
        L_0x001b:
            if (r7 == 0) goto L_0x0024
            java.lang.String r2 = "key_best_take_optimizing_output_dst_bitmaps"
            java.lang.Object r7 = r7.get(r2)
            goto L_0x0025
        L_0x0024:
            r7 = r1
        L_0x0025:
            boolean r2 = r7 instanceof java.util.Map
            if (r2 == 0) goto L_0x002c
            r1 = r7
            java.util.Map r1 = (java.util.Map) r1
        L_0x002c:
            if (r0 == 0) goto L_0x0058
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x0039:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x005c
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            com.oplus.aiunit.vision.qdb r3 = com.oplus.aiunit.vision.qdb.f8932a
            r3.getClass()
            java.lang.Class<com.oplus.aiunit.vision.rb> r3 = com.oplus.aiunit.vision.rb.class
            java.lang.Object r2 = com.oplus.aiunit.vision.qdb.a(r2, r3)
            com.oplus.aiunit.vision.rb r2 = (com.oplus.aiunit.vision.rb) r2
            if (r2 == 0) goto L_0x0039
            r7.add(r2)
            goto L_0x0039
        L_0x0058:
            java.util.List r7 = kotlin.collections.CollectionsKt.emptyList()
        L_0x005c:
            r0 = r7
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r2 = r0.iterator()
        L_0x0063:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0099
            java.lang.Object r3 = r2.next()
            com.oplus.aiunit.vision.rb r3 = (com.oplus.aiunit.vision.rb) r3
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            int r5 = r3.d()
            r4.append(r5)
            r5 = 45
            r4.append(r5)
            int r5 = r3.c()
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            if (r1 == 0) goto L_0x0063
            java.lang.Object r4 = r1.get(r4)
            android.graphics.Bitmap r4 = (android.graphics.Bitmap) r4
            if (r4 == 0) goto L_0x0063
            r3.g(r4)
            goto L_0x0063
        L_0x0099:
            com.oplus.aiunit.vision.f7$a r1 = new com.oplus.aiunit.vision.f7$a
            r1.<init>(r7)
            java.lang.String r2 = "AIBestTakeVM"
            r3 = 3
            com.oplus.aiunit.vision.kg8.c(r2, r3, r1)
            com.oplus.aiunit.vision.m6 r1 = com.oplus.aiunit.vision.n6.f7447a
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = kotlin.collections.CollectionsKt.h(r0)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L_0x00b3:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x00cb
            java.lang.Object r2 = r0.next()
            com.oplus.aiunit.vision.rb r2 = (com.oplus.aiunit.vision.rb) r2
            int r2 = r2.b()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.add(r2)
            goto L_0x00b3
        L_0x00cb:
            com.oplus.aiunit.vision.n6.a(r1)
            kotlin.jvm.functions.Function1<java.util.List<com.oplus.aiunit.vision.rb>, kotlin.Unit> r6 = r6.$callback
            r6.invoke(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.f7.invoke(java.lang.Object):void");
    }
}
