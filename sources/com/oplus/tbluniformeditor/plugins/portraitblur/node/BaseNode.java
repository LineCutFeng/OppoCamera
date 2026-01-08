package com.oplus.tbluniformeditor.plugins.portraitblur.node;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Gainmap;
import androidx.annotation.RequiresApi;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.g01;
import com.oplus.aiunit.vision.jt9;
import com.oplus.aiunit.vision.zk4;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.jni.uhdr.UHdrConverter;
import com.oplus.tbluniformeditor.common.graphic.BitmapUtil;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.Constant;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.GainMapMeta;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.source.CpuNodeSource;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.source.GpuNodeSource;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.source.INodeSource;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseNode.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b&\u0018\u0000 E*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001EB\u000f\u0012\u0006\u0010\u0019\u001a\u00020\u0017¢\u0006\u0004\bC\u0010DJ\u001c\u0010\t\u001a\u00020\b*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0012\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0004J\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0004H\u0004J&\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\rH\u0004J\u0012\u0010\u0013\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH$J,\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0004J\b\u0010\u0016\u001a\u00020\bH\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0016R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\"\u0010\u001b\u001a\u00020\r8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010 \u001a\u00020\r8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR$\u0010#\u001a\u0004\u0018\u00010\u00068\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010)\u001a\u0004\u0018\u00010\u00068\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b)\u0010$\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(R\"\u0010-\u001a\u00020,8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R$\u00104\u001a\u0004\u0018\u0001038\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010;\u001a\u0004\u0018\u00010:8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0018\u0010A\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006F"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/BaseNode;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/INode;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/CpuNodeSource;", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;", "accessor", "Landroid/graphics/Bitmap;", "linearMask", "", "processLinearMask", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/INodeSource;", "nodeSource", "validateNodeSource", "", "prepareCommonInput", "", "processUnit", "isRear", "prepareInputBitmap", "isIpuSupportHdr", "resultBitmap", "handleProcessResult", "recycle", "", "toString", TriggerEvent.NOTIFICATION_TAG, "Ljava/lang/String;", "isPreview", "Z", "()Z", "setPreview", "(Z)V", "currentClientIsPreview", "getCurrentClientIsPreview", "setCurrentClientIsPreview", "inputSource", "Landroid/graphics/Bitmap;", "getInputSource", "()Landroid/graphics/Bitmap;", "setInputSource", "(Landroid/graphics/Bitmap;)V", "inputGainMapSource", "getInputGainMapSource", "setInputGainMapSource", "", "blurStrength", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getBlurStrength", "()F", "setBlurStrength", "(F)V", "Lcom/oplus/aiunit/vision/jt9;", "hdrTransformParameter", "Lcom/oplus/aiunit/vision/jt9;", "getHdrTransformParameter", "()Lcom/oplus/aiunit/vision/jt9;", "setHdrTransformParameter", "(Lcom/oplus/aiunit/vision/jt9;)V", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/GpuNodeSource;", "outputSource", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/GpuNodeSource;", "getOutputSource", "()Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/GpuNodeSource;", "setOutputSource", "(Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/GpuNodeSource;)V", "effectImageIsUltraHdr", "Ljava/lang/Boolean;", "<init>", "(Ljava/lang/String;)V", "Companion", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nBaseNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseNode.kt\ncom/oplus/tbluniformeditor/plugins/portraitblur/node/BaseNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,337:1\n1#2:338\n*E\n"})
/* loaded from: classes3.dex */
public abstract class BaseNode<T> implements INode<T> {
    public static final Companion Companion = new Companion(null);
    public static final int DIVISOR_TO_PREVIEW_SIZE = 2;
    public static final int FACTOR_PERCENTAGE_TO_PROGRESS = 100;
    private static final String GAINMAP_GET_HDR_SCALE = "getHdrScale";
    private static final String GAINMAP_SET_HDR_SCALE = "setHdrScale";
    public static final float MAX_BLUR_STRENGTH = 100.0f;
    public static final float MIN_BLUR_STRENGTH = 0.0f;
    private static final String TAG = "BaseNode";
    private static final int ULTRA_HDR_INFO_ARRAY_SIZE = 3;
    private static final int ULTRA_HDR_INFO_B = 2;
    private static final int ULTRA_HDR_INFO_G = 1;
    private static final int ULTRA_HDR_INFO_R = 0;
    private float blurStrength;
    private Boolean effectImageIsUltraHdr;
    private jt9 hdrTransformParameter;
    private Bitmap inputGainMapSource;
    private Bitmap inputSource;
    private GpuNodeSource outputSource;
    private final String tag;
    private boolean isPreview = true;
    private boolean currentClientIsPreview = true;

