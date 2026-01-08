package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.taskmanage.dispatcher.RunMode;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DataLoadTaskDispatcher.kt */
/* loaded from: classes9.dex */
public final class h45 extends ln {
    public final RunMode i = RunMode.SINGLE_THREAD;

    /* compiled from: DataLoadTaskDispatcher.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<String, cve> {
        final /* synthetic */ ld7 $executorConfig;
        final /* synthetic */ yca $taskOwner;
        final /* synthetic */ h45 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(h45 h45, ld7 ld7, yca yca) {
            super(1);
            this.this$0 = h45;
            this.$executorConfig = ld7;
            this.$taskOwner = yca;
        }

        public final cve invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "it");
            return h45.g(this.this$0, this.$executorConfig.b, hma.e(this.$taskOwner));
        }
    }

    /* compiled from: DataLoadTaskDispatcher.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function1<String, cve> {
        final /* synthetic */ h45 this$0;

        /* compiled from: DataLoadTaskDispatcher.kt */
        /* loaded from: classes9.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f4909a;

            static {
                int[] iArr = new int[RunMode.values().length];
                try {
                    iArr[RunMode.SINGLE_THREAD.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[RunMode.MULTI_THREAD.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f4909a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(h45 h45) {
            super(1);
            this.this$0 = h45;
        }

        public final cve invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "it");
            int i = a.f4909a[this.this$0.i.ordinal()];
            int i2 = 1;
            if (i != 1) {
                if (i == 2) {
                    i2 = Runtime.getRuntime().availableProcessors();
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
            return h45.g(this.this$0, i2, "DataLoadThread");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h45(btb btb) {
        super(btb);
        Intrinsics.checkNotNullParameter(btb, "taskMonitor");
    }

    public static final cve g(h45 h45, int i, String str) {
        h45.getClass();
        kg8.e("LOADTASK.DataLoadTaskDispatcher", "createExecutor: threadCount = " + i + ", threadName = " + str, null);
        return new cve(i, i, TimeUnit.SECONDS, new PriorityBlockingQueue(), new g45(str));
    }

    @Override // com.oplus.aiunit.vision.ln
    public final cve e(yca yca) {
        Intrinsics.checkNotNullParameter(yca, "taskOwner");
        ld7 a2 = yca.getTaskConfigStrategy().a();
        boolean z = a2.f6716a;
        ConcurrentHashMap<String, cve> concurrentHashMap = this.b;
        if (z) {
            cve computeIfAbsent = concurrentHashMap.computeIfAbsent(hma.e(yca), new bd0(new a(this, a2, yca), 1));
            Intrinsics.checkNotNull(computeIfAbsent);
            return computeIfAbsent;
        }
        cve computeIfAbsent2 = concurrentHashMap.computeIfAbsent("DataLoadThread", new bl1(new b(this), 2));
        Intrinsics.checkNotNull(computeIfAbsent2);
        return computeIfAbsent2;
    }
}
