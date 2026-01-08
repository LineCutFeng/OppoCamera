package com.oplus.tbluniformeditor.plugins.ailighting;

import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.os.Build;
import android.os.SystemClock;
import androidx.annotation.RequiresApi;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.filllight.data.CloudFillLightRespData;
import com.oplus.aiunit.filllight.request.CloudFillLightRequest;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.PluginContext;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* compiled from: AiLightingAlgoImpl.kt */
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0006\u0018\u0000 =2\u00020\u0001:\u0001=B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002J\u0010\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J*\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\rH\u0002J\u0010\u0010!\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\"\u001a\u00020#2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020&H\u0003J\u001c\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\r2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002J\b\u0010*\u001a\u00020+H\u0016J\u0012\u0010,\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010-\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010.\u001a\u00020\rH\u0016J\u0012\u0010/\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u00100\u001a\u00020#H\u0002J0\u00101\u001a\u00020#2\u0006\u0010\u0019\u001a\u00020\u001a2\b\u00102\u001a\u0004\u0018\u00010(2\u0014\b\u0002\u00103\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020#04H\u0002J\b\u00105\u001a\u00020#H\u0016J.\u00106\u001a\u00020#2\u0006\u0010\u0019\u001a\u00020\u001a2\b\u00107\u001a\u0004\u0018\u00010(2\u0006\u00108\u001a\u0002092\n\b\u0002\u0010:\u001a\u0004\u0018\u00010+H\u0002J!\u0010;\u001a\u00020#2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001eH@ø\u0001\u0000¢\u0006\u0002\u0010<R\u0010\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u001f\u0010\u000e\u001a\u00020\u000f*\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012\u0002\u0004\n\u0002\b\u0019¨\u0006>"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/ailighting/AiLightingAlgoImpl;", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginFuncDelegate;", "mContext", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/PluginContext;", "(Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/PluginContext;)V", "algoClientWrapper", "com/oplus/tbluniformeditor/plugins/ailighting/AiLightingAlgoImpl$algoClientWrapper$1", "Lcom/oplus/tbluniformeditor/plugins/ailighting/AiLightingAlgoImpl$algoClientWrapper$1;", "currentJob", "Lkotlinx/coroutines/Job;", "lock", "Ljava/lang/Object;", "mHasInitialized", "", "algorithm", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "Lkotlinx/coroutines/Dispatchers;", "getAlgorithm", "(Lkotlinx/coroutines/Dispatchers;)Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "algorithm$delegate", "Lkotlin/Lazy;", "adjustBrightnessManually", "Landroid/graphics/Bitmap;", "bitmap", TrackHelper.KEY_CANCEL, "accessor", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;", "createFillLightRequest", "Lcom/oplus/aiunit/filllight/request/CloudFillLightRequest;", RequestParamConstant.PARAM_KEY_TIME_OUT, "", "isNeedGainmap", com.oplus.aiunit.filllight.data.RequestParamConstant.PARAM_KEY_RELIGHTAGAIN, "execute", "fakeAiLightingResult", "", "fillGainmap", com.oplus.aiunit.filllight.data.RequestParamConstant.RSP_KEY_GAINMAP, "Landroid/graphics/Gainmap;", "generateDebugData", "Lcom/oplus/aiunit/filllight/data/CloudFillLightRespData;", "isOnlyMode", "getAlgoPluginName", "", "getInputInfo", "getOutputInfo", "hasInitialized", "initialize", "notifyEnd", "onFillLightResponse", "algoResult", "isSuccess", "Lkotlin/Function1;", "release", "setResult", "respData", "errorCode", "", "errorMsg", "waitForTimeout", "(Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "libailightingplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAiLightingAlgoImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiLightingAlgoImpl.kt\ncom/oplus/tbluniformeditor/plugins/ailighting/AiLightingAlgoImpl\n+ 2 PluginArgumentsAccessorExt.kt\ncom/oplus/tbluniformeditor/plugins/ailighting/PluginArgumentsAccessorExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,462:1\n35#2,5:463\n35#2,5:469\n1#3:468\n*S KotlinDebug\n*F\n+ 1 AiLightingAlgoImpl.kt\ncom/oplus/tbluniformeditor/plugins/ailighting/AiLightingAlgoImpl\n*L\n205#1:463,5\n355#1:469,5\n*E\n"})
/* loaded from: classes2.dex */
public final class AiLightingAlgoImpl implements IPluginFuncDelegate {
    public static final Companion Companion = new Companion(null);
    private static final String DEBUG_RESPONSE_MSG = "这是一个测试结果, 来自客户端自行模拟的测试数据";
    private static final long DEBUG_SLEEP_TIME = 3000;
    private static final long DEFAULT_EXECUTE_TIME_OUT = 30000;
    public static final float HLG_MAX_LUMEN = 1000.0f;
    public static final float SRGB_MAX_LUMEN = 203.0f;
    private static final String TAG;
    private Job currentJob;
    private final PluginContext mContext;
    private volatile boolean mHasInitialized;
    private final Object lock = new Object();
    private final Lazy algorithm$delegate = LazyKt.lazy(AiLightingAlgoImpl$algorithm$2.INSTANCE);
    private final AiLightingAlgoImpl$algoClientWrapper$1 algoClientWrapper = new AiLightingAlgoImpl$algoClientWrapper$1(this);

