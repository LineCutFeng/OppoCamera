package com.oplus.tbluniformeditor.plugins.airepair;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.oplus.aiunit.eraser.data.DeReflectionResult;
import com.oplus.aiunit.eraser.data.DebluringResult;
import com.oplus.aiunit.vision.cj0;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tbluniformeditor.plugins.ailighting.PluginArgumentsAccessorExtKt;
import com.oplus.tbluniformeditor.plugins.airepair.client.DeReflectionClient;
import com.oplus.tbluniformeditor.plugins.airepair.client.DeblurClient;
import com.oplus.tbluniformeditor.plugins.airepair.client.RMDeblurClient;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.PluginContext;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* compiled from: AIRepairAlgoImpl.kt */
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 A2\u00020\u0001:\u0001AB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0016J\u0018\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&H\u0002J\u0010\u0010(\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0016J\b\u0010)\u001a\u00020*H\u0016J\u0012\u0010+\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u0010\u0010,\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0016J\b\u0010-\u001a\u00020 H\u0016J\u0012\u0010.\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\b\u0010/\u001a\u00020$H\u0002J\b\u00100\u001a\u00020$H\u0016J\u001c\u00101\u001a\u00020 *\u0002022\u0006\u00103\u001a\u00020&2\u0006\u0010!\u001a\u00020\"H\u0002J\u001c\u00104\u001a\u00020 *\u0002022\u0006\u00103\u001a\u00020&2\u0006\u0010!\u001a\u00020\"H\u0002J\u001c\u00105\u001a\u00020 *\u0002022\u0006\u00103\u001a\u00020&2\u0006\u0010!\u001a\u00020\"H\u0002J\u000e\u00106\u001a\u00020 *\u0004\u0018\u00010\"H\u0002JP\u00107\u001a\u00020 *\u0002022\u0006\u0010!\u001a\u00020\"2\b\u00103\u001a\u0004\u0018\u00010&2\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u0002092\b\u0010;\u001a\u0004\u0018\u00010*2\u0016\b\u0002\u0010<\u001a\u0010\u0012\u0004\u0012\u00020*\u0012\u0006\u0012\u0004\u0018\u00010>0=H\u0002J\u001d\u0010?\u001a\u00020$*\u0002022\u0006\u0010!\u001a\u00020\"H@ø\u0001\u0000¢\u0006\u0002\u0010@R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\u000e8BX\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0012\u001a\u00020\u0013X\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0002¢\u0006\f\n\u0004\b\u0018\u0010\f\u001a\u0004\b\u0016\u0010\u0017R\u001f\u0010\u0019\u001a\u00020\u001a*\u00020\u001b8BX\u0002¢\u0006\f\n\u0004\b\u001e\u0010\f\u001a\u0004\b\u001c\u0010\u001d\u0002\u0004\n\u0002\b\u0019¨\u0006B"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/airepair/AIRepairAlgoImpl;", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginFuncDelegate;", "context", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/PluginContext;", "(Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/PluginContext;)V", "currentJob", "Lkotlinx/coroutines/Job;", "deRefreshClient", "Lcom/oplus/tbluniformeditor/plugins/airepair/client/DeReflectionClient;", "getDeRefreshClient", "()Lcom/oplus/tbluniformeditor/plugins/airepair/client/DeReflectionClient;", "deRefreshClient$delegate", "Lkotlin/Lazy;", "deblurClient", "Lcom/oplus/tbluniformeditor/plugins/airepair/client/DeblurClient;", "getDeblurClient", "()Lcom/oplus/tbluniformeditor/plugins/airepair/client/DeblurClient;", "deblurClient$delegate", "lock", "Ljava/lang/Object;", "rmDeblurClient", "Lcom/oplus/tbluniformeditor/plugins/airepair/client/RMDeblurClient;", "getRmDeblurClient", "()Lcom/oplus/tbluniformeditor/plugins/airepair/client/RMDeblurClient;", "rmDeblurClient$delegate", "algorithm", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "Lkotlinx/coroutines/Dispatchers;", "getAlgorithm", "(Lkotlinx/coroutines/Dispatchers;)Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "algorithm$delegate", TrackHelper.KEY_CANCEL, "", "accessor", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;", "drawResult", "", "source", "Landroid/graphics/Bitmap;", "targetBitmap", "execute", "getAlgoPluginName", "", "getInputInfo", "getOutputInfo", "hasInitialized", "initialize", "notifyEnd", "release", "executeDeReflection", "Lkotlinx/coroutines/CoroutineScope;", "image", "executeDeblur", "executeSharpen", "isCommandValid", "setResult", "code", "", "specifyCode", "message", "extra", "", "", "waitForTimeout", "(Lkotlinx/coroutines/CoroutineScope;Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "libairepairplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAIRepairAlgoImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIRepairAlgoImpl.kt\ncom/oplus/tbluniformeditor/plugins/airepair/AIRepairAlgoImpl\n+ 2 PluginArgumentsAccessorExt.kt\ncom/oplus/tbluniformeditor/plugins/airepair/PluginArgumentsAccessorExt\n*L\n1#1,322:1\n50#2,5:323\n50#2,5:328\n*S KotlinDebug\n*F\n+ 1 AIRepairAlgoImpl.kt\ncom/oplus/tbluniformeditor/plugins/airepair/AIRepairAlgoImpl\n*L\n146#1:323,5\n295#1:328,5\n*E\n"})
/* loaded from: classes2.dex */
public final class AIRepairAlgoImpl implements IPluginFuncDelegate {
    public static final Companion Companion = new Companion(null);
    private static final long EXECUTE_TIME_OUT;
    private static final String TAG;
    private final PluginContext context;
    private Job currentJob;
    private final Lazy deblurClient$delegate = LazyKt.lazy(new Function0<DeblurClient>(this) { // from class: com.oplus.tbluniformeditor.plugins.airepair.AIRepairAlgoImpl$deblurClient$2
        final /* synthetic */ AIRepairAlgoImpl this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final DeblurClient invoke() {
            Context context = AIRepairAlgoImpl.access$getContext$p(this.this$0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context.context");
            return new DeblurClient(context);
        }
    });
    private final Lazy deRefreshClient$delegate = LazyKt.lazy(new Function0<DeReflectionClient>(this) { // from class: com.oplus.tbluniformeditor.plugins.airepair.AIRepairAlgoImpl$deRefreshClient$2
        final /* synthetic */ AIRepairAlgoImpl this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final DeReflectionClient invoke() {
            Context context = AIRepairAlgoImpl.access$getContext$p(this.this$0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context.context");
            return new DeReflectionClient(context);
        }
    });
    private final Lazy rmDeblurClient$delegate = LazyKt.lazy(new Function0<RMDeblurClient>(this) { // from class: com.oplus.tbluniformeditor.plugins.airepair.AIRepairAlgoImpl$rmDeblurClient$2
        final /* synthetic */ AIRepairAlgoImpl this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final RMDeblurClient invoke() {
            Context context = this.this$0.context.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context.context");
            return new RMDeblurClient(context);
        }
    });
    private final Object lock = new Object();
    private final Lazy algorithm$delegate = LazyKt.lazy(AIRepairAlgoImpl$algorithm$2.INSTANCE);

    /* compiled from: AIRepairAlgoImpl.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/airepair/AIRepairAlgoImpl$Companion;", "", "()V", "EXECUTE_TIME_OUT", "", "TAG", "", "libairepairplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes2.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public AIRepairAlgoImpl(PluginContext pluginContext) {
        Intrinsics.checkNotNullParameter(pluginContext, "context");
        this.context = pluginContext;
    }

    private final void drawResult(Bitmap bitmap, Bitmap bitmap2) {
        new Canvas(bitmap).drawBitmap(bitmap2, 0.0f, 0.0f, new Paint(6));
    }

    public final boolean executeDeReflection(CoroutineScope coroutineScope, Bitmap bitmap, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        DeReflectionResult deReflectionImage = getDeRefreshClient().deReflectionImage(bitmap);
        if (deReflectionImage == null) {
            return setResult(coroutineScope, iPluginArgumentsAccessor, null, -1, -1, "结果为null", MapsKt.emptyMap());
        }
        Bitmap bitmap2 = deReflectionImage.getBitmap();
        int code = deReflectionImage.getCode();
        int specificCode = deReflectionImage.getSpecificCode();
        String msg = deReflectionImage.getMsg();
        if (msg == null) {
            msg = "";
        }
        return setResult(coroutineScope, iPluginArgumentsAccessor, bitmap2, code, specificCode, msg, MapsKt.mapOf(TuplesKt.to("key_response_mask", deReflectionImage.getMaskBitmap())));
    }

    public final boolean executeDeblur(CoroutineScope coroutineScope, Bitmap bitmap, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        DebluringResult deblurImage = getDeblurClient().deblurImage(bitmap);
        if (deblurImage != null) {
            return setResult$default(this, coroutineScope, iPluginArgumentsAccessor, deblurImage.getBitmap(), deblurImage.getCode(), deblurImage.getSpecificCode(), deblurImage.getMsg(), null, 32, null);
        }
        return setResult(coroutineScope, iPluginArgumentsAccessor, null, -1, -1, "结果为null", MapsKt.emptyMap());
    }

    public final boolean executeSharpen(CoroutineScope coroutineScope, Bitmap bitmap, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Boolean bool = (Boolean) iPluginArgumentsAccessor.getArg("key_is_cloud_type", Boolean.FALSE);
        RMDeblurClient rmDeblurClient = getRmDeblurClient();
        Intrinsics.checkNotNullExpressionValue(bool, "isCloudType");
        RMDeblurClient.RMDebulerResultData doDeblur = rmDeblurClient.doDeblur(bitmap, bool.booleanValue());
        if (doDeblur != null) {
            return setResult$default(this, coroutineScope, iPluginArgumentsAccessor, doDeblur.getResultImage(), doDeblur.getCode(), doDeblur.getSpecificCode(), doDeblur.getMsg(), null, 32, null);
        }
        return setResult(coroutineScope, iPluginArgumentsAccessor, null, -1, -1, "结果为null", MapsKt.emptyMap());
    }

    public final ExecutorCoroutineDispatcher getAlgorithm(Dispatchers dispatchers) {
        return (ExecutorCoroutineDispatcher) this.algorithm$delegate.getValue();
    }

    private final DeReflectionClient getDeRefreshClient() {
        return (DeReflectionClient) this.deRefreshClient$delegate.getValue();
    }

    private final DeblurClient getDeblurClient() {
        return (DeblurClient) this.deblurClient$delegate.getValue();
    }

    private final RMDeblurClient getRmDeblurClient() {
        return (RMDeblurClient) this.rmDeblurClient$delegate.getValue();
    }

    private final boolean isCommandValid(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (iPluginArgumentsAccessor == null) {
            cj0.f(TAG, "[isCommandValid] argumentsAccessor is null", null);
            return false;
        }
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null);
        if (str == null) {
            return false;
        }
        int hashCode = str.hashCode();
        if (hashCode != -1988995058) {
            if (hashCode != -1455013295) {
                if (hashCode != 2136054541 || !str.equals(Constant.CMD_DEBLUR)) {
                    return false;
                }
            } else if (!str.equals(Constant.CMD_DEREFRESH)) {
                return false;
            }
        } else if (!str.equals(Constant.CMD_SHARPEN)) {
            return false;
        }
        return true;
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

    private final boolean setResult(CoroutineScope coroutineScope, IPluginArgumentsAccessor iPluginArgumentsAccessor, Bitmap bitmap, int i, int i2, String str, Map<String, ? extends Object> map) {
        Object obj;
        int i3;
        Bitmap bitmap2;
        if (!CoroutineScopeKt.isActive(coroutineScope)) {
            cj0.c(TAG, "[setResult] request is inactive, ignore this result");
            return false;
        }
        Map mutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("key_response_code", Integer.valueOf(i)), TuplesKt.to("key_response_specify_code", Integer.valueOf(i2)), TuplesKt.to("key_response_msg", str));
        mutableMapOf.putAll(map);
        iPluginArgumentsAccessor.setImmediateArg("key_response_result", mutableMapOf);
        Object obj2 = null;
        try {
            Result.Companion companion = Result.Companion;
            Object[] objArr = (Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP, null);
            if (objArr != null) {
                bitmap2 = objArr[0];
            } else {
                bitmap2 = null;
            }
            boolean z = bitmap2 instanceof Bitmap;
            Bitmap bitmap3 = bitmap2;
            if (!z) {
                bitmap3 = null;
            }
            obj = Result.m99constructorimpl(bitmap3);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r6 = Result.m102exceptionOrNullimpl(obj);
        if (r6 != null) {
            cj0.f(PluginArgumentsAccessorExtKt.TAG, "[getArrayArg] error, key is global_key_output_source_map", r6);
        }
        if (!Result.m105isFailureimpl(obj)) {
            obj2 = obj;
        }
        Bitmap bitmap4 = (Bitmap) obj2;
        if (!(bitmap == null || bitmap4 == null)) {
            drawResult(bitmap4, bitmap);
        }
        if (bitmap == null) {
            i3 = 301;
        } else {
            i3 = 0;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, Integer.valueOf(i3));
        if (i3 == 0) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ boolean setResult$default(AIRepairAlgoImpl aIRepairAlgoImpl, CoroutineScope coroutineScope, IPluginArgumentsAccessor iPluginArgumentsAccessor, Bitmap bitmap, int i, int i2, String str, Map map, int i3, Object obj) {
        Map map2;
        if ((i3 & 32) != 0) {
            map2 = MapsKt.emptyMap();
        } else {
            map2 = map;
        }
        return aIRepairAlgoImpl.setResult(coroutineScope, iPluginArgumentsAccessor, bitmap, i, i2, str, map2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object waitForTimeout(kotlinx.coroutines.CoroutineScope r13, com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            r12 = this;
            boolean r0 = r15 instanceof com.oplus.tbluniformeditor.plugins.airepair.AIRepairAlgoImpl$waitForTimeout$1
            if (r0 == 0) goto L_0x0013
            r0 = r15
            com.oplus.tbluniformeditor.plugins.airepair.AIRepairAlgoImpl$waitForTimeout$1 r0 = (com.oplus.tbluniformeditor.plugins.airepair.AIRepairAlgoImpl$waitForTimeout$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.tbluniformeditor.plugins.airepair.AIRepairAlgoImpl$waitForTimeout$1 r0 = new com.oplus.tbluniformeditor.plugins.airepair.AIRepairAlgoImpl$waitForTimeout$1
            r0.<init>(r12, r15)
        L_0x0018:
            java.lang.Object r15 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x003f
            if (r2 != r3) goto L_0x0037
            java.lang.Object r12 = r0.L$2
            r14 = r12
            com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor r14 = (com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor) r14
            java.lang.Object r12 = r0.L$1
            r13 = r12
            kotlinx.coroutines.CoroutineScope r13 = (kotlinx.coroutines.CoroutineScope) r13
            java.lang.Object r12 = r0.L$0
            com.oplus.tbluniformeditor.plugins.airepair.AIRepairAlgoImpl r12 = (com.oplus.tbluniformeditor.plugins.airepair.AIRepairAlgoImpl) r12
            kotlin.ResultKt.throwOnFailure(r15)
            goto L_0x0053
        L_0x0037:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L_0x003f:
            kotlin.ResultKt.throwOnFailure(r15)
            r0.L$0 = r12
            r0.L$1 = r13
            r0.L$2 = r14
            r0.label = r3
            r2 = 30000(0x7530, double:1.4822E-319)
            java.lang.Object r15 = kotlinx.coroutines.DelayKt.delay(r2, r0)
            if (r15 != r1) goto L_0x0053
            return r1
        L_0x0053:
            r3 = r13
            r4 = r14
            r5 = 0
            com.oplus.aiunit.core.protocol.common.ErrorCode r13 = com.oplus.aiunit.core.protocol.common.ErrorCode.kErrorTimeOut
            int r6 = r13.value()
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 32
            r11 = 0
            r2 = r12
            setResult$default(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.notifyEnd()
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.airepair.AIRepairAlgoImpl.waitForTimeout(kotlinx.coroutines.CoroutineScope, com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean cancel(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null);
        cj0.c(TAG, "[cancel] cancel command is " + str + ",  accessor:" + iPluginArgumentsAccessor);
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1988995058) {
                if (hashCode != -1455013295) {
                    if (hashCode == 2136054541 && str.equals(Constant.CMD_DEBLUR)) {
                        getDeblurClient().stop();
                        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, 302);
                        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, "result cancel");
                        notifyEnd();
                        return true;
                    }
                } else if (str.equals(Constant.CMD_DEREFRESH)) {
                    getDeRefreshClient().stop();
                    iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, 302);
                    iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, "result cancel");
                    notifyEnd();
                    return true;
                }
            } else if (str.equals(Constant.CMD_SHARPEN)) {
                getRmDeblurClient().stop();
                iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, 302);
                iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, "result cancel");
                notifyEnd();
                return true;
            }
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, 300);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, "unknown command");
        return false;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean execute(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Object obj;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null);
        cj0.c(TAG, "[execute] start, command is " + str);
        try {
            Result.Companion companion = Result.Companion;
            Object[] objArr = (Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP, null);
            if (objArr != null) {
                bitmap = objArr[0];
            } else {
                bitmap = null;
            }
            if (!(bitmap instanceof Bitmap)) {
                bitmap = null;
            }
            obj = Result.m99constructorimpl(bitmap);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            cj0.f(PluginArgumentsAccessorExtKt.TAG, "[getArrayArg] error, key is global_key_input_source_map", r2);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        Bitmap bitmap2 = (Bitmap) obj;
        if (bitmap2 == null) {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, "params error");
            cj0.f(TAG, "[execute] can't find bitmap from accessor", null);
            return false;
        } else if (!isCommandValid(iPluginArgumentsAccessor)) {
            cj0.f(TAG, "[execute] command is invalid", null);
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, 300);
            return false;
        } else {
            Boolean[] boolArr = {Boolean.FALSE};
            this.currentJob = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO(), null, new AIRepairAlgoImpl$execute$1(this, iPluginArgumentsAccessor, boolArr, str, bitmap2, null), 2, null);
            synchronized (this.lock) {
                this.lock.wait();
                Unit unit = Unit.INSTANCE;
            }
            return boolArr[0].booleanValue();
        }
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public String getAlgoPluginName() {
        String name = this.context.getMeta().getName();
        Intrinsics.checkNotNullExpressionValue(name, "context.meta.name");
        return name;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getInputInfo(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (iPluginArgumentsAccessor == null) {
            cj0.f(TAG, "[getInputInfo] error, accessor is null", null);
            return false;
        }
        cj0.c(TAG, "[getInputInfo] in ai_repair_plugin");
        if (!isCommandValid(iPluginArgumentsAccessor)) {
            cj0.f(TAG, "[getInputInfo] command is invalid", null);
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, 300);
            return false;
        } else if (!PluginArgumentsAccessorExt.requireSingleBitmapInput(iPluginArgumentsAccessor)) {
            cj0.f(TAG, "[getInputInfo] requireSingleBitmapInput fail", null);
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, "params error");
            return false;
        } else {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, "msg_success");
            return true;
        }
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getOutputInfo(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        if (!isCommandValid(iPluginArgumentsAccessor)) {
            cj0.f(TAG, "[getInputInfo] command is invalid", null);
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, 300);
            return false;
        } else if (!PluginArgumentsAccessorExt.requireSingleBitmapOutput(iPluginArgumentsAccessor)) {
            cj0.f(TAG, "[getOutputInfo] argument from pipeline is invalidate", null);
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, "params error");
            return false;
        } else {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, "msg_success");
            return true;
        }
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
        getDeblurClient().release();
        getDeRefreshClient().release();
        getRmDeblurClient().release();
    }
}
