package com.oplus.tbluniformeditor.plugins.portraitblur.node.blur;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.RequiresApi;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.ej1;
import com.oplus.aiunit.vision.gj1;
import com.oplus.aiunit.vision.hj1;
import com.oplus.aiunit.vision.jj1;
import com.oplus.aiunit.vision.jt9;
import com.oplus.aiunit.vision.lx2;
import com.oplus.aiunit.vision.mx2;
import com.oplus.aiunit.vision.q6o;
import com.oplus.ocs.camera.ipuapi.IPUClient;
import com.oplus.ocs.camera.ipuapi.process.ProcessConfig;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.Constant;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.HdrTransformData;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.rearblur.CameraProcessConfig;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.rearblur.CameraRearConfig;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.rearblur.CameraRearData;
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

/* compiled from: RearBlurNode.kt */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 32\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00013B\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b1\u00102J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002H\u0017J\u0018\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016J\u0012\u0010\u0014\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014J\b\u0010\u0016\u001a\u00020\u0015H\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u0010-\u001a\u00020,8\u0016X\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00064"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/RearBlurNode;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/BaseNode;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/BlurParam;", "", "initializeEngine", "Lcom/oplus/aiunit/vision/ej1;", "buildRearConfig", "reinitEngineIfNeeded", "Lcom/oplus/aiunit/vision/gj1;", "createProcessParameter", "Lcom/oplus/ocs/camera/ipuapi/process/ProcessConfig;", "createProcessConfig", "isNoNeedScale", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/INodeSource;", "nodeSource", "param", "init", "process", "", "processUnit", "isIpuSupportHdr", "", "recycle", "Landroid/content/Context;", "context", "Landroid/content/Context;", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;", "accessor", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;", "Lcom/oplus/aiunit/vision/jj1;", "client", "Lcom/oplus/aiunit/vision/jj1;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/BlurParam$RearBlurParam;", "rearBlurParam", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/BlurParam$RearBlurParam;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/rearblur/CameraRearConfig;", "cameraRearConfig", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/rearblur/CameraRearConfig;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/rearblur/CameraProcessConfig;", "cameraProcessConfig", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/rearblur/CameraProcessConfig;", "", "aperture", "Ljava/lang/Float;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/SourceType;", "inputType", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/SourceType;", "getInputType", "()Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/SourceType;", "<init>", "(Landroid/content/Context;Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;)V", "Companion", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nRearBlurNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RearBlurNode.kt\ncom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/RearBlurNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,296:1\n1#2:297\n*E\n"})
/* loaded from: classes3.dex */
public final class RearBlurNode extends BaseNode<BlurParam> {
    public static final Companion Companion = new Companion(null);
    private static final int INIT_SUCCESS_CODE = 0;
    private static final float MODE_PREVIEW_NO_COMPRESSION_PHOTO_SCALE = 1.0f;
    private static final float MODE_PREVIEW_PHOTO_SCALE = 0.5f;
    private static final float MODE_SAVE_PHOTO_SCALE = 1.0f;
    private static final int PHOTO_MIN_SIDE_LENGTH = 2048;
    private static final String TAG = "RearBlurBlurNode";
    private final IPluginArgumentsAccessor accessor;
    private Float aperture;
    private CameraProcessConfig cameraProcessConfig;
    private CameraRearConfig cameraRearConfig;
    private jj1 client;
    private final Context context;
    private final SourceType inputType = SourceType.CPU;
    private BlurParam.RearBlurParam rearBlurParam;

