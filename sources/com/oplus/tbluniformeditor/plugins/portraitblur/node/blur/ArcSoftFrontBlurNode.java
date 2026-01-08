package com.oplus.tbluniformeditor.plugins.portraitblur.node.blur;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.ddo;
import com.oplus.gallery.plugins.portraitblur.file.ArcSoftFrontConfig;
import com.oplus.gallery.plugins.portraitblur.processor.FrontPortraitBlurEngine;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.Constant;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.frontblur.CameraFrontConfig;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.BaseNode;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.blur.BlurParam;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.source.CpuNodeSource;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.source.INodeSource;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.source.SourceType;
import dalvik.system.PathClassLoader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.apache.commons.io.FilenameUtils;

/* compiled from: ArcSoftFrontBlurNode.kt */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0002H\u0016J\u0010\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0012\u0010\u001c\u001a\u00020\u00152\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0014J\u0018\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0002H\u0016J\b\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020\u0015H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000fX\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006$"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/ArcSoftFrontBlurNode;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/BaseNode;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/BlurParam;", "context", "Landroid/content/Context;", "accessor", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;", "(Landroid/content/Context;Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;)V", "frontBlurParam", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/BlurParam$FrontBlurParam;", "frontPortraitBlurEngine", "Lcom/oplus/gallery/plugins/portraitblur/processor/FrontPortraitBlurEngine;", "handle", "", "inputType", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/SourceType;", "getInputType", "()Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/SourceType;", "getNativeLibDir", "", "init", "", "nodeSource", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/INodeSource;", "param", "initializeEngine", "cameraFrontConfig", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/frontblur/CameraFrontConfig;", "isIpuSupportHdr", "processUnit", "", "process", "recycle", "", "reinitEngineIfNeeded", "Companion", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nArcSoftFrontBlurNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArcSoftFrontBlurNode.kt\ncom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/ArcSoftFrontBlurNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,165:1\n1#2:166\n*E\n"})
/* loaded from: classes3.dex */
public final class ArcSoftFrontBlurNode extends BaseNode<BlurParam> {
    public static final Companion Companion = new Companion(null);
    private static final long INVALID_HANDLE = -1;
    private static final String LIB_NAME = "OPAlgoCamSinglePortrait";
    private static final float MAX_BLUR_STRENGTH = 100.0f;
    private static final float MIN_BLUR_STRENGTH = 0.0f;
    private static final String TAG = "ArcSoftFrontBlurNode";
    private final IPluginArgumentsAccessor accessor;
    private final Context context;
    private BlurParam.FrontBlurParam frontBlurParam;
    private FrontPortraitBlurEngine frontPortraitBlurEngine;
    private final SourceType inputType = SourceType.CPU;
    private long handle = -1;

