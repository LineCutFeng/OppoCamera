package com.oplus.tbluniformeditor.plugins.transformcpu;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import com.oplus.aiunit.vision.cj0;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate;
import com.oplus.tbluniformeditor.plugins.transformcpu.engine.TransformCpuAlgoParams;
import com.oplus.tbluniformeditor.plugins.transformcpu.engine.TransformCpuAlgoParamsKt;
import com.oplus.tbluniformeditor.plugins.transformcpu.engine.TransformSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* compiled from: TransformAlgoProtocol.kt */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0011\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0000¢\u0006\u0002\b\u0018J\u0010\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0002J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0012\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010$\u001a\u00020%2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u001a\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010\u000fH\u0002J\u0018\u0010)\u001a\u00020#2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u001cH\u0002J\u000e\u0010-\u001a\u00020%2\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010.\u001a\u00020%2\u0006\u0010\u0016\u001a\u00020\u0017JG\u0010/\u001a\u00020%2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u00100\u001a\u0002012\f\u00102\u001a\b\u0012\u0004\u0012\u000201032\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001f2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001fH\u0002¢\u0006\u0002\u00106JG\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\u00042\u0006\u00100\u001a\u0002012\f\u00102\u001a\b\u0012\u0004\u0012\u000201032\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u000f0:2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u000f0:H\u0002¢\u0006\u0002\u0010;J\u0010\u0010<\u001a\u00020%2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010=\u001a\u00020%2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010>\u001a\u00020%2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010?\u001a\u00020%2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010@\u001a\u00020%2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010A\u001a\u00020%2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002JG\u0010B\u001a\u0002082\u0006\u00109\u001a\u00020\u00042\u0006\u00100\u001a\u0002012\f\u00102\u001a\b\u0012\u0004\u0012\u000201032\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u000f0:2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u000f0:H\u0002¢\u0006\u0002\u0010;J \u0010C\u001a\u00020%2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010D\u001a\u00020\u00042\u0006\u0010E\u001a\u00020\u0004H\u0002J\u0010\u0010F\u001a\u00020%2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J \u0010G\u001a\u00020%2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010D\u001a\u00020\u00042\u0006\u0010E\u001a\u00020\u0004H\u0002J \u0010H\u001a\u00020%2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010D\u001a\u00020\u00042\u0006\u0010E\u001a\u00020\u0004H\u0002J\u0010\u0010I\u001a\u00020%2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010J\u001a\u00020%2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fXT¢\u0006\u0002\n\u0000¨\u0006K"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/transformcpu/TransformAlgoProtocol;", "", "()V", "LEFT_BOTTOM_X_INDEX", "", "LEFT_BOTTOM_Y_INDEX", "LEFT_TOP_X_INDEX", "LEFT_TOP_Y_INDEX", "MATRIX_3X3_SIZE", "RIGHT_BOTTOM_X_INDEX", "RIGHT_BOTTOM_Y_INDEX", "RIGHT_TOP_X_INDEX", "RIGHT_TOP_Y_INDEX", "ROAD_COUNT", "TAG", "", "calculateOutputSize", "Landroid/util/Size;", "transformSource", "Lcom/oplus/tbluniformeditor/plugins/transformcpu/engine/TransformSource;", "collectTransformParams", "Lcom/oplus/tbluniformeditor/plugins/transformcpu/engine/TransformCpuAlgoParams;", "accessor", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;", "collectTransformParams$libtransformcpuplugin_release", "getAlignedStrideUpToMultipleOf2", "size", "getClipRect", "Landroid/graphics/RectF;", "getImageRect", "getInputImages", "", "Landroid/graphics/Bitmap;", "getOutputImages", "getTransformMatrix", "", "isCommandValid", "", "isHDRIndependent", "dynamicRange", "editScheme", "mapRectByPoints", "matrix", "Landroid/graphics/Matrix;", "rect", "requireBitmapInput", "requireBitmapOutput", "setInputSourceMapArgs", "mapCounts", "", "mapIndices", "", "sourceTypes", "semantics", "(Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;[I[[ILjava/util/List;Ljava/util/List;)Z", "setupHDRMaps", "", "index", "", "(I[I[[ILjava/util/List;Ljava/util/List;)V", "setupInputSourceMaps", "setupOutputDynamicRange", "setupOutputHDRAndColorSpace", "setupOutputMapSizes", "setupOutputRoadCount", "setupOutputSourceMaps", "setupSDRMaps", "validateAndSetupMapFormat", "totalMapCount", "road1MapCount", "validateAndSetupMapIndex", "validateAndSetupMapPackage", "validateAndSetupMapSemantic", "validateInputDynamicRange", "validateInputRoadCount", "libtransformcpuplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransformAlgoProtocol.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformAlgoProtocol.kt\ncom/oplus/tbluniformeditor/plugins/transformcpu/TransformAlgoProtocol\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Rect.kt\nandroidx/core/graphics/RectKt\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,668:1\n37#2,2:669\n37#2,2:671\n1#3:673\n1864#4,3:674\n344#5,3:677\n4098#6,11:680\n4098#6,11:691\n*S KotlinDebug\n*F\n+ 1 TransformAlgoProtocol.kt\ncom/oplus/tbluniformeditor/plugins/transformcpu/TransformAlgoProtocol\n*L\n231#1:669,2\n235#1:671,2\n432#1:674,3\n593#1:677,3\n652#1:680,11\n666#1:691,11\n*E\n"})
/* loaded from: classes4.dex */
public final class TransformAlgoProtocol {
    public static final TransformAlgoProtocol INSTANCE = new TransformAlgoProtocol();
    private static final int LEFT_BOTTOM_X_INDEX = 6;
    private static final int LEFT_BOTTOM_Y_INDEX = 7;
    private static final int LEFT_TOP_X_INDEX = 0;
    private static final int LEFT_TOP_Y_INDEX = 1;
    private static final int MATRIX_3X3_SIZE = 9;
    private static final int RIGHT_BOTTOM_X_INDEX = 4;
    private static final int RIGHT_BOTTOM_Y_INDEX = 5;
    private static final int RIGHT_TOP_X_INDEX = 2;
    private static final int RIGHT_TOP_Y_INDEX = 3;
    private static final int ROAD_COUNT = 1;
    private static final String TAG = "TransformAlgoProtocol";