    /* compiled from: RearBlurNode.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bXT¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/RearBlurNode$Companion;", "", "()V", "INIT_SUCCESS_CODE", "", "MODE_PREVIEW_NO_COMPRESSION_PHOTO_SCALE", "", "MODE_PREVIEW_PHOTO_SCALE", "MODE_SAVE_PHOTO_SCALE", "PHOTO_MIN_SIDE_LENGTH", "TAG", "", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public RearBlurNode(Context context, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        super(TAG);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        this.context = context;
        this.accessor = iPluginArgumentsAccessor;
    }

    private final ej1 buildRearConfig() {
        CameraRearData origin;
        CameraRearConfig cameraRearConfig;
        CameraRearData depth;
        CameraRearData cameraRearData;
        CameraRearConfig cameraRearConfig2;
        mx2 createCameraBackBlurParams;
        lx2 lx2;
        Bitmap.Config config;
        byte[] bArr;
        CameraRearConfig cameraRearConfig3;
        CameraRearConfig cameraRearConfig4 = this.cameraRearConfig;
        if (!(cameraRearConfig4 == null || (origin = cameraRearConfig4.getOrigin()) == null || (cameraRearConfig = this.cameraRearConfig) == null || (depth = cameraRearConfig.getDepth()) == null)) {
            BlurParam.RearBlurParam rearBlurParam = this.rearBlurParam;
            if (rearBlurParam == null || (cameraRearConfig3 = rearBlurParam.getCameraRearConfig()) == null) {
                cameraRearData = null;
            } else {
                cameraRearData = cameraRearConfig3.getSpotlight();
            }
            BlurParam.RearBlurParam rearBlurParam2 = this.rearBlurParam;
            if (!(rearBlurParam2 == null || (cameraRearConfig2 = rearBlurParam2.getCameraRearConfig()) == null || (createCameraBackBlurParams = cameraRearConfig2.createCameraBackBlurParams()) == null)) {
                lx2 asBackBlurInitParameter = origin.asBackBlurInitParameter();
                asBackBlurInitParameter.c = 0;
                if (!isPreview() && isIpuSupportHdr(this.client)) {
                    asBackBlurInitParameter.c = 5;
                    asBackBlurInitParameter.e = null;
                }
                if (cameraRearData == null || (lx2 = cameraRearData.asBackBlurInitParameter()) == null) {
                    lx2 = null;
                } else {
                    lx2.c = 6;
                }
                lx2 asBackBlurInitParameter2 = depth.asBackBlurInitParameter();
                asBackBlurInitParameter2.c = 6;
                if ((!isPreview() || asBackBlurInitParameter.e != null) && asBackBlurInitParameter2.e != null) {
                    if (cameraRearData != null) {
                        if (lx2 != null) {
                            bArr = lx2.e;
                        } else {
                            bArr = null;
                        }
                        if (bArr == null) {
                            cj0.f(TAG, "[init] spotlight nativeBuff is invalid, init fail", null);
                            return null;
                        }
                    }
                    ej1 ej1 = new ej1();
                    ej1.f3706a = asBackBlurInitParameter;
                    ej1.b = asBackBlurInitParameter2;
                    ej1.c = lx2;
                    ej1.e = createCameraBackBlurParams;
                    q6o q6o = new q6o(2);
                    Bitmap inputGainMapSource = getInputGainMapSource();
                    if (inputGainMapSource != null) {
                        config = inputGainMapSource.getConfig();
                    } else {
                        config = null;
                    }
                    if (config == Bitmap.Config.ALPHA_8) {
                        q6o.b = getInputGainMapSource();
                    } else {
                        cj0.m(TAG, "<init> current file is three-channel UltraHDR! no need set linearMaskImageData", null);
                    }
                    ej1.d = q6o;
                    ej1.f = getHdrTransformParameter();
                    return ej1;
                }
                cj0.f(TAG, "[init] nativeBuff is invalid, init fail", null);
                return null;
            }
        }
        return null;
    }

    private final ProcessConfig createProcessConfig() {
        ProcessConfig.RenderMode renderMode;
        ProcessConfig processConfig = new ProcessConfig();
        float f = 1.0f;
        if (isPreview() && !isNoNeedScale()) {
            f = 0.5f;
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

    private final gj1 createProcessParameter() {
        int i;
        int i2;
        int[] iArr;
        int i3;
        float f;
        int[][] iArr2;
        gj1 gj1 = new gj1();
        CameraProcessConfig cameraProcessConfig = this.cameraProcessConfig;
        if (cameraProcessConfig != null) {
            i = cameraProcessConfig.getRefocusX();
        } else {
            i = 0;
        }
        gj1.c = i;
        CameraProcessConfig cameraProcessConfig2 = this.cameraProcessConfig;
        if (cameraProcessConfig2 != null) {
            i2 = cameraProcessConfig2.getRefocusY();
        } else {
            i2 = 0;
        }
        gj1.d = i2;
        CameraProcessConfig cameraProcessConfig3 = this.cameraProcessConfig;
        if (cameraProcessConfig3 == null || (iArr = cameraProcessConfig3.getFocusRect()) == null) {
            iArr = new int[4];
        }
        gj1.f = iArr;
        CameraProcessConfig cameraProcessConfig4 = this.cameraProcessConfig;
        if (cameraProcessConfig4 == null || !cameraProcessConfig4.getFocusRectValid()) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        gj1.h = i3;
        gj1.e = (int) getBlurStrength();
        Float f2 = this.aperture;
        if (f2 != null) {
            f = f2.floatValue();
        } else {
            f = 0.0f;
        }
        gj1.i = f;
        gj1.j = !isPreview();
        CameraProcessConfig cameraProcessConfig5 = this.cameraProcessConfig;
        if (cameraProcessConfig5 == null || (iArr2 = cameraProcessConfig5.getFaceRectArray()) == null) {
            int[][] iArr3 = new int[10];
            for (int i4 = 0; i4 < 10; i4++) {
                iArr3[i4] = new int[4];
            }
            iArr2 = iArr3;
        }
        gj1.g = iArr2;
        gj1.k = getHdrTransformParameter();
        return gj1;
    }

    private final boolean initializeEngine() {
        Object obj;
        boolean z;
        Bitmap prepareInputBitmap;
        ej1 buildRearConfig;
        setCurrentClientIsPreview(isPreview());
        try {
            Result.Companion companion = Result.Companion;
            jj1 jj1 = (jj1) IPUClient.a(this.context, jj1.class);
            this.client = jj1;
            z = true;
            prepareInputBitmap = prepareInputBitmap(this.accessor, jj1, true);
            cj0.c(TAG, "prepareInputBitmap inputImage:" + prepareInputBitmap);
            buildRearConfig = buildRearConfig();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (buildRearConfig == null) {
            cj0.f(TAG, "Invalid rear config", null);
            return false;
        }
        jj1 jj12 = this.client;
        if (jj12 == null || jj12.b(buildRearConfig, prepareInputBitmap) != 0) {
            z = false;
        }
        if (!z) {
            this.client = null;
            cj0.f(TAG, "Failed to initialize engine", null);
            return false;
        }
        cj0.c(TAG, "frontEngine initialized successfully");
        obj = Result.m99constructorimpl(Boolean.TRUE);
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            cj0.f(TAG, "rearEngine initialization failed", r1);
        }
        Boolean bool = Boolean.FALSE;
        boolean r12 = Result.m105isFailureimpl(obj);
        Boolean bool2 = obj;
        if (r12) {
            bool2 = bool;
        }
        return ((Boolean) bool2).booleanValue();
    }

    private final boolean isNoNeedScale() {
        Bitmap inputSource = getInputSource();
        Intrinsics.checkNotNull(inputSource);
        if (inputSource.getHeight() < 2048) {
            Bitmap inputSource2 = getInputSource();
            Intrinsics.checkNotNull(inputSource2);
            if (inputSource2.getWidth() < 2048) {
                return true;
            }
        }
        return false;
    }

    private final boolean reinitEngineIfNeeded() {
        if (getCurrentClientIsPreview() == isPreview() && isPreview()) {
            return true;
        }
        jj1 jj1 = this.client;
        if (jj1 != null) {
            jj1.f();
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
        jj1 jj1;
        if (obj instanceof jj1) {
            jj1 = (jj1) obj;
        } else {
            jj1 = null;
        }
        if (jj1 != null) {
            return jj1.e();
        }
        cj0.m(TAG, "<init> IPU is not support HDR, use old channel!", null);
        return false;
    }

    @Override // com.oplus.tbluniformeditor.plugins.portraitblur.node.BaseNode, com.oplus.tbluniformeditor.plugins.portraitblur.node.INode, com.oplus.aiunit.vision.nja
    public void recycle() {
        jj1 jj1 = this.client;
        if (jj1 != null) {
            jj1.f();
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
        CameraProcessConfig processConfig;
        HdrTransformData hdrTransformData;
        Intrinsics.checkNotNullParameter(iNodeSource, "nodeSource");
        Intrinsics.checkNotNullParameter(blurParam, "param");
        CpuNodeSource validateNodeSource = validateNodeSource(iNodeSource);
        if (validateNodeSource == null || !prepareCommonInput(validateNodeSource, this.accessor)) {
            return false;
        }
        BlurParam.RearBlurParam rearBlurParam = blurParam instanceof BlurParam.RearBlurParam ? (BlurParam.RearBlurParam) blurParam : null;
        if (rearBlurParam == null) {
            cj0.f(TAG, "Invalid rearBlurParam parameters", null);
            return false;
        }
        this.rearBlurParam = rearBlurParam;
        CameraRearConfig cameraRearConfig = rearBlurParam.getCameraRearConfig();
        if (cameraRearConfig == null) {
            cj0.f(TAG, "Invalid camera rear config", null);
            return false;
        }
        this.cameraRearConfig = cameraRearConfig;
        Float f = (Float) this.accessor.getArg(Constant.KEY_PORTRAIT_BLUR_STRENGTH, null);
        if (f != null) {
            if (!(f.floatValue() >= 0.0f)) {
                f = null;
            }
            if (f != null) {
                setBlurStrength(f.floatValue());
                Float f2 = (Float) this.accessor.getArg("key_aperture", null);
                if (f2 == null) {
                    cj0.f(TAG, "Missing required param: aperture", null);
                    return false;
                }
                this.aperture = f2;
                jt9 hdrTransformParameter = getHdrTransformParameter();
                if (hdrTransformParameter == null) {
                    BlurParam.RearBlurParam rearBlurParam2 = this.rearBlurParam;
                    hdrTransformParameter = (rearBlurParam2 == null || (hdrTransformData = rearBlurParam2.getHdrTransformData()) == null) ? null : hdrTransformData.toHdrTransformProcessParams();
                }
                setHdrTransformParameter(hdrTransformParameter);
                CameraRearConfig cameraRearConfig2 = this.cameraRearConfig;
                if (cameraRearConfig2 == null || (processConfig = cameraRearConfig2.getProcessConfig()) == null) {
                    cj0.f(TAG, "Invalid camera process config", null);
                    return false;
                }
                this.cameraProcessConfig = processConfig;
                if (this.client != null) {
                    return true;
                }
                return initializeEngine();
            }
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
            cj0.f(TAG, "rearEngine reinitialization failed", null);
            return false;
        }
        jj1 jj1 = this.client;
        if (jj1 != null) {
            hj1 h = jj1.a(createProcessParameter(), createProcessConfig());
            Intrinsics.checkNotNullExpressionValue(h, "processImage(processParams, processConfig)");
            return handleProcessResult((CpuNodeSource) iNodeSource, h.f5101a, h.b, this.accessor);
        }
        cj0.f(TAG, "rearEngine is null", null);
        return false;
    }
}
