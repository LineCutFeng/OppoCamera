package com.oplus.tbluniformeditor.plugins.aihd.function;

import com.oplus.aiunit.vision.cj0;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tbluniformeditor.plugins.aihd.engine.IAihdEngine;
import com.oplus.tbluniformeditor.plugins.aihd.engine.UploadParams;
import com.oplus.tbluniformeditor.plugins.aihd.utils.AIhdUtils;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.PluginContext;
import java.util.HashMap;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* compiled from: AihdAlgoImpl.kt */
@Metadata(d1 = {"\u0000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0015\u0018\u0000 ,2\u00020\u0001:\u0001,B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0015\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002¢\u0006\u0002\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u0012\u0010\u001d\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0010\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u001f\u001a\u00020\nH\u0016J\u0012\u0010 \u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010!\u001a\u00020\"H\u0002J\b\u0010#\u001a\u00020\"H\u0016J.\u0010$\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020&2\b\u0010(\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u001d\u0010)\u001a\u00020\"*\u00020*2\u0006\u0010\u0016\u001a\u00020\u0017H@ø\u0001\u0000¢\u0006\u0002\u0010+R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\r\u001a\u00020\u000e*\u00020\u000f8BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011\u0002\u0004\n\u0002\b\u0019¨\u0006-"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aihd/function/AihdAlgoImpl;", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginFuncDelegate;", "context", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/PluginContext;", "(Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/PluginContext;)V", "aihdEngine", "Lcom/oplus/tbluniformeditor/plugins/aihd/engine/IAihdEngine;", "currentJob", "Lkotlinx/coroutines/Job;", "isSuccess", "", "lock", "Ljava/lang/Object;", "algorithm", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "Lkotlinx/coroutines/Dispatchers;", "getAlgorithm", "(Lkotlinx/coroutines/Dispatchers;)Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "algorithm$delegate", "Lkotlin/Lazy;", "aihdResultCallback", "com/oplus/tbluniformeditor/plugins/aihd/function/AihdAlgoImpl$aihdResultCallback$1", "accessor", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;", "(Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;)Lcom/oplus/tbluniformeditor/plugins/aihd/function/AihdAlgoImpl$aihdResultCallback$1;", TrackHelper.KEY_CANCEL, "execute", "getAlgoPluginName", "", "getInputInfo", "getOutputInfo", "hasInitialized", "initialize", "notifyEnd", "", "release", "setErrorResult", "errorCode", "", UploadParams.Response.REFUSED_TYPE, "message", "waitForTimeout", "Lkotlinx/coroutines/CoroutineScope;", "(Lkotlinx/coroutines/CoroutineScope;Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "libaihdplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class AihdAlgoImpl implements IPluginFuncDelegate {
    public static final Companion Companion = new Companion(null);
    private static final long EXECUTE_TIME_OUT;
    private static final String TAG;
    private IAihdEngine aihdEngine;
    private final PluginContext context;
    private Job currentJob;
    private boolean isSuccess;
    private final Object lock = new Object();
    private final Lazy algorithm$delegate = LazyKt.lazy(AihdAlgoImpl$algorithm$2.INSTANCE);

    /* compiled from: AihdAlgoImpl.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aihd/function/AihdAlgoImpl$Companion;", "", "()V", "EXECUTE_TIME_OUT", "", "TAG", "", "libaihdplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes2.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public AihdAlgoImpl(PluginContext pluginContext) {
        Intrinsics.checkNotNullParameter(pluginContext, "context");
        this.context = pluginContext;
    }

    public final AihdAlgoImpl$aihdResultCallback$1 aihdResultCallback(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        return new AihdAlgoImpl$aihdResultCallback$1(iPluginArgumentsAccessor, this);
    }

    public final ExecutorCoroutineDispatcher getAlgorithm(Dispatchers dispatchers) {
        return (ExecutorCoroutineDispatcher) this.algorithm$delegate.getValue();
    }

    public final void notifyEnd() {
        synchronized (this.lock) {
            this.lock.notifyAll();
            Unit unit = Unit.INSTANCE;
        }
        Job job = this.currentJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.currentJob = null;
    }

    public final void setErrorResult(int i, int i2, String str, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String str2;
        HashMap hashMap = new HashMap();
        hashMap.put(Constant.AIHD_RESULT_CODE, Integer.valueOf(i));
        hashMap.put(Constant.AIHD_REFUSE_TYPE, Integer.valueOf(i2));
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        hashMap.put(Constant.AIHD_RESULT_MSG, str2);
        iPluginArgumentsAccessor.setImmediateArg(Constant.AIHD_RESPONSE_RESULT, hashMap);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, Integer.valueOf(i));
        if (str == null) {
            str = "";
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, str);
        this.isSuccess = false;
    }

    public static /* synthetic */ void setErrorResult$default(AihdAlgoImpl aihdAlgoImpl, int i, int i2, String str, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        aihdAlgoImpl.setErrorResult(i, i2, str, iPluginArgumentsAccessor);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object waitForTimeout(kotlinx.coroutines.CoroutineScope r4, com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r3 = this;
            boolean r4 = r6 instanceof com.oplus.tbluniformeditor.plugins.aihd.function.AihdAlgoImpl$waitForTimeout$1
            if (r4 == 0) goto L_0x0013
            r4 = r6
            com.oplus.tbluniformeditor.plugins.aihd.function.AihdAlgoImpl$waitForTimeout$1 r4 = (com.oplus.tbluniformeditor.plugins.aihd.function.AihdAlgoImpl$waitForTimeout$1) r4
            int r0 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L_0x0013
            int r0 = r0 - r1
            r4.label = r0
            goto L_0x0018
        L_0x0013:
            com.oplus.tbluniformeditor.plugins.aihd.function.AihdAlgoImpl$waitForTimeout$1 r4 = new com.oplus.tbluniformeditor.plugins.aihd.function.AihdAlgoImpl$waitForTimeout$1
            r4.<init>(r3, r6)
        L_0x0018:
            java.lang.Object r6 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L_0x003a
            if (r1 != r2) goto L_0x0032
            java.lang.Object r3 = r4.L$1
            r5 = r3
            com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor r5 = (com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor) r5
            java.lang.Object r3 = r4.L$0
            com.oplus.tbluniformeditor.plugins.aihd.function.AihdAlgoImpl r3 = (com.oplus.tbluniformeditor.plugins.aihd.function.AihdAlgoImpl) r3
            kotlin.ResultKt.throwOnFailure(r6)
            goto L_0x004d
        L_0x0032:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L_0x003a:
            kotlin.ResultKt.throwOnFailure(r6)
            r4.L$0 = r3
            r4.L$1 = r5
            r4.label = r2
            r1 = 60000(0xea60, double:2.9644E-319)
            java.lang.Object r4 = kotlinx.coroutines.DelayKt.delay(r1, r4)
            if (r4 != r0) goto L_0x004d
            return r0
        L_0x004d:
            r4 = 0
            java.lang.String r6 = "Timeout"
            r0 = 6
            r3.setErrorResult(r0, r4, r6, r5)
            r3.notifyEnd()
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.aihd.function.AihdAlgoImpl.waitForTimeout(kotlinx.coroutines.CoroutineScope, com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean cancel(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        cj0.c(TAG, "[cancel] ");
        setErrorResult(9, 0, TrackHelper.KEY_CANCEL, iPluginArgumentsAccessor);
        IAihdEngine iAihdEngine = this.aihdEngine;
        if (iAihdEngine != null) {
            iAihdEngine.cancelProcess();
        }
        this.aihdEngine = null;
        notifyEnd();
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean execute(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        cj0.c(TAG, "[execute] start");
        this.isSuccess = false;
        this.currentJob = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO(), null, new AihdAlgoImpl$execute$1(this, iPluginArgumentsAccessor, null), 2, null);
        synchronized (this.lock) {
            this.lock.wait();
            Unit unit = Unit.INSTANCE;
        }
        cj0.c(TAG, "[execute] completed isSuccess:" + this.isSuccess);
        return this.isSuccess;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public String getAlgoPluginName() {
        return TAG;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getInputInfo(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        cj0.c(TAG, "[getInputInfo]");
        if (iPluginArgumentsAccessor == null) {
            cj0.f(TAG, "[getInputInfo] fail: accessor is null", null);
            return false;
        } else if (!AIhdUtils.setInputArguments(iPluginArgumentsAccessor)) {
            return false;
        } else {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, "msg_success");
            return true;
        }
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getOutputInfo(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        cj0.c(TAG, "[getOutputInfo]");
        if (!AIhdUtils.requireSingleBitmapOutput(iPluginArgumentsAccessor)) {
            return false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, "msg_success");
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean hasInitialized() {
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean initialize(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public void release() {
        cj0.c(TAG, "[release]");
        notifyEnd();
        IAihdEngine iAihdEngine = this.aihdEngine;
        if (iAihdEngine != null) {
            iAihdEngine.close();
        }
        this.aihdEngine = null;
    }
}