    private TransformAlgoProtocol() {
    }

    private final Size calculateOutputSize(TransformSource transformSource) {
        float[] transform = transformSource.getTransform();
        Matrix matrix = new Matrix();
        matrix.setValues(transform);
        Matrix matrix2 = new Matrix();
        matrix2.reset();
        if (!matrix.invert(matrix2)) {
            cj0.f(TAG, "[calculateOutputSize] matrix invert error", null);
            return null;
        }
        float[] mapRectByPoints = mapRectByPoints(matrix2, transformSource.getClipRect());
        float f = mapRectByPoints[0];
        float f2 = mapRectByPoints[1];
        float f3 = mapRectByPoints[2];
        float f4 = mapRectByPoints[3];
        float f5 = mapRectByPoints[4];
        float f6 = mapRectByPoints[5];
        float f7 = mapRectByPoints[6];
        float f8 = mapRectByPoints[7];
        double pow = Math.pow((double) (f2 - f4), 2.0d) + Math.pow((double) (f - f3), 2.0d);
        double pow2 = Math.pow((double) (f7 - f5), 2.0d);
        double pow3 = Math.pow((double) (f - f7), 2.0d);
        double pow4 = Math.pow((double) (f3 - f5), 2.0d);
        float rint = (float) Math.rint(Math.max(1.0d, Math.sqrt(Math.max(pow, Math.pow((double) (f8 - f6), 2.0d) + pow2))));
        float rint2 = (float) Math.rint(Math.max(1.0d, Math.sqrt(Math.max(Math.pow((double) (f2 - f8), 2.0d) + pow3, Math.pow((double) (f4 - f6), 2.0d) + pow4))));
        float width = transformSource.getClipRect().width() / transformSource.getClipRect().height();
        if (rint / rint2 > width) {
            rint = (float) Math.rint((double) (width * rint2));
        } else {
            rint2 = (float) Math.rint((double) (rint / width));
        }
        if (rint > 0.0f && rint2 > 0.0f) {
            return new Size(MathKt.roundToInt(rint), MathKt.roundToInt(rint2));
        }
        cj0.f(TAG, "[calculateOutputSize] invalid output size: " + rint + 'x' + rint2, null);
        return null;
    }

    private final int getAlignedStrideUpToMultipleOf2(int i) {
        return ((i + 1) >> 1) << 1;
    }

    private final RectF getClipRect(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        RectF rectF = (RectF) iPluginArgumentsAccessor.getArg("key_transform_clip_rect", null);
        if (rectF != null) {
            return rectF;
        }
        cj0.f(TAG, "[getClipRect] clipRect is null", null);
        return null;
    }

