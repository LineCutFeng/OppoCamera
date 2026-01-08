package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIBestTakeVM.kt */
@SourceDebugExtension({"SMAP\nAIBestTakeVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIBestTakeVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeVM$emitVerifyingCmd$2$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,2043:1\n574#2:2044\n1#3:2045\n1#3:2058\n1#3:2062\n1864#4,2:2046\n1603#4,9:2048\n1855#4:2057\n1856#4:2059\n1612#4:2060\n1866#4:2061\n46#5,3:2063\n*S KotlinDebug\n*F\n+ 1 AIBestTakeVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeVM$emitVerifyingCmd$2$1\n*L\n1119#1:2044\n1119#1:2045\n1121#1:2058\n1119#1:2046,2\n1121#1:2048,9\n1121#1:2057\n1121#1:2059\n1121#1:2060\n1119#1:2061\n1124#1:2063,3\n*E\n"})
/* loaded from: classes10.dex */
public final class g7 extends Lambda implements Function1<Object, Unit> {
    final /* synthetic */ Continuation<Map<ub, ? extends List<ub>>> $continuation;
    final /* synthetic */ u6 this$0;

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Object $result;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Object obj) {
            super(0);
            this.$result = obj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "emitVerifyingCmd: result = " + this.$result;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.coroutines.Continuation<? super java.util.Map<com.oplus.aiunit.vision.ub, ? extends java.util.List<com.oplus.aiunit.vision.ub>>> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g7(u6 u6Var, Continuation<? super Map<ub, ? extends List<ub>>> continuation) {
        super(1);
        this.this$0 = u6Var;
        this.$continuation = continuation;
    }

    @Override // kotlin.jvm.functions.Function1
    public final void invoke(Object obj) {
        kg8.c("AIBestTakeVM", 3, new a(obj));
        Map map = obj instanceof Map ? (Map) obj : null;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            int i = 0;
            for (Object obj2 : map.entrySet()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Map.Entry entry = (Map.Entry) obj2;
                List<String> list = (List) entry.getValue();
                qdb.f8932a.getClass();
                ub ubVar = (ub) qdb.a((String) entry.getKey(), ub.class);
                if (ubVar == null) {
                    ubVar = new ub(null, null, null, null, null, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0, 0, 0, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0, -1, 1);
                }
                ArrayList arrayList = new ArrayList();
                for (String str : list) {
                    qdb.f8932a.getClass();
                    ub ubVar2 = (ub) qdb.a(str, ub.class);
                    if (ubVar2 != null) {
                        arrayList.add(ubVar2);
                    }
                }
                linkedHashMap.put(ubVar, arrayList);
                i = i2;
            }
        }
        try {
            this.$continuation.resumeWith(Result.m99constructorimpl(linkedHashMap));
            Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion = Result.Companion;
            Result.m99constructorimpl(ResultKt.createFailure(th));
        }
    }
}
