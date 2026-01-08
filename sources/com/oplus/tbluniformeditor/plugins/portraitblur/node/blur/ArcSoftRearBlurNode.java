package com.oplus.tbluniformeditor.plugins.portraitblur.node.blur;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.arc.app.focusshot.ArcBuff;
import com.arc.app.focusshot.ArcCameraParam;
import com.arc.app.focusshot.ArcEngine;
import com.arc.app.focusshot.ArcParam;
import com.gallery.nativememoryjni.GalleryNativeMemory;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.pgi;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.Constant;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.rearblur.CameraProcessConfig;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.rearblur.CameraRearConfig;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.rearblur.CameraRearData;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.BaseNode;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.blur.BlurParam;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.source.CpuNodeSource;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.source.INodeSource;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.source.SourceType;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ArcSoftRearBlurNode.kt */
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000e\u0018\u0000 @2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001@B\u0017\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b>\u0010?J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0016\u0010\u0013\u001a\u00020\f*\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0002J\u0012\u0010\u0016\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014J\u0018\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0002H\u0016J\u0018\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0002H\u0016J\b\u0010\u001d\u001a\u00020\u001cH\u0016R\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010%\u001a\u00020$8\u0016X\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010/R\u0018\u00101\u001a\u0004\u0018\u0001008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R#\u0010\u000b\u001a\n 6*\u0004\u0018\u00010\n0\n8BX\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0018\u0010;\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010=\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010<¨\u0006A"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/ArcSoftRearBlurNode;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/BaseNode;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/BlurParam;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/rearblur/CameraRearConfig;", "cameraRearConfig", "", "initializeEngine", "reinitEngineIfNeeded", "", "byteArray", "Lcom/gallery/nativememoryjni/GalleryNativeMemory;", "nativeMemory", "Lcom/arc/app/focusshot/ArcBuff;", "arcBuff", "Ljava/nio/ByteBuffer;", "allocateBuffer", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/rearblur/CameraRearData;", "", "type", "asArcBuff", "", "processUnit", "isIpuSupportHdr", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/INodeSource;", "nodeSource", "param", "init", "process", "", "recycle", "Landroid/content/Context;", "context", "Landroid/content/Context;", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;", "accessor", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/SourceType;", "inputType", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/SourceType;", "getInputType", "()Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/SourceType;", "Lcom/oplus/aiunit/vision/pgi;", "rearPortraitBlurEngine", "Lcom/oplus/aiunit/vision/pgi;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/BlurParam$RearBlurParam;", "rearBlurParam", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/BlurParam$RearBlurParam;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/rearblur/CameraRearConfig;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/rearblur/CameraProcessConfig;", "cameraProcessConfig", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/rearblur/CameraProcessConfig;", "", "aperture", "Ljava/lang/Float;", "kotlin.jvm.PlatformType", "nativeMemory$delegate", "Lkotlin/Lazy;", "getNativeMemory", "()Lcom/gallery/nativememoryjni/GalleryNativeMemory;", "depthBuffer", "Ljava/nio/ByteBuffer;", "spotlightBuffer", "<init>", "(Landroid/content/Context;Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;)V", "Companion", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nArcSoftRearBlurNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArcSoftRearBlurNode.kt\ncom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/ArcSoftRearBlurNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,312:1\n1#2:313\n*E\n"})
/* loaded from: classes3.dex */
public final class ArcSoftRearBlurNode extends BaseNode<BlurParam> {
    public static final int ARC_BUFF_TYPE_DEPTH = 1;
    public static final int ARC_BUFF_TYPE_SPOTLIGHT = 2;
    private static final int CAMERA_MASTER_TELE = 1;
    private static final int CAMERA_MASTER_WIDE = 0;
    public static final Companion Companion = new Companion(null);
    public static final float FACTOR_YUV_MEMORY_ALLOCATION = 1.5f;
    private static final int INIT_SUCCESS_CODE = 0;
    public static final int PROCESS_MODE_PREVIEW = 1;
    public static final int PROCESS_MODE_SAVE = 0;
    private static final String TAG = "ArcSoftRearBlurNode";
    private final IPluginArgumentsAccessor accessor;
    private Float aperture;
    private CameraProcessConfig cameraProcessConfig;
    private CameraRearConfig cameraRearConfig;
    private final Context context;
    private ByteBuffer depthBuffer;
    private final SourceType inputType = SourceType.CPU;
    private final Lazy nativeMemory$delegate = LazyKt.lazy(ArcSoftRearBlurNode$nativeMemory$2.INSTANCE);
    private BlurParam.RearBlurParam rearBlurParam;
    private pgi rearPortraitBlurEngine;
    private ByteBuffer spotlightBuffer;