    /* compiled from: AiLightingAlgoImpl.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tXT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tXT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/ailighting/AiLightingAlgoImpl$Companion;", "", "()V", "DEBUG_RESPONSE_MSG", "", "DEBUG_SLEEP_TIME", "", "DEFAULT_EXECUTE_TIME_OUT", "HLG_MAX_LUMEN", "", "SRGB_MAX_LUMEN", "TAG", "libailightingplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes2.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        String d = e93.d("AiLightingAlgoImpl");
        Intrinsics.checkNotNullExpressionValue(d, "getPluginsImplTag(\"AiLightingAlgoImpl\")");
        TAG = d;
    }

    private AiLightingAlgoImpl(PluginContext pluginContext) {
        this.mContext = pluginContext;
    }

    private final Bitmap adjustBrightnessManually(Bitmap bitmap) {
        Bitmap bitmap2;
        if (bitmap != null) {
            bitmap2 = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        } else {
            bitmap2 = null;
        }
        if (bitmap2 == null) {
            return bitmap;
        }
        int width = bitmap2.getWidth();
        int height = bitmap2.getHeight();
        int i = width * height;
        int[] iArr = new int[i];
        bitmap2.getPixels(iArr, 0, width, 0, 0, width, height);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr[i2];
            iArr[i2] = RangesKt.coerceIn((i3 & 255) + 100, 0, 255) | (((i3 >> 24) & 255) << 24) | (RangesKt.coerceIn(((i3 >> 16) & 255) + 100, 0, 255) << 16) | (RangesKt.coerceIn(((i3 >> 8) & 255) + 100, 0, 255) << 8);
        }
        bitmap2.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmap2;
    }

    /* access modifiers changed from: private */
    public final CloudFillLightRequest createFillLightRequest(Bitmap bitmap, long j, boolean z, boolean z2) {
        return new CloudFillLightRequest(this.mContext.getContext().getPackageName(), bitmap, String.valueOf(System.currentTimeMillis()), UUID.randomUUID().toString(), j, z ? 1 : 0, z2);
    }

    public static /* synthetic */ CloudFillLightRequest createFillLightRequest$default(AiLightingAlgoImpl aiLightingAlgoImpl, Bitmap bitmap, long j, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return aiLightingAlgoImpl.createFillLightRequest(bitmap, j, z, z2);
    }

