package com.oplus.tbluniformeditor.plugins.aigraffiti.function;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.meowai.client.AIGraffitiClient;
import com.oplus.aiunit.meowai.result.AIGraffitiResult;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.zl2;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tbluniformeditor.plugins.aigraffiti.AIGraffitiSourceInfo;
import com.oplus.tbluniformeditor.plugins.aigraffiti.Constant;
import com.oplus.tbluniformeditor.plugins.aigraffiti.utils.AIGraffitiUtils;
import com.oplus.tbluniformeditor.plugins.aihd.engine.UploadParams;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.PluginContext;
import java.util.HashMap;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import org.json.JSONObject;

/* compiled from: AIGraffitiAlgoImpl.kt */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 82\u00020\u0001:\u00018B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0018\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000fH\u0002J\u0010\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001f\u001a\u00020 H\u0016J\u0012\u0010!\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010\"\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010#\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010$\u001a\u00020%H\u0002J\u001a\u0010&\u001a\u00020%2\b\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010)\u001a\u00020%H\u0016J$\u0010*\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020,0+2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,H\u0002J\u0010\u0010/\u001a\u00020,2\u0006\u00100\u001a\u00020,H\u0002J.\u00101\u001a\u00020%2\b\b\u0002\u00102\u001a\u00020\u000f2\b\b\u0002\u00103\u001a\u00020\u000f2\b\u00104\u001a\u0004\u0018\u00010 2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u001d\u00105\u001a\u00020%*\u0002062\u0006\u0010\u0019\u001a\u00020\u001aH@ø\u0001\u0000¢\u0006\u0002\u00107R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u001f\u0010\u0011\u001a\u00020\u0012*\u00020\u00138BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015\u0002\u0004\n\u0002\b\u0019¨\u00069"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aigraffiti/function/AIGraffitiAlgoImpl;", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginFuncDelegate;", "context", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/PluginContext;", "(Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/PluginContext;)V", "aiGraffitiClient", "Lcom/oplus/aiunit/meowai/client/AIGraffitiClient;", "currentJob", "Lkotlinx/coroutines/Job;", "hasInitialized", "", "isSuccess", "lock", "Ljava/lang/Object;", "originHeight", "", "originWidth", "algorithm", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "Lkotlinx/coroutines/Dispatchers;", "getAlgorithm", "(Lkotlinx/coroutines/Dispatchers;)Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "algorithm$delegate", "Lkotlin/Lazy;", TrackHelper.KEY_CANCEL, "accessor", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;", "convertCode", "aiunitCode", "specificCode", "execute", "getAlgoPluginName", "", "getInputInfo", "getOutputInfo", "initialize", "notifyEnd", "", "processResult", "aiGraffitiResult", "Lcom/oplus/aiunit/meowai/result/AIGraffitiResult;", "release", "sampleInputBitmap", "Lkotlin/Pair;", "Landroid/graphics/Bitmap;", "originBitmap", "maskBitmap", "sampleOutputBitmap", "img", "setErrorResult", "errorCode", UploadParams.Response.REFUSED_TYPE, "message", "waitForTimeout", "Lkotlinx/coroutines/CoroutineScope;", "(Lkotlinx/coroutines/CoroutineScope;Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "libaigraffitiplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class AIGraffitiAlgoImpl implements IPluginFuncDelegate {
    public static final Companion Companion = new Companion(null);
    private static final int DEFAULT_SIZE_LIMIT;
    private static final long EXECUTE_TIME_OUT;
    private static final String TAG;
    private static final int TIMEOUT;
    private AIGraffitiClient aiGraffitiClient;
    private final PluginContext context;
    private Job currentJob;
    private volatile boolean hasInitialized;
    private boolean isSuccess;
    private final Object lock = new Object();
    private int originWidth = 1;
    private int originHeight = 1;
    private final Lazy algorithm$delegate = LazyKt.lazy(AIGraffitiAlgoImpl$algorithm$2.INSTANCE);

    /* compiled from: AIGraffitiAlgoImpl.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aigraffiti/function/AIGraffitiAlgoImpl$Companion;", "", "()V", "DEFAULT_SIZE_LIMIT", "", "EXECUTE_TIME_OUT", "", "TAG", "", "TIMEOUT", "libaigraffitiplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes12.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public AIGraffitiAlgoImpl(PluginContext pluginContext) {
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

    public final void processResult(AIGraffitiResult aIGraffitiResult, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String str;
        boolean z;
        Bitmap bitmap;
        boolean z2;
        if (aIGraffitiResult != null) {
            str = aIGraffitiResult.getJsonStr();
        } else {
            str = null;
        }
        boolean z3 = true;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            setErrorResult(5, 0, "response data is empty", iPluginArgumentsAccessor);
            cj0.f(TAG, "[execute] failure, response data is invalidate !!!", null);
            return;
        }
        JSONObject jSONObject = new JSONObject(str);
        int convertCode = convertCode(jSONObject.optInt("code"), jSONObject.optInt("specificCode"));
        if (convertCode == 0) {
            AIGraffitiSourceInfo checkAndGetSourceFromPipeline = AIGraffitiUtils.checkAndGetSourceFromPipeline(iPluginArgumentsAccessor);
            if (checkAndGetSourceFromPipeline != null) {
                bitmap = checkAndGetSourceFromPipeline.getDstBitmap();
            } else {
                bitmap = null;
            }
            Bitmap img = aIGraffitiResult.getImg();
            if (img == null || bitmap == null) {
                StringBuilder sb = new StringBuilder("[execute] failure, optimizedBitmap:");
                if (img == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sb.append(z2);
                sb.append(", dstBitmap:");
                if (bitmap != null) {
                    z3 = false;
                }
                sb.append(z3);
                cj0.m(TAG, sb.toString(), null);
                setErrorResult(5, jSONObject.optInt("refuseCode"), "bitmap is null", iPluginArgumentsAccessor);
                return;
            }
            new Canvas(bitmap).drawBitmap(sampleOutputBitmap(img), 0.0f, 0.0f, (Paint) null);
            HashMap hashMap = new HashMap();
            hashMap.put("code", 0);
            hashMap.put(Constant.PHOTO_USED, Integer.valueOf(jSONObject.optInt(Constant.PHOTO_USED)));
            iPluginArgumentsAccessor.setImmediateArg(Constant.RESPONSE_RESULT, hashMap);
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, 0);
            this.isSuccess = true;
            return;
        }
        setErrorResult(convertCode, jSONObject.optInt("refuseCode"), jSONObject.optString("message"), iPluginArgumentsAccessor);
    }

    public final Pair<Bitmap, Bitmap> sampleInputBitmap(Bitmap bitmap, Bitmap bitmap2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int max = Math.max(width, height);
        this.originWidth = width;
        this.originHeight = height;
        if (max <= 2048) {
            return new Pair<>(bitmap, bitmap2);
        }
        float f = ((float) max) / ((float) 2048);
        float f2 = ((float) width) / f;
        float f3 = ((float) height) / f;
        StringBuilder a2 = bl2.a("[sampleInputBitmap] originSize: [", width, ", ", height, "] afterSampleSize: [");
        zl2.a(a2, f2, ", ", f3, "] scale: ");
        a2.append(f);
        cj0.c(TAG, a2.toString());
        int i = (int) f2;
        int i2 = (int) f3;
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, true);
        Intrinsics.checkNotNullExpressionValue(createScaledBitmap, "createScaledBitmap(origi… dstHeight.toInt(), true)");
        Bitmap createScaledBitmap2 = Bitmap.createScaledBitmap(bitmap2, i, i2, true);
        Intrinsics.checkNotNullExpressionValue(createScaledBitmap2, "createScaledBitmap(maskB… dstHeight.toInt(), true)");
        return new Pair<>(createScaledBitmap, createScaledBitmap2);
    }

    private final Bitmap sampleOutputBitmap(Bitmap bitmap) {
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, this.originWidth, this.originHeight, true);
        Intrinsics.checkNotNullExpressionValue(createScaledBitmap, "createScaledBitmap(img, …idth, originHeight, true)");
        return createScaledBitmap;
    }

    public final void setErrorResult(int i, int i2, String str, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        HashMap hashMap = new HashMap();
        hashMap.put("code", Integer.valueOf(i));
        if (str == null) {
            str = "";
        }
        hashMap.put("message", str);
        hashMap.put("refuseCode", Integer.valueOf(i2));
        iPluginArgumentsAccessor.setImmediateArg(Constant.RESPONSE_RESULT, hashMap);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, Integer.valueOf(i));
        this.isSuccess = false;
        cj0.f(TAG, "[setErrorResult]", null);
    }

    public static /* synthetic */ void setErrorResult$default(AIGraffitiAlgoImpl aIGraffitiAlgoImpl, int i, int i2, String str, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        aIGraffitiAlgoImpl.setErrorResult(i, i2, str, iPluginArgumentsAccessor);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object waitForTimeout(kotlinx.coroutines.CoroutineScope r4, com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r3 = this;
            boolean r4 = r6 instanceof com.oplus.tbluniformeditor.plugins.aigraffiti.function.AIGraffitiAlgoImpl$waitForTimeout$1
            if (r4 == 0) goto L_0x0013
            r4 = r6
            com.oplus.tbluniformeditor.plugins.aigraffiti.function.AIGraffitiAlgoImpl$waitForTimeout$1 r4 = (com.oplus.tbluniformeditor.plugins.aigraffiti.function.AIGraffitiAlgoImpl$waitForTimeout$1) r4
            int r0 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L_0x0013
            int r0 = r0 - r1
            r4.label = r0
            goto L_0x0018
        L_0x0013:
            com.oplus.tbluniformeditor.plugins.aigraffiti.function.AIGraffitiAlgoImpl$waitForTimeout$1 r4 = new com.oplus.tbluniformeditor.plugins.aigraffiti.function.AIGraffitiAlgoImpl$waitForTimeout$1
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
            com.oplus.tbluniformeditor.plugins.aigraffiti.function.AIGraffitiAlgoImpl r3 = (com.oplus.tbluniformeditor.plugins.aigraffiti.function.AIGraffitiAlgoImpl) r3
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
            r0 = 7
            r3.setErrorResult(r0, r4, r6, r5)
            r3.notifyEnd()
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.aigraffiti.function.AIGraffitiAlgoImpl.waitForTimeout(kotlinx.coroutines.CoroutineScope, com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean cancel(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        setErrorResult(9, 0, TrackHelper.KEY_CANCEL, iPluginArgumentsAccessor);
        AIGraffitiClient aIGraffitiClient = this.aiGraffitiClient;
        if (aIGraffitiClient != null) {
            aIGraffitiClient.stop();
        }
        notifyEnd();
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean execute(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        cj0.c(TAG, "[execute] start");
        this.isSuccess = false;
        this.currentJob = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO(), null, new AIGraffitiAlgoImpl$execute$1(this, iPluginArgumentsAccessor, null), 2, null);
        synchronized (this.lock) {
            this.lock.wait();
            Unit unit = Unit.INSTANCE;
        }
        cj0.c(TAG, "[execute] completed isSuccess:" + this.isSuccess);
        return this.isSuccess;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public String getAlgoPluginName() {
        String name = this.context.getMeta().getName();
        Intrinsics.checkNotNullExpressionValue(name, "context.meta.name");
        return name;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getInputInfo(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        cj0.c(TAG, "[getInputInfo]");
        if (iPluginArgumentsAccessor == null) {
            cj0.f(TAG, "[getInputInfo] fail: accessor is null", null);
            return false;
        } else if (!AIGraffitiUtils.setInputArguments(iPluginArgumentsAccessor)) {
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
        if (!AIGraffitiUtils.setOutputArguments(iPluginArgumentsAccessor)) {
            return false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, "msg_success");
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean hasInitialized() {
        cj0.c(TAG, "[hasInitialized] " + this.hasInitialized);
        return this.hasInitialized;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean initialize(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        cj0.c(TAG, "initialize");
        this.hasInitialized = true;
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public void release() {
        Job job = this.currentJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.currentJob = null;
        this.originHeight = 1;
        this.originWidth = 1;
        this.aiGraffitiClient = null;
    }
}