    private final RectF getImageRect(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        RectF rectF = (RectF) iPluginArgumentsAccessor.getArg("key_transform_display_bounds", null);
        if (rectF != null) {
            return rectF;
        }
        cj0.f(TAG, "[getImageRect] imageRect is null", null);
        return null;
    }

    private final List<Bitmap> getInputImages(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Object[] objArr = (Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP, null);
        if (objArr != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : objArr) {
                if (obj instanceof Bitmap) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        cj0.f(TAG, "[getInputImages] inputImages is null", null);
        return CollectionsKt.emptyList();
    }

    private final List<Bitmap> getOutputImages(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Object[] objArr = (Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP, null);
        if (objArr == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj instanceof Bitmap) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final float[] getTransformMatrix(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        float[] fArr = (float[]) iPluginArgumentsAccessor.getArg("key_transform_matrix", null);
        if (fArr == null) {
            cj0.f(TAG, "[getTransformMatrix] transform matrix is null", null);
            return null;
        } else if (fArr.length >= 9) {
            return fArr;
        } else {
            cj0.f(TAG, "[getTransformMatrix] invalid matrix size: " + fArr.length, null);
            return null;
        }
    }

    private final boolean isHDRIndependent(String str, String str2) {
        if (!Intrinsics.areEqual(Constants.GLOBAL_VALUE_ROAD_DYNAMIC_RANGE_HDR, str) || !Intrinsics.areEqual(IPluginMetaDelegate.HdrEditScheme.EDIT_SCHEME_INDEPENDENT, str2)) {
            return false;
        }
        return true;
    }

    private final float[] mapRectByPoints(Matrix matrix, RectF rectF) {
        float f = rectF.left;
        float f2 = rectF.top;
        float f3 = rectF.right;
        float f4 = rectF.bottom;
        float[] fArr = {f, f2, f3, f2, f3, f4, f, f4};
        matrix.mapPoints(fArr);
        return fArr;
    }

    private final boolean setInputSourceMapArgs(IPluginArgumentsAccessor iPluginArgumentsAccessor, int[] iArr, int[][] iArr2, List<String> list, List<String> list2) {
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, iArr);
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, iArr2);
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, list.toArray(new String[0]));
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_SEMANTIC, list2.toArray(new String[0]));
        return true;
    }

    private final void setupHDRMaps(int i, int[] iArr, int[][] iArr2, List<String> list, List<String> list2) {
        iArr[i] = 2;
        iArr2[i] = new int[]{list.size(), list.size() + 1};
        list.add("bitmap");
        list.add("bitmap");
        list2.add(Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY);
        list2.add(Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_GAIN);
    }

    private final boolean setupInputSourceMaps(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null);
        if (strArr == null) {
            return false;
        }
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_EDIT_SCHEME, null);
        int length = strArr.length;
        int[] iArr = new int[length];
        int[][] iArr2 = new int[length];
        for (int i = 0; i < length; i++) {
            iArr2[i] = new int[0];
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < length; i2++) {
            if (isHDRIndependent(strArr[i2], str)) {
                setupHDRMaps(i2, iArr, iArr2, arrayList, arrayList2);
            } else {
                setupSDRMaps(i2, iArr, iArr2, arrayList, arrayList2);
            }
        }
        return setInputSourceMapArgs(iPluginArgumentsAccessor, iArr, iArr2, arrayList, arrayList2);
    }

    private final boolean setupOutputDynamicRange(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        boolean z;
        boolean z2;
        boolean z3;
        String[] strArr = null;
        String[] strArr2 = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null);
        if (strArr2 != null) {
            if (strArr2.length == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!(!z3)) {
                strArr2 = null;
            }
            if (strArr2 != null) {
                iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE, strArr2[0]);
            }
        }
        String[] strArr3 = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, null);
        if (strArr3 != null) {
            if (strArr3.length == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!(!z2)) {
                strArr3 = null;
            }
            if (strArr3 != null) {
                iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, strArr3[0]);
            }
        }
        String[] strArr4 = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, null);
        if (strArr4 != null) {
            if (strArr4.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                strArr = strArr4;
            }
            if (strArr != null) {
                iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, strArr[0]);
            }
        }
        return true;
    }

    private final boolean setupOutputHDRAndColorSpace(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        HashMap hashMap = (HashMap) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_HDR_INFO, null);
        if (hashMap != null) {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_HDR_INFO, hashMap);
        }
        ColorSpace[] colorSpaceArr = (ColorSpace[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COLOR_SPACE, null);
        if (colorSpaceArr == null) {
            return true;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_COLOR_SPACE, colorSpaceArr);
        return true;
    }

    private final boolean setupOutputMapSizes(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        List<TransformSource> mapTransformSource;
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, null);
        if (iArr == null) {
            return false;
        }
        int sum = ArraysKt.sum(iArr);
        int[] iArr2 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_WIDTH, null);
        int[] iArr3 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_HEIGHT, null);
        if (iArr2 == null || iArr3 == null || iArr2.length != sum || iArr3.length != sum) {
            cj0.f(TAG, "[setupOutputMapSizes] input source map size invalid", null);
            return false;
        }
        TransformCpuAlgoParams collectTransformParams$libtransformcpuplugin_release = collectTransformParams$libtransformcpuplugin_release(iPluginArgumentsAccessor);
        if (collectTransformParams$libtransformcpuplugin_release == null || (mapTransformSource = TransformCpuAlgoParamsKt.mapTransformSource(collectTransformParams$libtransformcpuplugin_release)) == null) {
            cj0.f(TAG, "[setupOutputMapSizes] collectTransformParams failed", null);
            return false;
        }
        int[] iArr4 = new int[mapTransformSource.size()];
        int[] iArr5 = new int[mapTransformSource.size()];
        int i = 0;
        for (Object obj : mapTransformSource) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TransformAlgoProtocol transformAlgoProtocol = INSTANCE;
            Size calculateOutputSize = transformAlgoProtocol.calculateOutputSize((TransformSource) obj);
            if (calculateOutputSize == null) {
                cj0.f(TAG, "[setupOutputMapSizes] calculate output size failed", null);
                return false;
            }
            iArr4[i] = transformAlgoProtocol.getAlignedStrideUpToMultipleOf2(calculateOutputSize.getWidth());
            iArr5[i] = transformAlgoProtocol.getAlignedStrideUpToMultipleOf2(calculateOutputSize.getHeight());
            i = i2;
        }
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, iArr4);
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, iArr5);
        return true;
    }

    private final boolean setupOutputRoadCount(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_COUNT, 1);
        return true;
    }

    private final boolean setupOutputSourceMaps(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        boolean z;
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, null);
        if (iArr != null) {
            if (iArr.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                int sum = ArraysKt.sum(iArr);
                int i = iArr[0];
                iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_COUNT, Integer.valueOf(i));
                if (!validateAndSetupMapFormat(iPluginArgumentsAccessor, sum, i) || !validateAndSetupMapIndex(iPluginArgumentsAccessor) || !validateAndSetupMapPackage(iPluginArgumentsAccessor, sum, i) || !validateAndSetupMapSemantic(iPluginArgumentsAccessor, sum, i)) {
                    return false;
                }
                return true;
            }
        }
        cj0.f(TAG, "[setupOutputSourceMaps] input source map count invalid", null);
        return false;
    }

    private final void setupSDRMaps(int i, int[] iArr, int[][] iArr2, List<String> list, List<String> list2) {
        iArr[i] = 1;
        iArr2[i] = new int[]{list.size()};
        list.add("bitmap");
        list2.add(Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY);
    }

    private final boolean validateAndSetupMapFormat(IPluginArgumentsAccessor iPluginArgumentsAccessor, int i, int i2) {
        Integer num;
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_FORMAT, null);
        if (iArr == null || iArr.length != i) {
            StringBuilder sb = new StringBuilder("input source map format invalid: ");
            if (iArr != null) {
                num = Integer.valueOf(iArr.length);
            } else {
                num = null;
            }
            sb.append(num);
            sb.append(" vs ");
            sb.append(i);
            cj0.f(TAG, sb.toString(), null);
            return false;
        }
        int[] iArr2 = new int[i2];
        System.arraycopy(iArr, 0, iArr2, 0, i2);
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_FORMAT, iArr2);
        return true;
    }

    private final boolean validateAndSetupMapIndex(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        boolean z;
        int[][] iArr = (int[][]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, null);
        if (iArr != null) {
            if (iArr.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_INDEX, iArr[0]);
                return true;
            }
        }
        cj0.f(TAG, "[setupOutputMapIndex] input source map index invalid", null);
        return false;
    }

    private final boolean validateAndSetupMapPackage(IPluginArgumentsAccessor iPluginArgumentsAccessor, int i, int i2) {
        boolean z;
        String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, null);
        if (strArr == null || strArr.length != i) {
            cj0.f(TAG, "[setupOutputMapPackage] input source map package invalid", null);
            return false;
        }
        int[][] iArr = (int[][]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, null);
        if (iArr != null) {
            if (iArr.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if ((!z) && !Intrinsics.areEqual("bitmap", strArr[iArr[0][0]])) {
                cj0.f(TAG, "[setupOutputMapPackage] unsupported data type, expected BITMAP", null);
                return false;
            }
        }
        String[] strArr2 = new String[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            strArr2[i3] = "bitmap";
        }
        System.arraycopy(strArr, 0, strArr2, 0, i2);
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_PACKAGE, strArr2);
        return true;
    }

    private final boolean validateAndSetupMapSemantic(IPluginArgumentsAccessor iPluginArgumentsAccessor, int i, int i2) {
        String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_SEMANTIC, null);
        if (strArr == null || strArr.length != i) {
            cj0.f(TAG, "[setupOutputMapSemantic] input source map semantic invalid", null);
            return false;
        }
        String[] strArr2 = new String[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            strArr2[i3] = "";
        }
        System.arraycopy(strArr, 0, strArr2, 0, i2);
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_SEMANTIC, strArr2);
        return true;
    }

    private final boolean validateInputDynamicRange(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Integer num = (Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COUNT, 0);
        String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null);
        if (strArr != null) {
            int length = strArr.length;
            if (num != null && length == num.intValue()) {
                String[] strArr2 = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, null);
                if (strArr2 != null && strArr2.length == num.intValue()) {
                    return true;
                }
                cj0.f(TAG, "[validateInputDynamicRange] input dynamic range scheme invalid", null);
                return false;
            }
        }
        cj0.f(TAG, "[validateInputDynamicRange] input dynamic range invalid", null);
        return false;
    }

    private final boolean validateInputRoadCount(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Integer num = (Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COUNT, 0);
        if (num != null && num.intValue() == 1) {
            return true;
        }
        cj0.f(TAG, "[validateInputRoadCount]road count invalid: " + num, null);
        return false;
    }

    public final TransformCpuAlgoParams collectTransformParams$libtransformcpuplugin_release(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Object obj;
        RectF clipRect;
        float[] transformMatrix;
        RectF imageRect;
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        TransformCpuAlgoParams transformCpuAlgoParams = null;
        try {
            Result.Companion companion = Result.Companion;
            clipRect = getClipRect(iPluginArgumentsAccessor);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (clipRect == null || (transformMatrix = getTransformMatrix(iPluginArgumentsAccessor)) == null || (imageRect = getImageRect(iPluginArgumentsAccessor)) == null) {
            return null;
        }
        List<Bitmap> inputImages = getInputImages(iPluginArgumentsAccessor);
        List<Bitmap> outputImages = getOutputImages(iPluginArgumentsAccessor);
        Rect rect = new Rect();
        imageRect.roundOut(rect);
        obj = Result.m99constructorimpl(new TransformCpuAlgoParams(inputImages, outputImages, clipRect, transformMatrix, rect));
        Throwable r9 = Result.m102exceptionOrNullimpl(obj);
        if (r9 == null) {
            transformCpuAlgoParams = obj;
        } else {
            cj0.f(TAG, "[collectTransformParams] collectTransformParams failed", r9);
        }
        return transformCpuAlgoParams;
    }

    public final boolean isCommandValid(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (iPluginArgumentsAccessor != null) {
            return Intrinsics.areEqual((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null), "cmd_transform_draw");
        }
        cj0.f(TAG, "[isCommandValid] argumentsAccessor is null", null);
        return false;
    }

    public final boolean requireBitmapInput(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        if (!validateInputRoadCount(iPluginArgumentsAccessor) || !validateInputDynamicRange(iPluginArgumentsAccessor) || !setupInputSourceMaps(iPluginArgumentsAccessor)) {
            return false;
        }
        return true;
    }

    public final boolean requireBitmapOutput(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Object obj;
        boolean z;
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        try {
            Result.Companion companion = Result.Companion;
            if (!setupOutputRoadCount(iPluginArgumentsAccessor) || !setupOutputDynamicRange(iPluginArgumentsAccessor) || !setupOutputSourceMaps(iPluginArgumentsAccessor) || !setupOutputMapSizes(iPluginArgumentsAccessor) || !setupOutputHDRAndColorSpace(iPluginArgumentsAccessor)) {
                z = false;
            } else {
                z = true;
            }
            obj = Result.m99constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            cj0.f(TAG, "[requireBitmapOutput] requireBitmapOutput failed", r2);
            obj = Boolean.FALSE;
        }
        return ((Boolean) obj).booleanValue();
    }
}
