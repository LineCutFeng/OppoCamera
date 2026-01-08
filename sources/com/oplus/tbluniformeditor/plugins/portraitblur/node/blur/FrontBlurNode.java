package com.oplus.tbluniformeditor.plugins.portraitblur.node.blur;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.RequiresApi;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.fc8;
import com.oplus.aiunit.vision.hc8;
import com.oplus.aiunit.vision.ic8;
import com.oplus.aiunit.vision.jt9;
import com.oplus.aiunit.vision.kc8;
import com.oplus.aiunit.vision.q6o;
import com.oplus.ocs.camera.ipuapi.IPUClient;
import com.oplus.ocs.camera.ipuapi.process.ProcessConfig;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.Constant;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.HdrTransformData;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.frontblur.CameraFrontConfig;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.BaseNode;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.blur.BlurParam;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.source.CpuNodeSource;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.source.INodeSource;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.source.SourceType;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: FrontBlurNode.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001)B\u0017\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b'\u0010(J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\nH\u0002J\u0018\u0010\u000f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0017J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\u0012\u0010\u0013\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014J\b\u0010\u0015\u001a\u00020\u0014H\u0016R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010#\u001a\u00020\"8\u0016X\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/FrontBlurNode;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/BaseNode;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/BlurParam;", "", "initializeEngine", "Lcom/oplus/aiunit/vision/fc8;", "buildFrontConfig", "reinitEngineIfNeeded", "Lcom/oplus/aiunit/vision/hc8;", "createProcessParameter", "Lcom/oplus/ocs/camera/ipuapi/process/ProcessConfig;", "createProcessConfig", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/INodeSource;", "nodeSource", "param", "init", "process", "", "processUnit", "isIpuSupportHdr", "", "recycle", "Landroid/content/Context;", "context", "Landroid/content/Context;", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;", "accessor", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;", "Lcom/oplus/aiunit/vision/kc8;", "client", "Lcom/oplus/aiunit/vision/kc8;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/BlurParam$FrontBlurParam;", "frontBlurParam", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/BlurParam$FrontBlurParam;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/SourceType;", "inputType", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/SourceType;", "getInputType", "()Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/SourceType;", "<init>", "(Landroid/content/Context;Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;)V", "Companion", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nFrontBlurNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FrontBlurNode.kt\ncom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/FrontBlurNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,208:1\n1#2:209\n*E\n"})
/* loaded from: classes3.dex */
public final class FrontBlurNode extends BaseNode<BlurParam> {
    public static final Companion Companion = new Companion(null);
    private static final int INIT_SUCCESS_CODE = 0;
    private static final float MODE_PREVIEW_SCALE = 0.5f;
    private static final float MODE_SAVE_SCALE = 1.0f;
    private static final String TAG = "FrontBlurNode";
    private final IPluginArgumentsAccessor accessor;
    private kc8 client;
    private final Context context;
    private BlurParam.FrontBlurParam frontBlurParam;
    private final SourceType inputType = SourceType.CPU;