    private final void fakeAiLightingResult(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String str = TAG;
        cj0.c(str, "[execute] FAKE-start");
        SystemClock.sleep(3000);
        onFillLightResponse$default(this, iPluginArgumentsAccessor, generateDebugData$default(this, true, null, 2, null), null, 4, null);
        SystemClock.sleep(3000);
        onFillLightResponse$default(this, iPluginArgumentsAccessor, generateDebugData(false, iPluginArgumentsAccessor), null, 4, null);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, DEBUG_RESPONSE_MSG);
        cj0.c(str, "[execute] FAKE-end");
    }

    @RequiresApi(34)
    private final void fillGainmap(Gainmap gainmap) {
        gainmap.setRatioMin(1.0f, 1.0f, 1.0f);
        gainmap.setRatioMax(4.9261084f, 4.9261084f, 4.9261084f);
        gainmap.setGamma(1.0f, 1.0f, 1.0f);
        gainmap.setEpsilonSdr(0.0f, 0.0f, 0.0f);
        gainmap.setEpsilonHdr(0.0f, 0.0f, 0.0f);
        gainmap.setMinDisplayRatioForHdrTransition(1.0f);
        gainmap.setDisplayRatioForFullHdr(4.9261084f);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v4, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r6v10, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    private final CloudFillLightRespData generateDebugData(boolean z, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Bitmap bitmap;
        Bitmap bitmap2;
        if (z) {
            CloudFillLightRespData cloudFillLightRespData = new CloudFillLightRespData();
            cloudFillLightRespData.setMode(2);
            return cloudFillLightRespData;
        }
        Bitmap bitmap3 = null;
        if (iPluginArgumentsAccessor != null) {
            try {
                Result.Companion companion = Result.Companion;
                Object[] objArr = (Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP, null);
                if (objArr != null) {
                    bitmap2 = objArr[0];
                } else {
                    bitmap2 = null;
                }
                boolean z2 = bitmap2 instanceof Bitmap;
                Bitmap bitmap4 = bitmap2;
                if (!z2) {
                    bitmap4 = null;
                }
                bitmap = Result.m99constructorimpl(bitmap4);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                bitmap = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(bitmap);
            if (r1 != null) {
                cj0.f(PluginArgumentsAccessorExtKt.TAG, "[getArrayArg] error, key is global_key_input_source_map", r1);
            }
            if (!Result.m105isFailureimpl(bitmap)) {
                bitmap3 = bitmap;
            }
            bitmap3 = bitmap3;
        }
        Bitmap adjustBrightnessManually = adjustBrightnessManually(bitmap3);
        CloudFillLightRespData cloudFillLightRespData2 = new CloudFillLightRespData();
        cloudFillLightRespData2.setSdr(adjustBrightnessManually);
        cloudFillLightRespData2.setMode(2);
        return cloudFillLightRespData2;
    }

    public static /* synthetic */ CloudFillLightRespData generateDebugData$default(AiLightingAlgoImpl aiLightingAlgoImpl, boolean z, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i, Object obj) {
        if ((i & 2) != 0) {
            iPluginArgumentsAccessor = null;
        }
        return aiLightingAlgoImpl.generateDebugData(z, iPluginArgumentsAccessor);
    }

    /* access modifiers changed from: private */
    public final ExecutorCoroutineDispatcher getAlgorithm(Dispatchers dispatchers) {
        return (ExecutorCoroutineDispatcher) this.algorithm$delegate.getValue();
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

    /* access modifiers changed from: private */
    public final void onFillLightResponse(IPluginArgumentsAccessor iPluginArgumentsAccessor, CloudFillLightRespData cloudFillLightRespData, Function1<? super Boolean, Unit> function1) {
        Unit unit;
        Bitmap bitmap = null;
        if (cloudFillLightRespData != null) {
            setResult$default(this, iPluginArgumentsAccessor, cloudFillLightRespData, ErrorCode.kErrorNone.value(), null, 8, null);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, 2001);
        }
        Job job = this.currentJob;
        boolean z = false;
        if (job != null && job.isActive()) {
            z = true;
        }
        if (z) {
            if (cloudFillLightRespData != null) {
                bitmap = cloudFillLightRespData.getSdr();
            }
            if (bitmap != null) {
                cj0.c(TAG, "[execute] execute algo done --> notifyEnd");
                function1.invoke(Boolean.TRUE);
                notifyEnd();
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.tbluniformeditor.plugins.ailighting.AiLightingAlgoImpl */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void onFillLightResponse$default(AiLightingAlgoImpl aiLightingAlgoImpl, IPluginArgumentsAccessor iPluginArgumentsAccessor, CloudFillLightRespData cloudFillLightRespData, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = AiLightingAlgoImpl$onFillLightResponse$1.INSTANCE;
        }
        aiLightingAlgoImpl.onFillLightResponse(iPluginArgumentsAccessor, cloudFillLightRespData, function1);
    }

    /* access modifiers changed from: private */
    public final void setResult(IPluginArgumentsAccessor iPluginArgumentsAccessor, CloudFillLightRespData cloudFillLightRespData, int i, String str) {
        Unit unit;
        if (cloudFillLightRespData == null) {
            iPluginArgumentsAccessor.setImmediateArg(Constant.AI_LIGHTING_KEY_RESPONSE_RESULT, MapsKt.mutableMapOf(TuplesKt.to(Constant.AI_LIGHTING_KEY_RESPONSE_CODE, Integer.valueOf(i)), TuplesKt.to(Constant.AI_LIGHTING_KEY_RESPONSE_ERROR_MSG, str)));
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, Integer.valueOf(i));
            return;
        }
        String str2 = TAG;
        StringBuilder a2 = be8.a("[setResult] ", i, ", ");
        a2.append(cloudFillLightRespData.getMode());
        a2.append(", ");
        a2.append(cloudFillLightRespData.getGainmap());
        a2.append(", ");
        a2.append(cloudFillLightRespData.getSdr());
        cj0.c(str2, a2.toString());
        Bitmap sdr = cloudFillLightRespData.getSdr();
        if (sdr != null) {
            Bitmap gainmap = cloudFillLightRespData.getGainmap();
            if (gainmap != null && Build.VERSION.SDK_INT >= 34) {
                Gainmap gainmap2 = new Gainmap(gainmap);
                fillGainmap(gainmap2);
                sdr.setGainmap(gainmap2);
            }
            iPluginArgumentsAccessor.setImmediateArg(Constant.AI_LIGHTING_KEY_RESPONSE_RESULT, MapsKt.mutableMapOf(TuplesKt.to(Constant.AI_LIGHTING_KEY_RESPONSE_CODE, Integer.valueOf(i)), TuplesKt.to(Constant.AI_LIGHTING_KEY_RESPONSE_RESULT_IMAGE, sdr), TuplesKt.to(Constant.AI_LIGHTING_KEY_RESPONSE_RESULT_MODE, Integer.valueOf(cloudFillLightRespData.getMode()))));
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, 0);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            iPluginArgumentsAccessor.setImmediateArg(Constant.AI_LIGHTING_KEY_RESPONSE_RESULT, MapsKt.mutableMapOf(TuplesKt.to(Constant.AI_LIGHTING_KEY_RESPONSE_CODE, Integer.valueOf(i)), TuplesKt.to(Constant.AI_LIGHTING_KEY_RESPONSE_RESULT_MODE, Integer.valueOf(cloudFillLightRespData.getMode()))));
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, 0);
        }
    }

    public static /* synthetic */ void setResult$default(AiLightingAlgoImpl aiLightingAlgoImpl, IPluginArgumentsAccessor iPluginArgumentsAccessor, CloudFillLightRespData cloudFillLightRespData, int i, String str, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str = null;
        }
        aiLightingAlgoImpl.setResult(iPluginArgumentsAccessor, cloudFillLightRespData, i, str);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object waitForTimeout(com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor r8, long r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof com.oplus.tbluniformeditor.plugins.ailighting.AiLightingAlgoImpl$waitForTimeout$1
            if (r0 == 0) goto L_0x0013
            r0 = r11
            com.oplus.tbluniformeditor.plugins.ailighting.AiLightingAlgoImpl$waitForTimeout$1 r0 = (com.oplus.tbluniformeditor.plugins.ailighting.AiLightingAlgoImpl$waitForTimeout$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.tbluniformeditor.plugins.ailighting.AiLightingAlgoImpl$waitForTimeout$1 r0 = new com.oplus.tbluniformeditor.plugins.ailighting.AiLightingAlgoImpl$waitForTimeout$1
            r0.<init>(r7, r11)
        L_0x0018:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            java.lang.String r3 = "[waitForTimeout] start, timeout = "
            r4 = 1
            if (r2 == 0) goto L_0x003f
            if (r2 != r4) goto L_0x0037
            long r7 = r0.J$1
            long r9 = r0.J$0
            java.lang.Object r1 = r0.L$1
            com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor r1 = (com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor) r1
            java.lang.Object r0 = r0.L$0
            com.oplus.tbluniformeditor.plugins.ailighting.AiLightingAlgoImpl r0 = (com.oplus.tbluniformeditor.plugins.ailighting.AiLightingAlgoImpl) r0
            kotlin.ResultKt.throwOnFailure(r11)
            goto L_0x006b
        L_0x0037:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x003f:
            kotlin.ResultKt.throwOnFailure(r11)
            long r5 = java.lang.System.currentTimeMillis()
            java.lang.String r11 = com.oplus.tbluniformeditor.plugins.ailighting.AiLightingAlgoImpl.TAG
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r3)
            r2.append(r9)
            java.lang.String r2 = r2.toString()
            com.oplus.aiunit.vision.cj0.c(r11, r2)
            r0.L$0 = r7
            r0.L$1 = r8
            r0.J$0 = r9
            r0.J$1 = r5
            r0.label = r4
            java.lang.Object r11 = kotlinx.coroutines.DelayKt.delay(r9, r0)
            if (r11 != r1) goto L_0x0068
            return r1
        L_0x0068:
            r0 = r7
            r1 = r8
            r7 = r5
        L_0x006b:
            java.lang.String r11 = com.oplus.tbluniformeditor.plugins.ailighting.AiLightingAlgoImpl.TAG
            java.lang.String r2 = ", timeDelayed= "
            java.lang.StringBuilder r9 = com.oplus.aiunit.vision.gq.a(r3, r9, r2)
            long r2 = java.lang.System.currentTimeMillis()
            long r2 = r2 - r7
            r9.append(r2)
            java.lang.String r7 = r9.toString()
            com.oplus.aiunit.vision.cj0.c(r11, r7)
            r7 = 2004(0x7d4, float:2.808E-42)
            java.lang.String r8 = "ai_lighting_timeout"
            r9 = 0
            r0.setResult(r1, r9, r7, r8)
            r0.notifyEnd()
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.ailighting.AiLightingAlgoImpl.waitForTimeout(com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean cancel(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        cj0.c(TAG, "[cancel] cancel command");
        this.algoClientWrapper.stop();
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, 2002);
        notifyEnd();
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean execute(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Object obj;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        if (!PluginArgumentsAccessorExtKt.isCommandValid(iPluginArgumentsAccessor)) {
            cj0.f(TAG, "[execute] command is invalid", null);
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, 2003);
            return false;
        }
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
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            cj0.f(PluginArgumentsAccessorExtKt.TAG, "[getArrayArg] error, key is global_key_input_source_map", r4);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        Bitmap bitmap2 = (Bitmap) obj;
        if (bitmap2 == null) {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, 2003);
            cj0.f(TAG, "[execute] can't find bitmap from accessor", null);
            return false;
        }
        Boolean bool = Boolean.FALSE;
        Object arg = iPluginArgumentsAccessor.getArg(Constant.AI_LIGHTING_KEY_DEBUG, bool);
        Intrinsics.checkNotNullExpressionValue(arg, "accessor.getArg(AI_LIGHTING_KEY_DEBUG, false)");
        if (((Boolean) arg).booleanValue()) {
            fakeAiLightingResult(iPluginArgumentsAccessor);
            return true;
        }
        Boolean[] boolArr = {bool};
        this.currentJob = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO(), null, new AiLightingAlgoImpl$execute$1(this, iPluginArgumentsAccessor, (Long) iPluginArgumentsAccessor.getArg(Constant.AI_LIGHTING_TIMEOUT, 30000L), bitmap2, Intrinsics.areEqual(((Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, null))[0], IPluginMetaDelegate.HdrScheme.SCHEME_ULTRA_HDR), new AiLightingAlgoImpl$execute$lightingCallBack$1(this, iPluginArgumentsAccessor, boolArr), null), 2, null);
        synchronized (this.lock) {
            this.lock.wait();
            Unit unit = Unit.INSTANCE;
        }
        return boolArr[0].booleanValue();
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
        } else if (!PluginArgumentsAccessorExtKt.isCommandValid(iPluginArgumentsAccessor)) {
            cj0.f(TAG, "[getInputInfo] command is invalid", null);
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, 2003);
            return false;
        } else if (!PluginArgumentsAccessorExtKt.requireSingleBitmapInput(iPluginArgumentsAccessor)) {
            cj0.f(TAG, "[getInputInfo] requireSingleBitmapInput fail", null);
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, 2003);
            return false;
        } else {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, "msg_success");
            return true;
        }
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getOutputInfo(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        if (!PluginArgumentsAccessorExtKt.isCommandValid(iPluginArgumentsAccessor)) {
            cj0.f(TAG, "[getInputInfo] command is invalid", null);
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, 2003);
            return false;
        } else if (!PluginArgumentsAccessorExtKt.requireSingleBitmapOutput(iPluginArgumentsAccessor)) {
            cj0.f(TAG, "[getOutputInfo] argument from pipeline is invalidate", null);
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, 2003);
            return false;
        } else {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, "msg_success");
            return true;
        }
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
        this.algoClientWrapper.release();
    }
}
