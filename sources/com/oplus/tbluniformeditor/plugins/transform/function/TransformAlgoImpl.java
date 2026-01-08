package com.oplus.tbluniformeditor.plugins.transform.function;

import android.graphics.ColorSpace;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.iyl;
import com.oplus.aiunit.vision.onb;
import com.oplus.aiunit.vision.yge;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tbluniformeditor.common.gl.OpenGlUtil;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.PluginContext;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate;
import com.oplus.tbluniformeditor.plugins.transform.Const;
import com.oplus.tbluniformeditor.plugins.transform.drawer.AABBBox;
import com.oplus.tbluniformeditor.plugins.transform.drawer.Matrix;
import com.oplus.tbluniformeditor.plugins.transform.drawer.Pose;
import com.oplus.tbluniformeditor.plugins.transform.drawer.TransformDrawer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class TransformAlgoImpl implements IPluginFuncDelegate {
    private static final float EPSILON = 0.001f;
    private static final int HDR_SOURCE_MAP_COUNT = 2;
    private static final int INDEX_Z_TRANSLATE = 14;
    private static final int ROAD_COUNT = 1;
    private static final int SDR_SOURCE_MAP_COUNT = 1;
    private static final String TAG = e93.d("TransformAlgoImpl");
    private static final int TYPE_INPUT = 0;
    private static final int TYPE_OUTPUT = 1;
    private final PluginContext mContext;
    private TransformDrawer mDrawer;
    private boolean mIsUltraHDR = false;
    private volatile boolean mHasInitialized = false;

    /* loaded from: classes4.dex */
    public static final class Quadruple<A, B, C, D> {
        private final A mFirst;
        private final D mFourth;
        private final B mSecond;
        private final C mThird;

        public Quadruple(A a2, B b, C c, D d) {
            this.mFirst = a2;
            this.mSecond = b;
            this.mThird = c;
            this.mFourth = d;
        }

        public A getFirst() {
            return this.mFirst;
        }

        public D getFourth() {
            return this.mFourth;
        }

        public B getSecond() {
            return this.mSecond;
        }

        public C getThird() {
            return this.mThird;
        }
    }

    /* loaded from: classes4.dex */
    public static class TransformIO {
        int mInputFormat;
        int mInputHeight;
        int mInputTexId;
        int mInputWidth;
        int mOutputFormat;
        int mOutputHeight;
        int mOutputTexId;
        int mOutputWidth;
        Quadruple<RectF, Matrix, RectF, Pose> mTransformArgument;

        private TransformIO() {
        }
    }

    private TransformAlgoImpl(@NonNull PluginContext pluginContext) {
        this.mContext = pluginContext;
    }

    private Size calculateOutputSize(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, Matrix matrix, RectF rectF, int i, int i2) {
        Matrix matrix2 = new Matrix();
        AABBBox aABBBox = new AABBBox(rectF);
        if (!Matrix.invert(matrix2.getMatrix(), matrix.getMatrix())) {
            cj0.f(TAG, "[calculate] fail: matrix invert error", null);
            setResultInfo(iPluginArgumentsAccessor, 421);
            return null;
        }
        aABBBox.mapByMatrix(matrix2);
        double pow = Math.pow((double) (aABBBox.get(0) - aABBBox.get(6)), 2.0d);
        double pow2 = Math.pow((double) (aABBBox.get(3) - aABBBox.get(9)), 2.0d);
        double pow3 = Math.pow((double) (aABBBox.get(0) - aABBBox.get(3)), 2.0d);
        double pow4 = Math.pow((double) (aABBBox.get(7) - aABBBox.get(10)), 2.0d) + Math.pow((double) (aABBBox.get(6) - aABBBox.get(9)), 2.0d);
        float round = (float) Math.round(Math.max(1.0d, Math.sqrt(Math.max(Math.pow((double) (aABBBox.get(1) - aABBBox.get(7)), 2.0d) + pow, Math.pow((double) (aABBBox.get(4) - aABBBox.get(10)), 2.0d) + pow2))));
        float round2 = (float) Math.round(Math.max(1.0d, Math.sqrt(Math.max(Math.pow((double) (aABBBox.get(1) - aABBBox.get(4)), 2.0d) + pow3, pow4))));
        float width = rectF.width() / rectF.height();
        if (round / round2 > width) {
            round = (float) Math.round(width * round2);
        } else {
            round2 = (float) Math.round(round / width);
        }
        String str = TAG;
        cj0.c(str, "[calculate] target size: " + round + "x" + round2);
        return new Size((int) round, (int) round2);
    }

    private TransformIO[] checkAndGetTransformIO(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Quadruple<RectF, Matrix, RectF, Pose>[] transformArguments;
        int sum = Arrays.stream((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, null)).sum();
        int[] iArr = ((int[][]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, null))[0];
        Object[] objArr = (Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP, null);
        if (!checkInputSourceMap(objArr, iPluginArgumentsAccessor, sum)) {
            return null;
        }
        int[] iArr2 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_FORMAT, null);
        int[] iArr3 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_WIDTH, null);
        int[] iArr4 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_HEIGHT, null);
        int intValue = ((Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_COUNT, null)).intValue();
        int[] iArr5 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_INDEX, null);
        if (!checkOutputSourceMapIndex(iArr5, iPluginArgumentsAccessor, intValue)) {
            return null;
        }
        Object[] objArr2 = (Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP, null);
        if (!checkOutputSourceMap(objArr2, iPluginArgumentsAccessor, intValue)) {
            return null;
        }
        int[] iArr6 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_FORMAT, null);
        int[] iArr7 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, null);
        int[] iArr8 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, null);
        if (!checkSourceMapSize(iArr7, iArr8, iPluginArgumentsAccessor, intValue, 1) || (transformArguments = getTransformArguments(iPluginArgumentsAccessor, intValue, iArr3, iArr4)) == null) {
            return null;
        }
        TransformIO[] transformIOArr = new TransformIO[intValue];
        for (int i = 0; i < intValue; i++) {
            TransformIO transformIO = new TransformIO();
            int i2 = iArr[i];
            transformIO.mInputTexId = ((Integer) objArr[i2]).intValue();
            transformIO.mInputFormat = iArr2[i2];
            transformIO.mInputWidth = iArr3[i2];
            transformIO.mInputHeight = iArr4[i2];
            transformIO.mTransformArgument = transformArguments[i2];
            int i3 = iArr5[i];
            transformIO.mOutputTexId = ((Integer) objArr2[i3]).intValue();
            transformIO.mOutputFormat = iArr6[i3];
            transformIO.mOutputWidth = iArr7[i3];
            transformIO.mOutputHeight = iArr8[i3];
            transformIOArr[i] = transformIO;
        }
        return transformIOArr;
    }

    private boolean checkInputSourceDynamicRange(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (strArr != null && strArr.length == i) {
            return true;
        }
        setResultInfo(iPluginArgumentsAccessor, 406);
        return false;
    }

    private boolean checkInputSourceDynamicRangeScheme(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (strArr != null && strArr.length == i) {
            return true;
        }
        setResultInfo(iPluginArgumentsAccessor, 423);
        return false;
    }

    private boolean checkInputSourceMap(Object[] objArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (objArr != null && objArr.length == i) {
            return true;
        }
        setResultInfo(iPluginArgumentsAccessor, 412);
        return false;
    }

    private boolean checkInputSourceMapFormat(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return true;
        }
        setResultInfo(iPluginArgumentsAccessor, 407);
        return false;
    }

    private boolean checkInputSourceMapIndex(int[][] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr == null) {
            setResultInfo(iPluginArgumentsAccessor, 408);
            return false;
        }
        int i2 = 0;
        for (int[] iArr2 : iArr) {
            i2 += iArr2.length;
        }
        if (i2 == i) {
            return true;
        }
        setResultInfo(iPluginArgumentsAccessor, Const.TRANSFORM_CODE_INPUT_MAP_INDEX_INVALID);
        return false;
    }

    private boolean checkInputSourceMapPackage(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (strArr != null && strArr.length == i) {
            return true;
        }
        setResultInfo(iPluginArgumentsAccessor, 410);
        return false;
    }

    private boolean checkInputSourceMapSemantic(String[] strArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (strArr != null && strArr.length == i) {
            return true;
        }
        setResultInfo(iPluginArgumentsAccessor, 411);
        return false;
    }

    private boolean checkOutputSourceMap(Object[] objArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (objArr != null && objArr.length == i) {
            return true;
        }
        setResultInfo(iPluginArgumentsAccessor, 416);
        return false;
    }

    private boolean checkOutputSourceMapIndex(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return true;
        }
        setResultInfo(iPluginArgumentsAccessor, Const.TRANSFORM_CODE_OUTPUT_MAP_INDEX_INVALID);
        return false;
    }

    private boolean checkSourceMapSize(int[] iArr, int[] iArr2, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i, int i2) {
        if (iArr == null || iArr.length != i) {
            if (i2 == 0) {
                setResultInfo(iPluginArgumentsAccessor, Const.TRANSFORM_CODE_INPUT_MAP_WIDTH_INVALID);
            } else if (i2 == 1) {
                setResultInfo(iPluginArgumentsAccessor, Const.TRANSFORM_CODE_OUTPUT_MAP_WIDTH_INVALID);
            }
            return false;
        } else if (iArr2 != null && iArr2.length == i) {
            return true;
        } else {
            if (i2 == 0) {
                setResultInfo(iPluginArgumentsAccessor, Const.TRANSFORM_CODE_INPUT_MAP_HEIGHT_INVALID);
            } else if (i2 == 1) {
                setResultInfo(iPluginArgumentsAccessor, Const.TRANSFORM_CODE_OUTPUT_MAP_HEIGHT_INVALID);
            }
            return false;
        }
    }

    private boolean drawTexture(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull TransformIO transformIO) {
        String str = TAG;
        cj0.c(str, "[draw] in[" + transformIO.mInputTexId + "]:" + transformIO.mInputWidth + "x" + transformIO.mInputHeight + ", out[" + transformIO.mOutputTexId + "]:" + transformIO.mOutputWidth + "x" + transformIO.mOutputHeight);
        StringBuilder sb = new StringBuilder("displayBounds: ");
        sb.append(transformIO.mTransformArgument.getFirst());
        sb.append("\nmatrix: ");
        sb.append(Arrays.toString(transformIO.mTransformArgument.getSecond().getMatrix()));
        sb.append("\nclipRect: ");
        sb.append(transformIO.mTransformArgument.getThird());
        sb.append("\nposeScale: ");
        sb.append(transformIO.mTransformArgument.getFourth().getScale());
        cj0.c(str, sb.toString());
        TransformDrawer transformDrawer = this.mDrawer;
        if (transformDrawer == null) {
            cj0.f(str, "[draw] fail: drawer null", null);
            setResultInfo(iPluginArgumentsAccessor, 420);
            return false;
        }
        transformDrawer.setViewportSize(transformIO.mInputWidth, transformIO.mInputHeight);
        this.mDrawer.prepareRTT(transformIO.mOutputTexId, transformIO.mOutputWidth, transformIO.mOutputHeight);
        try {
            this.mDrawer.setClearColor(0);
            this.mDrawer.clearBuffer();
            if (transformIO.mOutputWidth > 1 || transformIO.mOutputHeight > 1) {
                RectF third = transformIO.mTransformArgument.getThird();
                float width = ((float) transformIO.mOutputWidth) / third.width();
                float height = ((float) transformIO.mOutputHeight) / third.height();
                float[] matrix = transformIO.mTransformArgument.getSecond().getMatrix();
                matrix[14] = 0.0f;
                this.mDrawer.clipRect(0, 0, transformIO.mOutputWidth, transformIO.mOutputHeight);
                this.mDrawer.scale(width, height, 1.0f);
                this.mDrawer.translate(-third.left, -third.top);
                this.mDrawer.multiplyMatrix(matrix, 0);
            }
            this.mDrawer.drawTexture(transformIO.mInputTexId, transformIO.mInputWidth, transformIO.mInputHeight, transformIO.mTransformArgument.getFirst());
            return true;
        } catch (Exception e) {
            String str2 = TAG;
            cj0.f(str2, "[draw] fail: " + e.getMessage(), null);
            setResultInfo(iPluginArgumentsAccessor, 404);
            return false;
        } finally {
            this.mDrawer.endRTT();
        }
    }

    public static int getAlignedStrideDownToMultipleOf2(int i) {
        return (i >> 1) << 1;
    }

    public static int getAlignedStrideUpToMultipleOf2(int i) {
        return ((i + 1) >> 1) << 1;
    }

    private String getErrorMessage(int i) {
        if (i == 0) {
            return "success";
        }
        switch (i) {
            case 401:
                return "command null";
            case 402:
                return "unsupported command";
            case 403:
                return "unsupported type";
            case 404:
                return Const.TRANSFORM_MSG_DRAW_EXCEPTION;
            case Const.TRANSFORM_CODE_ROAD_COUNT_INVALID:
                return "road count invalid";
            case 406:
                return "input dynamic range invalid";
            case 407:
                return Const.TRANSFORM_MSG_INPUT_MAP_FORMAT_INVALID;
            case 408:
                return "input map index null";
            case Const.TRANSFORM_CODE_INPUT_MAP_INDEX_INVALID:
                return Const.TRANSFORM_MSG_INPUT_MAP_INDEX_INVALID;
            case 410:
                return Const.TRANSFORM_MSG_INPUT_MAP_PACKAGE_INVALID;
            case 411:
                return Const.TRANSFORM_MSG_INPUT_MAP_SEMANTIC_INVALID;
            case 412:
                return Const.TRANSFORM_MSG_INPUT_MAP_INVALID;
            case Const.TRANSFORM_CODE_INPUT_MAP_WIDTH_INVALID:
                return "input map width invalid";
            case Const.TRANSFORM_CODE_INPUT_MAP_HEIGHT_INVALID:
                return "input map height invalid";
            case Const.TRANSFORM_CODE_OUTPUT_MAP_INDEX_INVALID:
                return "output map index invalid";
            case 416:
                return "output map invalid";
            case Const.TRANSFORM_CODE_OUTPUT_MAP_WIDTH_INVALID:
                return Const.TRANSFORM_MSG_OUTPUT_MAP_WIDTH_INVALID;
            case Const.TRANSFORM_CODE_OUTPUT_MAP_HEIGHT_INVALID:
                return Const.TRANSFORM_MSG_OUTPUT_MAP_HEIGHT_INVALID;
            case Const.TRANSFORM_CODE_TRANSFORM_PARAM_INVALID:
                return Const.TRANSFORM_MSG_TRANSFORM_PARAM_INVALID;
            case 420:
                return Const.TRANSFORM_MSG_DRAWER_NULL;
            case 421:
                return Const.TRANSFORM_MSG_MATRIX_INVERT_ERROR;
            case 422:
                return Const.TRANSFORM_MSG_VIEWPORT_SIZE_INVALID;
            case 423:
                return Const.TRANSFORM_MSG_INPUT_DYNAMIC_RANGE_SCHEME_INVALID;
            default:
                return onb.a("Excepted error (code: ", i, ")");
        }
    }

    private Quadruple<RectF, Matrix, RectF, Pose>[] getTransformArguments(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i, int[] iArr, int[] iArr2) {
        boolean z;
        String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null);
        try {
            RectF rectF = (RectF) iPluginArgumentsAccessor.getArg("key_transform_display_bounds", null);
            float[] fArr = (float[]) iPluginArgumentsAccessor.getArg("key_transform_matrix", null);
            RectF rectF2 = (RectF) iPluginArgumentsAccessor.getArg("key_transform_clip_rect", null);
            if (rectF == null || fArr == null || rectF2 == null) {
                cj0.f(TAG, "[getTransformArguments] fail: transform param null", null);
                setResultInfo(iPluginArgumentsAccessor, Const.TRANSFORM_CODE_TRANSFORM_PARAM_INVALID);
                return null;
            }
            Matrix matrix = new Matrix(fArr);
            Pose pose = new Pose();
            pose.apply(matrix);
            Quadruple<RectF, Matrix, RectF, Pose>[] quadrupleArr = new Quadruple[i];
            float f = ((float) iArr[0]) / ((float) iArr2[0]);
            float width = rectF.width() / rectF.height();
            if (!(((float) iArr[0]) == rectF.width() && ((float) iArr2[0]) == rectF.height())) {
                if (Math.abs(f - width) < 0.001f) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    RectF rectF3 = new RectF(0.0f, 0.0f, (float) iArr[0], (float) iArr2[0]);
                    float width2 = ((float) ((int) rectF.width())) / ((float) iArr[0]);
                    Matrix matrix2 = new Matrix();
                    matrix2.set(matrix);
                    matrix2.scale(width2, width2, 1.0f);
                    Pose pose2 = new Pose();
                    pose2.setTranslate(pose.getX(), pose.getY(), (int) pose.getZ());
                    pose2.setScale(pose.getScaleX() * width2, pose.getScaleY() * width2, pose.getScaleZ() * width2);
                    pose2.setRotate(pose.getRotate());
                    pose = pose2;
                    rectF = rectF3;
                    matrix = matrix2;
                }
            }
            quadrupleArr[0] = new Quadruple<>(rectF, matrix, rectF2, pose);
            if (Constants.GLOBAL_VALUE_ROAD_DYNAMIC_RANGE_HDR.equals(strArr[0]) && i == 2) {
                RectF rectF4 = new RectF(0.0f, 0.0f, (float) iArr[1], (float) iArr2[1]);
                float f2 = ((float) iArr[0]) / ((float) iArr[1]);
                Matrix matrix3 = new Matrix();
                matrix3.set(matrix);
                matrix3.scale(f2, f2, 1.0f);
                Pose pose3 = new Pose();
                pose3.setTranslate(pose.getX(), pose.getY(), (int) pose.getZ());
                pose3.setScale(pose.getScaleX() * f2, pose.getScaleY() * f2, pose.getScaleZ() * f2);
                pose3.setRotate(pose.getRotate());
                quadrupleArr[1] = new Quadruple<>(rectF4, matrix3, rectF2, pose3);
            }
            return quadrupleArr;
        } catch (Exception e) {
            yge.b(e, new StringBuilder("[getTransformArguments] fail: "), TAG, null);
            setResultInfo(iPluginArgumentsAccessor, Const.TRANSFORM_CODE_TRANSFORM_PARAM_INVALID);
            return null;
        }
    }

    private OpenGlUtil.ColorFormat pixelFormatToColorFormat(int i) {
        if (i == 1) {
            return OpenGlUtil.ColorFormat.ALPHA_8;
        }
        if (i == 5) {
            return OpenGlUtil.ColorFormat.ARGB_8888;
        }
        if (i != 6) {
            return OpenGlUtil.ColorFormat.NONE;
        }
        return OpenGlUtil.ColorFormat.ARGB_F16;
    }

    private void setInputSourceMap(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull String[] strArr, @NonNull String[] strArr2) {
        int length = strArr.length;
        int[] iArr = new int[length];
        int[][] iArr2 = new int[length];
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_EDIT_SCHEME, null);
        this.mIsUltraHDR = false;
        for (int i = 0; i < length; i++) {
            if (!Constants.GLOBAL_VALUE_ROAD_DYNAMIC_RANGE_HDR.equals(strArr[i]) || !IPluginMetaDelegate.HdrEditScheme.EDIT_SCHEME_INDEPENDENT.equals(str)) {
                if (Constants.GLOBAL_VALUE_ROAD_DYNAMIC_RANGE_HDR.equals(strArr[i]) && IPluginMetaDelegate.HdrScheme.SCHEME_ULTRA_HDR.equals(strArr2[i])) {
                    this.mIsUltraHDR = true;
                }
                iArr[i] = 1;
                iArr2[i] = new int[]{0};
                arrayList.add(Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
                arrayList2.add(Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY);
            } else {
                if (IPluginMetaDelegate.HdrScheme.SCHEME_ULTRA_HDR.equals(strArr2[i])) {
                    this.mIsUltraHDR = true;
                }
                iArr[i] = 2;
                iArr2[i] = new int[]{0, 1};
                arrayList.addAll(Arrays.asList(Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE));
                arrayList2.addAll(Arrays.asList(Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY, Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_GAIN));
            }
        }
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, iArr);
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, iArr2);
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, (String[]) arrayList.toArray(new String[0]));
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_SEMANTIC, (String[]) arrayList2.toArray(new String[0]));
    }

    private void setOutputSourceDynamic(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null);
        if (strArr != null && strArr.length > 0) {
            iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE, strArr[0]);
        }
        String[] strArr2 = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, null);
        if (strArr2 != null && strArr2.length > 0) {
            iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, strArr2[0]);
        }
        String[] strArr3 = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, null);
        if (strArr3 != null && strArr3.length > 0) {
            iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, strArr3[0]);
        }
    }

    private boolean setOutputSourceMap(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, null);
        int sum = Arrays.stream(iArr).sum();
        int i = iArr[0];
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_COUNT, Integer.valueOf(i));
        int[] iArr2 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_FORMAT, null);
        if (!checkInputSourceMapFormat(iArr2, iPluginArgumentsAccessor, sum)) {
            return false;
        }
        int[] iArr3 = new int[i];
        System.arraycopy(iArr2, 0, iArr3, 0, i);
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_FORMAT, iArr3);
        int[][] iArr4 = (int[][]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, null);
        if (!checkInputSourceMapIndex(iArr4, iPluginArgumentsAccessor, sum)) {
            return false;
        }
        int[] iArr5 = iArr4[0];
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_INDEX, iArr5);
        String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, null);
        if (!checkInputSourceMapPackage(strArr, iPluginArgumentsAccessor, sum)) {
            return false;
        }
        if (!Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE.equals(strArr[iArr5[0]])) {
            setResultInfo(iPluginArgumentsAccessor, 403);
            return false;
        }
        String[] strArr2 = new String[i];
        System.arraycopy(strArr, 0, strArr2, 0, i);
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_PACKAGE, strArr2);
        String[] strArr3 = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_SEMANTIC, null);
        if (!checkInputSourceMapSemantic(strArr3, iPluginArgumentsAccessor, sum)) {
            return false;
        }
        String[] strArr4 = new String[i];
        System.arraycopy(strArr3, 0, strArr4, 0, i);
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_SEMANTIC, strArr4);
        return setOutputSourceMapSize(iPluginArgumentsAccessor);
    }

    private boolean setOutputSourceMapSize(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Quadruple<RectF, Matrix, RectF, Pose>[] transformArguments;
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, null);
        int sum = Arrays.stream(iArr).sum();
        int i = iArr[0];
        int[] iArr2 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_WIDTH, null);
        int[] iArr3 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_HEIGHT, null);
        if (!checkSourceMapSize(iArr2, iArr3, iPluginArgumentsAccessor, sum, 0) || (transformArguments = getTransformArguments(iPluginArgumentsAccessor, i, iArr2, iArr3)) == null) {
            return false;
        }
        int[] iArr4 = new int[i];
        int[] iArr5 = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            Size calculateOutputSize = calculateOutputSize(iPluginArgumentsAccessor, transformArguments[i2].getSecond(), transformArguments[i2].getThird(), iArr2[i2], iArr3[i2]);
            if (calculateOutputSize == null) {
                return false;
            }
            int width = calculateOutputSize.getWidth();
            int height = calculateOutputSize.getHeight();
            if (width <= height) {
                iArr4[i2] = getAlignedStrideUpToMultipleOf2(width);
                iArr5[i2] = getAlignedStrideDownToMultipleOf2(height);
            } else {
                iArr4[i2] = getAlignedStrideDownToMultipleOf2(width);
                iArr5[i2] = getAlignedStrideUpToMultipleOf2(height);
            }
        }
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, iArr4);
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, iArr5);
        return true;
    }

    private void setResultInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, Integer.valueOf(i));
        String errorMessage = getErrorMessage(i);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, errorMessage);
        if (i != 0) {
            String str = TAG;
            cj0.f(str, i + EventType.EventAssociationExtra.JOINT + errorMessage, null);
        }
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean cancel(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        cj0.c(TAG, TrackHelper.KEY_CANCEL);
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean execute(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, "");
        if (TextUtils.isEmpty(str)) {
            setResultInfo(iPluginArgumentsAccessor, 401);
            return false;
        }
        str.getClass();
        if (!str.equals("cmd_transform_draw")) {
            setResultInfo(iPluginArgumentsAccessor, 402);
            return false;
        }
        TransformIO[] checkAndGetTransformIO = checkAndGetTransformIO(iPluginArgumentsAccessor);
        if (checkAndGetTransformIO == null) {
            return false;
        }
        for (TransformIO transformIO : checkAndGetTransformIO) {
            if (!drawTexture(iPluginArgumentsAccessor, transformIO)) {
                return false;
            }
        }
        setResultInfo(iPluginArgumentsAccessor, 0);
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public String getAlgoPluginName() {
        return this.mContext.getMeta().getName();
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getInputInfo(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (iPluginArgumentsAccessor == null) {
            cj0.f(TAG, "[getInputInfo] fail: accessor is null", null);
            return false;
        }
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, "");
        if (iyl.a(str)) {
            setResultInfo(iPluginArgumentsAccessor, 401);
            return false;
        }
        str.getClass();
        if (!str.equals("cmd_transform_draw")) {
            setResultInfo(iPluginArgumentsAccessor, 402);
            return false;
        }
        int intValue = ((Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COUNT, 0)).intValue();
        if (intValue != 1) {
            setResultInfo(iPluginArgumentsAccessor, Const.TRANSFORM_CODE_ROAD_COUNT_INVALID);
            return false;
        }
        String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null);
        if (!checkInputSourceDynamicRange(strArr, iPluginArgumentsAccessor, intValue)) {
            return false;
        }
        String[] strArr2 = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, null);
        if (!checkInputSourceDynamicRangeScheme(strArr, iPluginArgumentsAccessor, intValue)) {
            return false;
        }
        setInputSourceMap(iPluginArgumentsAccessor, strArr, strArr2);
        setResultInfo(iPluginArgumentsAccessor, 0);
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getOutputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, "");
        if (iyl.a(str)) {
            setResultInfo(iPluginArgumentsAccessor, 401);
            return false;
        }
        str.getClass();
        if (!str.equals("cmd_transform_draw")) {
            setResultInfo(iPluginArgumentsAccessor, 402);
            return false;
        }
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_COUNT, 1);
        setOutputSourceDynamic(iPluginArgumentsAccessor);
        if (!setOutputSourceMap(iPluginArgumentsAccessor)) {
            return false;
        }
        HashMap hashMap = (HashMap) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_HDR_INFO, null);
        if (hashMap != null) {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_HDR_INFO, hashMap);
        }
        ColorSpace[] colorSpaceArr = (ColorSpace[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COLOR_SPACE, null);
        if (colorSpaceArr != null) {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_COLOR_SPACE, colorSpaceArr);
        }
        setResultInfo(iPluginArgumentsAccessor, 0);
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean hasInitialized() {
        String str = TAG;
        cj0.c(str, "hasInitialized: " + this.mHasInitialized);
        return this.mHasInitialized;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean initialize(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        cj0.c(TAG, "initialize");
        this.mHasInitialized = true;
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean onBindGL(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (iPluginArgumentsAccessor == null) {
            cj0.f(TAG, "[onBindGL]: accessor is null", null);
            return false;
        }
        cj0.c(TAG, "onBindGL");
        if (this.mDrawer != null) {
            return true;
        }
        this.mDrawer = new TransformDrawer();
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean onUnbindGL(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        cj0.c(TAG, "onUnbindGL");
        TransformDrawer transformDrawer = this.mDrawer;
        if (transformDrawer == null) {
            return true;
        }
        transformDrawer.destroy();
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public void release() {
    }
}
