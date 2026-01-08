package com.oplus.tbluniformeditor.plugins.portraitblur.node;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.RectF;
import com.heytap.httpdns.serverHost.ServerHostInfo;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.ghc;
import com.oplus.aiunit.vision.iyl;
import com.oplus.aiunit.vision.r35;
import com.oplus.tbluniformeditor.common.opengl2.texture.TexConfig;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.FileMetadataType;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.PluginContext;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.Constant;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.CropRegion;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.HdrTransformData;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.SourceInfo;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.frontblur.CameraFrontConfig;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.rearblur.CameraRearConfig;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.blur.BlurNode;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.blur.BlurParam;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.source.CpuNodeSource;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.source.GpuNodeSource;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.transform.TransformNode;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.transform.TransformParam;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.warp.WarpNode;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.warp.WarpParam;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PortraitBlurHelper.kt */
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b2\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J9\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0002\u0010\u0016JM\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u000e\u001a\u00020\u000f2\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0002\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010 \u001a\u00020!2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J.\u0010\"\u001a\u001a\u0012\u0014\u0012\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030%\u0012\u0004\u0012\u00020\u00010$\u0018\u00010#2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020'J\u0010\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0018\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010-\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000fJ\u001a\u0010.\u001a\u00020+2\b\u0010/\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J-\u00100\u001a\u00020+2\u000e\u00101\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\u0006H\u0002¢\u0006\u0002\u00103J\u001a\u00104\u001a\u00020+2\b\u00105\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\"\u00106\u001a\u00020+2\b\u00107\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\u0006H\u0002J-\u00108\u001a\u00020+2\u000e\u00109\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\u0006H\u0002¢\u0006\u0002\u0010:J5\u0010;\u001a\u00020+2\u000e\u0010<\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u0006H\u0002¢\u0006\u0002\u0010>J\"\u0010?\u001a\u00020+2\b\u0010@\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\u0006H\u0002J\u0018\u0010A\u001a\u00020+2\u0006\u0010B\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0018\u0010C\u001a\u00020+2\u0006\u0010D\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J%\u0010E\u001a\u00020+2\u000e\u0010F\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\u000fH\u0002¢\u0006\u0002\u0010GJ%\u0010H\u001a\u00020+2\u000e\u0010I\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\u000fH\u0002¢\u0006\u0002\u0010GJ%\u0010J\u001a\u00020+2\u000e\u0010K\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\u000fH\u0002¢\u0006\u0002\u0010GJ\u000e\u0010L\u001a\u00020+2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010M\u001a\u00020+2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J-\u0010N\u001a\u00020+2\u000e\u0010O\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010P\u001a\u00020\u0006H\u0002¢\u0006\u0002\u00103J\"\u0010Q\u001a\u00020+2\b\u0010R\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\u0006H\u0002J\"\u0010S\u001a\u00020+2\b\u0010T\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010P\u001a\u00020\u0006H\u0002J\"\u0010U\u001a\u00020+2\b\u0010V\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\u0006H\u0002J \u0010W\u001a\u00020+2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010X\u001a\u00020)2\u0006\u0010Y\u001a\u00020+H\u0002J \u0010Z\u001a\u00020+2\u0006\u0010[\u001a\u00020\u00062\u0006\u0010\\\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0018\u0010]\u001a\u00020^2\u0006\u0010_\u001a\u00020^2\u0006\u0010]\u001a\u00020^H\u0002J\u0010\u0010`\u001a\u00020\u00062\u0006\u0010a\u001a\u00020\u0006H\u0002J\u000e\u0010b\u001a\u00020+2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010c\u001a\u00020+2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010d\u001a\u00020\u00042\u0006\u0010e\u001a\u00020\u0006H\u0002J,\u0010f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060$2\u0006\u0010g\u001a\u00020\u00062\u0006\u0010h\u001a\u00020\u00062\u0006\u0010i\u001a\u00020\u0006H\u0002J\u001e\u0010j\u001a\u00020k2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010l\u001a\u00020\u00042\u0006\u0010m\u001a\u00020+J(\u0010n\u001a\u00020+2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010l\u001a\u00020\u00042\u0006\u0010m\u001a\u00020+2\b\u0010o\u001a\u0004\u0018\u00010\u001fJ\u0016\u0010p\u001a\u00020k2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010e\u001a\u00020\u0006J\u0010\u0010q\u001a\u00020r2\u0006\u0010s\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006t"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/PortraitBlurHelper;", "", "()V", "DATABASE_KEY_PREVIEW_PHOTO_MAX_LENGTH", "", "DEFAULT_ROTATION", "", "KEY_IS_OUTPUT_10BIT_IMAGE", "ROAD_COUNT", "ROAD_MAP_COUNT_HDR", "ROAD_MAP_COUNT_SDR", "TAG", "buildBlurParams", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/BlurParam;", "accessor", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;", "buildInputSource", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/CpuNodeSource;", "inSrcMap", "", "primaryIndex", "gainIndex", "(Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;[Ljava/lang/Object;ILjava/lang/Integer;)Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/CpuNodeSource;", "buildOutputSource", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/GpuNodeSource;", "outSrcMap", "outSrcMapWidth", "", "outSrcMapHeight", "(Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;[Ljava/lang/Object;[I[IILjava/lang/Integer;)Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/GpuNodeSource;", "buildTransformParams", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/transform/TransformParam;", "buildWarpParams", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/warp/WarpParam;", "checkAndGetNodes", "", "Lkotlin/Pair;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/INode;", "context", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/PluginContext;", "checkAndGetSourceFromPipeline", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/SourceInfo;", "checkCommandError", "", "command", "checkDynamicRangeScheme", "checkInputSourceMapCntError", "inputSourceMapCnt", "checkInputSourceMapError", "inputSourceMap", "mapCnt", "([Ljava/lang/Object;Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;I)Z", "checkInputSourceMapFormatError", "frameFormat", "checkInputSourceMapHeightError", "inputSourceMapHeight", "checkInputSourceMapIndexError", "inputSourceMapIndex", "([[ILcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;I)Z", "checkInputSourceMapPackageError", "inputSourceMapPackage", "inputPrimaryIndex", "([Ljava/lang/String;Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;II)Z", "checkInputSourceMapWidthError", "inputSourceMapWidth", "checkInputSourceRoadCntError", "inputSourceRoadCnt", "checkInputSourceRoadDynamicRangeEditSchemeError", "editScheme", "checkInputSourceRoadDynamicRangeError", "dynamicRange", "([Ljava/lang/String;Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;)Z", "checkInputSourceRoadDynamicRangeSchemeArgsError", "dynamicRangeSchemeArgs", "checkInputSourceRoadDynamicRangeSchemeError", "dynamicRangeScheme", "checkIsIndependent", "checkIsInputHDR", "checkOutputSourceMapError", "outputSourceMap", "outputSourceMapCnt", "checkOutputSourceMapHeightError", "outputSourceMapHeight", "checkOutputSourceMapIndexError", "outputSourceMapIndex", "checkOutputSourceMapWidthError", "outputSourceMapWidth", "checkSourceError", "sourceInfo", "isHDR", "checkSourceSizeError", "inputWidth", "inputHeight", "cropRect", "Landroid/graphics/Rect;", "originalRect", "getAlignedStrideUpToMultipleOf4", "size", "getArgFromPipelineDuringGetInputInfo", "getArgFromPipelineDuringGetOutputInfo", "getErrorMessage", "code", "resizeImage", "originalWidth", "originalHeight", "maxLength", "setArgToPipelineDuringGetInputInfo", "", ServerHostInfo.COLUMN_SCHEMA, "isIndependent", "setArgToPipelineDuringGetOutputInfo", "transformParam", "setResultInfo", "toTexConfig", "Lcom/oplus/tbluniformeditor/common/opengl2/texture/TexConfig;", "format", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPortraitBlurHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PortraitBlurHelper.kt\ncom/oplus/tbluniformeditor/plugins/portraitblur/node/PortraitBlurHelper\n+ 2 Rect.kt\nandroidx/core/graphics/RectKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1115:1\n344#2,3:1116\n1#3:1119\n*S KotlinDebug\n*F\n+ 1 PortraitBlurHelper.kt\ncom/oplus/tbluniformeditor/plugins/portraitblur/node/PortraitBlurHelper\n*L\n393#1:1116,3\n*E\n"})
/* loaded from: classes3.dex */
public final class PortraitBlurHelper {
    private static final String DATABASE_KEY_PREVIEW_PHOTO_MAX_LENGTH = "preview_photo_max_length";
    private static final int DEFAULT_ROTATION = 0;
    public static final PortraitBlurHelper INSTANCE = new PortraitBlurHelper();
    private static final String KEY_IS_OUTPUT_10BIT_IMAGE = "isOutput10BitImage";
    private static final int ROAD_COUNT = 1;
    private static final int ROAD_MAP_COUNT_HDR = 2;
    private static final int ROAD_MAP_COUNT_SDR = 1;
    public static final String TAG = "PortraitBlurHelper";

    private PortraitBlurHelper() {
    }

    private final BlurParam buildBlurParams(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Integer num;
        int i;
        CameraRearConfig cameraRearConfig;
        Integer num2;
        Integer num3;
        Integer num4;
        Integer num5;
        int i2;
        CameraFrontConfig cameraFrontConfig;
        HdrTransformData hdrTransformData;
        Map<String, Object> meta = iPluginArgumentsAccessor.getMeta(Constant.ULTRA_TRANSFORM_DATA_INFO_KEY);
        Integer num6 = null;
        try {
            Result.Companion companion = Result.Companion;
            if (meta != null) {
                hdrTransformData = (HdrTransformData) r35.a(HdrTransformData.class, meta);
            } else {
                hdrTransformData = null;
            }
            obj = Result.m99constructorimpl(hdrTransformData);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m102exceptionOrNullimpl(obj) != null) {
            cj0.f(TAG, "[buildBlurParams] Failed to parse HdrTransformData", null);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        HdrTransformData hdrTransformData2 = (HdrTransformData) obj;
        try {
            Map<String, Object> metadata = iPluginArgumentsAccessor.getMetadata(Constant.KEY_PORTRAIT_BLUR_CAMERA_FRONT_CONFIG, FileMetadataType.EXTENDED);
            if (metadata != null) {
                cameraFrontConfig = (CameraFrontConfig) r35.a(CameraFrontConfig.class, metadata);
            } else {
                cameraFrontConfig = null;
            }
            obj2 = Result.m99constructorimpl(cameraFrontConfig);
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            obj2 = Result.m99constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m102exceptionOrNullimpl(obj2) != null) {
            cj0.f(TAG, "[buildBlurParams] Failed to parse CameraFrontConfig", null);
        }
        if (Result.m105isFailureimpl(obj2)) {
            obj2 = null;
        }
        CameraFrontConfig cameraFrontConfig2 = (CameraFrontConfig) obj2;
        byte[] metadataBytes = iPluginArgumentsAccessor.getMetadataBytes(Constant.KEY_PORTRAIT_BLUR_CAMERA_SRC_IMAGE, FileMetadataType.EXTENDED);
        if (metadataBytes == null) {
            return null;
        }
        boolean z = false;
        try {
            obj3 = Result.m99constructorimpl(BitmapFactory.decodeByteArray(metadataBytes, 0, metadataBytes.length));
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.Companion;
            obj3 = Result.m99constructorimpl(ResultKt.createFailure(th3));
        }
        if (Result.m102exceptionOrNullimpl(obj3) != null) {
            cj0.f(TAG, "[buildBlurParams] Failed to decode origin image", null);
        }
        if (Result.m105isFailureimpl(obj3)) {
            obj3 = null;
        }
        Bitmap bitmap = (Bitmap) obj3;
        if (bitmap == null) {
            return null;
        }
        if (cameraFrontConfig2 != null) {
            FileMetadataType fileMetadataType = FileMetadataType.EXTENDED;
            byte[] metadataBytes2 = iPluginArgumentsAccessor.getMetadataBytes(Constant.KEY_PORTRAIT_BLUR_CAMERA_FRONT_DEPTH, fileMetadataType);
            byte[] metadataBytes3 = iPluginArgumentsAccessor.getMetadataBytes(Constant.KEY_PORTRAIT_BLUR_CAMERA_FRONT_SEGMENT, fileMetadataType);
            byte[] metadataBytes4 = iPluginArgumentsAccessor.getMetadataBytes(Constant.KEY_PORTRAIT_BLUR_CAMERA_FRONT_HAIR_MASK, fileMetadataType);
            byte[] metadataBytes5 = iPluginArgumentsAccessor.getMetadataBytes(Constant.KEY_PORTRAIT_BLUR_CAMERA_FRONT_NEGEV, fileMetadataType);
            byte[] metadataBytes6 = iPluginArgumentsAccessor.getMetadataBytes(Constant.KEY_PORTRAIT_BLUR_CAMERA_FRONT_MATTER_INFO, fileMetadataType);
            StringBuilder sb = new StringBuilder("[buildBlurParams] CameraFrontConfig loaded: depth=");
            if (metadataBytes2 != null) {
                num2 = Integer.valueOf(metadataBytes2.length);
            } else {
                num2 = null;
            }
            sb.append(num2);
            sb.append(", segment=");
            if (metadataBytes3 != null) {
                num3 = Integer.valueOf(metadataBytes3.length);
            } else {
                num3 = null;
            }
            sb.append(num3);
            sb.append(", hairMask=");
            if (metadataBytes4 != null) {
                num4 = Integer.valueOf(metadataBytes4.length);
            } else {
                num4 = null;
            }
            sb.append(num4);
            sb.append(", negev=");
            if (metadataBytes5 != null) {
                num5 = Integer.valueOf(metadataBytes5.length);
            } else {
                num5 = null;
            }
            sb.append(num5);
            sb.append(", gray=");
            if (metadataBytes6 != null) {
                num6 = Integer.valueOf(metadataBytes6.length);
            }
            sb.append(num6);
            cj0.c(TAG, sb.toString());
            cameraFrontConfig2.setDepthImgData(metadataBytes2);
            cameraFrontConfig2.setSegmentImgData(metadataBytes3);
            cameraFrontConfig2.setHairMaskImgData(metadataBytes4);
            cameraFrontConfig2.setNegevImgData(metadataBytes5);
            cameraFrontConfig2.setGrayImgData(metadataBytes6);
            BlurParam.FrontBlurParam frontBlurParam = new BlurParam.FrontBlurParam(cameraFrontConfig2, hdrTransformData2);
            Integer cameraRoll = cameraFrontConfig2.getCameraRoll();
            if (cameraRoll == null && (cameraRoll = cameraFrontConfig2.getRotation()) == null) {
                i2 = 0;
            } else {
                i2 = cameraRoll.intValue();
            }
            frontBlurParam.setConfigRotation(i2);
            Integer mirrorEnable = cameraFrontConfig2.getMirrorEnable();
            if (mirrorEnable != null && mirrorEnable.intValue() == 1) {
                z = true;
            }
            frontBlurParam.setShouldMirror(z);
            return frontBlurParam;
        }
        try {
            Map<String, Object> metadata2 = iPluginArgumentsAccessor.getMetadata(Constant.KEY_PORTRAIT_BLUR_CAMERA_REAR_CONFIG, FileMetadataType.EXTENDED);
            if (metadata2 != null) {
                cameraRearConfig = (CameraRearConfig) r35.a(CameraRearConfig.class, metadata2);
            } else {
                cameraRearConfig = null;
            }
            obj4 = Result.m99constructorimpl(cameraRearConfig);
        } catch (Throwable th4) {
            Result.Companion companion5 = Result.Companion;
            obj4 = Result.m99constructorimpl(ResultKt.createFailure(th4));
        }
        Throwable r7 = Result.m102exceptionOrNullimpl(obj4);
        if (r7 != null) {
            cj0.f(TAG, "[buildBlurParams] Failed to parse CameraRearConfig", r7);
        }
        if (Result.m105isFailureimpl(obj4)) {
            obj4 = null;
        }
        CameraRearConfig cameraRearConfig2 = (CameraRearConfig) obj4;
        if (cameraRearConfig2 != null) {
            FileMetadataType fileMetadataType2 = FileMetadataType.EXTENDED;
            byte[] metadataBytes7 = iPluginArgumentsAccessor.getMetadataBytes(Constant.KEY_PORTRAIT_BLUR_CAMERA_REAR_DEPTH, fileMetadataType2);
            byte[] metadataBytes8 = iPluginArgumentsAccessor.getMetadataBytes(Constant.KEY_PORTRAIT_BLUR_CAMERA_REAR_SPOTLIGHT, fileMetadataType2);
            StringBuilder sb2 = new StringBuilder("[buildBlurParams] CameraRearConfig loaded: origin=");
            sb2.append(metadataBytes.length);
            sb2.append(", depth=");
            if (metadataBytes7 != null) {
                num = Integer.valueOf(metadataBytes7.length);
            } else {
                num = null;
            }
            sb2.append(num);
            sb2.append(", spotlight=");
            if (metadataBytes8 != null) {
                num6 = Integer.valueOf(metadataBytes8.length);
            }
            sb2.append(num6);
            cj0.c(TAG, sb2.toString());
            cameraRearConfig2.setOriginData(metadataBytes);
            cameraRearConfig2.setRearDepthData(metadataBytes7);
            cameraRearConfig2.setRearSpotlightData(metadataBytes8);
            cameraRearConfig2.init(bitmap.getWidth(), bitmap.getHeight());
            BlurParam.RearBlurParam rearBlurParam = new BlurParam.RearBlurParam(cameraRearConfig2, hdrTransformData2);
            Integer cameraRoll2 = cameraRearConfig2.getCameraRoll();
            if (cameraRoll2 != null) {
                i = cameraRoll2.intValue();
            } else {
                i = 0;
            }
            rearBlurParam.setConfigRotation(i);
            Integer mirrorEnable2 = cameraRearConfig2.getMirrorEnable();
            if (mirrorEnable2 != null && mirrorEnable2.intValue() == 1) {
                z = true;
            }
            rearBlurParam.setShouldMirror(z);
            rearBlurParam.setSrcWidth(bitmap.getWidth());
            rearBlurParam.setSrcHeight(bitmap.getHeight());
            return rearBlurParam;
        }
        bitmap.recycle();
        cj0.m(TAG, "[buildBlurParams] No valid camera config found for front or rear blur", null);
        return null;
    }

    private final CpuNodeSource buildInputSource(IPluginArgumentsAccessor iPluginArgumentsAccessor, Object[] objArr, int i, Integer num) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3 = null;
        if (objArr != null) {
            bitmap = objArr[i];
        } else {
            bitmap = null;
        }
        if (bitmap instanceof Bitmap) {
            bitmap2 = bitmap;
        } else {
            bitmap2 = null;
        }
        if (bitmap2 == null) {
            return null;
        }
        CpuNodeSource cpuNodeSource = new CpuNodeSource(bitmap2, null, iPluginArgumentsAccessor, 2, null);
        if (num != null) {
            Object orNull = ArraysKt.getOrNull(objArr, num.intValue());
            if (orNull instanceof Bitmap) {
                bitmap3 = (Bitmap) orNull;
            }
            if (bitmap3 != null) {
                cpuNodeSource.setGainMapNodeSource(new CpuNodeSource(bitmap3, null, iPluginArgumentsAccessor, 2, null));
            }
        }
        return cpuNodeSource;
    }

    private final GpuNodeSource buildOutputSource(IPluginArgumentsAccessor iPluginArgumentsAccessor, Object[] objArr, int[] iArr, int[] iArr2, int i, Integer num) {
        Integer num2;
        Integer num3;
        int i2;
        int i3;
        int i4;
        int i5;
        Integer num4 = null;
        if (objArr != null) {
            num2 = objArr[i];
        } else {
            num2 = null;
        }
        if (num2 instanceof Integer) {
            num3 = num2;
        } else {
            num3 = null;
        }
        if (num3 == null) {
            return null;
        }
        int intValue = num3.intValue();
        int[] iArr3 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_FORMAT, null);
        Intrinsics.checkNotNull(iArr3);
        TexConfig texConfig = toTexConfig(iArr3[0]);
        if (iArr != null) {
            i2 = iArr[i];
        } else {
            i2 = 0;
        }
        if (iArr2 != null) {
            i3 = iArr2[i];
        } else {
            i3 = 0;
        }
        GpuNodeSource gpuNodeSource = new GpuNodeSource(intValue, i2, i3, texConfig, null, null, iPluginArgumentsAccessor, 48, null);
        if (num != null) {
            int intValue2 = num.intValue();
            Object orNull = ArraysKt.getOrNull(objArr, intValue2);
            if (orNull instanceof Integer) {
                num4 = (Integer) orNull;
            }
            if (num4 != null) {
                int intValue3 = num4.intValue();
                if (iArr != null) {
                    i4 = iArr[intValue2];
                } else {
                    i4 = 0;
                }
                if (iArr2 != null) {
                    i5 = iArr2[intValue2];
                } else {
                    i5 = 0;
                }
                gpuNodeSource.setGainMapNodeSource(new GpuNodeSource(intValue3, i4, i5, null, null, null, iPluginArgumentsAccessor, 56, null));
            }
        }
        return gpuNodeSource;
    }

    private final TransformParam buildTransformParams(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Integer num;
        CropRegion cropRegion;
        RectF rectF;
        Object metadataObj = iPluginArgumentsAccessor.getMetadataObj(Constant.KEY_PORTRAIT_BLUR_PHOTO_ROTATION, FileMetadataType.DATABASE);
        RectF rectF2 = null;
        if (metadataObj instanceof Integer) {
            num = (Integer) metadataObj;
        } else {
            num = null;
        }
        Map<String, Object> metadata = iPluginArgumentsAccessor.getMetadata(Constant.KEY_PORTRAIT_BLUR_CAMERA_CROP_REGION, FileMetadataType.EXTENDED);
        if (metadata != null) {
            cropRegion = (CropRegion) r35.a(CropRegion.class, metadata);
        } else {
            cropRegion = null;
        }
        StringBuilder sb = new StringBuilder("[buildTransformParams] rotation: ");
        sb.append(num);
        sb.append(" , cropRegion: ");
        sb.append(cropRegion);
        sb.append(", clipRectF: ");
        if (cropRegion != null) {
            rectF = cropRegion.getClipRectF();
        } else {
            rectF = null;
        }
        sb.append(rectF);
        cj0.c(TAG, sb.toString());
        if (cropRegion != null) {
            rectF2 = cropRegion.getClipRectF();
        }
        return new TransformParam(null, num, rectF2, null, 9, null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0042, code lost:
        if (r2 == null) goto L_0x0044;
     */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00b2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.oplus.tbluniformeditor.plugins.portraitblur.node.warp.WarpParam buildWarpParams(com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor r12) {
        /*
        // Method dump skipped, instructions count: 266
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.portraitblur.node.PortraitBlurHelper.buildWarpParams(com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor):com.oplus.tbluniformeditor.plugins.portraitblur.node.warp.WarpParam");
    }

    private final boolean checkInputSourceMapCntError(int[] iArr, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (iArr != null && (Arrays.stream(iArr).sum() == 1 || Arrays.stream(iArr).sum() == 2)) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    private final boolean checkInputSourceMapError(Object[] objArr, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (objArr != null && objArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    private final boolean checkInputSourceMapFormatError(int[] iArr, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        boolean z;
        if (iArr != null) {
            if (iArr.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                return false;
            }
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    private final boolean checkInputSourceMapHeightError(int[] iArr, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    private final boolean checkInputSourceMapIndexError(int[][] iArr, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr == null) {
            setResultInfo(iPluginArgumentsAccessor, 102);
            return true;
        }
        Iterator it = ArrayIteratorKt.iterator(iArr);
        int i2 = 0;
        while (it.hasNext()) {
            i2 += ((int[]) it.next()).length;
        }
        if (i2 == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    private final boolean checkInputSourceMapPackageError(String[] strArr, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i, int i2) {
        if (strArr == null || strArr.length != i) {
            setResultInfo(iPluginArgumentsAccessor, 102);
            return true;
        } else if (Intrinsics.areEqual("bitmap", strArr[i2])) {
            return false;
        } else {
            setResultInfo(iPluginArgumentsAccessor, 102);
            return true;
        }
    }

    private final boolean checkInputSourceMapWidthError(int[] iArr, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    private final boolean checkInputSourceRoadCntError(int i, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (i == 1) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    private final boolean checkInputSourceRoadDynamicRangeEditSchemeError(String str, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (!iyl.a(str)) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0012  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0018 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean checkInputSourceRoadDynamicRangeError(java.lang.String[] r3, com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor r4) {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            if (r3 == 0) goto L_0x000f
            int r3 = r3.length
            if (r3 != 0) goto L_0x0009
            r3 = r1
            goto L_0x000a
        L_0x0009:
            r3 = r0
        L_0x000a:
            if (r3 == 0) goto L_0x000d
            goto L_0x000f
        L_0x000d:
            r3 = r0
            goto L_0x0010
        L_0x000f:
            r3 = r1
        L_0x0010:
            if (r3 == 0) goto L_0x0018
            r3 = 102(0x66, float:1.43E-43)
            r2.setResultInfo(r4, r3)
            return r1
        L_0x0018:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.portraitblur.node.PortraitBlurHelper.checkInputSourceRoadDynamicRangeError(java.lang.String[], com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0012  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0018 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean checkInputSourceRoadDynamicRangeSchemeArgsError(java.lang.String[] r3, com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor r4) {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            if (r3 == 0) goto L_0x000f
            int r3 = r3.length
            if (r3 != 0) goto L_0x0009
            r3 = r1
            goto L_0x000a
        L_0x0009:
            r3 = r0
        L_0x000a:
            if (r3 == 0) goto L_0x000d
            goto L_0x000f
        L_0x000d:
            r3 = r0
            goto L_0x0010
        L_0x000f:
            r3 = r1
        L_0x0010:
            if (r3 == 0) goto L_0x0018
            r3 = 102(0x66, float:1.43E-43)
            r2.setResultInfo(r4, r3)
            return r1
        L_0x0018:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.portraitblur.node.PortraitBlurHelper.checkInputSourceRoadDynamicRangeSchemeArgsError(java.lang.String[], com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0012  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0018 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean checkInputSourceRoadDynamicRangeSchemeError(java.lang.String[] r3, com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor r4) {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            if (r3 == 0) goto L_0x000f
            int r3 = r3.length
            if (r3 != 0) goto L_0x0009
            r3 = r1
            goto L_0x000a
        L_0x0009:
            r3 = r0
        L_0x000a:
            if (r3 == 0) goto L_0x000d
            goto L_0x000f
        L_0x000d:
            r3 = r0
            goto L_0x0010
        L_0x000f:
            r3 = r1
        L_0x0010:
            if (r3 == 0) goto L_0x0018
            r3 = 102(0x66, float:1.43E-43)
            r2.setResultInfo(r4, r3)
            return r1
        L_0x0018:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.portraitblur.node.PortraitBlurHelper.checkInputSourceRoadDynamicRangeSchemeError(java.lang.String[], com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor):boolean");
    }

    private final boolean checkIsInputHDR(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        boolean z;
        String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null);
        if (checkInputSourceRoadDynamicRangeError(strArr, iPluginArgumentsAccessor)) {
            return false;
        }
        Boolean bool = (Boolean) iPluginArgumentsAccessor.getArg(Constant.KEY_PORTRAIT_BLUR_IS_PREVIEW, null);
        if (bool == null) {
            z = false;
        } else {
            z = bool.booleanValue();
        }
        Intrinsics.checkNotNull(strArr);
        if (!Intrinsics.areEqual(strArr[0], Constants.GLOBAL_VALUE_ROAD_DYNAMIC_RANGE_HDR) || z) {
            return false;
        }
        return true;
    }

    private final boolean checkOutputSourceMapError(Object[] objArr, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (objArr != null && objArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    private final boolean checkOutputSourceMapHeightError(int[] iArr, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    private final boolean checkOutputSourceMapIndexError(int[] iArr, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    private final boolean checkOutputSourceMapWidthError(int[] iArr, IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    private final boolean checkSourceError(IPluginArgumentsAccessor iPluginArgumentsAccessor, SourceInfo sourceInfo, boolean z) {
        CpuNodeSource inputSource = sourceInfo.getInputSource();
        GpuNodeSource outputSource = sourceInfo.getOutputSource();
        Boolean bool = (Boolean) iPluginArgumentsAccessor.getArg(KEY_IS_OUTPUT_10BIT_IMAGE, Boolean.FALSE);
        if (!z) {
            return false;
        }
        Intrinsics.checkNotNullExpressionValue(bool, KEY_IS_OUTPUT_10BIT_IMAGE);
        if (!bool.booleanValue() || inputSource.getGainMapNodeSource() != null) {
            if (bool.booleanValue()) {
                return false;
            }
            if (!(inputSource.getGainMapNodeSource() == null || outputSource.getGainMapNodeSource() == null)) {
                return false;
            }
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    private final boolean checkSourceSizeError(int i, int i2, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (i != 0 && i2 != 0) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    private final Rect cropRect(Rect rect, Rect rect2) {
        return new Rect(Math.max(rect.left, rect2.left), Math.max(rect.top, rect2.top), Math.min(rect.right, rect2.right), Math.min(rect.bottom, rect2.bottom));
    }

    private final int getAlignedStrideUpToMultipleOf4(int i) {
        return ((i + 3) >> 2) << 2;
    }

    private final String getErrorMessage(int i) {
        if (i == 0) {
            return "success";
        }
        if (i == 101) {
            return "error unknown";
        }
        if (i != 102) {
            return ghc.a("Excepted error (code: ", i, ')');
        }
        return "invalid param";
    }

    private final Pair<Integer, Integer> resizeImage(int i, int i2, int i3) {
        if (i <= i2) {
            return new Pair<>(Integer.valueOf(getAlignedStrideUpToMultipleOf4((int) ((((double) i) / ((double) i2)) * ((double) i3)))), Integer.valueOf(i3));
        }
        return new Pair<>(Integer.valueOf(i3), Integer.valueOf(getAlignedStrideUpToMultipleOf4((int) ((((double) i2) / ((double) i)) * ((double) i3)))));
    }

    private final TexConfig toTexConfig(int i) {
        if (i == 1) {
            return TexConfig.ALPHA_8;
        }
        if (i == 3) {
            return TexConfig.RGB_565;
        }
        if (i == 8) {
            return TexConfig.RGBA_1010102;
        }
        if (i == 5) {
            return TexConfig.ARGB_8888;
        }
        if (i != 6) {
            return TexConfig.ARGB_8888;
        }
        return TexConfig.RGBA_F16;
    }

    public final List<Pair<INode<?>, Object>> checkAndGetNodes(IPluginArgumentsAccessor iPluginArgumentsAccessor, PluginContext pluginContext) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        Intrinsics.checkNotNullParameter(pluginContext, "context");
        BlurParam buildBlurParams = buildBlurParams(iPluginArgumentsAccessor);
        if (buildBlurParams == null) {
            return null;
        }
        WarpParam buildWarpParams = buildWarpParams(iPluginArgumentsAccessor);
        TransformParam buildTransformParams = buildTransformParams(iPluginArgumentsAccessor);
        buildTransformParams.setConfigRotation(Integer.valueOf(buildBlurParams.getConfigRotation()));
        buildTransformParams.setShouldMirror(Boolean.valueOf(buildBlurParams.getShouldMirror()));
        ArrayList arrayList = new ArrayList();
        Context context = pluginContext.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context.context");
        arrayList.add(TuplesKt.to(new BlurNode(context, iPluginArgumentsAccessor), buildBlurParams));
        arrayList.add(TuplesKt.to(new WarpNode(iPluginArgumentsAccessor, buildBlurParams instanceof BlurParam.RearBlurParam), buildWarpParams));
        arrayList.add(TuplesKt.to(new TransformNode(iPluginArgumentsAccessor), buildTransformParams));
        return arrayList;
    }

    public final SourceInfo checkAndGetSourceFromPipeline(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        Pair pair;
        GpuNodeSource buildOutputSource;
        Integer num;
        Integer num2;
        int[] iArr;
        Integer orNull;
        Integer orNull2;
        Integer orNull3;
        int[] iArr2;
        Integer orNull4;
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        if (checkCommandError((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null), iPluginArgumentsAccessor)) {
            return null;
        }
        Object arg = iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COUNT, -1);
        Intrinsics.checkNotNullExpressionValue(arg, "accessor.getArg(Constant…UT_SOURCE_ROAD_COUNT, -1)");
        if (checkInputSourceRoadCntError(((Number) arg).intValue(), iPluginArgumentsAccessor)) {
            return null;
        }
        int[] iArr3 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, null);
        if (checkInputSourceMapCntError(iArr3, iPluginArgumentsAccessor)) {
            return null;
        }
        if (iArr3 != null) {
            i = ArraysKt.sum(iArr3);
        } else {
            i = 0;
        }
        int[][] iArr4 = (int[][]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, null);
        if (checkInputSourceMapIndexError(iArr4, iPluginArgumentsAccessor, i)) {
            return null;
        }
        if (iArr4 == null || (iArr2 = (int[]) ArraysKt.getOrNull(iArr4, 0)) == null || (orNull4 = ArraysKt.getOrNull(iArr2, 0)) == null) {
            i2 = 0;
        } else {
            i2 = orNull4.intValue();
        }
        if (checkInputSourceMapPackageError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, null), iPluginArgumentsAccessor, i, i2)) {
            return null;
        }
        Object[] objArr = (Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP, null);
        if (checkInputSourceMapError(objArr, iPluginArgumentsAccessor, i)) {
            return null;
        }
        int[] iArr5 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_WIDTH, null);
        if (checkInputSourceMapWidthError(iArr5, iPluginArgumentsAccessor, i)) {
            return null;
        }
        int[] iArr6 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_HEIGHT, null);
        if (checkInputSourceMapHeightError(iArr6, iPluginArgumentsAccessor, i)) {
            return null;
        }
        if (iArr5 == null || (orNull3 = ArraysKt.getOrNull(iArr5, i2)) == null) {
            i3 = 0;
        } else {
            i3 = orNull3.intValue();
        }
        if (iArr6 == null || (orNull2 = ArraysKt.getOrNull(iArr6, i2)) == null) {
            i4 = 0;
        } else {
            i4 = orNull2.intValue();
        }
        Integer num3 = (Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_COUNT, -1);
        int[] iArr7 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_INDEX, null);
        Intrinsics.checkNotNullExpressionValue(num3, "outMapCnt");
        if (checkOutputSourceMapIndexError(iArr7, iPluginArgumentsAccessor, num3.intValue())) {
            return null;
        }
        if (iArr7 == null || (orNull = ArraysKt.getOrNull(iArr7, 0)) == null) {
            i5 = 0;
        } else {
            i5 = orNull.intValue();
        }
        Object[] objArr2 = (Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP, null);
        if (checkOutputSourceMapError(objArr2, iPluginArgumentsAccessor, num3.intValue())) {
            return null;
        }
        int[] iArr8 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, null);
        if (checkOutputSourceMapWidthError(iArr8, iPluginArgumentsAccessor, num3.intValue())) {
            return null;
        }
        int[] iArr9 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, null);
        if (checkOutputSourceMapHeightError(iArr9, iPluginArgumentsAccessor, num3.intValue()) || checkSourceSizeError(i3, i4, iPluginArgumentsAccessor)) {
            return null;
        }
        setResultInfo(iPluginArgumentsAccessor, 0);
        boolean checkIsInputHDR = checkIsInputHDR(iPluginArgumentsAccessor);
        if (checkIsInputHDR) {
            if (iArr4 == null || (iArr = (int[]) ArraysKt.getOrNull(iArr4, 0)) == null) {
                num = null;
            } else {
                num = ArraysKt.getOrNull(iArr, 1);
            }
            if (iArr7 != null) {
                num2 = ArraysKt.getOrNull(iArr7, 1);
            } else {
                num2 = null;
            }
            pair = new Pair(num, num2);
        } else {
            pair = new Pair(null, null);
        }
        Integer num4 = (Integer) pair.component2();
        CpuNodeSource buildInputSource = buildInputSource(iPluginArgumentsAccessor, objArr, i2, (Integer) pair.component1());
        if (buildInputSource == null || (buildOutputSource = buildOutputSource(iPluginArgumentsAccessor, objArr2, iArr8, iArr9, i5, num4)) == null) {
            return null;
        }
        SourceInfo sourceInfo = new SourceInfo(buildInputSource, buildOutputSource);
        if (checkSourceError(iPluginArgumentsAccessor, sourceInfo, checkIsInputHDR)) {
            return null;
        }
        return sourceInfo;
    }

    public final boolean checkCommandError(String str, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        boolean z;
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return false;
        }
        setResultInfo(iPluginArgumentsAccessor, 102);
        return true;
    }

    public final String checkDynamicRangeScheme(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null);
        String[] strArr2 = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, null);
        if (strArr == null || (str = (String) ArraysKt.getOrNull(strArr, 0)) == null || strArr2 == null || (str2 = (String) ArraysKt.getOrNull(strArr2, 0)) == null) {
            return IPluginMetaDelegate.HdrScheme.SCHEME_HDR_NONE;
        }
        if ((Intrinsics.areEqual(str, "sdr") && Intrinsics.areEqual(str2, IPluginMetaDelegate.HdrScheme.SCHEME_HDR_NONE)) || !Intrinsics.areEqual(str, Constants.GLOBAL_VALUE_ROAD_DYNAMIC_RANGE_HDR)) {
            return IPluginMetaDelegate.HdrScheme.SCHEME_HDR_NONE;
        }
        String str3 = IPluginMetaDelegate.HdrScheme.SCHEME_LOCAL_HDR;
        if (!Intrinsics.areEqual(str2, str3)) {
            str3 = IPluginMetaDelegate.HdrScheme.SCHEME_ULTRA_HDR;
            if (!Intrinsics.areEqual(str2, str3)) {
                return IPluginMetaDelegate.HdrScheme.SCHEME_HDR_NONE;
            }
        }
        return str3;
    }

    public final boolean checkIsIndependent(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_EDIT_SCHEME, null);
        Intrinsics.checkNotNullExpressionValue(str, "editSch");
        if (checkInputSourceRoadDynamicRangeEditSchemeError(str, iPluginArgumentsAccessor)) {
            return false;
        }
        return Intrinsics.areEqual(str, IPluginMetaDelegate.HdrEditScheme.EDIT_SCHEME_INDEPENDENT);
    }

    public final boolean getArgFromPipelineDuringGetInputInfo(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        if (checkCommandError((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null), iPluginArgumentsAccessor)) {
            return false;
        }
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_EDIT_SCHEME, null);
        Intrinsics.checkNotNullExpressionValue(str, "editSch");
        if (checkInputSourceRoadDynamicRangeEditSchemeError(str, iPluginArgumentsAccessor)) {
            return false;
        }
        Integer num = (Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COUNT, -1);
        Intrinsics.checkNotNullExpressionValue(num, "roadCnt");
        if (!checkInputSourceRoadCntError(num.intValue(), iPluginArgumentsAccessor) && !checkInputSourceRoadDynamicRangeError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null), iPluginArgumentsAccessor) && !checkInputSourceRoadDynamicRangeSchemeError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, null), iPluginArgumentsAccessor) && !checkInputSourceRoadDynamicRangeSchemeArgsError((String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, null), iPluginArgumentsAccessor)) {
            return !checkInputSourceMapFormatError((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_FORMAT, null), iPluginArgumentsAccessor);
        }
        return false;
    }

    public final boolean getArgFromPipelineDuringGetOutputInfo(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        if (checkCommandError((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null), iPluginArgumentsAccessor)) {
            return false;
        }
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, null);
        if (checkInputSourceMapCntError(iArr, iPluginArgumentsAccessor)) {
            return false;
        }
        int sum = Arrays.stream(iArr).sum();
        if (checkInputSourceMapWidthError((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_WIDTH, null), iPluginArgumentsAccessor, sum)) {
            return false;
        }
        return !checkInputSourceMapHeightError((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_HEIGHT, null), iPluginArgumentsAccessor, sum);
    }

    public final void setArgToPipelineDuringGetInputInfo(IPluginArgumentsAccessor iPluginArgumentsAccessor, String str, boolean z) {
        boolean z2;
        String[] strArr;
        int[][] iArr;
        String[] strArr2;
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        Intrinsics.checkNotNullParameter(str, ServerHostInfo.COLUMN_SCHEMA);
        cj0.c(TAG, "[setArgToPipelineDuringGetInputInfo] current input source road dynamic range edit scheme: " + str + ", is independent: " + z);
        Boolean bool = (Boolean) iPluginArgumentsAccessor.getArg(Constant.KEY_PORTRAIT_BLUR_IS_PREVIEW, null);
        if (bool == null) {
            z2 = false;
        } else {
            z2 = bool.booleanValue();
        }
        int i = 1;
        if (!z || Intrinsics.areEqual(str, "none") || z2) {
            iArr = new int[][]{new int[]{0}};
            strArr = new String[]{"bitmap"};
            strArr2 = new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY};
        } else {
            iArr = new int[][]{new int[]{0, 1}};
            strArr = new String[]{"bitmap", "bitmap"};
            strArr2 = new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY, Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_GAIN};
            i = 2;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, new int[]{i});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, iArr);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, strArr);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_SEMANTIC, strArr2);
        setResultInfo(iPluginArgumentsAccessor, 0);
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x021b  */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x021e  */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x0245  */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x0280  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x01d4  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x01d9  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x01ed  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01ef  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x01f2  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0210  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x0219  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean setArgToPipelineDuringGetOutputInfo(com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor r17, java.lang.String r18, boolean r19, com.oplus.tbluniformeditor.plugins.portraitblur.node.transform.TransformParam r20) {
        /*
        // Method dump skipped, instructions count: 916
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.portraitblur.node.PortraitBlurHelper.setArgToPipelineDuringGetOutputInfo(com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor, java.lang.String, boolean, com.oplus.tbluniformeditor.plugins.portraitblur.node.transform.TransformParam):boolean");
    }

    public final void setResultInfo(IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, Integer.valueOf(i));
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, getErrorMessage(i));
    }
}
