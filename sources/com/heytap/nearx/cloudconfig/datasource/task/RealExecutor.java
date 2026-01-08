package com.heytap.nearx.cloudconfig.datasource.task;

import com.heytap.nearx.cloudconfig.api.Callback;
import com.heytap.nearx.cloudconfig.api.ICloudStepTask;
import com.heytap.nearx.cloudconfig.api.IExecutor;
import com.heytap.nearx.cloudconfig.observable.NamedRunnable;
import com.heytap.nearx.cloudconfig.util.LogUtils;
import com.oplus.channel.client.utils.Constants;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RealExecutor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003:\u0001\u0017B\u0019\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0002J\u0016\u0010\u000f\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u0011H\u0016J\r\u0010\u0012\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u0013J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\fH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/heytap/nearx/cloudconfig/datasource/task/RealExecutor;", "In", "Out", "Lcom/heytap/nearx/cloudconfig/api/IExecutor;", "stepTask", "Lcom/heytap/nearx/cloudconfig/api/ICloudStepTask;", "(Lcom/heytap/nearx/cloudconfig/api/ICloudStepTask;)V", "executedFlag", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getStepTask", "()Lcom/heytap/nearx/cloudconfig/api/ICloudStepTask;", TrackHelper.KEY_CANCEL, "", "dispatcher", "Lcom/heytap/nearx/cloudconfig/datasource/task/LogicDispatcher;", "enqueue", Constants.METHOD_CALLBACK, "Lcom/heytap/nearx/cloudconfig/api/Callback;", "execute", "()Ljava/lang/Object;", "isExecuted", "", "requireNotExecuted", "AsyncLogic", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public abstract class RealExecutor<In, Out> implements IExecutor<In, Out> {
    private AtomicBoolean executedFlag = new AtomicBoolean(false);
    private final ICloudStepTask<In, Out> stepTask;

    public RealExecutor(ICloudStepTask<In, Out> iCloudStepTask) {
        Intrinsics.checkParameterIsNotNull(iCloudStepTask, "stepTask");
        this.stepTask = iCloudStepTask;
    }

    /* access modifiers changed from: private */
    public final LogicDispatcher dispatcher() {
        return LogicDispatcher.Companion.getInstance();
    }

    private final void requireNotExecuted() {
        if (!this.executedFlag.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed".toString());
        }
    }

    @Override // com.heytap.nearx.cloudconfig.api.IExecutor
    public void cancel() {
        throw new NotImplementedError("An operation is not implemented: not implemented");
    }

    @Override // com.heytap.nearx.cloudconfig.api.IExecutor
    public void enqueue(Callback<Out> callback) {
        Intrinsics.checkParameterIsNotNull(callback, Constants.METHOD_CALLBACK);
        requireNotExecuted();
        dispatcher().enqueue(new AsyncLogic(this, this.stepTask.configId(), callback));
    }

    @Override // com.heytap.nearx.cloudconfig.api.IExecutor
    public Out execute() {
        requireNotExecuted();
        try {
            dispatcher().executed(this);
            return this.stepTask.process();
        } finally {
            dispatcher().finished((RealExecutor<?, ?>) this);
        }
    }

    public final ICloudStepTask<In, Out> getStepTask() {
        return this.stepTask;
    }

    @Override // com.heytap.nearx.cloudconfig.api.IExecutor
    public boolean isExecuted() {
        return this.executedFlag.get();
    }

    /* compiled from: RealExecutor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0014J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u000eJ\u0019\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0010H\u0000¢\u0006\u0002\b\u0011J\r\u0010\u0007\u001a\u00020\bH\u0000¢\u0006\u0002\b\u0012J\u0006\u0010\u0013\u001a\u00020\u0003J!\u0010\u0014\u001a\u00020\n2\u0012\u0010\u0015\u001a\u000e0\u0000R\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0010H\u0000¢\u0006\u0002\b\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/heytap/nearx/cloudconfig/datasource/task/RealExecutor$AsyncLogic;", "Lcom/heytap/nearx/cloudconfig/observable/NamedRunnable;", "id", "", "responseCallback", "Lcom/heytap/nearx/cloudconfig/api/Callback;", "(Lcom/heytap/nearx/cloudconfig/datasource/task/RealExecutor;Ljava/lang/String;Lcom/heytap/nearx/cloudconfig/api/Callback;)V", "logicPerModule", "Ljava/util/concurrent/atomic/AtomicInteger;", "execute", "", "executeOn", "executorService", "Ljava/util/concurrent/ExecutorService;", "executeOn$com_heytap_nearx_cloudconfig", "get", "Lcom/heytap/nearx/cloudconfig/datasource/task/RealExecutor;", "get$com_heytap_nearx_cloudconfig", "logicPerModule$com_heytap_nearx_cloudconfig", "moduleId", "reuseLogicModuleFrom", "other", "reuseLogicModuleFrom$com_heytap_nearx_cloudconfig", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public final class AsyncLogic extends NamedRunnable {
        private final String id;
        private volatile AtomicInteger logicPerModule;
        private final Callback<Out> responseCallback;
        final /* synthetic */ RealExecutor this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public AsyncLogic(RealExecutor realExecutor, String str, Callback<Out> callback) {
            super("Logic %s", callback);
            Intrinsics.checkParameterIsNotNull(str, "id");
            Intrinsics.checkParameterIsNotNull(callback, "responseCallback");
            this.this$0 = realExecutor;
            this.id = str;
            this.responseCallback = callback;
            this.logicPerModule = new AtomicInteger(0);
        }

        @Override // com.heytap.nearx.cloudconfig.observable.NamedRunnable
        public void execute() {
            boolean z;
            IOException e;
            try {
                try {
                    z = true;
                } catch (IOException e2) {
                    e = e2;
                    z = false;
                }
                try {
                    this.responseCallback.onResult(this.this$0.getStepTask().process());
                } catch (IOException e3) {
                    e = e3;
                    if (z) {
                        LogUtils logUtils = LogUtils.INSTANCE;
                        String message = e.getMessage();
                        if (message == null) {
                            message = "executeError";
                        }
                        logUtils.w("RealExecutor", message, e, new Object[0]);
                    } else {
                        this.responseCallback.onFailure(e);
                    }
                }
            } finally {
                this.this$0.dispatcher().finished(this);
            }
        }

        public final void executeOn$com_heytap_nearx_cloudconfig(ExecutorService executorService) {
            try {
                Intrinsics.checkParameterIsNotNull(executorService, "executorService");
                Thread.holdsLock(this.this$0.dispatcher());
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e);
                    this.responseCallback.onFailure(interruptedIOException);
                    this.this$0.dispatcher().finished(this);
                }
            } catch (Throwable th) {
                this.this$0.dispatcher().finished(this);
                throw th;
            }
        }

        public final RealExecutor<In, Out> get$com_heytap_nearx_cloudconfig() {
            return this.this$0;
        }

        public final AtomicInteger logicPerModule$com_heytap_nearx_cloudconfig() {
            return this.logicPerModule;
        }

        public final String moduleId() {
            return this.id;
        }

        public final void reuseLogicModuleFrom$com_heytap_nearx_cloudconfig(RealExecutor<?, ?>.AsyncLogic asyncLogic) {
            Intrinsics.checkParameterIsNotNull(asyncLogic, "other");
            this.logicPerModule = asyncLogic.logicPerModule;
        }

        public /* synthetic */ AsyncLogic(RealExecutor realExecutor, String str, Callback callback, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(realExecutor, (i & 1) != 0 ? "" : str, callback);
        }
    }
}
