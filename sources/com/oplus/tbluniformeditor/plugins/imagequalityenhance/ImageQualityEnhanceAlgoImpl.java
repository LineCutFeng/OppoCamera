package com.oplus.tbluniformeditor.plugins.imagequalityenhance;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.cj0;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tbluniformeditor.plugins.ailighting.PluginArgumentsAccessorExtKt;
import com.oplus.tbluniformeditor.plugins.imagequalityenhance.client.EnhanceClient;
import com.oplus.tbluniformeditor.plugins.imagequalityenhance.client.ImageQualityEnhanceResult;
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

/* compiled from: ImageQualityEnhanceAlgoImpl.kt */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 <2\u00020\u0001:\u0001<B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J$\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001f\u001a\u00020 H\u0016J\u0012\u0010!\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u0010\u0010\"\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010#\u001a\u00020\bH\u0016J\u0012\u0010$\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010%\u001a\u00020&H\u0002J\b\u0010'\u001a\u00020&H\u0016JD\u0010(\u001a\u00020\b*\u00020)2\u0006\u0010*\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,2\u0006\u0010/\u001a\u00020\b2\u0006\u00100\u001a\u00020 2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u000e\u00101\u001a\u00020\b*\u0004\u0018\u00010\u0019H\u0002JP\u00102\u001a\u00020\b*\u00020)2\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010*\u001a\u0004\u0018\u00010\u001c2\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002042\b\b\u0002\u00106\u001a\u00020 2\u0016\b\u0002\u00107\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0006\u0012\u0004\u0018\u00010908H\u0002J\u001d\u0010:\u001a\u00020&*\u00020)2\u0006\u0010\u0018\u001a\u00020\u0019H@ø\u0001\u0000¢\u0006\u0002\u0010;R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u000f\u001a\u00020\u0010X\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\u0011\u001a\u00020\u0012*\u00020\u00138BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0014\u0010\u0015\u0002\u0004\n\u0002\b\u0019¨\u0006="}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/imagequalityenhance/ImageQualityEnhanceAlgoImpl;", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginFuncDelegate;", "context", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/PluginContext;", "(Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/PluginContext;)V", "currentJob", "Lkotlinx/coroutines/Job;", "debugSwitch", "", "enhanceClient", "Lcom/oplus/tbluniformeditor/plugins/imagequalityenhance/client/EnhanceClient;", "getEnhanceClient", "()Lcom/oplus/tbluniformeditor/plugins/imagequalityenhance/client/EnhanceClient;", "enhanceClient$delegate", "Lkotlin/Lazy;", "lock", "Ljava/lang/Object;", "algorithm", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "Lkotlinx/coroutines/Dispatchers;", "getAlgorithm", "(Lkotlinx/coroutines/Dispatchers;)Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "algorithm$delegate", TrackHelper.KEY_CANCEL, "accessor", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;", "drawResult", "source", "Landroid/graphics/Bitmap;", "targetBitmap", "execute", "getAlgoPluginName", "", "getInputInfo", "getOutputInfo", "hasInitialized", "initialize", "notifyEnd", "", "release", "executeEnhance", "Lkotlinx/coroutines/CoroutineScope;", "image", "focalLen", "", "focalLen35MM", "digitalZoomRatio", "isRecommend", "id", "isCommandValid", "setResult", "code", "", "specifyCode", NotificationCompat.CATEGORY_MESSAGE, "extra", "", "", "waitForTimeout", "(Lkotlinx/coroutines/CoroutineScope;Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "libimagequalityenhanceplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageQualityEnhanceAlgoImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageQualityEnhanceAlgoImpl.kt\ncom/oplus/tbluniformeditor/plugins/imagequalityenhance/ImageQualityEnhanceAlgoImpl\n+ 2 PluginArgumentsAccessorExt.kt\ncom/oplus/tbluniformeditor/plugins/imagequalityenhance/PluginArgumentsAccessorExt\n*L\n1#1,375:1\n52#2,5:376\n52#2,5:381\n*S KotlinDebug\n*F\n+ 1 ImageQualityEnhanceAlgoImpl.kt\ncom/oplus/tbluniformeditor/plugins/imagequalityenhance/ImageQualityEnhanceAlgoImpl\n*L\n158#1:376,5\n323#1:381,5\n*E\n"})
/* loaded from: classes2.dex */
public final class ImageQualityEnhanceAlgoImpl implements IPluginFuncDelegate {
    private static final int CODE_SUCCESS;
    public static final Companion Companion = new Companion(null);
    private static final long EXECUTE_TIME_OUT;
    private static final String TAG;
    private final PluginContext context;
    private Job currentJob;
    private boolean debugSwitch;
    private final Lazy enhanceClient$delegate = LazyKt.lazy(new Function0<EnhanceClient>(this) { // from class: com.oplus.tbluniformeditor.plugins.imagequalityenhance.ImageQualityEnhanceAlgoImpl$enhanceClient$2
        final /* synthetic */ ImageQualityEnhanceAlgoImpl this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final EnhanceClient invoke() {
            Context context = ImageQualityEnhanceAlgoImpl.access$getContext$p(this.this$0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context.context");
            return new EnhanceClient(context);
        }
    });
    private final Object lock = new Object();
    private final Lazy algorithm$delegate = LazyKt.lazy(ImageQualityEnhanceAlgoImpl$algorithm$2.INSTANCE);

    /* compiled from: ImageQualityEnhanceAlgoImpl.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bXT¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/imagequalityenhance/ImageQualityEnhanceAlgoImpl$Companion;", "", "()V", "CODE_SUCCESS", "", "EXECUTE_TIME_OUT", "", "TAG", "", "libimagequalityenhanceplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes2.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public ImageQualityEnhanceAlgoImpl(PluginContext pluginContext) {
        Intrinsics.checkNotNullParameter(pluginContext, "context");
        this.context = pluginContext;
    }

    private final boolean drawResult(Bitmap bitmap, Bitmap bitmap2, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        int i;
        int i2;
        if (bitmap == null || bitmap2 == null) {
            return false;
        }
        Integer intArrayArg = PluginArgumentsAccessorExt.getIntArrayArg(iPluginArgumentsAccessor, Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, 0);
        if (intArrayArg != null) {
            i = intArrayArg.intValue();
        } else {
            i = bitmap.getWidth();
        }
        Integer intArrayArg2 = PluginArgumentsAccessorExt.getIntArrayArg(iPluginArgumentsAccessor, Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, 0);
        if (intArrayArg2 != null) {
            i2 = intArrayArg2.intValue();
        } else {
            i2 = bitmap.getHeight();
        }
        long currentTimeMillis = System.currentTimeMillis();
        new Canvas(bitmap2).drawBitmap(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), new Rect(0, 0, i, i2), new Paint(6));
        cj0.c(TAG, "[drawResult] source size: " + bitmap.getWidth() + " x " + bitmap.getHeight() + " , target size: " + bitmap2.getWidth() + " x " + bitmap2.getHeight() + " final output size: " + i + " x " + i2 + ".  cost time " + (System.currentTimeMillis() - currentTimeMillis));
        return true;
    }

    public final boolean executeEnhance(CoroutineScope coroutineScope, Bitmap bitmap, double d, double d2, double d3, boolean z, String str, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        cj0.c(TAG, "[executeEnhance] input size: " + bitmap.getWidth() + 'x' + bitmap.getHeight());
        ImageQualityEnhanceResult process = getEnhanceClient().process(bitmap, d, d2, d3, z, str);
        if (process == null) {
            return setResult$default(this, coroutineScope, iPluginArgumentsAccessor, null, -1, -1, "", null, 32, null);
        }
        Bitmap outBitmap = process.getOutBitmap();
        int code = process.getCode();
        int specificCode = process.getSpecificCode();
        return setResult$default(this, coroutineScope, iPluginArgumentsAccessor, outBitmap, code, specificCode, "" + process.getMsg(), null, 32, null);
    }

    public final ExecutorCoroutineDispatcher getAlgorithm(Dispatchers dispatchers) {
        return (ExecutorCoroutineDispatcher) this.algorithm$delegate.getValue();
    }

    private final EnhanceClient getEnhanceClient() {
        return (EnhanceClient) this.enhanceClient$delegate.getValue();
    }

    private final boolean isCommandValid(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (iPluginArgumentsAccessor == null) {
            cj0.f(TAG, "[isCommandValid] argumentsAccessor is null", null);
            return false;
        }
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null);
        cj0.c(TAG, "[isCommandValid] command:" + str);
        return Intrinsics.areEqual(str, Constant.IMAGE_QUALITY_ENHANCE_CMD_ENHANCE);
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
        boolean z;
        int i3;
        Bitmap bitmap2;
        if (!CoroutineScopeKt.isActive(coroutineScope)) {
            cj0.c(TAG, "[setResult] request is inactive, ignore this result");
            return false;
        }
        Map mutableMapOf = MapsKt.mutableMapOf(TuplesKt.to(Constant.IMAGE_QUALITY_ENHANCE_KEY_RESPONSE_CODE, Integer.valueOf(i)), TuplesKt.to(Constant.IMAGE_QUALITY_ENHANCE_KEY_RESPONSE_SPECIFY_CODE, Integer.valueOf(i2)), TuplesKt.to(Constant.IMAGE_QUALITY_ENHANCE_KEY_RESPONSE_MSG, str));
        mutableMapOf.putAll(map);
        iPluginArgumentsAccessor.setImmediateArg(Constant.IMAGE_QUALITY_ENHANCE_KEY_RESPONSE_RESULT, mutableMapOf);
        cj0.c(TAG, "[setResult] image: " + bitmap + ", " + i + ", " + i2 + ", " + map);
        Object obj2 = null;
        try {
            Result.Companion companion = Result.Companion;
            Object[] objArr = (Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP, null);
            if (objArr != null) {
                bitmap2 = objArr[0];
            } else {
                bitmap2 = null;
            }
            boolean z2 = bitmap2 instanceof Bitmap;
            Bitmap bitmap3 = bitmap2;
            if (!z2) {
                bitmap3 = null;
            }
            obj = Result.m99constructorimpl(bitmap3);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r10 = Result.m102exceptionOrNullimpl(obj);
        if (r10 != null) {
            cj0.f(PluginArgumentsAccessorExtKt.TAG, "[getArrayArg] error, key is global_key_output_source_map", r10);
        }
        if (!Result.m105isFailureimpl(obj)) {
            obj2 = obj;
        }
        Bitmap bitmap4 = (Bitmap) obj2;
        if (i == 0) {
            z = drawResult(bitmap, bitmap4, iPluginArgumentsAccessor);
        } else {
            z = false;
        }
        if (z) {
            i3 = 0;
        } else {
            i3 = 301;
        }
        EnhanceClient.Companion.dumpBitmapIfNeed(this.debugSwitch, bitmap4, System.currentTimeMillis() + "-outputBitmap");
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, Integer.valueOf(i3));
        if (i3 == 0) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ boolean setResult$default(ImageQualityEnhanceAlgoImpl imageQualityEnhanceAlgoImpl, CoroutineScope coroutineScope, IPluginArgumentsAccessor iPluginArgumentsAccessor, Bitmap bitmap, int i, int i2, String str, Map map, int i3, Object obj) {
        String str2;
        Map map2;
        if ((i3 & 16) != 0) {
            str2 = "";
        } else {
            str2 = str;
        }
        if ((i3 & 32) != 0) {
            map2 = MapsKt.emptyMap();
        } else {
            map2 = map;
        }
        return imageQualityEnhanceAlgoImpl.setResult(coroutineScope, iPluginArgumentsAccessor, bitmap, i, i2, str2, map2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object waitForTimeout(kotlinx.coroutines.CoroutineScope r13, com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            r12 = this;
            boolean r0 = r15 instanceof com.oplus.tbluniformeditor.plugins.imagequalityenhance.ImageQualityEnhanceAlgoImpl$waitForTimeout$1
            if (r0 == 0) goto L_0x0013
            r0 = r15
            com.oplus.tbluniformeditor.plugins.imagequalityenhance.ImageQualityEnhanceAlgoImpl$waitForTimeout$1 r0 = (com.oplus.tbluniformeditor.plugins.imagequalityenhance.ImageQualityEnhanceAlgoImpl$waitForTimeout$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.tbluniformeditor.plugins.imagequalityenhance.ImageQualityEnhanceAlgoImpl$waitForTimeout$1 r0 = new com.oplus.tbluniformeditor.plugins.imagequalityenhance.ImageQualityEnhanceAlgoImpl$waitForTimeout$1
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
            com.oplus.tbluniformeditor.plugins.imagequalityenhance.ImageQualityEnhanceAlgoImpl r12 = (com.oplus.tbluniformeditor.plugins.imagequalityenhance.ImageQualityEnhanceAlgoImpl) r12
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
            r10 = 48
            r11 = 0
            r2 = r12
            setResult$default(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.notifyEnd()
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.imagequalityenhance.ImageQualityEnhanceAlgoImpl.waitForTimeout(kotlinx.coroutines.CoroutineScope, com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean cancel(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null);
        cj0.c(TAG, "[cancel] cancel command is " + str);
        if (Intrinsics.areEqual(str, Constant.IMAGE_QUALITY_ENHANCE_CMD_ENHANCE)) {
            getEnhanceClient().stopProcess();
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
        Object arg = iPluginArgumentsAccessor.getArg(Constant.ENHANCE_KEY_DEBUG, Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(arg, "accessor.getArg(ENHANCE_KEY_DEBUG, false)");
        this.debugSwitch = ((Boolean) arg).booleanValue();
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
        }
        EnhanceClient.Companion.dumpBitmapIfNeed(this.debugSwitch, bitmap2, System.currentTimeMillis() + "-image");
        double floatValue = (double) ((Number) iPluginArgumentsAccessor.getArg(Constant.ENHANCE_KEY_FOCAL_LEN, Float.valueOf(0.0f))).floatValue();
        double floatValue2 = (double) ((Number) iPluginArgumentsAccessor.getArg(Constant.ENHANCE_KEY_FOCAL_LEN_35MM, Float.valueOf(0.0f))).floatValue();
        double floatValue3 = (double) ((Number) iPluginArgumentsAccessor.getArg(Constant.ENHANCE_KEY_DIGITAL_ZOOM_RATIO, Float.valueOf(0.0f))).floatValue();
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = (Boolean) iPluginArgumentsAccessor.getArg(Constant.ENHANCE_KEY_IS_RECOMMEND, bool);
        String str2 = (String) iPluginArgumentsAccessor.getArg(Constant.ENHANCE_KEY_ID, null);
        cj0.c(TAG, "[execute] focalLen: " + floatValue + ", focalLen35MM: " + floatValue2 + ", digitalZoomRatio: " + floatValue3);
        if (!isCommandValid(iPluginArgumentsAccessor)) {
            cj0.f(TAG, "[execute] command is invalid", null);
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, 300);
            return false;
        }
        Boolean[] boolArr = {bool};
        this.currentJob = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO(), null, new ImageQualityEnhanceAlgoImpl$execute$1(this, iPluginArgumentsAccessor, boolArr, str, bitmap2, floatValue, floatValue2, floatValue3, bool2, str2, null), 2, null);
        synchronized (this.lock) {
            this.lock.wait();
            Unit unit = Unit.INSTANCE;
        }
        return boolArr[0].booleanValue();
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
        cj0.c(TAG, "[getInputInfo] in image_quality_enhance_plugin");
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
        getEnhanceClient().release();
    }
}
