package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.MainThread;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.tfj;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.Job;

/* compiled from: AIBestTakeOptimizer.kt */
@SourceDebugExtension({"SMAP\nAIBestTakeOptimizer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIBestTakeOptimizer.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeOptimizer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 MapExt.kt\ncom/oplus/gallery/foundation/util/ext/MapExtKt\n*L\n1#1,727:1\n1963#2,14:728\n1747#2,3:744\n350#2,7:753\n1747#2,3:763\n215#3,2:742\n187#3,3:747\n187#3,3:750\n563#3:770\n215#3,2:772\n187#3,3:799\n187#3,3:802\n526#4:760\n511#4,2:761\n513#4,4:766\n1#5:771\n1#5:780\n68#6,6:774\n68#6,6:781\n68#6,6:787\n68#6,6:793\n*S KotlinDebug\n*F\n+ 1 AIBestTakeOptimizer.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeOptimizer\n*L\n150#1:728,14\n170#1:744,3\n386#1:753,7\n470#1:763,3\n151#1:742,2\n189#1:747,3\n196#1:750,3\n471#1:770\n485#1:772,2\n672#1:799,3\n679#1:802,3\n470#1:760\n470#1:761,2\n470#1:766,4\n471#1:771\n502#1:774,6\n615#1:781,6\n627#1:787,6\n638#1:793,6\n*E\n"})
/* loaded from: classes10.dex */
public final class m2 {

    /* renamed from: a  reason: collision with root package name */
    public int f7013a;
    public int b;
    public qie d;
    public boolean i;
    public boolean j;
    public rie k;
    public final LinkedHashSet c = new LinkedHashSet();
    public final LinkedHashMap e = new LinkedHashMap();
    public final LinkedHashMap f = new LinkedHashMap();
    public final LinkedHashMap g = new LinkedHashMap();
    public final LinkedHashMap h = new LinkedHashMap();
    public final Lazy l = LazyKt.lazy(new a(this));

    /* compiled from: AIBestTakeOptimizer.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<HandlerC0321a> {
        final /* synthetic */ m2 this$0;