    /* compiled from: FrontBlurNode.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tXT¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/FrontBlurNode$Companion;", "", "()V", "INIT_SUCCESS_CODE", "", "MODE_PREVIEW_SCALE", "", "MODE_SAVE_SCALE", "TAG", "", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public FrontBlurNode(Context context, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        super(TAG);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        this.context = context;
        this.accessor = iPluginArgumentsAccessor;
    }

    private final fc8 buildFrontConfig() {
        CameraFrontConfig cameraFrontConfig;
        fc8 asFrontBlurInitParameter;
        q6o q6o;
        BlurParam.FrontBlurParam frontBlurParam = this.frontBlurParam;
        Bitmap.Config config = null;
        if (frontBlurParam == null || (cameraFrontConfig = frontBlurParam.getCameraFrontConfig()) == null || (asFrontBlurInitParameter = cameraFrontConfig.asFrontBlurInitParameter(getHdrTransformParameter())) == null) {
            return null;
        }
        asFrontBlurInitParameter.f4076a = 5;
        asFrontBlurInitParameter.i = Float.valueOf(asFrontBlurInitParameter.i.floatValue() / ((float) 100));
        Bitmap inputGainMapSource = getInputGainMapSource();
        if (inputGainMapSource != null) {
            config = inputGainMapSource.getConfig();
        }
        if (config == Bitmap.Config.ALPHA_8) {
            q6o = new q6o(2);
            q6o.b = getInputGainMapSource();
        } else {
            q6o = new q6o(2);
        }
        asFrontBlurInitParameter.t = q6o;
        return asFrontBlurInitParameter;
    }

    private final ProcessConfig createProcessConfig() {
        float f;
        ProcessConfig.RenderMode renderMode;
        ProcessConfig processConfig = new ProcessConfig();
        if (isPreview()) {
            f = 0.5f;
        } else {
            f = 1.0f;
        }
        processConfig.f15984a = f;
        processConfig.b = ProcessConfig.Format.BITMAP;
        if (isPreview()) {
            renderMode = ProcessConfig.RenderMode.PREVIEW;
        } else {
            renderMode = ProcessConfig.RenderMode.SAVE;
        }
        processConfig.c = renderMode;
        return processConfig;
    }

    private final hc8 createProcessParameter() {
        hc8 hc8 = new hc8();
        hc8.d = getHdrTransformParameter();
        hc8.c = ((double) getBlurStrength()) / ((double) 100);
        return hc8;
    }

    private final boolean initializeEngine() {
        Boolean bool;
        Bitmap prepareInputBitmap$default;
        boolean z;
        setCurrentClientIsPreview(isPreview());
        try {
            Result.Companion companion = Result.Companion;
            kc8 kc8 = (kc8) IPUClient.a(this.context, kc8.class);
            this.client = kc8;
            prepareInputBitmap$default = BaseNode.prepareInputBitmap$default(this, this.accessor, kc8, false, 4, null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            bool = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (prepareInputBitmap$default == null) {
            cj0.f(TAG, "Failed to prepare input bitmap", null);
            return false;
        }
        fc8 buildFrontConfig = buildFrontConfig();
        if (buildFrontConfig == null) {
            cj0.f(TAG, "Invalid front config", null);
            return false;
        }
        kc8 kc82 = this.client;
        if (kc82 == null || kc82.b(buildFrontConfig, prepareInputBitmap$default) != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            this.client = null;
            cj0.f(TAG, "Failed to initialize engine", null);
            return false;
        }
        cj0.c(TAG, "frontEngine initialized successfully");
        bool = Result.m99constructorimpl(Boolean.TRUE);
        Throwable r1 = Result.m102exceptionOrNullimpl(bool);
        if (r1 != null) {
            cj0.f(TAG, "frontEngine initialization failed", r1);
        }
        Boolean bool2 = Boolean.FALSE;
        if (Result.m105isFailureimpl(bool)) {
            bool = bool2;
        }
        return ((Boolean) bool).booleanValue();
    }

    private final boolean reinitEngineIfNeeded() {
        if (getCurrentClientIsPreview() == isPreview() && isPreview()) {
            return true;
        }
        kc8 kc8 = this.client;
        if (kc8 != null) {
            kc8.f();
        }
        this.client = null;
        return initializeEngine();
    }

    @Override // com.oplus.tbluniformeditor.plugins.portraitblur.node.INode
    public SourceType getInputType() {
        return this.inputType;
    }

    @Override // com.oplus.tbluniformeditor.plugins.portraitblur.node.BaseNode
    public boolean isIpuSupportHdr(Object obj) {
        kc8 kc8;
        if (obj instanceof kc8) {
            kc8 = (kc8) obj;
        } else {
            kc8 = null;
        }
        if (kc8 != null) {
            return kc8.e();
        }
        cj0.m(TAG, "<init> IPU is not support HDR, use old channel!", null);
        return false;
    }

    @Override // com.oplus.tbluniformeditor.plugins.portraitblur.node.BaseNode, com.oplus.tbluniformeditor.plugins.portraitblur.node.INode, com.oplus.aiunit.vision.nja
    public void recycle() {
        kc8 kc8 = this.client;
        if (kc8 != null) {
            kc8.f();
        }
        this.client = null;
        Bitmap inputSource = getInputSource();
        if (inputSource != null) {
            inputSource.recycle();
        }
        setInputSource(null);
    }

    @RequiresApi(34)
    public boolean init(INodeSource iNodeSource, BlurParam blurParam) {
        HdrTransformData hdrTransformData;
        Intrinsics.checkNotNullParameter(iNodeSource, "nodeSource");
        Intrinsics.checkNotNullParameter(blurParam, "param");
        CpuNodeSource validateNodeSource = validateNodeSource(iNodeSource);
        if (validateNodeSource == null || !prepareCommonInput(validateNodeSource, this.accessor)) {
            return false;
        }
        jt9 jt9 = null;
        BlurParam.FrontBlurParam frontBlurParam = blurParam instanceof BlurParam.FrontBlurParam ? (BlurParam.FrontBlurParam) blurParam : null;
        if (frontBlurParam == null) {
            cj0.f(TAG, "Invalid frontBlurParam parameters", null);
            return false;
        }
        this.frontBlurParam = frontBlurParam;
        Float f = (Float) this.accessor.getArg(Constant.KEY_PORTRAIT_BLUR_STRENGTH, null);
        if (f != null) {
            setBlurStrength(RangesKt.coerceIn(f.floatValue(), 0.0f, 100.0f));
            BlurParam.FrontBlurParam frontBlurParam2 = this.frontBlurParam;
            if (!(frontBlurParam2 == null || (hdrTransformData = frontBlurParam2.getHdrTransformData()) == null)) {
                jt9 = hdrTransformData.toHdrTransformProcessParams();
            }
            setHdrTransformParameter(jt9);
            if (this.client != null) {
                return true;
            }
            return initializeEngine();
        }
        cj0.f(TAG, "Invalid blurStrength parameters", null);
        return false;
    }

    public boolean process(INodeSource iNodeSource, BlurParam blurParam) {
        Intrinsics.checkNotNullParameter(iNodeSource, "nodeSource");
        Intrinsics.checkNotNullParameter(blurParam, "param");
        if (!(iNodeSource instanceof CpuNodeSource)) {
            return false;
        }
        if (!reinitEngineIfNeeded()) {
            cj0.f(TAG, "frontEngine reinitialization failed", null);
            return false;
        }
        kc8 kc8 = this.client;
        if (kc8 != null) {
            ic8 h = kc8.a(createProcessParameter(), createProcessConfig());
            Intrinsics.checkNotNullExpressionValue(h, "processImage(processParams, processConfig)");
            return handleProcessResult((CpuNodeSource) iNodeSource, h.f5443a, h.b, this.accessor);
        }
        cj0.f(TAG, "frontEngine is null", null);
        return false;
    }
}
