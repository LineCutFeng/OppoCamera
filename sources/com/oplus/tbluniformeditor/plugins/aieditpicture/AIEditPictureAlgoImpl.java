package com.oplus.tbluniformeditor.plugins.aieditpicture;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.meowai.result.CloudImageDeglareResult;
import com.oplus.aiunit.vision.cj0;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tbluniformeditor.plugins.aieditpicture.client.DeFogClient;
import com.oplus.tbluniformeditor.plugins.aieditpicture.client.DeFogResult;
import com.oplus.tbluniformeditor.plugins.aieditpicture.client.DeglareClient;
import com.oplus.tbluniformeditor.plugins.ailighting.PluginArgumentsAccessorExtKt;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.PluginContext;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.Job;
import org.json.JSONObject;

/* compiled from: AIEditPictureAlgoImpl.kt */
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 A2\u00020\u0001:\u0001AB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001fH\u0002J\u0018\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%H\u0002J\u0010\u0010'\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010(\u001a\u00020)H\u0016J\u0012\u0010*\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0010\u0010+\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010,\u001a\u00020\u001bH\u0016J\u0012\u0010-\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010.\u001a\u00020#H\u0002J\u001e\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f002\b\u00101\u001a\u0004\u0018\u00010)H\u0002J\b\u00102\u001a\u00020#H\u0016J\u001e\u00103\u001a\u00020\u001b*\u0002042\b\u00105\u001a\u0004\u0018\u00010%2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u001e\u00106\u001a\u00020\u001b*\u0002042\b\u00105\u001a\u0004\u0018\u00010%2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u000e\u00107\u001a\u00020\u001b*\u0004\u0018\u00010\u001dH\u0002JP\u00108\u001a\u00020\u001b*\u0002042\u0006\u0010\u001c\u001a\u00020\u001d2\b\u00105\u001a\u0004\u0018\u00010%2\u0006\u00109\u001a\u00020\u001f2\u0006\u0010:\u001a\u00020\u001f2\b\u0010;\u001a\u0004\u0018\u00010)2\u0016\b\u0002\u0010<\u001a\u0010\u0012\u0004\u0012\u00020)\u0012\u0006\u0012\u0004\u0018\u00010>0=H\u0002J\u001d\u0010?\u001a\u00020#*\u0002042\u0006\u0010\u001c\u001a\u00020\u001dH@ø\u0001\u0000¢\u0006\u0002\u0010@R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\u000e8BX\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0012\u001a\u00020\u0013X\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\u0014\u001a\u00020\u0015*\u00020\u00168BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\f\u001a\u0004\b\u0017\u0010\u0018\u0002\u0004\n\u0002\b\u0019¨\u0006B"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aieditpicture/AIEditPictureAlgoImpl;", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginFuncDelegate;", "context", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/PluginContext;", "(Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/PluginContext;)V", "currentJob", "Lkotlinx/coroutines/Job;", "deFogClient", "Lcom/oplus/tbluniformeditor/plugins/aieditpicture/client/DeFogClient;", "getDeFogClient", "()Lcom/oplus/tbluniformeditor/plugins/aieditpicture/client/DeFogClient;", "deFogClient$delegate", "Lkotlin/Lazy;", "deglareClient", "Lcom/oplus/tbluniformeditor/plugins/aieditpicture/client/DeglareClient;", "getDeglareClient", "()Lcom/oplus/tbluniformeditor/plugins/aieditpicture/client/DeglareClient;", "deglareClient$delegate", "lock", "Ljava/lang/Object;", "algorithm", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "Lkotlinx/coroutines/Dispatchers;", "getAlgorithm", "(Lkotlinx/coroutines/Dispatchers;)Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "algorithm$delegate", TrackHelper.KEY_CANCEL, "", "accessor", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;", "convertCode", "", "aiunitCode", "specificCode", "drawResult", "", "source", "Landroid/graphics/Bitmap;", "targetBitmap", "execute", "getAlgoPluginName", "", "getInputInfo", "getOutputInfo", "hasInitialized", "initialize", "notifyEnd", "processResult", "Lkotlin/Pair;", "data", "release", "executeDefog", "Lkotlinx/coroutines/CoroutineScope;", "image", "executeDeglare", "isCommandValid", "setResult", "code", "refuseCode", "message", "extra", "", "", "waitForTimeout", "(Lkotlinx/coroutines/CoroutineScope;Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "libaieditpictureplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAIEditPictureAlgoImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIEditPictureAlgoImpl.kt\ncom/oplus/tbluniformeditor/plugins/aieditpicture/AIEditPictureAlgoImpl\n+ 2 PluginArgumentsAccessorExt.kt\ncom/oplus/tbluniformeditor/plugins/aieditpicture/PluginArgumentsAccessorExt\n*L\n1#1,328:1\n50#2,5:329\n50#2,5:334\n*S KotlinDebug\n*F\n+ 1 AIEditPictureAlgoImpl.kt\ncom/oplus/tbluniformeditor/plugins/aieditpicture/AIEditPictureAlgoImpl\n*L\n149#1:329,5\n289#1:334,5\n*E\n"})
/* loaded from: classes12.dex */
public final class AIEditPictureAlgoImpl implements IPluginFuncDelegate {
    public static final Companion Companion = new Companion(null);
    private static final long EXECUTE_TIME_OUT = 30000;
    private static final String TAG = "AIEditPictureAlgoImpl";
    private final PluginContext context;
    private Job currentJob;
    private final Lazy deglareClient$delegate = LazyKt.lazy(new Function0<DeglareClient>(this) { // from class: com.oplus.tbluniformeditor.plugins.aieditpicture.AIEditPictureAlgoImpl$deglareClient$2
        final /* synthetic */ AIEditPictureAlgoImpl this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final DeglareClient invoke() {
            Context context = AIEditPictureAlgoImpl.access$getContext$p(this.this$0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context.context");
            return new DeglareClient(context);
        }
    });
    private final Lazy deFogClient$delegate = LazyKt.lazy(new Function0<DeFogClient>(this) { // from class: com.oplus.tbluniformeditor.plugins.aieditpicture.AIEditPictureAlgoImpl$deFogClient$2
        final /* synthetic */ AIEditPictureAlgoImpl this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final DeFogClient invoke() {
            Context context = AIEditPictureAlgoImpl.access$getContext$p(this.this$0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context.context");
            return new DeFogClient(context);
        }
    });
    private final Object lock = new Object();
    private final Lazy algorithm$delegate = LazyKt.lazy(AIEditPictureAlgoImpl$algorithm$2.INSTANCE);

    /* compiled from: AIEditPictureAlgoImpl.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aieditpicture/AIEditPictureAlgoImpl$Companion;", "", "()V", "EXECUTE_TIME_OUT", "", "TAG", "", "libaieditpictureplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes12.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public AIEditPictureAlgoImpl(PluginContext pluginContext) {
        Intrinsics.checkNotNullParameter(pluginContext, "context");
        this.context = pluginContext;
    }

    private final int convertCode(int i, int i2) {
        cj0.c(TAG, "[convertCode] aiunitCode is " + i + ", specificCode is " + i2);
        if (i == ErrorCode.kErrorNone.value()) {
            return 0;
        }
        if (i == ErrorCode.kErrorTimeOut.value()) {
            return 7;
        }
        if (i == ErrorCode.kErrorNoInternet.value()) {
            return 6;
        }
        if (i == ErrorCode.kErrorNoNeed.value()) {
            return 9;
        }
        if (i == ErrorCode.kErrorProcessFail.value()) {
            return i2;
        }
        return 5;
    }

    private final void drawResult(Bitmap bitmap, Bitmap bitmap2) {
        new Canvas(bitmap).drawBitmap(bitmap2, 0.0f, 0.0f, new Paint(6));
    }

    /* access modifiers changed from: private */
    public final boolean executeDefog(CoroutineScope coroutineScope, Bitmap bitmap, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        cj0.m(TAG, "[executeDefog] do Defog", null);
        DeFogResult deFogImage = getDeFogClient().deFogImage(iPluginArgumentsAccessor, bitmap);
        if (deFogImage != null) {
            return setResult(coroutineScope, iPluginArgumentsAccessor, deFogImage.getImg(), 0, 0, "", MapsKt.emptyMap());
        }
        return setResult(coroutineScope, iPluginArgumentsAccessor, null, -1, -1, "结果为null", MapsKt.emptyMap());
    }

    /* access modifiers changed from: private */
    public final boolean executeDeglare(CoroutineScope coroutineScope, Bitmap bitmap, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        cj0.m(TAG, "[executeDeglare] do Deglare", null);
        CloudImageDeglareResult deglareImage = getDeglareClient().deglareImage(bitmap);
        if (deglareImage != null) {
            return setResult$default(this, coroutineScope, iPluginArgumentsAccessor, deglareImage.getImg(), processResult(deglareImage.getJsonStr()).getFirst().intValue(), processResult(deglareImage.getJsonStr()).getSecond().intValue(), deglareImage.getJsonStr(), null, 32, null);
        }
        return setResult(coroutineScope, iPluginArgumentsAccessor, null, -1, -1, "结果为null", MapsKt.emptyMap());
    }

    /* access modifiers changed from: private */
    public final ExecutorCoroutineDispatcher getAlgorithm(Dispatchers dispatchers) {
        return (ExecutorCoroutineDispatcher) this.algorithm$delegate.getValue();
    }

    private final DeFogClient getDeFogClient() {
        return (DeFogClient) this.deFogClient$delegate.getValue();
    }

    private final DeglareClient getDeglareClient() {
        return (DeglareClient) this.deglareClient$delegate.getValue();
    }

    private final boolean isCommandValid(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (iPluginArgumentsAccessor == null) {
            cj0.f(TAG, "[isCommandValid] argumentsAccessor is null", null);
            return false;
        }
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null);
        if (Intrinsics.areEqual(str, Constant.CMD_DEGLARE)) {
            return true;
        }
        return Intrinsics.areEqual(str, Constant.CMD_DEFOG);
    }

    /* access modifiers changed from: private */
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

    private final Pair<Integer, Integer> processResult(String str) {
        boolean z;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            JSONObject jSONObject = new JSONObject(str);
            return new Pair<>(Integer.valueOf(convertCode(jSONObject.optInt("code"), jSONObject.optInt("specificCode"))), Integer.valueOf(jSONObject.optInt("refuseCode")));
        }
        cj0.f(TAG, "[execute] failure, response data is invalidate !!!", null);
        return new Pair<>(5, 300);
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

    public static /* synthetic */ boolean setResult$default(AIEditPictureAlgoImpl aIEditPictureAlgoImpl, CoroutineScope coroutineScope, IPluginArgumentsAccessor iPluginArgumentsAccessor, Bitmap bitmap, int i, int i2, String str, Map map, int i3, Object obj) {
        Map map2;
        if ((i3 & 32) != 0) {
            map2 = MapsKt.emptyMap();
        } else {
            map2 = map;
        }
        return aIEditPictureAlgoImpl.setResult(coroutineScope, iPluginArgumentsAccessor, bitmap, i, i2, str, map2);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object waitForTimeout(kotlinx.coroutines.CoroutineScope r13, com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            r12 = this;
            boolean r0 = r15 instanceof com.oplus.tbluniformeditor.plugins.aieditpicture.AIEditPictureAlgoImpl$waitForTimeout$1
            if (r0 == 0) goto L_0x0013
            r0 = r15
            com.oplus.tbluniformeditor.plugins.aieditpicture.AIEditPictureAlgoImpl$waitForTimeout$1 r0 = (com.oplus.tbluniformeditor.plugins.aieditpicture.AIEditPictureAlgoImpl$waitForTimeout$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.tbluniformeditor.plugins.aieditpicture.AIEditPictureAlgoImpl$waitForTimeout$1 r0 = new com.oplus.tbluniformeditor.plugins.aieditpicture.AIEditPictureAlgoImpl$waitForTimeout$1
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
            com.oplus.tbluniformeditor.plugins.aieditpicture.AIEditPictureAlgoImpl r12 = (com.oplus.tbluniformeditor.plugins.aieditpicture.AIEditPictureAlgoImpl) r12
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
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.aieditpicture.AIEditPictureAlgoImpl.waitForTimeout(kotlinx.coroutines.CoroutineScope, com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean cancel(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null);
        cj0.c(TAG, "[cancel] cancel command is " + str + ",  accessor:" + iPluginArgumentsAccessor);
        if (Intrinsics.areEqual(str, Constant.CMD_DEGLARE)) {
            getDeglareClient().stop();
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, 302);
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, "result cancel");
            notifyEnd();
            return true;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, 300);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, "unknown command");
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, android.graphics.Bitmap] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean execute(com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor r17) {
        /*
            r16 = this;
            r8 = r16
            r3 = r17
            java.lang.String r0 = "accessor"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "global_key_execute_command"
            r1 = 0
            java.lang.Object r0 = r3.getArg(r0, r1)
            r5 = r0
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r0 = "AIEditPictureAlgoImpl"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "[execute] start, command is "
            r2.<init>(r4)
            r2.append(r5)
            java.lang.String r2 = r2.toString()
            com.oplus.aiunit.vision.cj0.m(r0, r2, r1)
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
            r6.<init>()
            java.lang.String r0 = "global_key_input_source_map"
            r9 = 0
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch: all -> 0x0048
            java.lang.Object r0 = r3.getArg(r0, r1)     // Catch: all -> 0x0048
            java.lang.Object[] r0 = (java.lang.Object[]) r0     // Catch: all -> 0x0048
            if (r0 == 0) goto L_0x003b
            r0 = r0[r9]     // Catch: all -> 0x0048
            goto L_0x003c
        L_0x003b:
            r0 = r1
        L_0x003c:
            boolean r2 = r0 instanceof android.graphics.Bitmap     // Catch: all -> 0x0048
            if (r2 != 0) goto L_0x0041
            r0 = r1
        L_0x0041:
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0     // Catch: all -> 0x0048
            java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)     // Catch: all -> 0x0048
            goto L_0x0053
        L_0x0048:
            r0 = move-exception
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)
        L_0x0053:
            java.lang.Throwable r2 = kotlin.Result.m102exceptionOrNullimpl(r0)
            if (r2 == 0) goto L_0x0060
            java.lang.String r4 = "PluginArgumentsAccessorExt"
            java.lang.String r7 = "[getArrayArg] error, key is global_key_input_source_map"
            com.oplus.aiunit.vision.cj0.f(r4, r7, r2)
        L_0x0060:
            boolean r2 = kotlin.Result.m105isFailureimpl(r0)
            if (r2 == 0) goto L_0x0067
            r0 = r1
        L_0x0067:
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            if (r0 != 0) goto L_0x007a
            java.lang.String r0 = "global_key_result_msg"
            java.lang.String r2 = "params error"
            r3.setTemporaryArg(r0, r2)
            java.lang.String r0 = "AIEditPictureAlgoImpl"
            java.lang.String r2 = "[execute] can't find bitmap from accessor"
            com.oplus.aiunit.vision.cj0.f(r0, r2, r1)
            return r9
        L_0x007a:
            r6.element = r0
            r0 = 1
            java.lang.Boolean[] r0 = new java.lang.Boolean[r0]
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0[r9] = r1
            kotlinx.coroutines.GlobalScope r10 = kotlinx.coroutines.GlobalScope.INSTANCE
            kotlinx.coroutines.CoroutineDispatcher r11 = kotlinx.coroutines.Dispatchers.getIO()
            r12 = 0
            com.oplus.tbluniformeditor.plugins.aieditpicture.AIEditPictureAlgoImpl$execute$2 r13 = new com.oplus.tbluniformeditor.plugins.aieditpicture.AIEditPictureAlgoImpl$execute$2
            r7 = 0
            r1 = r13
            r2 = r16
            r3 = r17
            r4 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r14 = 2
            r15 = 0
            kotlinx.coroutines.Job r1 = kotlinx.coroutines.BuildersKt.launch$default(r10, r11, r12, r13, r14, r15)
            r8.currentJob = r1
            java.lang.Object r1 = r8.lock
            monitor-enter(r1)
            java.lang.Object r2 = r8.lock     // Catch: all -> 0x00b0
            r2.wait()     // Catch: all -> 0x00b0
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: all -> 0x00b0
            monitor-exit(r1)
            r0 = r0[r9]
            boolean r0 = r0.booleanValue()
            return r0
        L_0x00b0:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.aieditpicture.AIEditPictureAlgoImpl.execute(com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor):boolean");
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
        cj0.c(TAG, "[getInputInfo] in ai_edit_picture_plugin");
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
        getDeglareClient().release();
        Job job = this.currentJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.currentJob = null;
    }
}