    /* compiled from: ArcSoftFrontBlurNode.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/ArcSoftFrontBlurNode$Companion;", "", "()V", "INVALID_HANDLE", "", "LIB_NAME", "", "MAX_BLUR_STRENGTH", "", "MIN_BLUR_STRENGTH", "TAG", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ArcSoftFrontBlurNode(Context context, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        super(TAG);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        this.context = context;
        this.accessor = iPluginArgumentsAccessor;
    }

    private final String getNativeLibDir(Context context) {
        ClassLoader classLoader = context.getClassLoader();
        Intrinsics.checkNotNull(classLoader, "null cannot be cast to non-null type dalvik.system.PathClassLoader");
        String findLibrary = ((PathClassLoader) classLoader).findLibrary(LIB_NAME);
        cj0.f(TAG, "[getNativeLibDir] result = " + findLibrary, null);
        Intrinsics.checkNotNullExpressionValue(findLibrary, "classLoader.findLibrary(…esult = $this\")\n        }");
        return findLibrary;
    }

    private final boolean initializeEngine(CameraFrontConfig cameraFrontConfig) {
        int i;
        setCurrentClientIsPreview(isPreview());
        Bitmap inputSource = getInputSource();
        String str = null;
        if (inputSource == null) {
            cj0.f(TAG, "[initializeEngine], inputSource is null", null);
            return false;
        }
        FrontPortraitBlurEngine frontPortraitBlurEngine = new FrontPortraitBlurEngine();
        frontPortraitBlurEngine.setLogLevel(4);
        ArcSoftFrontConfig asArcFrontBlurInitParameter = cameraFrontConfig.asArcFrontBlurInitParameter();
        if (isPreview()) {
            i = 1;
        } else {
            i = 2;
        }
        asArcFrontBlurInitParameter.setMRenderMode(i);
        long init = frontPortraitBlurEngine.init(asArcFrontBlurInitParameter, inputSource, getNativeLibDir(this.context));
        this.handle = init;
        this.frontPortraitBlurEngine = frontPortraitBlurEngine;
        if (init != -1) {
            StringBuilder sb = new StringBuilder("[initializeEngine], initialize front engine success and version is ");
            FrontPortraitBlurEngine frontPortraitBlurEngine2 = this.frontPortraitBlurEngine;
            if (frontPortraitBlurEngine2 != null) {
                str = frontPortraitBlurEngine2.getVersion();
            }
            sb.append(str);
            sb.append(FilenameUtils.EXTENSION_SEPARATOR);
            cj0.k(TAG, sb.toString());
            return true;
        }
        this.frontPortraitBlurEngine = null;
        cj0.f(TAG, "[initializeEngine], initialize front engine failed!", null);
        return false;
    }

    private final boolean reinitEngineIfNeeded() {
        if (getCurrentClientIsPreview() == isPreview() && isPreview()) {
            return true;
        }
        FrontPortraitBlurEngine frontPortraitBlurEngine = this.frontPortraitBlurEngine;
        if (frontPortraitBlurEngine != null) {
            frontPortraitBlurEngine.release(this.handle);
        }
        this.handle = -1;
        this.frontPortraitBlurEngine = null;
        BlurParam.FrontBlurParam frontBlurParam = this.frontBlurParam;
        if (frontBlurParam != null) {
            return initializeEngine(frontBlurParam.getCameraFrontConfig());
        }
        return false;
    }

    @Override // com.oplus.tbluniformeditor.plugins.portraitblur.node.INode
    public SourceType getInputType() {
        return this.inputType;
    }

    @Override // com.oplus.tbluniformeditor.plugins.portraitblur.node.BaseNode
    public boolean isIpuSupportHdr(Object obj) {
        return false;
    }

    @Override // com.oplus.tbluniformeditor.plugins.portraitblur.node.BaseNode, com.oplus.tbluniformeditor.plugins.portraitblur.node.INode, com.oplus.aiunit.vision.nja
    public void recycle() {
        FrontPortraitBlurEngine frontPortraitBlurEngine = this.frontPortraitBlurEngine;
        if (frontPortraitBlurEngine != null) {
            frontPortraitBlurEngine.release(this.handle);
        }
        this.handle = -1;
        this.frontPortraitBlurEngine = null;
    }

    public boolean init(INodeSource iNodeSource, BlurParam blurParam) {
        Intrinsics.checkNotNullParameter(iNodeSource, "nodeSource");
        Intrinsics.checkNotNullParameter(blurParam, "param");
        CpuNodeSource validateNodeSource = validateNodeSource(iNodeSource);
        if (validateNodeSource == null || !prepareCommonInput(validateNodeSource, this.accessor)) {
            return false;
        }
        BlurParam.FrontBlurParam frontBlurParam = blurParam instanceof BlurParam.FrontBlurParam ? (BlurParam.FrontBlurParam) blurParam : null;
        if (frontBlurParam == null) {
            cj0.f(TAG, "[init], Invalid frontBlurParam parameters", null);
            return false;
        }
        this.frontBlurParam = frontBlurParam;
        Float f = (Float) this.accessor.getArg(Constant.KEY_PORTRAIT_BLUR_STRENGTH, null);
        if (f != null) {
            setBlurStrength(RangesKt.coerceIn(f.floatValue(), 0.0f, 100.0f));
            if (this.frontPortraitBlurEngine != null) {
                return true;
            }
            BlurParam.FrontBlurParam frontBlurParam2 = this.frontBlurParam;
            if (frontBlurParam2 != null) {
                return initializeEngine(frontBlurParam2.getCameraFrontConfig());
            }
            return false;
        }
        cj0.f(TAG, "[init], Invalid blurStrength parameters", null);
        return false;
    }

    public boolean process(INodeSource iNodeSource, BlurParam blurParam) {
        Intrinsics.checkNotNullParameter(iNodeSource, "nodeSource");
        Intrinsics.checkNotNullParameter(blurParam, "param");
        boolean z = false;
        if (!(iNodeSource instanceof CpuNodeSource)) {
            return false;
        }
        if (!reinitEngineIfNeeded()) {
            cj0.f(TAG, "[process], frontEngine reinitEngineIfNeeded failed", null);
            return false;
        } else if (this.frontPortraitBlurEngine == null) {
            cj0.f(TAG, "[process], frontPortraitBlurEngine is null", null);
            return false;
        } else {
            Bitmap inputSource = getInputSource();
            if (inputSource == null) {
                cj0.f(TAG, "[process], inputSource is null", null);
                return false;
            }
            Bitmap allocate = this.accessor.allocate(isPreview() ? inputSource.getWidth() / 2 : inputSource.getWidth(), isPreview() ? inputSource.getHeight() / 2 : inputSource.getHeight(), inputSource.getConfig());
            long currentTimeMillis = System.currentTimeMillis();
            FrontPortraitBlurEngine frontPortraitBlurEngine = this.frontPortraitBlurEngine;
            if (frontPortraitBlurEngine != null) {
                Intrinsics.checkNotNullExpressionValue(allocate, "outputBitmap");
                z = frontPortraitBlurEngine.processImage(this.handle, ((double) getBlurStrength()) / ((double) 100), allocate);
            }
            StringBuilder a2 = ddo.a("[process], processState = ", z, " , blurStrength = ");
            a2.append(getBlurStrength());
            a2.append(" , isPreview = ");
            a2.append(isPreview());
            a2.append(" cost time = ");
            a2.append(System.currentTimeMillis() - currentTimeMillis);
            cj0.c(TAG, a2.toString());
            if (z) {
                CpuNodeSource cpuNodeSource = (CpuNodeSource) iNodeSource;
                cpuNodeSource.recycle();
                Intrinsics.checkNotNullExpressionValue(allocate, "outputBitmap");
                cpuNodeSource.setBitmap(allocate);
            }
            return z;
        }
    }
}