    /* compiled from: ArcSoftRearBlurNode.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tXT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eXT¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/ArcSoftRearBlurNode$Companion;", "", "()V", "ARC_BUFF_TYPE_DEPTH", "", "ARC_BUFF_TYPE_SPOTLIGHT", "CAMERA_MASTER_TELE", "CAMERA_MASTER_WIDE", "FACTOR_YUV_MEMORY_ALLOCATION", "", "INIT_SUCCESS_CODE", "PROCESS_MODE_PREVIEW", "PROCESS_MODE_SAVE", "TAG", "", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ArcSoftRearBlurNode(Context context, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        super(TAG);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        this.context = context;
        this.accessor = iPluginArgumentsAccessor;
    }

    private final ByteBuffer allocateBuffer(byte[] bArr, GalleryNativeMemory galleryNativeMemory, ArcBuff arcBuff) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(bArr.length);
        allocateDirect.order(ByteOrder.nativeOrder());
        allocateDirect.put(bArr);
        arcBuff.nativeBuff = galleryNativeMemory.getDirectBufferAddress(allocateDirect);
        arcBuff.nativeBuffSize = bArr.length;
        Intrinsics.checkNotNullExpressionValue(allocateDirect, "allocateDirect(byteArray… byteArray.size\n        }");
        return allocateDirect;
    }

    private final ArcBuff asArcBuff(CameraRearData cameraRearData, int i) {
        ArcBuff arcBuff = new ArcBuff();
        arcBuff.width = cameraRearData.getWidth();
        arcBuff.height = cameraRearData.getHeight();
        arcBuff.format = cameraRearData.getFormat();
        GalleryNativeMemory galleryNativeMemory = GalleryNativeMemory.f1369a;
        Bitmap bitmap = cameraRearData.getBitmap();
        if (bitmap != null) {
            arcBuff.nativeBuff = galleryNativeMemory.rgba2Yuv(bitmap);
            arcBuff.nativeBuffSize = (int) (((float) (cameraRearData.getHeight() * cameraRearData.getWidth())) * 1.5f);
        } else {
            byte[] data = cameraRearData.getData();
            if (data != null) {
                if (!cameraRearData.isYuvData()) {
                    arcBuff.nativeBuff = galleryNativeMemory.rgba2Yuv(BitmapFactory.decodeByteArray(data, 0, data.length));
                    arcBuff.nativeBuffSize = (int) (((float) (cameraRearData.getHeight() * cameraRearData.getWidth())) * 1.5f);
                } else if (i == 1) {
                    Intrinsics.checkNotNullExpressionValue(galleryNativeMemory, "nativeMemory");
                    this.depthBuffer = allocateBuffer(data, galleryNativeMemory, arcBuff);
                } else if (i == 2) {
                    Intrinsics.checkNotNullExpressionValue(galleryNativeMemory, "nativeMemory");
                    this.spotlightBuffer = allocateBuffer(data, galleryNativeMemory, arcBuff);
                }
            }
        }
        return arcBuff;
    }

    public static /* synthetic */ ArcBuff asArcBuff$default(ArcSoftRearBlurNode arcSoftRearBlurNode, CameraRearData cameraRearData, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return arcSoftRearBlurNode.asArcBuff(cameraRearData, i);
    }

