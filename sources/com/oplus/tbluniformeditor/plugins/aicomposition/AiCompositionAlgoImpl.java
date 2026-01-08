package com.oplus.tbluniformeditor.plugins.aicomposition;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.eraser.data.AICompositionResult;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.PluginContext;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* compiled from: AiCompositionAlgoImpl.kt */
@Metadata(d1 = {"\u0000q\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0006\u0018\u0000 52\u00020\u0001:\u00015B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002J\u0010\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0014\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!0\u001fH\u0002J\b\u0010\"\u001a\u00020 H\u0016J\u0012\u0010#\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0010\u0010$\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010%\u001a\u00020\rH\u0016J\u0012\u0010&\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0002J\b\u0010+\u001a\u00020(H\u0002J\b\u0010,\u001a\u00020\u0019H\u0002J\b\u0010-\u001a\u00020\u0019H\u0016J,\u0010.\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010/\u001a\u0004\u0018\u00010\u001b2\u0006\u00100\u001a\u00020(2\b\b\u0002\u0010\u001e\u001a\u00020\rH\u0002J!\u00101\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u00102\u001a\u000203H@ø\u0001\u0000¢\u0006\u0002\u00104R\u0010\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u001f\u0010\u000e\u001a\u00020\u000f*\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012\u0002\u0004\n\u0002\b\u0019¨\u00066"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aicomposition/AiCompositionAlgoImpl;", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginFuncDelegate;", "mContext", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/PluginContext;", "(Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/PluginContext;)V", "algoClientWrapper", "com/oplus/tbluniformeditor/plugins/aicomposition/AiCompositionAlgoImpl$algoClientWrapper$1", "Lcom/oplus/tbluniformeditor/plugins/aicomposition/AiCompositionAlgoImpl$algoClientWrapper$1;", "currentJob", "Lkotlinx/coroutines/Job;", "lock", "Ljava/lang/Object;", "mHasInitialized", "", "algorithm", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "Lkotlinx/coroutines/Dispatchers;", "getAlgorithm", "(Lkotlinx/coroutines/Dispatchers;)Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "algorithm$delegate", "Lkotlin/Lazy;", TrackHelper.KEY_CANCEL, "accessor", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;", "drawResult", "", MapBundleKey.MapObjKey.OBJ_SRC, "Landroid/graphics/Bitmap;", "dst", "execute", "generateDebugData", "", "", "", "getAlgoPluginName", "getInputInfo", "getOutputInfo", "hasInitialized", "initialize", "newAiCompositionResult", "Lcom/oplus/aiunit/eraser/data/AICompositionResult;", "code", "Lcom/oplus/aiunit/core/protocol/common/ErrorCode;", "newTimeoutResult", "notifyEnd", "release", "setResult", "image", "algoResult", "waitForTimeout", RequestParamConstant.PARAM_KEY_TIME_OUT, "", "(Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "libaicompositionplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAiCompositionAlgoImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiCompositionAlgoImpl.kt\ncom/oplus/tbluniformeditor/plugins/aicomposition/AiCompositionAlgoImpl\n+ 2 PluginArgumentsAccessorExt.kt\ncom/oplus/tbluniformeditor/plugins/aicomposition/PluginArgumentsAccessorExt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,457:1\n119#2,5:458\n119#2,5:481\n1549#3:463\n1620#3,3:464\n1549#3:469\n1620#3,3:470\n1549#3:475\n1620#3,3:476\n37#4,2:467\n37#4,2:473\n37#4,2:479\n37#4,2:486\n37#4,2:488\n37#4,2:490\n*S KotlinDebug\n*F\n+ 1 AiCompositionAlgoImpl.kt\ncom/oplus/tbluniformeditor/plugins/aicomposition/AiCompositionAlgoImpl\n*L\n146#1:458,5\n361#1:481,5\n337#1:463\n337#1:464,3\n338#1:469\n338#1:470,3\n341#1:475\n341#1:476,3\n337#1:467,2\n340#1:473,2\n348#1:479,2\n386#1:486,2\n387#1:488,2\n388#1:490,2\n*E\n"})
/* loaded from: classes12.dex */
public final class AiCompositionAlgoImpl implements IPluginFuncDelegate {
    private static final double DEBUG_ROTATION_DEGREE;
    private static final long DEBUG_SLEEP_TIME;
    private static final long DEFAULT_EXECUTE_TIME_OUT;
    private static final String TAG;
    private Job currentJob;
    private final PluginContext mContext;
    private volatile boolean mHasInitialized;
    public static final Companion Companion = new Companion(null);
    private static final List<String> DEBUG_NAME_LIST = CollectionsKt.listOf((Object[]) new String[]{"origin", VideoUtils.STRING_VIDEO_ASPECT_RATIO_1_1, VideoUtils.STRING_VIDEO_ASPECT_RATIO_3_4, VideoUtils.STRING_VIDEO_ASPECT_RATIO_4_3, VideoUtils.STRING_VIDEO_ASPECT_RATIO_9_16, VideoUtils.STRING_VIDEO_ASPECT_RATIO_16_9, "wallpaper"});
    private static final List<String> DEBUG_TYPE_LIST = CollectionsKt.listOf((Object[]) new String[]{"", "", "", "", "", "", ""});
    private static final List<RectF> DEBUG_ALGO_RESULT = CollectionsKt.listOf((Object[]) new RectF[]{new RectF(0.2f, 0.2f, 0.8f, 0.8f), new RectF(0.1f, 0.2f, 0.5f, 0.4f), new RectF(0.3f, 0.4f, 0.8f, 0.6f), new RectF(0.0f, 0.0f, 1.0f, 1.0f), new RectF(0.0f, 0.0f, 0.5f, 0.6f), new RectF(0.3f, 0.4f, 1.0f, 1.0f), new RectF(0.3f, 0.0f, 1.0f, 0.6f)});
    private final Object lock = new Object();
    private final Lazy algorithm$delegate = LazyKt.lazy(AiCompositionAlgoImpl$algorithm$2.INSTANCE);
    private final AiCompositionAlgoImpl$algoClientWrapper$1 algoClientWrapper = new AiCompositionAlgoImpl$algoClientWrapper$1(this);

    /* compiled from: AiCompositionAlgoImpl.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tXT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bXT¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bXT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aicomposition/AiCompositionAlgoImpl$Companion;", "", "()V", "DEBUG_ALGO_RESULT", "", "Landroid/graphics/RectF;", "DEBUG_NAME_LIST", "", "DEBUG_ROTATION_DEGREE", "", "DEBUG_SLEEP_TIME", "", "DEBUG_TYPE_LIST", "DEFAULT_EXECUTE_TIME_OUT", "TAG", "libaicompositionplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes12.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        String d = e93.d("AiCompositionAlgoImpl");
        Intrinsics.checkNotNullExpressionValue(d, "getPluginsImplTag(\"AiCompositionAlgoImpl\")");
        TAG = d;
    }

    private AiCompositionAlgoImpl(PluginContext pluginContext) {
        this.mContext = pluginContext;
    }

    private final void drawResult(Bitmap bitmap, Bitmap bitmap2) {
        new Canvas(bitmap2).drawBitmap(bitmap, 0.0f, 0.0f, new Paint(6));
    }

    private final Map<String, Object> generateDebugData() {
        return MapsKt.mutableMapOf(TuplesKt.to(Constant.AI_COMPOSITION_KEY_RESPONSE_CODE, 0), TuplesKt.to(Constant.AI_COMPOSITION_KEY_RESPONSE_SPECIFY_CODE, 0), TuplesKt.to(Constant.AI_COMPOSITION_KEY_RESPONSE_MSG, "这是一个测试结果, 来自客户端自行模拟的测试数据"), TuplesKt.to(Constant.AI_COMPOSITION_KEY_RESPONSE_ROTATION_ANGLE, Double.valueOf((double) DEBUG_ROTATION_DEGREE)), TuplesKt.to(Constant.AI_COMPOSITION_KEY_RESPONSE_RECOMMEND_TYPE_LIST, DEBUG_NAME_LIST.toArray(new String[0])), TuplesKt.to(Constant.AI_COMPOSITION_KEY_RESPONSE_RECOMMEND_RATIO_TYPE_LIST, DEBUG_TYPE_LIST.toArray(new String[0])), TuplesKt.to(Constant.AI_COMPOSITION_KEY_RESPONSE_RECOMMEND_RECT_LIST, DEBUG_ALGO_RESULT.toArray(new RectF[0])));
    }

    public final ExecutorCoroutineDispatcher getAlgorithm(Dispatchers dispatchers) {
        return (ExecutorCoroutineDispatcher) this.algorithm$delegate.getValue();
    }

    public final AICompositionResult newAiCompositionResult(ErrorCode errorCode) {
        AICompositionResult aICompositionResult = new AICompositionResult();
        aICompositionResult.setCode(errorCode.value());
        aICompositionResult.setSpecificCode(0);
        aICompositionResult.setMessage(null);
        return aICompositionResult;
    }

    private final AICompositionResult newTimeoutResult() {
        return newAiCompositionResult(ErrorCode.kErrorTimeOut);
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r3v29. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r3v35. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r3v41. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0210  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x021e  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x022c  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x022e  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0240 A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0242  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean setResult(com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor r17, android.graphics.Bitmap r18, com.oplus.aiunit.eraser.data.AICompositionResult r19, boolean r20) {
        /*
        // Method dump skipped, instructions count: 580
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.aicomposition.AiCompositionAlgoImpl.setResult(com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor, android.graphics.Bitmap, com.oplus.aiunit.eraser.data.AICompositionResult, boolean):boolean");
    }

    public static /* synthetic */ boolean setResult$default(AiCompositionAlgoImpl aiCompositionAlgoImpl, IPluginArgumentsAccessor iPluginArgumentsAccessor, Bitmap bitmap, AICompositionResult aICompositionResult, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        return aiCompositionAlgoImpl.setResult(iPluginArgumentsAccessor, bitmap, aICompositionResult, z);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0049  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object waitForTimeout(com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor r19, long r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r22) {
        /*
            r18 = this;
            r0 = r18
            r1 = r20
            r3 = r22
            boolean r4 = r3 instanceof com.oplus.tbluniformeditor.plugins.aicomposition.AiCompositionAlgoImpl$waitForTimeout$1
            if (r4 == 0) goto L_0x0019
            r4 = r3
            com.oplus.tbluniformeditor.plugins.aicomposition.AiCompositionAlgoImpl$waitForTimeout$1 r4 = (com.oplus.tbluniformeditor.plugins.aicomposition.AiCompositionAlgoImpl$waitForTimeout$1) r4
            int r5 = r4.label
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L_0x0019
            int r5 = r5 - r6
            r4.label = r5
            goto L_0x001e
        L_0x0019:
            com.oplus.tbluniformeditor.plugins.aicomposition.AiCompositionAlgoImpl$waitForTimeout$1 r4 = new com.oplus.tbluniformeditor.plugins.aicomposition.AiCompositionAlgoImpl$waitForTimeout$1
            r4.<init>(r0, r3)
        L_0x001e:
            java.lang.Object r3 = r4.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r6 = r4.label
            java.lang.String r7 = "[waitForTimeout] start, timeout = "
            r8 = 1
            if (r6 == 0) goto L_0x0049
            if (r6 != r8) goto L_0x0041
            long r0 = r4.J$1
            long r5 = r4.J$0
            java.lang.Object r2 = r4.L$1
            com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor r2 = (com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor) r2
            java.lang.Object r4 = r4.L$0
            com.oplus.tbluniformeditor.plugins.aicomposition.AiCompositionAlgoImpl r4 = (com.oplus.tbluniformeditor.plugins.aicomposition.AiCompositionAlgoImpl) r4
            kotlin.ResultKt.throwOnFailure(r3)
            r9 = r0
            r12 = r2
            r0 = r4
            r1 = r5
            goto L_0x0076
        L_0x0041:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0049:
            kotlin.ResultKt.throwOnFailure(r3)
            long r9 = java.lang.System.currentTimeMillis()
            java.lang.String r3 = com.oplus.tbluniformeditor.plugins.aicomposition.AiCompositionAlgoImpl.TAG
            java.lang.String r6 = ", "
            java.lang.StringBuilder r6 = com.oplus.aiunit.vision.gq.a(r7, r1, r6)
            r6.append(r9)
            java.lang.String r6 = r6.toString()
            com.oplus.aiunit.vision.cj0.c(r3, r6)
            r4.L$0 = r0
            r3 = r19
            r4.L$1 = r3
            r4.J$0 = r1
            r4.J$1 = r9
            r4.label = r8
            java.lang.Object r4 = kotlinx.coroutines.DelayKt.delay(r1, r4)
            if (r4 != r5) goto L_0x0075
            return r5
        L_0x0075:
            r12 = r3
        L_0x0076:
            java.lang.String r3 = com.oplus.tbluniformeditor.plugins.aicomposition.AiCompositionAlgoImpl.TAG
            java.lang.String r4 = ", timeDelayed= "
            java.lang.StringBuilder r1 = com.oplus.aiunit.vision.gq.a(r7, r1, r4)
            long r4 = java.lang.System.currentTimeMillis()
            long r4 = r4 - r9
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            com.oplus.aiunit.vision.cj0.c(r3, r1)
            com.oplus.aiunit.eraser.data.AICompositionResult r14 = r0.newTimeoutResult()
            r13 = 0
            r15 = 0
            r16 = 8
            r17 = 0
            r11 = r0
            setResult$default(r11, r12, r13, r14, r15, r16, r17)
            r0.notifyEnd()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.aicomposition.AiCompositionAlgoImpl.waitForTimeout(com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean cancel(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null);
        String str2 = TAG;
        cj0.c(str2, "[cancel] cancel command is " + str);
        if (Intrinsics.areEqual(str, Constant.AI_COMPOSITION_CMD_START)) {
            this.algoClientWrapper.stop();
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, 302);
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, "result cancel");
            notifyEnd();
            return true;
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
        Boolean bool = (Boolean) iPluginArgumentsAccessor.getArg(Constant.AI_COMPOSITION_KEY_DEBUG, Boolean.FALSE);
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null);
        cj0.c(TAG, "[execute] start, command = " + str + ", debug =" + bool);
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
            cj0.f(PluginArgumentsAccessorExt.TAG, "[getArrayArg] error, key is global_key_input_source_map", r2);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        Bitmap bitmap2 = (Bitmap) obj;
        if (bitmap2 == null) {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, "params error");
            cj0.f(TAG, "[execute] can't find bitmap from accessor", null);
            return false;
        }
        String str2 = (String) iPluginArgumentsAccessor.getArg(Constant.AI_COMPOSITION_KEY_ID, null);
        Long l = (Long) iPluginArgumentsAccessor.getArg(Constant.AI_COMPOSITION_TIMEOUT, 15000L);
        Integer num = (Integer) iPluginArgumentsAccessor.getArg(Constant.AI_COMPOSITION_TILT_VERSION, 0);
        Boolean bool2 = Boolean.FALSE;
        Boolean bool3 = (Boolean) iPluginArgumentsAccessor.getArg(Constant.AI_COMPOSITION_TILT_X_ENABLE, bool2);
        Boolean bool4 = (Boolean) iPluginArgumentsAccessor.getArg(Constant.AI_COMPOSITION_TILT_Y_ENABLE, bool2);
        if (!PluginArgumentsAccessorExt.isCommandValid(iPluginArgumentsAccessor)) {
            cj0.f(TAG, "[execute] command is invalid", null);
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, 300);
            return false;
        } else if (Intrinsics.areEqual(str, Constant.AI_COMPOSITION_CMD_RESUME)) {
            String str3 = TAG;
            cj0.c(str3, "[execute] resume-start");
            setResult$default(this, iPluginArgumentsAccessor, bitmap2, newAiCompositionResult(ErrorCode.kErrorNone), false, 8, null);
            cj0.c(str3, "[execute] resume-end");
            return true;
        } else {
            Intrinsics.checkNotNullExpressionValue(bool, "debugSwitch");
            if (bool.booleanValue()) {
                String str4 = TAG;
                cj0.c(str4, "[execute] FAKE-start");
                SystemClock.sleep(3000);
                setResult(iPluginArgumentsAccessor, bitmap2, newAiCompositionResult(ErrorCode.kErrorNone), true);
                cj0.c(str4, "[execute] FAKE-end");
                return true;
            }
            Boolean[] boolArr = {bool2};
            this.currentJob = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO(), null, new AiCompositionAlgoImpl$execute$1(this, iPluginArgumentsAccessor, l, boolArr, bitmap2, num, bool3, bool4, null), 2, null);
            synchronized (this.lock) {
                this.lock.wait();
                Unit unit = Unit.INSTANCE;
            }
            cj0.c(TAG, "[execute] end, success=" + boolArr[0].booleanValue() + ", command = " + str + ", debug =" + bool);
            return true;
        }
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public String getAlgoPluginName() {
        String name = this.mContext.getMeta().getName();
        Intrinsics.checkNotNullExpressionValue(name, "mContext.meta.name");
        return name;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getInputInfo(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (iPluginArgumentsAccessor == null) {
            cj0.f(TAG, "[getInputInfo] fail: accessor is null", null);
            return false;
        }
        String str = TAG;
        cj0.c(str, "[getInputInfo] in ai_composition_plugin, command=" + ((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, "")));
        if (PluginArgumentsAccessorExt.isCommandValid(iPluginArgumentsAccessor)) {
            return AiCompositionUtil.setInputSourceMap(iPluginArgumentsAccessor);
        }
        cj0.f(str, "[getInputInfo] command is invalid", null);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, 300);
        return false;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getOutputInfo(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        String str = TAG;
        cj0.c(str, "[getOutputInfo] in ai_composition_plugin, command=" + ((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, "")));
        if (PluginArgumentsAccessorExt.isCommandValid(iPluginArgumentsAccessor)) {
            return AiCompositionUtil.setOutputSourceMap(iPluginArgumentsAccessor);
        }
        cj0.f(str, "[getInputInfo] command is invalid", null);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, 300);
        return false;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean hasInitialized() {
        String str = TAG;
        cj0.c(str, "hasInitialized: " + this.mHasInitialized);
        return this.mHasInitialized;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean initialize(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        cj0.c(TAG, "initialize");
        this.mHasInitialized = true;
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public void release() {
    }
}
