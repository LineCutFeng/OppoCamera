package com.heytap.nearx.cloudconfig.impl;

import androidx.exifinterface.media.ExifInterface;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.bean.ConfigTrace;
import com.heytap.nearx.cloudconfig.bean.ConfigTraceKt;
import com.heytap.nearx.cloudconfig.bean.EntityQueryParams;
import com.heytap.nearx.cloudconfig.observable.Observable;
import com.heytap.nearx.cloudconfig.observable.OnErrorSubscriber;
import com.heytap.nearx.cloudconfig.observable.OnSubscribe;
import com.heytap.nearx.cloudconfig.observable.Scheduler;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.j0c;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QueryExecutor.kt */
/* access modifiers changed from: package-private */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u00020\u0006B\u0015\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0011\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0004H\u0002J\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\nH\u0002J\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J%\u0010\u0019\u001a\u0004\u0018\u0001H\u001a\"\u0004\b\u0001\u0010\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016¢\u0006\u0002\u0010\u001fR\u000e\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u000fX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/heytap/nearx/cloudconfig/impl/ObservableQueryExecutor;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/heytap/nearx/cloudconfig/impl/QueryExecutor;", "Lkotlin/Function1;", "", "", "Lcom/heytap/nearx/cloudconfig/observable/OnErrorSubscriber;", "cloudConfig", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "configCode", "", "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Ljava/lang/String;)V", "firedEvent", "Ljava/util/concurrent/atomic/AtomicBoolean;", "observable", "Lcom/heytap/nearx/cloudconfig/observable/Observable;", "trace", "Lcom/heytap/nearx/cloudconfig/bean/ConfigTrace;", "invoke", "state", "invokeAndSet", "message", "onError", "e", "", "queryEntities", "R", AIAskManager.KEY_QUERY_PARAMS, "Lcom/heytap/nearx/cloudconfig/bean/EntityQueryParams;", "adapter", "Lcom/heytap/nearx/cloudconfig/impl/IDataWrapper;", "(Lcom/heytap/nearx/cloudconfig/bean/EntityQueryParams;Lcom/heytap/nearx/cloudconfig/impl/IDataWrapper;)Ljava/lang/Object;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class ObservableQueryExecutor<T> extends QueryExecutor<T> implements Function1<Integer, Unit>, OnErrorSubscriber {
    private final CloudConfigCtrl cloudConfig;
    private final AtomicBoolean firedEvent = new AtomicBoolean(false);
    private final Observable<String> observable = Observable.Companion.create(new OnSubscribe<String>(this) { // from class: com.heytap.nearx.cloudconfig.impl.ObservableQueryExecutor$observable$1
        final /* synthetic */ ObservableQueryExecutor this$0;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        {
            this.this$0 = r1;
        }

        @Override // com.heytap.nearx.cloudconfig.observable.OnSubscribe
        public void call(Function1<? super String, Unit> function1) {
            Intrinsics.checkParameterIsNotNull(function1, "subscriber");
            int state = this.this$0.trace.getState();
            if (this.this$0.cloudConfig.isInitialized$com_heytap_nearx_cloudconfig()) {
                if (ConfigTraceKt.isExist(state) || ConfigTraceKt.isFailed(state)) {
                    ObservableQueryExecutor observableQueryExecutor = this.this$0;
                    observableQueryExecutor.invokeAndSet("onConfigSubscribed, fireEvent user localResult " + ConfigTrace.errorInfo$default(this.this$0.trace, false, 1, null));
                }
            } else if (ConfigTraceKt.isSuccess(state) || ConfigTraceKt.isFailed(state)) {
                this.this$0.invokeAndSet(bic.a("onConfigSubscribed, fireEvent with netResult ", state));
            } else {
                this.this$0.cloudConfig.getLogger().i(this.this$0.getTAG(), "onConfigSubscribed, wait for Init ...", null, new Object[0]);
            }
        }
    }, new Function0<Unit>(this) { // from class: com.heytap.nearx.cloudconfig.impl.ObservableQueryExecutor$observable$2
        final /* synthetic */ ObservableQueryExecutor this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.trace.unregisterObserver(this.this$0);
            this.this$0.cloudConfig.getLogger().i(this.this$0.getTAG(), "onDisposed, unregister current observable ... ", null, new Object[0]);
        }
    });
    private final ConfigTrace trace;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ObservableQueryExecutor(CloudConfigCtrl cloudConfigCtrl, String str) {
        super(cloudConfigCtrl, str);
        Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, "cloudConfig");
        Intrinsics.checkParameterIsNotNull(str, "configCode");
        this.cloudConfig = cloudConfigCtrl;
        this.trace = cloudConfigCtrl.trace(str);
    }

    /* access modifiers changed from: private */
    public final void invokeAndSet(String str) {
        this.observable.invoke$com_heytap_nearx_cloudconfig(getConfigCode());
        this.firedEvent.set(true);
        this.cloudConfig.getLogger().i(getTAG(), str, null, new Object[0]);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    @Override // com.heytap.nearx.cloudconfig.observable.OnErrorSubscriber
    public void onError(Throwable th) {
        Intrinsics.checkParameterIsNotNull(th, "e");
        this.observable.onError$com_heytap_nearx_cloudconfig(th);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.heytap.nearx.cloudconfig.observable.Observable, R] */
    @Override // com.heytap.nearx.cloudconfig.impl.QueryExecutor
    public <R> R queryEntities(EntityQueryParams entityQueryParams, IDataWrapper iDataWrapper) {
        Intrinsics.checkParameterIsNotNull(entityQueryParams, AIAskManager.KEY_QUERY_PARAMS);
        Intrinsics.checkParameterIsNotNull(iDataWrapper, "adapter");
        this.trace.registerObserver(this);
        return this.observable.observeOn(Scheduler.Companion.io()).map(new Function1<String, Object>(this, entityQueryParams, iDataWrapper) { // from class: com.heytap.nearx.cloudconfig.impl.ObservableQueryExecutor$queryEntities$1
            final /* synthetic */ IDataWrapper $adapter;
            final /* synthetic */ EntityQueryParams $queryParams;
            final /* synthetic */ ObservableQueryExecutor this$0;

            {
                this.this$0 = r1;
                this.$queryParams = r2;
                this.$adapter = r3;
            }

            public final Object invoke(String str) {
                Intrinsics.checkParameterIsNotNull(str, "it");
                Object realQuery = this.this$0.realQuery(this.$queryParams, this.$adapter);
                if (realQuery == null) {
                    this.this$0.onError(new IllegalStateException("未匹配到符合条件的数据"));
                } else if (!(realQuery instanceof File)) {
                    return realQuery;
                } else {
                    File file = (File) realQuery;
                    String name = file.getName();
                    if (!(name == null || name.length() == 0)) {
                        return file;
                    }
                    this.this$0.onError(new IllegalStateException("未匹配到符合条件的文件"));
                }
                return null;
            }
        });
    }

    public void invoke(int i) {
        if (ConfigTraceKt.isSuccess(i) || this.trace.isException(i)) {
            invokeAndSet("onConfigChanged, fireEvent with state: " + ConfigTrace.errorInfo$default(this.trace, false, 1, null) + BaseDrawConfig.ELLIPSIS);
        } else if (!this.cloudConfig.isInitialized$com_heytap_nearx_cloudconfig() || this.firedEvent.get()) {
            j0c logger = this.cloudConfig.getLogger();
            String tag = getTAG();
            logger.i(tag, "onConfigStateChanged,  needn't fireEvent, state: " + ConfigTrace.errorInfo$default(this.trace, false, 1, null), null, new Object[0]);
        } else if (ConfigTraceKt.isExist(i) && !this.cloudConfig.getFireUntilFetched()) {
            invokeAndSet("onConfigLoaded, fireEvent for first time, state: " + ConfigTrace.errorInfo$default(this.trace, false, 1, null));
        } else if (ConfigTraceKt.isFailed(i)) {
            invokeAndSet("onConfigFailed, fireEvent for first time, state: " + this.trace.errorInfo(true));
        } else {
            j0c logger2 = this.cloudConfig.getLogger();
            String tag2 = getTAG();
            logger2.i(tag2, "onConfigStateChanged,  need not fireEvent, state: " + ConfigTrace.errorInfo$default(this.trace, false, 1, null), null, new Object[0]);
        }
    }
}