    private final GalleryNativeMemory getNativeMemory() {
        return (GalleryNativeMemory) this.nativeMemory$delegate.getValue();
    }

    private final boolean initializeEngine(CameraRearConfig cameraRearConfig) {
        Boolean bool;
        CameraRearData depth;
        int i;
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        ArcBuff arcBuff;
        Integer num;
        int i6;
        try {
            Result.Companion companion = Result.Companion;
            setCurrentClientIsPreview(isPreview());
            this.rearPortraitBlurEngine = new pgi();
            CameraRearData origin = cameraRearConfig.getOrigin();
            boolean z = false;
            if (!(origin == null || (depth = cameraRearConfig.getDepth()) == null)) {
                CameraRearData spotlight = cameraRearConfig.getSpotlight();
                float version = cameraRearConfig.getVersion();
                ArcCameraParam arcCameraParam = new ArcCameraParam();
                if (Intrinsics.areEqual(cameraRearConfig.isTeleMaster(), Boolean.TRUE)) {
                    i = 1;
                } else {
                    i = 0;
                }
                arcCameraParam.camera_id = i;
                Integer minEV = cameraRearConfig.getMinEV();
                if (minEV != null) {
                    i2 = minEV.intValue();
                } else {
                    i2 = 0;
                }
                arcCameraParam.ev_min = i2;
                Integer refIndexEv = cameraRearConfig.getRefIndexEv();
                if (refIndexEv != null) {
                    i3 = refIndexEv.intValue();
                } else {
                    i3 = 0;
                }
                arcCameraParam.ev_ref = i3;
                Float fNumber = cameraRearConfig.getFNumber();
                if (fNumber != null) {
                    f = fNumber.floatValue();
                } else {
                    f = 0.0f;
                }
                arcCameraParam.f_aperture = f;
                Integer distance = cameraRearConfig.getDistance();
                if (distance != null) {
                    i4 = distance.intValue();
                } else {
                    i4 = 0;
                }
                arcCameraParam.object_distance = i4;
                Integer sceneMode = cameraRearConfig.getSceneMode();
                if (sceneMode != null) {
                    i5 = sceneMode.intValue();
                } else {
                    i5 = 0;
                }
                arcCameraParam.scene_mode = i5;
                cj0.c(TAG, "[initializeEngine], rear photo version = " + version);
                ArcBuff asArcBuff$default = asArcBuff$default(this, origin, 0, 1, null);
                asArcBuff$default.format = 1;
                if (spotlight == null || (arcBuff = asArcBuff(spotlight, 2)) == null) {
                    arcBuff = null;
                } else {
                    arcBuff.format = 3;
                }
                ArcBuff asArcBuff = asArcBuff(depth, 1);
                asArcBuff.format = 3;
                long j = (long) -1;
                if (!(Intrinsics.compare(asArcBuff$default.nativeBuff, j) == 0 || Intrinsics.compare(asArcBuff.nativeBuff, j) == 0)) {
                    if (arcBuff == null || Intrinsics.compare(arcBuff.nativeBuff, j) != 0) {
                        pgi pgi = this.rearPortraitBlurEngine;
                        if (pgi != null) {
                            Lazy lazy = pgi.f8499a;
                            Intrinsics.checkNotNullParameter(asArcBuff$default, "inputImage");
                            Intrinsics.checkNotNullParameter(asArcBuff, "depthImage");
                            if (arcBuff == null) {
                                i6 = ((ArcEngine) lazy.getValue()).init(asArcBuff$default, asArcBuff, arcCameraParam);
                            } else {
                                i6 = ((ArcEngine) lazy.getValue()).init(asArcBuff$default, asArcBuff, arcBuff, arcCameraParam);
                            }
                            num = Integer.valueOf(i6);
                        } else {
                            num = null;
                        }
                        getNativeMemory().free(asArcBuff$default.nativeBuff);
                        cj0.c(TAG, "[initializeEngine], rear engine result = " + num);
                        if (num != null && num.intValue() == 0) {
                            z = true;
                        }
                        this.rearPortraitBlurEngine = null;
                    } else {
                        cj0.f(TAG, "[initializeEngine], spotlight nativeBuff is invalid, init fail", null);
                        this.rearPortraitBlurEngine = null;
                    }
                }
                cj0.f(TAG, "[initializeEngine], nativeBuff is invalid, init fail", null);
                this.rearPortraitBlurEngine = null;
            }
            bool = Result.m99constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            bool = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(bool);
        if (r1 != null) {
            cj0.f(TAG, "[initializeEngine], rear engine init fail , msg " + r1.getMessage(), null);
            this.rearPortraitBlurEngine = null;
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
        pgi pgi = this.rearPortraitBlurEngine;
        if (pgi != null) {
            ((ArcEngine) pgi.f8499a.getValue()).release();
        }
        this.rearPortraitBlurEngine = null;
        BlurParam.RearBlurParam rearBlurParam = this.rearBlurParam;
        if (rearBlurParam != null) {
            return initializeEngine(rearBlurParam.getCameraRearConfig());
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
        pgi pgi = this.rearPortraitBlurEngine;
        if (pgi != null) {
            ((ArcEngine) pgi.f8499a.getValue()).release();
        }
        this.rearPortraitBlurEngine = null;
        ByteBuffer byteBuffer = this.depthBuffer;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        this.depthBuffer = null;
        ByteBuffer byteBuffer2 = this.spotlightBuffer;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.spotlightBuffer = null;
    }

    public boolean init(INodeSource iNodeSource, BlurParam blurParam) {
        CameraProcessConfig processConfig;
        Intrinsics.checkNotNullParameter(iNodeSource, "nodeSource");
        Intrinsics.checkNotNullParameter(blurParam, "param");
        CpuNodeSource validateNodeSource = validateNodeSource(iNodeSource);
        if (validateNodeSource == null || !prepareCommonInput(validateNodeSource, this.accessor)) {
            return false;
        }
        BlurParam.RearBlurParam rearBlurParam = blurParam instanceof BlurParam.RearBlurParam ? (BlurParam.RearBlurParam) blurParam : null;
        if (rearBlurParam == null) {
            cj0.f(TAG, "[init], Invalid rearBlurParam parameters", null);
            return false;
        }
        this.rearBlurParam = rearBlurParam;
        CameraRearConfig cameraRearConfig = rearBlurParam.getCameraRearConfig();
        if (cameraRearConfig == null) {
            cj0.f(TAG, "[init], Invalid camera rear config", null);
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
                    cj0.f(TAG, "[init], Missing required param: aperture", null);
                    return false;
                }
                this.aperture = f2;
                CameraRearConfig cameraRearConfig2 = this.cameraRearConfig;
                if (cameraRearConfig2 == null || (processConfig = cameraRearConfig2.getProcessConfig()) == null) {
                    cj0.f(TAG, "[init], Invalid camera process config", null);
                    return false;
                }
                this.cameraProcessConfig = processConfig;
                if (this.rearPortraitBlurEngine != null) {
                    return true;
                }
                BlurParam.RearBlurParam rearBlurParam2 = this.rearBlurParam;
                if (rearBlurParam2 != null) {
                    return initializeEngine(rearBlurParam2.getCameraRearConfig());
                }
                return false;
            }
        }
        cj0.f(TAG, "[init], Invalid blurStrength parameters", null);
        return false;
    }

    public boolean process(INodeSource iNodeSource, BlurParam blurParam) {
        int[] iArr;
        Integer num;
        int i;
        Intrinsics.checkNotNullParameter(iNodeSource, "nodeSource");
        Intrinsics.checkNotNullParameter(blurParam, "param");
        if (!(iNodeSource instanceof CpuNodeSource)) {
            return false;
        }
        if (!reinitEngineIfNeeded()) {
            cj0.f(TAG, "[process], RearBlur reinitialization failed", null);
            return false;
        } else if (this.rearPortraitBlurEngine == null) {
            cj0.f(TAG, "[process], rearPortraitBlurEngine is null", null);
            return false;
        } else {
            CameraProcessConfig cameraProcessConfig = this.cameraProcessConfig;
            if (cameraProcessConfig == null) {
                cj0.f(TAG, "[process], cameraProcessConfig is null", null);
                return false;
            }
            Float f = this.aperture;
            if (f != null) {
                float floatValue = f.floatValue();
                ArcBuff arcBuff = new ArcBuff();
                ArcParam arcParam = new ArcParam();
                arcParam.refocus_x = isPreview() ? cameraProcessConfig.getRefocusX() / 2 : cameraProcessConfig.getRefocusX();
                arcParam.refocus_y = isPreview() ? cameraProcessConfig.getRefocusY() / 2 : cameraProcessConfig.getRefocusY();
                if (isPreview()) {
                    iArr = new int[4];
                    int[] focusRect = cameraProcessConfig.getFocusRect();
                    int length = focusRect.length;
                    for (int i2 = 0; i2 < length; i2++) {
                        iArr[i2] = focusRect[i2] / 2;
                    }
                } else {
                    iArr = cameraProcessConfig.getFocusRect();
                }
                arcParam.focus_rect = iArr;
                arcParam.focus_rect_valid = cameraProcessConfig.getFocusRectValid() ? 1 : 0;
                arcParam.blur_strength = (int) getBlurStrength();
                arcParam.f_aperture = floatValue;
                arcParam.input_size_mode = isPreview() ? 1 : 0;
                long currentTimeMillis = System.currentTimeMillis();
                pgi pgi = this.rearPortraitBlurEngine;
                if (pgi != null) {
                    Intrinsics.checkNotNullParameter(arcParam, "param");
                    Intrinsics.checkNotNullParameter(arcBuff, "outImage");
                    num = Integer.valueOf(((ArcEngine) pgi.f8499a.getValue()).process(arcParam, arcBuff));
                } else {
                    num = null;
                }
                cj0.c(TAG, "[process], image result = " + num + ", blurStrength = " + getBlurStrength() + ", isPreview = " + isPreview() + ", cost time = " + (System.currentTimeMillis() - currentTimeMillis));
                if (num != null && num.intValue() == 0) {
                    int i3 = arcBuff.width;
                    if (i3 <= 0 || (i = arcBuff.height) <= 0) {
                        cj0.f(TAG, "[process], image failed, outputBuff size illegal", null);
                        return false;
                    }
                    Bitmap allocate = this.accessor.allocate(i3, i, Bitmap.Config.ARGB_8888);
                    boolean yuv2Rgba = getNativeMemory().yuv2Rgba(arcBuff.nativeBuff, allocate);
                    long currentTimeMillis2 = System.currentTimeMillis();
                    cj0.c(TAG, "[process], convert rgba cost time = " + (System.currentTimeMillis() - currentTimeMillis2));
                    if (!yuv2Rgba) {
                        cj0.f(TAG, "[process], convert rgba failed", null);
                        return false;
                    }
                    CpuNodeSource cpuNodeSource = (CpuNodeSource) iNodeSource;
                    cpuNodeSource.recycle();
                    Intrinsics.checkNotNullExpressionValue(allocate, "outBitmap");
                    cpuNodeSource.setBitmap(allocate);
                    return true;
                }
                cj0.f(TAG, "[process], image failed.", null);
                return false;
            }
            cj0.f(TAG, "[process], Missing required param: aperture", null);
            return false;
        }
    }
}