    /* compiled from: BaseNode.kt */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J]\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2K\u0010\u001c\u001aG\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\n¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(!\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\u00190\u001dH\u0002J\u0014\u0010#\u001a\u00020\u0019*\u00020\u00132\u0006\u0010$\u001a\u00020%H\u0003J\u000e\u0010&\u001a\u0004\u0018\u00010'*\u00020%H\u0002J\u000e\u0010(\u001a\u0004\u0018\u00010)*\u00020%H\u0002J\u0016\u0010*\u001a\u00020\u0019*\u00020%2\b\u0010+\u001a\u0004\u0018\u00010\u0013H\u0003R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nXT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nXT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R(\u0010\u0012\u001a\u00020\n*\u00020\u00132\u0006\u0010\u0011\u001a\u00020\n8B@BX\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006,"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/BaseNode$Companion;", "", "()V", "DIVISOR_TO_PREVIEW_SIZE", "", "FACTOR_PERCENTAGE_TO_PROGRESS", "GAINMAP_GET_HDR_SCALE", "", "GAINMAP_SET_HDR_SCALE", "MAX_BLUR_STRENGTH", "", "MIN_BLUR_STRENGTH", "TAG", "ULTRA_HDR_INFO_ARRAY_SIZE", "ULTRA_HDR_INFO_B", "ULTRA_HDR_INFO_G", "ULTRA_HDR_INFO_R", "value", "hdrScale", "Landroid/graphics/Gainmap;", BaseNode.GAINMAP_GET_HDR_SCALE, "(Landroid/graphics/Gainmap;)F", BaseNode.GAINMAP_SET_HDR_SCALE, "(Landroid/graphics/Gainmap;F)V", "writeRGB", "", "rgbValue", "", "func", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "r", "g", "b", "fillUhdrMetadata", "accessor", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;", "getGainMapMeta", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/GainMapMeta;", "getLocalHdrMetaData", "", "setOutputSourceHdrInfo", RequestParamConstant.RSP_KEY_GAINMAP, "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        @RequiresApi(34)
        public final void fillUhdrMetadata(Gainmap gainmap, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
            GainMapMeta gainMapMeta = getGainMapMeta(iPluginArgumentsAccessor);
            if (gainMapMeta != null) {
                Companion companion = BaseNode.Companion;
                companion.writeRGB(gainMapMeta.getRatioMin(), new BaseNode$Companion$fillUhdrMetadata$1$1(gainmap));
                companion.writeRGB(gainMapMeta.getRatioMax(), new BaseNode$Companion$fillUhdrMetadata$1$2(gainmap));
                companion.writeRGB(gainMapMeta.getGamma(), new BaseNode$Companion$fillUhdrMetadata$1$3(gainmap));
                companion.writeRGB(gainMapMeta.getEpsilonSdr(), new BaseNode$Companion$fillUhdrMetadata$1$4(gainmap));
                companion.writeRGB(gainMapMeta.getEpsilonHdr(), new BaseNode$Companion$fillUhdrMetadata$1$5(gainmap));
                if (gainMapMeta.getDisplayRatioSdr() > 0.0f) {
                    gainmap.setMinDisplayRatioForHdrTransition(gainMapMeta.getDisplayRatioSdr());
                }
                if (gainMapMeta.getDisplayRatioHdr() > 0.0f) {
                    gainmap.setDisplayRatioForFullHdr(gainMapMeta.getDisplayRatioHdr());
                }
                companion.setHdrScale(gainmap, gainMapMeta.getScale());
            }
        }

        private final GainMapMeta getGainMapMeta(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
            float[] fArr;
            float[] fArr2;
            float[] fArr3;
            float[] fArr4;
            float[] fArr5;
            Float f;
            float f2;
            Float f3;
            float f4;
            float f5;
            Float f6 = null;
            HashMap hashMap = (HashMap) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_HDR_INFO, null);
            if (hashMap == null) {
                return null;
            }
            Object obj = hashMap.get(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_RATIO_MIN);
            if (obj instanceof float[]) {
                fArr = (float[]) obj;
            } else {
                fArr = null;
            }
            if (fArr == null) {
                fArr = new float[0];
            }
            Object obj2 = hashMap.get(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_RATIO_MAX);
            if (obj2 instanceof float[]) {
                fArr2 = (float[]) obj2;
            } else {
                fArr2 = null;
            }
            if (fArr2 == null) {
                fArr2 = new float[0];
            }
            Object obj3 = hashMap.get(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_GAMMA);
            if (obj3 instanceof float[]) {
                fArr3 = (float[]) obj3;
            } else {
                fArr3 = null;
            }
            if (fArr3 == null) {
                fArr3 = new float[0];
            }
            Object obj4 = hashMap.get(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_EPSILON_SDR);
            if (obj4 instanceof float[]) {
                fArr4 = (float[]) obj4;
            } else {
                fArr4 = null;
            }
            if (fArr4 == null) {
                fArr4 = new float[0];
            }
            Object obj5 = hashMap.get(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_EPSILON_HDR);
            if (obj5 instanceof float[]) {
                fArr5 = (float[]) obj5;
            } else {
                fArr5 = null;
            }
            if (fArr5 == null) {
                fArr5 = new float[0];
            }
            Object obj6 = hashMap.get(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_DSP_RATIO_SDR);
            if (obj6 instanceof Float) {
                f = (Float) obj6;
            } else {
                f = null;
            }
            if (f != null) {
                f2 = f.floatValue();
            } else {
                f2 = 1.0f;
            }
            Object obj7 = hashMap.get(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_DSP_RATIO_HDR);
            if (obj7 instanceof Float) {
                f3 = (Float) obj7;
            } else {
                f3 = null;
            }
            if (f3 != null) {
                f4 = f3.floatValue();
            } else {
                f4 = 1.0f;
            }
            Object obj8 = hashMap.get(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_SCALE);
            if (obj8 instanceof Float) {
                f6 = (Float) obj8;
            }
            if (f6 != null) {
                f5 = f6.floatValue();
            } else {
                f5 = 1.0f;
            }
            return new GainMapMeta(fArr, fArr2, fArr3, fArr4, fArr5, f2, f4, f5);
        }

        private final float getHdrScale(Gainmap gainmap) {
            Float f;
            try {
                Result.Companion companion = Result.Companion;
                Object invoke = gainmap.getClass().getMethod(BaseNode.GAINMAP_GET_HDR_SCALE, new Class[0]).invoke(gainmap, new Object[0]);
                Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type kotlin.Float");
                f = Result.m99constructorimpl(Float.valueOf(((Float) invoke).floatValue()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                f = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r4 = Result.m102exceptionOrNullimpl(f);
            if (r4 != null) {
                cj0.f(BaseNode.TAG, "getHdrScale call is failed", r4);
            }
            Float valueOf = Float.valueOf(-1.0f);
            if (Result.m105isFailureimpl(f)) {
                f = valueOf;
            }
            return ((Number) f).floatValue();
        }

        /* access modifiers changed from: private */
        public final byte[] getLocalHdrMetaData(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
            HashMap hashMap = (HashMap) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_HDR_INFO, null);
            if (hashMap == null) {
                return null;
            }
            Object obj = hashMap.get(Constants.GLOBAL_KEY_LOCAL_HDR_INFO_KEY_BYTE_ARRAY);
            if (obj instanceof byte[]) {
                return (byte[]) obj;
            }
            return null;
        }

        private final void setHdrScale(Gainmap gainmap, float f) {
            Object obj;
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl(gainmap.getClass().getMethod(BaseNode.GAINMAP_SET_HDR_SCALE, new Class[0]).invoke(gainmap, Float.valueOf(f)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r3 = Result.m102exceptionOrNullimpl(obj);
            if (r3 != null) {
                cj0.f(BaseNode.TAG, "setHdrScale call is failed", r3);
            }
        }

        /* access modifiers changed from: private */
        @RequiresApi(34)
        public final void setOutputSourceHdrInfo(IPluginArgumentsAccessor iPluginArgumentsAccessor, Gainmap gainmap) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (gainmap != null) {
                linkedHashMap.put(Constants.GLOBAL_KEY_HDR_TYPE, IPluginMetaDelegate.HdrScheme.SCHEME_ULTRA_HDR);
                float[] ratioMin = gainmap.getRatioMin();
                Intrinsics.checkNotNullExpressionValue(ratioMin, "gainmap.ratioMin");
                linkedHashMap.put(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_RATIO_MIN, ratioMin);
                float[] ratioMax = gainmap.getRatioMax();
                Intrinsics.checkNotNullExpressionValue(ratioMax, "gainmap.ratioMax");
                linkedHashMap.put(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_RATIO_MAX, ratioMax);
                float[] gamma = gainmap.getGamma();
                Intrinsics.checkNotNullExpressionValue(gamma, "gainmap.gamma");
                linkedHashMap.put(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_GAMMA, gamma);
                float[] epsilonSdr = gainmap.getEpsilonSdr();
                Intrinsics.checkNotNullExpressionValue(epsilonSdr, "gainmap.epsilonSdr");
                linkedHashMap.put(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_EPSILON_SDR, epsilonSdr);
                float[] epsilonHdr = gainmap.getEpsilonHdr();
                Intrinsics.checkNotNullExpressionValue(epsilonHdr, "gainmap.epsilonHdr");
                linkedHashMap.put(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_EPSILON_HDR, epsilonHdr);
                linkedHashMap.put(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_DSP_RATIO_SDR, Float.valueOf(gainmap.getMinDisplayRatioForHdrTransition()));
                linkedHashMap.put(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_DSP_RATIO_HDR, Float.valueOf(gainmap.getDisplayRatioForFullHdr()));
                linkedHashMap.put(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_SCALE, Float.valueOf(BaseNode.Companion.getHdrScale(gainmap)));
            }
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_HDR_INFO, linkedHashMap);
        }

        private final void writeRGB(float[] fArr, Function3<? super Float, ? super Float, ? super Float, Unit> function3) {
            if (fArr.length >= 3) {
                function3.invoke(Float.valueOf(fArr[0]), Float.valueOf(fArr[1]), Float.valueOf(fArr[2]));
            }
        }

        private Companion() {
        }
    }

    public BaseNode(String str) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        this.tag = str;
    }

    public static /* synthetic */ Bitmap prepareInputBitmap$default(BaseNode baseNode, IPluginArgumentsAccessor iPluginArgumentsAccessor, Object obj, boolean z, int i, Object obj2) {
        if (obj2 == null) {
            if ((i & 4) != 0) {
                z = false;
            }
            return baseNode.prepareInputBitmap(iPluginArgumentsAccessor, obj, z);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: prepareInputBitmap");
    }

    private final void processLinearMask(CpuNodeSource cpuNodeSource, IPluginArgumentsAccessor iPluginArgumentsAccessor, Bitmap bitmap) {
        boolean z;
        Bitmap bitmap2;
        Object obj;
        Bitmap copy;
        Bitmap.Config config = bitmap.getConfig();
        Bitmap.Config config2 = Bitmap.Config.ALPHA_8;
        if (config == config2) {
            z = true;
        } else {
            z = false;
        }
        CpuNodeSource cpuNodeSource2 = null;
        if (!z) {
            bitmap2 = bitmap;
        } else {
            bitmap2 = null;
        }
        if (!(bitmap2 == null || (copy = bitmap2.copy(config2, bitmap.isMutable())) == null)) {
            bitmap.recycle();
            bitmap = copy;
        }
        if (!g01.a() || !Intrinsics.areEqual(this.effectImageIsUltraHdr, Boolean.TRUE)) {
            cpuNodeSource.setGainMapNodeSource(new CpuNodeSource(bitmap, null, cpuNodeSource.getPipelineAccessor()));
            return;
        }
        byte[] localHdrMetaData = Companion.getLocalHdrMetaData(iPluginArgumentsAccessor);
        if (localHdrMetaData == null) {
            cpuNodeSource.setGainMapNodeSource(new CpuNodeSource(bitmap, null, cpuNodeSource.getPipelineAccessor()));
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(UHdrConverter.INSTANCE.localHdrToUltraHdr(localHdrMetaData, bitmap, cpuNodeSource.getBitmap()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m102exceptionOrNullimpl(obj) != null) {
            cj0.e();
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        Gainmap gainmap = (Gainmap) obj;
        if (gainmap != null) {
            Bitmap gainmapContents = gainmap.getGainmapContents();
            Intrinsics.checkNotNullExpressionValue(gainmapContents, "it.gainmapContents");
            cpuNodeSource2 = new CpuNodeSource(gainmapContents, null, cpuNodeSource.getPipelineAccessor());
        }
        cpuNodeSource.setGainMapNodeSource(cpuNodeSource2);
        Companion.setOutputSourceHdrInfo(iPluginArgumentsAccessor, gainmap);
    }

    public final float getBlurStrength() {
        return this.blurStrength;
    }

    public final boolean getCurrentClientIsPreview() {
        return this.currentClientIsPreview;
    }

    public final jt9 getHdrTransformParameter() {
        return this.hdrTransformParameter;
    }

    public final Bitmap getInputGainMapSource() {
        return this.inputGainMapSource;
    }

    public final Bitmap getInputSource() {
        return this.inputSource;
    }

    public final GpuNodeSource getOutputSource() {
        return this.outputSource;
    }

    public final boolean handleProcessResult(CpuNodeSource cpuNodeSource, Bitmap bitmap, Bitmap bitmap2, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(cpuNodeSource, "nodeSource");
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        if (bitmap == null) {
            return false;
        }
        cpuNodeSource.recycle();
        cpuNodeSource.setBitmap(bitmap);
        if (!this.isPreview && bitmap2 != null) {
            processLinearMask(cpuNodeSource, iPluginArgumentsAccessor, bitmap2);
        }
        if (!g01.a() || bitmap.getConfig() != Bitmap.Config.RGBA_1010102) {
            return true;
        }
        Bitmap bitmap3 = cpuNodeSource.getBitmap();
        ColorSpace.Rgb b = zk4.b();
        Intrinsics.checkNotNull(b);
        BitmapUtil.h(bitmap3, b, "blurRearPhoto");
        return true;
    }

    public abstract boolean isIpuSupportHdr(Object obj);

    public final boolean isPreview() {
        return this.isPreview;
    }

    public final boolean prepareCommonInput(CpuNodeSource cpuNodeSource, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(cpuNodeSource, "nodeSource");
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        Bitmap bitmap2 = cpuNodeSource.getBitmap();
        if (!(!bitmap2.isRecycled())) {
            bitmap2 = null;
        }
        if (bitmap2 == null) {
            cj0.m(this.tag, "Input bitmap is invalid", null);
            return false;
        }
        this.inputSource = bitmap2;
        CpuNodeSource gainMapNodeSource = cpuNodeSource.getGainMapNodeSource();
        if (gainMapNodeSource != null) {
            bitmap = gainMapNodeSource.getBitmap();
        } else {
            bitmap = null;
        }
        this.inputGainMapSource = bitmap;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = (Boolean) iPluginArgumentsAccessor.getArg(Constant.KEY_PORTRAIT_BLUR_IS_PREVIEW, bool);
        if (bool2 == null) {
            cj0.m(this.tag, "Invalid preview mode", null);
            return false;
        }
        this.isPreview = bool2.booleanValue();
        Boolean bool3 = (Boolean) iPluginArgumentsAccessor.getArg(Constant.KEY_PORTRAIT_BLUR_EFFECT_IMAGE_IS_ULTRA_HDR, bool);
        if (bool3 == null) {
            cj0.m(this.tag, "Invalid effect image is ultra hdr", null);
            return false;
        }
        this.effectImageIsUltraHdr = bool3;
        return true;
    }

    public final Bitmap prepareInputBitmap(IPluginArgumentsAccessor iPluginArgumentsAccessor, Object obj, boolean z) {
        boolean z2;
        Gainmap gainmap;
        Bitmap.Config config;
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        Bitmap bitmap = this.inputSource;
        if (!g01.a()) {
            return bitmap;
        }
        if (!isIpuSupportHdr(obj) || this.isPreview) {
            z2 = false;
        } else {
            z2 = true;
        }
        Bitmap bitmap2 = this.inputGainMapSource;
        if (bitmap != null) {
            if (z2) {
                if (bitmap2 != null) {
                    config = bitmap2.getConfig();
                } else {
                    config = null;
                }
                if (config == Bitmap.Config.ARGB_8888) {
                    gainmap = new Gainmap(bitmap2);
                    Companion.fillUhdrMetadata(gainmap, iPluginArgumentsAccessor);
                    bitmap.setGainmap(gainmap);
                }
            }
            gainmap = null;
            bitmap.setGainmap(gainmap);
        }
        if (!z) {
            return bitmap;
        }
        if (!isIpuSupportHdr(obj) || this.isPreview) {
            return null;
        }
        return bitmap;
    }

    public final void setBlurStrength(float f) {
        this.blurStrength = f;
    }

    public final void setCurrentClientIsPreview(boolean z) {
        this.currentClientIsPreview = z;
    }

    public final void setHdrTransformParameter(jt9 jt9) {
        this.hdrTransformParameter = jt9;
    }

    public final void setInputGainMapSource(Bitmap bitmap) {
        this.inputGainMapSource = bitmap;
    }

    public final void setInputSource(Bitmap bitmap) {
        this.inputSource = bitmap;
    }

    public final void setOutputSource(GpuNodeSource gpuNodeSource) {
        this.outputSource = gpuNodeSource;
    }

    public final void setPreview(boolean z) {
        this.isPreview = z;
    }

    public String toString() {
        return this.tag;
    }

    public final CpuNodeSource validateNodeSource(INodeSource iNodeSource) {
        CpuNodeSource cpuNodeSource;
        Intrinsics.checkNotNullParameter(iNodeSource, "nodeSource");
        if (iNodeSource instanceof CpuNodeSource) {
            cpuNodeSource = (CpuNodeSource) iNodeSource;
        } else {
            cpuNodeSource = null;
        }
        if (cpuNodeSource != null) {
            return cpuNodeSource;
        }
        cj0.m(this.tag, "Invalid node source type", null);
        return null;
    }

    @Override // com.oplus.tbluniformeditor.plugins.portraitblur.node.INode, com.oplus.aiunit.vision.nja
    public void recycle() {
    }
}
