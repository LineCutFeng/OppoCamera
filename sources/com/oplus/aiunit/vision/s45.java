package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.foundation.database.trigger.operator.OperationType;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DataOperationProcessor.kt */
@SourceDebugExtension({"SMAP\nDataOperationProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataOperationProcessor.kt\ncom/oplus/gallery/foundation/database/trigger/operator/DataOperationProcessor\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,324:1\n215#2,2:325\n1855#3,2:327\n1855#3,2:329\n*S KotlinDebug\n*F\n+ 1 DataOperationProcessor.kt\ncom/oplus/gallery/foundation/database/trigger/operator/DataOperationProcessor\n*L\n109#1:325,2\n204#1:327,2\n220#1:329,2\n*E\n"})
/* loaded from: classes9.dex */
public abstract class s45 implements zna {
    public static final Lazy<HandlerThread> h = LazyKt.lazy(a.INSTANCE);
    public long c;
    public boolean d;
    public int e;
    public int f;

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f9756a = LazyKt.lazy(b.INSTANCE);
    public final Object b = new Object();
    public final Lazy g = LazyKt.lazy(new g(this));

    /* compiled from: DataOperationProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<HandlerThread> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HandlerThread invoke() {
            return de3.a("BatchProcessThread");
        }
    }

    /* compiled from: DataOperationProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Map<OperationType, List<Pair<? extends ContentValues, ? extends ContentValues>>>> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        /* Return type fixed from 'java.util.Map<com.oplus.gallery.foundation.database.trigger.operator.OperationType, java.util.List<kotlin.Pair<android.content.ContentValues, android.content.ContentValues>>>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Map<OperationType, List<Pair<? extends ContentValues, ? extends ContentValues>>> invoke() {
            return new LinkedHashMap();
        }
    }

    /* compiled from: DataOperationProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ s45 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(s45 s45) {
            super(0);
            this.this$0 = s45;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.e() + ".processSingleDiff";
        }
    }

    /* compiled from: DataOperationProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ w35 $diffValuesSnapshot;
        final /* synthetic */ s45 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(s45 s45, w35 w35) {
            super(0);
            this.this$0 = s45;
            this.$diffValuesSnapshot = w35;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            s45 s45 = this.this$0;
            w35 w35 = this.$diffValuesSnapshot;
            s45.getClass();
            Intrinsics.checkNotNullParameter(w35, "diffValuesSnapshot");
            Intrinsics.checkNotNullParameter(w35, "diffValuesSnapshot");
            ((v95) ((ksd) s45).j.getValue()).a(w35);
        }
    }

    /* compiled from: DataOperationProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ s45 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(s45 s45) {
            super(0);
            this.this$0 = s45;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.e() + ".processBatchDiff";
        }
    }

    /* compiled from: DataOperationProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<Unit> {
        final /* synthetic */ w35 $diffValuesSnapshot;
        final /* synthetic */ s45 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(s45 s45, w35 w35) {
            super(0);
            this.this$0 = s45;
            this.$diffValuesSnapshot = w35;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            long j;
            s45 s45 = this.this$0;
            w35 w35 = this.$diffValuesSnapshot;
            Lazy<HandlerThread> lazy = s45.h;
            s45.getClass();
            List<Pair<OperationType, Pair<ContentValues, ContentValues>>> list = w35.b;
            if (list.isEmpty()) {
                kg8.c(s45.e(), 3, u45.INSTANCE);
            } else if (!s45.g()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    s45.f++;
                    s45.k((OperationType) pair.component1(), (Pair) pair.component2());
                }
            } else {
                boolean z = s45.d || ((Handler) s45.g.getValue()).hasMessages(100);
                s45.d = z;
                if (!z) {
                    s45.d = true;
                    long currentTimeMillis = System.currentTimeMillis();
                    s45.c = currentTimeMillis;
                    s45.j(currentTimeMillis);
                    kg8.c(s45.e(), 3, new v45(s45));
                }
                ((Handler) s45.g.getValue()).removeMessages(100);
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    Pair pair2 = (Pair) it2.next();
                    OperationType operationType = (OperationType) pair2.component1();
                    Pair<ContentValues, ContentValues> pair3 = (Pair) pair2.component2();
                    if (operationType == OperationType.INSERT_LOCAL) {
                        s45.e++;
                    }
                    synchronized (s45.b) {
                        if (!s45.f(operationType, pair3, s45.d())) {
                            s45.d().computeIfAbsent(operationType, new kg7(t45.INSTANCE, 1)).add(pair3);
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                }
                Handler handler = (Handler) s45.g.getValue();
                Message obtain = Message.obtain();
                obtain.what = 100;
                obtain.obj = Long.valueOf(s45.c);
                long j2 = s45.c;
                kg8 kg8 = kg8.f6299a;
                long currentTimeMillis2 = System.currentTimeMillis() - j2;
                if (currentTimeMillis2 >= 5000) {
                    j = 0;
                } else {
                    j = 250;
                    if (currentTimeMillis2 < 250) {
                        j = 500 - currentTimeMillis2;
                    }
                }
                handler.sendMessageDelayed(obtain, j);
            }
        }
    }

    /* compiled from: DataOperationProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<a> {
        final /* synthetic */ s45 this$0;

        /* compiled from: DataOperationProcessor.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Handler {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ s45 f9757a;

            /* compiled from: DataOperationProcessor.kt */
            /* renamed from: com.oplus.aiunit.vision.s45$g$a$a  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C0447a extends Lambda implements Function0<String> {
                final /* synthetic */ Map<OperationType, List<Pair<ContentValues, ContentValues>>> $copyBatchMap;
                final /* synthetic */ Message $msg;
                final /* synthetic */ s45 this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0447a(Message message, s45 s45, Map<OperationType, List<Pair<ContentValues, ContentValues>>> map) {
                    super(0);
                    this.$msg = message;
                    this.this$0 = s45;
                    this.$copyBatchMap = map;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    StringBuilder sb = new StringBuilder("handlerMessage:doBatch ");
                    sb.append(this.$msg.obj);
                    sb.append("->");
                    sb.append(this.this$0.c);
                    sb.append(",cost=");
                    long j = this.this$0.c;
                    kg8 kg8 = kg8.f6299a;
                    edo.a(j, sb, ",count=");
                    sb.append(this.this$0.e);
                    sb.append('+');
                    sb.append(this.this$0.f);
                    sb.append(FileHighlighter.PARAMS_DIVIDER);
                    s45 s45 = this.this$0;
                    Map<OperationType, List<Pair<ContentValues, ContentValues>>> map = this.$copyBatchMap;
                    s45.getClass();
                    StringBuilder sb2 = new StringBuilder();
                    for (Map.Entry<OperationType, List<Pair<ContentValues, ContentValues>>> entry : map.entrySet()) {
                        sb2.append(entry.getKey() + "->" + entry.getValue().size() + FileHighlighter.PARAMS_DIVIDER);
                    }
                    String sb3 = sb2.toString();
                    Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
                    sb.append(sb3);
                    sb.append(" \n");
                    return sb.toString();
                }
            }

            /* compiled from: DataOperationProcessor.kt */
            /* loaded from: classes9.dex */
            public static final class b extends Lambda implements Function0<Unit> {
                final /* synthetic */ Map<OperationType, List<Pair<ContentValues, ContentValues>>> $copyBatchMap;
                final /* synthetic */ s45 this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public b(s45 s45, Map<OperationType, List<Pair<ContentValues, ContentValues>>> map) {
                    super(0);
                    this.this$0 = s45;
                    this.$copyBatchMap = map;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    this.this$0.c(this.$copyBatchMap);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(s45 s45, Looper looper) {
                super(looper);
                this.f9757a = s45;
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                Map map;
                long j;
                long j2;
                Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
                if (message.what == 100) {
                    s45 s45 = this.f9757a;
                    s45.d = false;
                    if (s45.d().isEmpty()) {
                        map = Collections.emptyMap();
                        Intrinsics.checkNotNullExpressionValue(map, "emptyMap(...)");
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        synchronized (s45.b) {
                            linkedHashMap.putAll(s45.d());
                            s45.d().clear();
                            Unit unit = Unit.INSTANCE;
                        }
                        map = linkedHashMap;
                    }
                    kg8.c(this.f9757a.e(), 3, new C0447a(message, this.f9757a, map));
                    Long l = null;
                    if (map.isEmpty()) {
                        s45 s452 = this.f9757a;
                        Object obj = message.obj;
                        if (obj instanceof Long) {
                            l = (Long) obj;
                        }
                        if (l != null) {
                            j2 = l.longValue();
                        } else {
                            j2 = s452.c;
                        }
                        s452.i(j2);
                        return;
                    }
                    qi8.b(this.f9757a.e() + ".BATCH_RUN_WHAT.doBatch", new b(this.f9757a, map));
                    s45 s453 = this.f9757a;
                    Object obj2 = message.obj;
                    if (obj2 instanceof Long) {
                        l = (Long) obj2;
                    }
                    if (l != null) {
                        j = l.longValue();
                    } else {
                        j = s453.c;
                    }
                    s453.i(j);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(s45 s45) {
            super(0);
            this.this$0 = s45;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0, this.this$0.h());
        }
    }

    @Override // com.oplus.aiunit.vision.zna
    public final void a(w35 w35) {
        Intrinsics.checkNotNullParameter(w35, "diffValuesSnapshot");
        qi8.c(new c(this), new d(this, w35));
        qi8.c(new e(this), new f(this, w35));
    }

    public abstract void c(Map<OperationType, List<Pair<ContentValues, ContentValues>>> map);

    public final Map<OperationType, List<Pair<ContentValues, ContentValues>>> d() {
        return (Map) this.f9756a.getValue();
    }

    public abstract String e();

    public boolean f(OperationType operationType, Pair<ContentValues, ContentValues> pair, Map<OperationType, List<Pair<ContentValues, ContentValues>>> map) {
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        Intrinsics.checkNotNullParameter(pair, "contentPair");
        Intrinsics.checkNotNullParameter(map, "outBatchMap");
        return false;
    }

    public boolean g() {
        return true;
    }

    public Looper h() {
        Looper looper = h.getValue().getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
        return looper;
    }

    public void k(OperationType operationType, Pair<ContentValues, ContentValues> pair) {
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        Intrinsics.checkNotNullParameter(pair, "contentPair");
    }

    public void i(long j) {
    }

    public void j(long j) {
    }
}
