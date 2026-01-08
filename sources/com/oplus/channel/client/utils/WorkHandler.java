package com.oplus.channel.client.utils;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u000b\u001a\u0004\u0018\u00010\bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005J\u0016\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0006J\u0006\u0010\u0011\u001a\u00020\rR\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/oplus/channel/client/utils/WorkHandler;", "", "()V", "delayMap", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/lang/Runnable;", "", "handler", "Landroid/os/Handler;", "handlerThread", "Landroid/os/HandlerThread;", "getHandler", "post", "", "r", "postDelayed", "time", "quitSafely", "Companion", "client_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes7.dex */
public final class WorkHandler {
    public static final Companion Companion = new Companion(null);
    private static final String NAME = "ClientChannel";
    private static final String TAG = "WorkHandler";
    private static volatile WorkHandler instance;
    private ConcurrentHashMap<Runnable, Long> delayMap;
    private volatile Handler handler;
    private final HandlerThread handlerThread;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00078B@BX\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/oplus/channel/client/utils/WorkHandler$Companion;", "", "()V", "NAME", "", "TAG", "<set-?>", "Lcom/oplus/channel/client/utils/WorkHandler;", "instance", "getInstance", "client_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final WorkHandler getInstance() {
            WorkHandler workHandler = WorkHandler.instance;
            if (workHandler == null) {
                synchronized (this) {
                    workHandler = WorkHandler.instance;
                    if (workHandler == null) {
                        workHandler = new WorkHandler(null);
                        WorkHandler.instance = workHandler;
                        LogUtil.i(WorkHandler.TAG, Intrinsics.stringPlus("getInstance, instance ", WorkHandler.instance));
                    }
                }
            }
            return workHandler;
        }
    }

    private WorkHandler() {
        this.delayMap = new ConcurrentHashMap<>();
        WorkHandler$handlerThread$1 workHandler$handlerThread$1 = new HandlerThread(this) { // from class: com.oplus.channel.client.utils.WorkHandler$handlerThread$1
            final /* synthetic */ WorkHandler this$0;

            {
                this.this$0 = r1;
            }

            @Override // android.os.HandlerThread
            public void onLooperPrepared() {
                Object obj;
                Unit unit;
                super.onLooperPrepared();
                WorkHandler workHandler = this.this$0;
                try {
                    synchronized (WorkHandler.class) {
                        LogUtil.d("WorkHandler", "onLooperPrepared.");
                        workHandler.handler = new Handler(getLooper());
                        for (Map.Entry entry : workHandler.delayMap.entrySet()) {
                            Handler handler = workHandler.handler;
                            if (handler != null) {
                                handler.postDelayed((Runnable) entry.getKey(), ((Number) entry.getValue()).longValue());
                            }
                        }
                        workHandler.delayMap.clear();
                        unit = Unit.INSTANCE;
                    }
                    obj = Result.m99constructorimpl(unit);
                } catch (Throwable th) {
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r7 = Result.m102exceptionOrNullimpl(obj);
                if (r7 != null) {
                    LogUtil.e("WorkHandler", Intrinsics.stringPlus("onLooperPrepared, error: ", r7.getMessage()));
                }
            }
        };
        workHandler$handlerThread$1.start();
        this.handlerThread = workHandler$handlerThread$1;
    }

    public final Handler getHandler() {
        LogUtil.d(TAG, Intrinsics.stringPlus("getHandler, handler: ", this.handler));
        return this.handler;
    }

    public final void post(Runnable runnable) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(runnable, "r");
        Handler handler = this.handler;
        Boolean bool2 = null;
        if (handler == null) {
            bool = null;
        } else {
            bool = Boolean.valueOf(handler.post(runnable));
        }
        if (bool == null) {
            synchronized (WorkHandler.class) {
                Handler handler2 = this.handler;
                if (handler2 != null) {
                    bool2 = Boolean.valueOf(handler2.post(runnable));
                }
                if (bool2 == null) {
                    LogUtil.d(TAG, "post handler is null, add to map.");
                    this.delayMap.put(runnable, 0L);
                }
            }
        }
    }

    public final void postDelayed(Runnable runnable, long j) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(runnable, "r");
        Handler handler = this.handler;
        Boolean bool2 = null;
        if (handler == null) {
            bool = null;
        } else {
            bool = Boolean.valueOf(handler.postDelayed(runnable, j));
        }
        if (bool == null) {
            synchronized (WorkHandler.class) {
                Handler handler2 = this.handler;
                if (handler2 != null) {
                    bool2 = Boolean.valueOf(handler2.postDelayed(runnable, j));
                }
                if (bool2 == null) {
                    LogUtil.d(TAG, "postDelayed handler is null, add to map.");
                    this.delayMap.put(runnable, Long.valueOf(j));
                }
            }
        }
    }

    public final void quitSafely() {
        synchronized (WorkHandler.class) {
            LogUtil.d(TAG, "quitSafely.");
            instance = null;
            this.handlerThread.quitSafely();
            this.handler = null;
            this.delayMap.clear();
        }
    }

    public /* synthetic */ WorkHandler(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