        /* compiled from: AIBestTakeOptimizer.kt */
        /* renamed from: com.oplus.aiunit.vision.m2$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class HandlerC0321a extends Handler {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ m2 f7014a;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public HandlerC0321a(m2 m2Var, Looper looper) {
                super(looper);
                this.f7014a = m2Var;
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                boolean z;
                Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
                if (message.what == 1) {
                    int i = message.arg1;
                    m2 m2Var = this.f7014a;
                    if (m2Var.i) {
                        kg8.w("AIBestTakeOptimizer", 3, "startOptimizeOnMainThread, break and stop optimizer");
                        m2Var.b();
                        m2Var.i = false;
                        return;
                    }
                    LinkedHashMap linkedHashMap = m2Var.g;
                    if (!linkedHashMap.isEmpty() || m2Var.e.size() - m2Var.c.size() < m2Var.b) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LinkedHashMap linkedHashMap2 = m2Var.h;
                    if (z) {
                        linkedHashMap2.clear();
                        rie rie = m2Var.k;
                        if (rie != null) {
                            rie.a(null, null);
                        }
                        kg8.x("AIBestTakeOptimizer", 3, new y1(m2Var));
                        kg8.w("AIBestTakeOptimizer", 3, "startOptimizeOnMainThread, result data no use size >= maxBgOptimizingSize");
                    } else if (m2Var.j) {
                        kg8.b("AIBestTakeOptimizer", 3, "startOptimizeOnMainThread, already running in async");
                    } else if (!linkedHashMap.isEmpty()) {
                        m2Var.h(m2Var.e(i, linkedHashMap), true);
                    } else {
                        LinkedHashMap linkedHashMap3 = m2Var.f;
                        if (true ^ linkedHashMap3.isEmpty()) {
                            m2Var.h(m2Var.e(i, linkedHashMap3), false);
                            return;
                        }
                        linkedHashMap2.clear();
                        rie rie2 = m2Var.k;
                        if (rie2 != null) {
                            rie2.a(null, null);
                        }
                        kg8.x("AIBestTakeOptimizer", 3, new y1(m2Var));
                    }
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(m2 m2Var) {
            super(0);
            this.this$0 = m2Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final HandlerC0321a invoke() {
            return new HandlerC0321a(this.this$0, Looper.getMainLooper());
        }
    }

    /* compiled from: AIBestTakeOptimizer.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ y15 $keyInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(y15 y15) {
            super(0);
            this.$keyInfo = y15;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "offerInsertOptimizeQueue, value is empty, keyInfo.id:" + this.$keyInfo.f12357a;
        }
    }

    /* compiled from: AIBestTakeOptimizer.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ y15 $keyInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(y15 y15) {
            super(0);
            this.$keyInfo = y15;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "offerInsertOptimizeQueue, current keyInfo, result already in cache, keyInfo.id:" + this.$keyInfo.f12357a;
        }
    }

    /* compiled from: AIBestTakeOptimizer.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ y15 $keyInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(y15 y15) {
            super(0);
            this.$keyInfo = y15;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "offerInsertOptimizeQueue, current keyInfo, already in job queue, keyInfo.id:" + this.$keyInfo.f12357a;
        }
    }

    /* compiled from: AIBestTakeOptimizer.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ y15 $keyInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(y15 y15) {
            super(0);
            this.$keyInfo = y15;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "offerInsertOptimizeQueue, success, keyInfo.id:" + this.$keyInfo.f12357a;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object a(com.oplus.aiunit.vision.m2 r4, java.util.Map r5, kotlin.coroutines.Continuation r6) {
        /*
            r4.getClass()
            boolean r0 = r6 instanceof com.oplus.aiunit.vision.q2
            if (r0 == 0) goto L_0x0016
            r0 = r6
            com.oplus.aiunit.vision.q2 r0 = (com.oplus.aiunit.vision.q2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x001b
        L_0x0016:
            com.oplus.aiunit.vision.q2 r0 = new com.oplus.aiunit.vision.q2
            r0.<init>(r4, r6)
        L_0x001b:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0034
            if (r2 != r3) goto L_0x002c
            kotlin.ResultKt.throwOnFailure(r6)
            goto L_0x0044
        L_0x002c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0034:
            kotlin.ResultKt.throwOnFailure(r6)
            com.oplus.aiunit.vision.qie r4 = r4.d
            if (r4 == 0) goto L_0x0049
            r0.label = r3
            java.lang.Object r6 = r4.a(r5, r0)
            if (r6 != r1) goto L_0x0044
            goto L_0x004d
        L_0x0044:
            r1 = r6
            java.util.Map r1 = (java.util.Map) r1
            if (r1 != 0) goto L_0x004d
        L_0x0049:
            java.util.Map r1 = kotlin.collections.MapsKt.emptyMap()
        L_0x004d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.m2.a(com.oplus.aiunit.vision.m2, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @MainThread
    public final void b() {
        this.e.clear();
        this.f.clear();
        this.g.clear();
        this.c.clear();
        this.h.clear();
    }

    public final void c(long j) {
        int i = (j > -1 ? 1 : (j == -1 ? 0 : -1));
        LinkedHashSet linkedHashSet = this.c;
        if (i != 0) {
            linkedHashSet.add(Long.valueOf(j));
            return;
        }
        for (Map.Entry entry : this.e.entrySet()) {
            linkedHashSet.add(Long.valueOf(((y15) entry.getKey()).f12357a));
        }
    }

    public final boolean d(y15 y15, List<? extends y15> list, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        if (list.isEmpty()) {
            kg8.H("AIBestTakeOptimizer", 3, new b(y15));
            return false;
        }
        if (!z) {
            LinkedHashMap linkedHashMap = this.e;
            if (!linkedHashMap.isEmpty()) {
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (((y15) entry.getKey()).f12357a == y15.f12357a) {
                        z5 = true;
                        continue;
                    } else {
                        z5 = false;
                        continue;
                    }
                    if (z5) {
                        z4 = true;
                        break;
                    }
                }
            }
            z4 = false;
            if (z4) {
                kg8.c("AIBestTakeOptimizer", 3, new c(y15));
                return false;
            }
        }
        LinkedHashMap linkedHashMap2 = this.g;
        if (!z) {
            if (!linkedHashMap2.isEmpty()) {
                for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                    if (((y15) entry2.getKey()).f12357a == y15.f12357a) {
                        z3 = true;
                        continue;
                    } else {
                        z3 = false;
                        continue;
                    }
                    if (z3) {
                        z2 = true;
                        break;
                    }
                }
            }
            z2 = false;
            if (z2) {
                kg8.c("AIBestTakeOptimizer", 3, new d(y15));
                return false;
            }
        }
        kg8.c("AIBestTakeOptimizer", 3, new e(y15));
        linkedHashMap2.put(y15, list);
        return true;
    }

    @MainThread
    public final LinkedHashMap e(int i, LinkedHashMap linkedHashMap) {
        LinkedHashMap linkedHashMap2 = this.h;
        linkedHashMap2.clear();
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext() && linkedHashMap2.size() < i) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap2.put(entry.getKey(), entry.getValue());
            it.remove();
        }
        kg8.c("AIBestTakeOptimizer", 3, new r2(i, this, linkedHashMap));
        return linkedHashMap2;
    }

    public final void f(int i) {
        Message message = new Message();
        message.arg1 = i;
        message.what = 1;
        ((Handler) this.l.getValue()).sendMessage(message);
    }

    public final void g() {
        kg8.b("AIBestTakeOptimizer", 3, "startOptimizing, isAutoOptimize: false");
        this.i = false;
        f(1);
    }

    public final void h(LinkedHashMap linkedHashMap, boolean z) {
        if (linkedHashMap.isEmpty()) {
            kg8.G(3, "AIBestTakeOptimizer", "startOptimizeAsync, optimize data is empty");
            return;
        }
        this.j = true;
        kg8.c("AIBestTakeOptimizer", 3, new s2(linkedHashMap, z));
        y41 y41 = y41.f12395a;
        Dispatchers dispatchers = Dispatchers.INSTANCE;
        tfj.p pVar = tfj.f10336a;
        Intrinsics.checkNotNullParameter(dispatchers, "<this>");
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41, (ExecutorCoroutineDispatcher) tfj.l.getValue(), null, new t2(this, linkedHashMap, null), 2, null);
    }
}
