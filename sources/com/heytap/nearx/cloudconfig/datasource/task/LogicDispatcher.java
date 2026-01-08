package com.heytap.nearx.cloudconfig.datasource.task;

import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.heytap.nearx.cloudconfig.api.IExecutor;
import com.heytap.nearx.cloudconfig.datasource.task.RealExecutor;
import com.oplus.aiunit.vision.bic;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LogicDispatcher.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 02\u00020\u0001:\u00010B\u0011\b\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0010\u001a\u00020\u0011J\u001a\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0013\u001a\u000e0\fR\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\rJ\u001e\u0010\u0014\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u00152\u0010\u0010\u0013\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u0002H\u00150\rJ\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u001e\u0010\u001a\u001a\u0010\u0018\u00010\fR\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0016\u0010\u001b\u001a\u00020\u00112\u000e\u0010\u0013\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\rJ\u001a\u0010\u001b\u001a\u00020\u00112\u0012\u0010\u0013\u001a\u000e0\fR\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\rJ)\u0010\u001b\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u001c0\u001e2\u0006\u0010\u0013\u001a\u0002H\u001cH\u0002¢\u0006\u0002\u0010\u001fJ\r\u0010 \u001a\u00020\bH\u0000¢\u0006\u0002\b!J\u0006\u0010\"\u001a\u00020\bJ\b\u0010#\u001a\u00020\u0017H\u0002J\u0014\u0010$\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030&0%J\u0006\u0010'\u001a\u00020\bJ\u0017\u0010(\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0002\b)J\u0006\u0010*\u001a\u00020\bJ\u0014\u0010+\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030&0%J\u0010\u0010,\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u000e\u0010-\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010.\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R \u0010\n\u001a\u0014\u0012\u0010\u0012\u000e0\fR\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r0\u000bX\u0004¢\u0006\u0002\n\u0000R \u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e0\fR\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r0\u000bX\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r0\u000bX\u0004¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/heytap/nearx/cloudconfig/datasource/task/LogicDispatcher;", "", "executorService", "Ljava/util/concurrent/ExecutorService;", "(Ljava/util/concurrent/ExecutorService;)V", "idleCallback", "Ljava/lang/Runnable;", "maxRequests", "", "maxRequestsPerModule", "readyAsyncLogics", "Ljava/util/ArrayDeque;", "Lcom/heytap/nearx/cloudconfig/datasource/task/RealExecutor$AsyncLogic;", "Lcom/heytap/nearx/cloudconfig/datasource/task/RealExecutor;", "runningAsyncLogics", "runningSyncCalls", "cancelAll", "", "enqueue", NotificationCompat.CATEGORY_CALL, "executed", "Out", "existRunningLogic", "", "moduleId", "", "findExistingLogicWithModuleId", "finished", ExifInterface.GPS_DIRECTION_TRUE, "calls", "Ljava/util/Deque;", "(Ljava/util/Deque;Ljava/lang/Object;)V", "getMaxLogicPerModule", "getMaxLogicPerModule$com_heytap_nearx_cloudconfig", "getMaxRequests", "promoteAndExecute", "queuedLogic", "", "Lcom/heytap/nearx/cloudconfig/api/IExecutor;", "queuedLogicCount", "removeCallback", "removeCallback$com_heytap_nearx_cloudconfig", "runningCallsCount", "runningLogic", "setIdleCallback", "setMaxRequests", "setMaxRequestsPerModule", "maxRequestsPerHost", "Companion", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class LogicDispatcher {
    public static final Companion Companion = new Companion(null);
    private static final Lazy instance$delegate = LazyKt.lazy(LogicDispatcher$Companion$instance$2.INSTANCE);
    private ExecutorService executorService;
    private Runnable idleCallback;
    private int maxRequests;
    private int maxRequestsPerModule;
    private final ArrayDeque<RealExecutor<?, ?>.AsyncLogic> readyAsyncLogics;
    private final ArrayDeque<RealExecutor<?, ?>.AsyncLogic> runningAsyncLogics;
    private final ArrayDeque<RealExecutor<?, ?>> runningSyncCalls;

    /* compiled from: LogicDispatcher.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nR\u001b\u0010\u0003\u001a\u00020\u00048FX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/heytap/nearx/cloudconfig/datasource/task/LogicDispatcher$Companion;", "", "()V", "instance", "Lcom/heytap/nearx/cloudconfig/datasource/task/LogicDispatcher;", "getInstance", "()Lcom/heytap/nearx/cloudconfig/datasource/task/LogicDispatcher;", "instance$delegate", "Lkotlin/Lazy;", "executorService", "Ljava/util/concurrent/ExecutorService;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public final ExecutorService executorService() {
            return new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), LogicDispatcher$Companion$executorService$1.INSTANCE);
        }

        public final LogicDispatcher getInstance() {
            return (LogicDispatcher) LogicDispatcher.instance$delegate.getValue();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private LogicDispatcher(ExecutorService executorService) {
        this.executorService = executorService;
        this.maxRequests = 64;
        this.maxRequestsPerModule = 5;
        this.readyAsyncLogics = new ArrayDeque<>();
        this.runningAsyncLogics = new ArrayDeque<>();
        this.runningSyncCalls = new ArrayDeque<>();
    }

    private final RealExecutor<?, ?>.AsyncLogic findExistingLogicWithModuleId(String str) {
        Iterator<RealExecutor<?, ?>.AsyncLogic> it = this.runningAsyncLogics.iterator();
        while (it.hasNext()) {
            RealExecutor<?, ?>.AsyncLogic next = it.next();
            if (Intrinsics.areEqual(next.moduleId(), str)) {
                return next;
            }
        }
        Iterator<RealExecutor<?, ?>.AsyncLogic> it2 = this.readyAsyncLogics.iterator();
        while (it2.hasNext()) {
            RealExecutor<?, ?>.AsyncLogic next2 = it2.next();
            if (Intrinsics.areEqual(next2.moduleId(), str)) {
                return next2;
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [T, com.heytap.nearx.cloudconfig.datasource.task.RealExecutor$AsyncLogic] */
    /* JADX WARN: Type inference failed for: r3v6, types: [T, com.heytap.nearx.cloudconfig.datasource.task.RealExecutor$AsyncLogic] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean promoteAndExecute() {
        /*
            r7 = this;
            java.lang.Thread.holdsLock(r7)
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
            r0.<init>()
            kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
            r1.<init>()
            monitor-enter(r7)
            java.util.ArrayDeque<com.heytap.nearx.cloudconfig.datasource.task.RealExecutor<?, ?>$AsyncLogic> r2 = r7.readyAsyncLogics     // Catch: all -> 0x0093
            java.util.Iterator r2 = r2.iterator()     // Catch: all -> 0x0093
            java.lang.String r3 = "this.readyAsyncLogics.iterator()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r3)     // Catch: all -> 0x0093
        L_0x0019:
            boolean r3 = r2.hasNext()     // Catch: all -> 0x0093
            if (r3 == 0) goto L_0x006a
            java.lang.Object r3 = r2.next()     // Catch: all -> 0x0093
            if (r3 == 0) goto L_0x0062
            com.heytap.nearx.cloudconfig.datasource.task.RealExecutor$AsyncLogic r3 = (com.heytap.nearx.cloudconfig.datasource.task.RealExecutor.AsyncLogic) r3     // Catch: all -> 0x0093
            r1.element = r3     // Catch: all -> 0x0093
            java.util.ArrayDeque<com.heytap.nearx.cloudconfig.datasource.task.RealExecutor<?, ?>$AsyncLogic> r3 = r7.runningAsyncLogics     // Catch: all -> 0x0093
            int r3 = r3.size()     // Catch: all -> 0x0093
            int r4 = r7.maxRequests     // Catch: all -> 0x0093
            if (r3 >= r4) goto L_0x006a
            T r3 = r1.element     // Catch: all -> 0x0093
            com.heytap.nearx.cloudconfig.datasource.task.RealExecutor$AsyncLogic r3 = (com.heytap.nearx.cloudconfig.datasource.task.RealExecutor.AsyncLogic) r3     // Catch: all -> 0x0093
            java.util.concurrent.atomic.AtomicInteger r3 = r3.logicPerModule$com_heytap_nearx_cloudconfig()     // Catch: all -> 0x0093
            int r3 = r3.get()     // Catch: all -> 0x0093
            int r4 = r7.maxRequestsPerModule     // Catch: all -> 0x0093
            if (r3 >= r4) goto L_0x0019
            r2.remove()     // Catch: all -> 0x0093
            T r3 = r1.element     // Catch: all -> 0x0093
            com.heytap.nearx.cloudconfig.datasource.task.RealExecutor$AsyncLogic r3 = (com.heytap.nearx.cloudconfig.datasource.task.RealExecutor.AsyncLogic) r3     // Catch: all -> 0x0093
            java.util.concurrent.atomic.AtomicInteger r3 = r3.logicPerModule$com_heytap_nearx_cloudconfig()     // Catch: all -> 0x0093
            r3.incrementAndGet()     // Catch: all -> 0x0093
            T r3 = r1.element     // Catch: all -> 0x0093
            com.heytap.nearx.cloudconfig.datasource.task.RealExecutor$AsyncLogic r3 = (com.heytap.nearx.cloudconfig.datasource.task.RealExecutor.AsyncLogic) r3     // Catch: all -> 0x0093
            r0.add(r3)     // Catch: all -> 0x0093
            java.util.ArrayDeque<com.heytap.nearx.cloudconfig.datasource.task.RealExecutor<?, ?>$AsyncLogic> r3 = r7.runningAsyncLogics     // Catch: all -> 0x0093
            T r4 = r1.element     // Catch: all -> 0x0093
            com.heytap.nearx.cloudconfig.datasource.task.RealExecutor$AsyncLogic r4 = (com.heytap.nearx.cloudconfig.datasource.task.RealExecutor.AsyncLogic) r4     // Catch: all -> 0x0093
            r3.add(r4)     // Catch: all -> 0x0093
            goto L_0x0019
        L_0x0062:
            kotlin.TypeCastException r0 = new kotlin.TypeCastException     // Catch: all -> 0x0093
            java.lang.String r1 = "null cannot be cast to non-null type com.heytap.nearx.cloudconfig.datasource.task.RealExecutor<*, *>.AsyncLogic"
            r0.<init>(r1)     // Catch: all -> 0x0093
            throw r0     // Catch: all -> 0x0093
        L_0x006a:
            int r2 = r7.runningCallsCount()     // Catch: all -> 0x0093
            r3 = 0
            if (r2 <= 0) goto L_0x0073
            r2 = 1
            goto L_0x0074
        L_0x0073:
            r2 = r3
        L_0x0074:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0093
            monitor-exit(r7)
            int r4 = r0.size()
        L_0x007b:
            if (r3 >= r4) goto L_0x0092
            java.lang.Object r5 = r0.get(r3)
            java.lang.String r6 = "executableCalls.get(i)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r5, r6)
            com.heytap.nearx.cloudconfig.datasource.task.RealExecutor$AsyncLogic r5 = (com.heytap.nearx.cloudconfig.datasource.task.RealExecutor.AsyncLogic) r5
            r1.element = r5
            java.util.concurrent.ExecutorService r6 = r7.executorService
            r5.executeOn$com_heytap_nearx_cloudconfig(r6)
            int r3 = r3 + 1
            goto L_0x007b
        L_0x0092:
            return r2
        L_0x0093:
            r0 = move-exception
            monitor-exit(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.nearx.cloudconfig.datasource.task.LogicDispatcher.promoteAndExecute():boolean");
    }

    public final synchronized void cancelAll() {
        Iterator<T> it = this.readyAsyncLogics.iterator();
        while (it.hasNext()) {
            RealExecutor.AsyncLogic asyncLogic = (RealExecutor.AsyncLogic) it.next();
            if (asyncLogic != null) {
                asyncLogic.get$com_heytap_nearx_cloudconfig().cancel();
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.heytap.nearx.cloudconfig.datasource.task.RealExecutor<*, *>.AsyncLogic");
            }
        }
        Iterator<T> it2 = this.runningAsyncLogics.iterator();
        while (it2.hasNext()) {
            RealExecutor.AsyncLogic asyncLogic2 = (RealExecutor.AsyncLogic) it2.next();
            if (asyncLogic2 != null) {
                asyncLogic2.get$com_heytap_nearx_cloudconfig().cancel();
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.heytap.nearx.cloudconfig.datasource.task.RealExecutor<*, *>.AsyncLogic");
            }
        }
        Iterator<T> it3 = this.runningSyncCalls.iterator();
        while (it3.hasNext()) {
            ((RealExecutor) it3.next()).cancel();
        }
    }

    public final void enqueue(RealExecutor<?, ?>.AsyncLogic asyncLogic) {
        Intrinsics.checkParameterIsNotNull(asyncLogic, NotificationCompat.CATEGORY_CALL);
        synchronized (this) {
            this.readyAsyncLogics.add(asyncLogic);
            RealExecutor<?, ?>.AsyncLogic findExistingLogicWithModuleId = findExistingLogicWithModuleId(asyncLogic.moduleId());
            if (findExistingLogicWithModuleId != null) {
                asyncLogic.reuseLogicModuleFrom$com_heytap_nearx_cloudconfig(findExistingLogicWithModuleId);
            }
            Unit unit = Unit.INSTANCE;
        }
        promoteAndExecute();
    }

    public final synchronized <Out> void executed(RealExecutor<?, Out> realExecutor) {
        Intrinsics.checkParameterIsNotNull(realExecutor, NotificationCompat.CATEGORY_CALL);
        this.runningSyncCalls.add(realExecutor);
    }

    public final boolean existRunningLogic(String str) {
        Intrinsics.checkParameterIsNotNull(str, "moduleId");
        if (findExistingLogicWithModuleId(str) != null) {
            return true;
        }
        return false;
    }

    public final void finished(RealExecutor<?, ?>.AsyncLogic asyncLogic) {
        Intrinsics.checkParameterIsNotNull(asyncLogic, NotificationCompat.CATEGORY_CALL);
        asyncLogic.logicPerModule$com_heytap_nearx_cloudconfig().decrementAndGet();
        finished(this.runningAsyncLogics, asyncLogic);
    }

    public final synchronized int getMaxLogicPerModule$com_heytap_nearx_cloudconfig() {
        return this.maxRequestsPerModule;
    }

    public final synchronized int getMaxRequests() {
        return this.maxRequests;
    }

    public final synchronized List<IExecutor<?, ?>> queuedLogic() {
        ArrayList arrayList;
        ArrayDeque<RealExecutor<?, ?>.AsyncLogic> arrayDeque = this.readyAsyncLogics;
        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayDeque, 10));
        Iterator<T> it = arrayDeque.iterator();
        while (it.hasNext()) {
            arrayList.add(((RealExecutor.AsyncLogic) it.next()).get$com_heytap_nearx_cloudconfig());
        }
        return arrayList;
    }

    public final synchronized int queuedLogicCount() {
        return this.readyAsyncLogics.size();
    }

    public final void removeCallback$com_heytap_nearx_cloudconfig(Runnable runnable) {
        if (this.idleCallback == runnable) {
            this.idleCallback = null;
        }
    }

    public final synchronized int runningCallsCount() {
        return this.runningAsyncLogics.size() + this.runningSyncCalls.size();
    }

    public final synchronized List<IExecutor<?, ?>> runningLogic() {
        List<IExecutor<?, ?>> unmodifiableList;
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        CollectionsKt__MutableCollectionsKt.addAll(copyOnWriteArrayList, this.runningSyncCalls);
        Iterator<T> it = this.runningAsyncLogics.iterator();
        while (it.hasNext()) {
            copyOnWriteArrayList.add(((RealExecutor.AsyncLogic) it.next()).get$com_heytap_nearx_cloudconfig());
        }
        unmodifiableList = Collections.unmodifiableList(copyOnWriteArrayList);
        Intrinsics.checkExpressionValueIsNotNull(unmodifiableList, "Collections.unmodifiableList(result)");
        return unmodifiableList;
    }

    public final synchronized void setIdleCallback(Runnable runnable) {
        if (!Intrinsics.areEqual(this.idleCallback, runnable)) {
            this.idleCallback = runnable;
        }
    }

    public final void setMaxRequests(int i) {
        if (i >= 1) {
            synchronized (this) {
                this.maxRequests = i;
                Unit unit = Unit.INSTANCE;
            }
            promoteAndExecute();
            return;
        }
        throw new IllegalArgumentException(bic.a("max < 1: ", i));
    }

    public final void setMaxRequestsPerModule(int i) {
        if (i >= 1) {
            synchronized (this) {
                this.maxRequestsPerModule = i;
                Unit unit = Unit.INSTANCE;
            }
            promoteAndExecute();
            return;
        }
        throw new IllegalArgumentException(bic.a("max < 1: ", i));
    }

    public final void finished(RealExecutor<?, ?> realExecutor) {
        Intrinsics.checkParameterIsNotNull(realExecutor, NotificationCompat.CATEGORY_CALL);
        finished(this.runningSyncCalls, realExecutor);
    }

    private final <T> void finished(Deque<T> deque, T t) {
        Runnable runnable;
        synchronized (this) {
            if (deque.remove(t)) {
                runnable = this.idleCallback;
                Unit unit = Unit.INSTANCE;
            } else {
                throw new AssertionError("ILogic wasn't in-flight!");
            }
        }
        if (!promoteAndExecute() && runnable != null) {
            runnable.run();
        }
    }

    public /* synthetic */ LogicDispatcher(ExecutorService executorService, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Companion.executorService() : executorService);
    }
}
