package com.oplus.aiunit.core.base;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.Image;
import androidx.annotation.NonNull;
import com.oplus.aisubsystem.core.client.AiRequest;
import com.oplus.aiunit.core.FrameUnit;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.callback.IAIMessenger;
import com.oplus.aiunit.core.callback.IProcessCallback;
import com.oplus.aiunit.core.data.ParamsKt;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.protocol.common.ImageFormat;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.vision.it1;
import java.nio.ByteBuffer;

/* loaded from: classes6.dex */
public class FrameInputSlot extends FrameSlot {
    private static final String DEFAULT_INPUT_TAG = "input_0";
    public static final int ERROR_APPLY_FAILED = -2;
    public static final int ERROR_PARAM_INVALID = -1;
    public static final int ERROR_YUV_TRANS_FAILED = -3;
    private static final String INPUT_TAG_PREFIX = "input_";
    public static final String INPUT_TYPE_DOUBLE_ARRAY = "double_array";
    public static final String INPUT_TYPE_DOUBLE_ARRAY_2D = "double_array_2D";
    public static final String INPUT_TYPE_FLOAT_ARRAY = "float_array";
    public static final String INPUT_TYPE_FLOAT_ARRAY_2D = "float_array_2D";
    public static final String INPUT_TYPE_INT_ARRAY = "int_array";
    public static final String INPUT_TYPE_INT_ARRAY_2D = "int_array_2D";
    private static final String TAG = "FrameInputSlot";
    protected String mJsonSource = "";
    private final ParamPackage mParamPackage = new ParamPackage();
    private ErrorCode mErrorCode = ErrorCode.kErrorNone;

    public FrameInputSlot(AIContext aIContext) {
        super(aIContext);
    }

    public ParamPackage getCustomParam() {
        return this.mParamPackage;
    }

    public ErrorCode getErrorCode() {
        return this.mErrorCode;
    }

    public String getJsonSource() {
        return this.mJsonSource;
    }

    public int setBitmap(Bitmap bitmap, String str, Boolean bool) {
        if (bitmap == null || bitmap.isRecycled()) {
            AILog.w(TAG, "set bitmap is null.");
            return -1;
        }
        AIContext aIContext = getAIContext();
        if (aIContext == null) {
            AILog.e(TAG, "ai context is null");
            return -1;
        }
        FrameUnit applyFrameUnit = aIContext.applyFrameUnit(bitmap.getByteCount());
        if (applyFrameUnit == null) {
            AILog.e(TAG, "frame unit apply failed.");
            return -2;
        }
        applyFrameUnit.setTag(str);
        applyFrameUnit.setFlag(1);
        if (bool.booleanValue() || bitmap.getConfig() == Bitmap.Config.HARDWARE) {
            AILog.i(TAG, "set binder bitmap");
            applyFrameUnit.setBinderBitmap(bitmap);
        }
        applyFrameUnit.receiveBitmap(bitmap);
        return addFrameUnit(applyFrameUnit);
    }

    public void setCustomParam(String str, String str2) {
        ParamPackage paramPackage = this.mParamPackage;
        paramPackage.setParam("custom::" + str, str2);
    }

    public int setData(byte[] bArr, int i, int i2, ImageFormat imageFormat, String str) {
        if (bArr == null || bArr.length == 0 || i <= 0 || i2 <= 0) {
            AILog.e(TAG, "invalid target data!");
            return -1;
        }
        AIContext aIContext = getAIContext();
        if (aIContext == null) {
            AILog.e(TAG, "setData aiContext is null");
            return -1;
        }
        FrameUnit applyFrameUnit = aIContext.applyFrameUnit(bArr.length);
        if (applyFrameUnit == null) {
            AILog.e(TAG, "setData applyFrameUnit failed.");
            return -2;
        }
        applyFrameUnit.setImageFormatDirectly(imageFormat);
        applyFrameUnit.setTag(str);
        applyFrameUnit.setFlag(1);
        applyFrameUnit.setWidth(i);
        applyFrameUnit.setHeight(i2);
        applyFrameUnit.setData(bArr);
        return addFrameUnit(applyFrameUnit);
    }

    public int setDoubleArray(double[] dArr) {
        if (dArr == null || dArr.length == 0) {
            AILog.e(TAG, "setDoubleArray invalid target data!");
            return -1;
        }
        AIContext aIContext = getAIContext();
        if (aIContext == null) {
            AILog.e(TAG, "setDoubleArray aiContext is null");
            return -1;
        }
        FrameUnit findFrameUnitByTag = findFrameUnitByTag(INPUT_TYPE_DOUBLE_ARRAY);
        if (findFrameUnitByTag == null || findFrameUnitByTag.getBufferSize() == 0 || !findFrameUnitByTag.match(dArr.length, 1, 8)) {
            removeFrameUnit(INPUT_TYPE_DOUBLE_ARRAY);
            FrameUnit applyFrameUnit = aIContext.applyFrameUnit(dArr.length * 8);
            if (applyFrameUnit == null) {
                AILog.e(TAG, "setDoubleArray applyFrameUnit failed.");
                return -2;
            }
            applyFrameUnit.setTag(INPUT_TYPE_DOUBLE_ARRAY);
            applyFrameUnit.setFlag(1);
            applyFrameUnit.setWidth(dArr.length);
            applyFrameUnit.setHeight(1);
            applyFrameUnit.setChannel(8);
            applyFrameUnit.setSpecialDataDoubleArray(dArr);
            return addFrameUnit(applyFrameUnit);
        }
        try {
            findFrameUnitByTag.setSpecialDataDoubleArray(dArr);
            return 0;
        } catch (Exception e) {
            it1.b(e, new StringBuilder("setDoubleArray failed. frameUnit size is invalid:"), TAG);
            return -1;
        }
    }

    public int setDoubleArray2D(double[][] dArr) {
        if (dArr == null || dArr.length == 0) {
            AILog.e(TAG, "setDoubleArray2D invalid target data!");
            return -1;
        }
        AIContext aIContext = getAIContext();
        if (aIContext == null) {
            AILog.e(TAG, "setDoubleArray2D aiContext is null");
            return -1;
        }
        FrameUnit findFrameUnitByTag = findFrameUnitByTag(INPUT_TYPE_DOUBLE_ARRAY_2D);
        int length = dArr.length;
        int length2 = dArr[0].length;
        if (findFrameUnitByTag == null || findFrameUnitByTag.getBufferSize() == 0 || !findFrameUnitByTag.match(length, length2, 8)) {
            removeFrameUnit(INPUT_TYPE_DOUBLE_ARRAY_2D);
            FrameUnit applyFrameUnit = aIContext.applyFrameUnit(length * length2 * 8);
            if (applyFrameUnit == null) {
                AILog.e(TAG, "setDoubleArray2D applyFrameUnit failed.");
                return -2;
            }
            applyFrameUnit.setTag(INPUT_TYPE_DOUBLE_ARRAY_2D);
            applyFrameUnit.setFlag(1);
            applyFrameUnit.setWidth(length);
            applyFrameUnit.setHeight(length2);
            applyFrameUnit.setChannel(8);
            applyFrameUnit.setSpecialDataDoubleArray2D(dArr);
            return addFrameUnit(applyFrameUnit);
        }
        try {
            findFrameUnitByTag.setSpecialDataDoubleArray2D(dArr);
            return 0;
        } catch (Exception e) {
            it1.b(e, new StringBuilder("setDoubleArray2D failed. frameUnit size is invalid:"), TAG);
            return -1;
        }
    }

    public void setError(ErrorCode errorCode) {
        this.mErrorCode = errorCode;
    }

    public int setFloatArray(float[] fArr) {
        if (fArr == null || fArr.length == 0) {
            AILog.e(TAG, "setFloatArray invalid target data!");
            return -1;
        }
        AIContext aIContext = getAIContext();
        if (aIContext == null) {
            AILog.e(TAG, "setFloatArray aiContext is null");
            return -1;
        }
        FrameUnit findFrameUnitByTag = findFrameUnitByTag(INPUT_TYPE_FLOAT_ARRAY);
        if (findFrameUnitByTag == null || findFrameUnitByTag.getBufferSize() == 0 || !findFrameUnitByTag.match(fArr.length, 1, 4)) {
            removeFrameUnit(INPUT_TYPE_FLOAT_ARRAY);
            FrameUnit applyFrameUnit = aIContext.applyFrameUnit(fArr.length * 4);
            if (applyFrameUnit == null) {
                AILog.e(TAG, "setFloatArray applyFrameUnit failed.");
                return -2;
            }
            applyFrameUnit.setTag(INPUT_TYPE_FLOAT_ARRAY);
            applyFrameUnit.setFlag(1);
            applyFrameUnit.setWidth(fArr.length);
            applyFrameUnit.setHeight(1);
            applyFrameUnit.setChannel(4);
            applyFrameUnit.setSpecialDataFloatArray(fArr);
            return addFrameUnit(applyFrameUnit);
        }
        try {
            findFrameUnitByTag.setSpecialDataFloatArray(fArr);
            return 0;
        } catch (Exception e) {
            it1.b(e, new StringBuilder("setFloatArray failed. frameUnit size is invalid:"), TAG);
            return -1;
        }
    }

    public int setFloatArray2D(float[][] fArr) {
        if (fArr == null || fArr.length == 0) {
            AILog.e(TAG, "setFloatArray2D invalid target data!");
            return -1;
        }
        AIContext aIContext = getAIContext();
        if (aIContext == null) {
            AILog.e(TAG, "setFloatArray2D aiContext is null");
            return -1;
        }
        FrameUnit findFrameUnitByTag = findFrameUnitByTag(INPUT_TYPE_FLOAT_ARRAY_2D);
        int length = fArr.length;
        int length2 = fArr[0].length;
        if (findFrameUnitByTag == null || findFrameUnitByTag.getBufferSize() == 0 || !findFrameUnitByTag.match(length, length2, 4)) {
            removeFrameUnit(INPUT_TYPE_FLOAT_ARRAY_2D);
            FrameUnit applyFrameUnit = aIContext.applyFrameUnit(length * length2 * 4);
            if (applyFrameUnit == null) {
                AILog.e(TAG, "setFloatArray2D applyFrameUnit failed.");
                return -2;
            }
            applyFrameUnit.setTag(INPUT_TYPE_FLOAT_ARRAY_2D);
            applyFrameUnit.setFlag(1);
            applyFrameUnit.setWidth(length);
            applyFrameUnit.setHeight(length2);
            applyFrameUnit.setChannel(4);
            applyFrameUnit.setSpecialDataFloatArray2D(fArr);
            return addFrameUnit(applyFrameUnit);
        }
        try {
            findFrameUnitByTag.setSpecialDataFloatArray2D(fArr);
            return 0;
        } catch (Exception e) {
            it1.b(e, new StringBuilder("setFloatArray2D failed. frameUnit size is invalid:"), TAG);
            return -1;
        }
    }

    public int setFragmentBitmap(FrameUnit frameUnit, Bitmap bitmap, String str) {
        if (bitmap == null || bitmap.isRecycled()) {
            AILog.w(TAG, "set bitmap is null.");
            return -1;
        } else if (getAIContext() == null) {
            AILog.e(TAG, "ai context is null");
            return -1;
        } else {
            FrameUnit frameUnit2 = new FrameUnit(frameUnit, bitmap);
            frameUnit2.setTag(str);
            return addFrameUnit(frameUnit2);
        }
    }

    public int setIntArray(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            AILog.e(TAG, "setIntArray invalid target data!");
            return -1;
        }
        AIContext aIContext = getAIContext();
        if (aIContext == null) {
            AILog.e(TAG, "setIntArray aiContext is null");
            return -1;
        }
        FrameUnit findFrameUnitByTag = findFrameUnitByTag(INPUT_TYPE_INT_ARRAY);
        if (findFrameUnitByTag == null || findFrameUnitByTag.getBufferSize() == 0 || !findFrameUnitByTag.match(iArr.length, 1, 4)) {
            removeFrameUnit(INPUT_TYPE_INT_ARRAY);
            FrameUnit applyFrameUnit = aIContext.applyFrameUnit(iArr.length * 4);
            if (applyFrameUnit == null) {
                AILog.e(TAG, "setIntArray applyFrameUnit failed.");
                return -2;
            }
            applyFrameUnit.setTag(INPUT_TYPE_INT_ARRAY);
            applyFrameUnit.setFlag(1);
            applyFrameUnit.setWidth(iArr.length);
            applyFrameUnit.setHeight(1);
            applyFrameUnit.setChannel(4);
            applyFrameUnit.setSpecialDataIntArray(iArr);
            return addFrameUnit(applyFrameUnit);
        }
        try {
            findFrameUnitByTag.setSpecialDataIntArray(iArr);
            return 0;
        } catch (Exception e) {
            it1.b(e, new StringBuilder("setIntArray failed. frameUnit size is invalid:"), TAG);
            return -1;
        }
    }

    public int setIntArray2D(int[][] iArr) {
        if (iArr == null || iArr.length == 0) {
            AILog.e(TAG, "setIntArray2D invalid target data!");
            return -1;
        }
        AIContext aIContext = getAIContext();
        if (aIContext == null) {
            AILog.e(TAG, "setIntArray2D aiContext is null");
            return -1;
        }
        FrameUnit findFrameUnitByTag = findFrameUnitByTag(INPUT_TYPE_INT_ARRAY_2D);
        int length = iArr.length;
        int length2 = iArr[0].length;
        if (findFrameUnitByTag == null || findFrameUnitByTag.getBufferSize() == 0 || !findFrameUnitByTag.match(length, length2, 4)) {
            removeFrameUnit(INPUT_TYPE_INT_ARRAY_2D);
            FrameUnit applyFrameUnit = aIContext.applyFrameUnit(length * length2 * 4);
            if (applyFrameUnit == null) {
                AILog.e(TAG, "setIntArray2D applyFrameUnit failed.");
                return -2;
            }
            applyFrameUnit.setTag(INPUT_TYPE_INT_ARRAY_2D);
            applyFrameUnit.setFlag(1);
            applyFrameUnit.setWidth(length);
            applyFrameUnit.setHeight(length2);
            applyFrameUnit.setChannel(4);
            applyFrameUnit.setSpecialDataIntArray2D(iArr);
            return addFrameUnit(applyFrameUnit);
        }
        try {
            findFrameUnitByTag.setSpecialDataIntArray2D(iArr);
            return 0;
        } catch (Exception e) {
            it1.b(e, new StringBuilder("setIntArray2D failed. frameUnit size is invalid:"), TAG);
            return -1;
        }
    }

    public void setJsonSource(String str) {
        this.mJsonSource = str;
    }

    public void setMessenger(IAIMessenger iAIMessenger) {
        this.mParamPackage.setParam(ParamsKt.PARAM_KEY_CLIENT_MESSENGER, iAIMessenger);
    }

    public <E> void setParam(String str, E e) {
        this.mParamPackage.setParam(str, e);
    }

    public void setParamBoolean(String str, Boolean bool) {
        this.mParamPackage.setParam(str, bool);
    }

    public void setParamInt(String str, int i) {
        this.mParamPackage.setParam(str, Integer.valueOf(i));
    }

    public void setParamString(String str, String str2) {
        this.mParamPackage.setParam(str, str2);
    }

    public void setProcessCallback(IProcessCallback iProcessCallback) {
        try {
            ParamPackage paramPackage = this.mParamPackage;
            paramPackage.setParam(AiRequest.PARAM_KEY_PROCESS_CALLBACK_NAME + iProcessCallback.name(), iProcessCallback);
        } catch (Exception e) {
            AILog.e(TAG, "setProcessCallback: " + e);
        }
    }

    public int setTargetBitmap(Bitmap bitmap) {
        cleanExistFrameUnit();
        return transErrorCode(setBitmap(bitmap, DEFAULT_INPUT_TAG, Boolean.FALSE)).value();
    }

    public int setTargetData(byte[] bArr, int i, int i2, ImageFormat imageFormat) {
        cleanExistFrameUnit();
        if (ImageFormat.isYUV(imageFormat.value())) {
            i2 = (i2 * 3) / 2;
        }
        return transErrorCode(setData(bArr, i, i2, imageFormat, DEFAULT_INPUT_TAG)).value();
    }

    public int setTargetImage(@NonNull Image image) {
        int format = image.getFormat();
        ImageFormat imageFormat = ImageFormat.YUV_420_888;
        if (format != imageFormat.value()) {
            AILog.e(TAG, "setTargetImage format " + format + "not support");
            ErrorCode errorCode = ErrorCode.kErrorInvalidParam;
            setError(errorCode);
            return errorCode.value();
        }
        AILog.d(TAG, "setTargetImage with image");
        Image.Plane[] planes = image.getPlanes();
        if (planes.length >= 3) {
            return setTargetImage(image.getWidth(), image.getHeight(), imageFormat, image.getCropRect(), planes[0].getBuffer(), planes[1].getBuffer(), planes[2].getBuffer(), planes[0].getRowStride(), planes[1].getRowStride());
        }
        ErrorCode errorCode2 = ErrorCode.kErrorInvalidParam;
        setError(errorCode2);
        return errorCode2.value();
    }

    public ErrorCode transErrorCode(int i) {
        if (i == -3) {
            setError(ErrorCode.kErrorIOError);
        } else if (i == -2) {
            setError(ErrorCode.kErrorNoBufferSpace);
        } else if (i != -1) {
            setError(ErrorCode.kErrorNone);
        } else {
            setError(ErrorCode.kErrorInvalidParam);
        }
        return getErrorCode();
    }

    public int setTargetBitmap(Bitmap bitmap, Boolean bool) {
        cleanExistFrameUnit();
        return transErrorCode(setBitmap(bitmap, DEFAULT_INPUT_TAG, bool)).value();
    }

    public int setTargetBitmap(Bitmap bitmap, int i, Boolean bool) {
        cleanExistFrameUnit();
        return transErrorCode(setBitmap(bitmap, INPUT_TAG_PREFIX + i, bool)).value();
    }

    public int setTargetBitmap(Bitmap bitmap, String str, Boolean bool) {
        cleanExistFrameUnit();
        return transErrorCode(setBitmap(bitmap, str, bool)).value();
    }

    public int setTargetImage(int i, int i2, ImageFormat imageFormat, Rect rect, @NonNull ByteBuffer byteBuffer, @NonNull ByteBuffer byteBuffer2, @NonNull ByteBuffer byteBuffer3, int i3, int i4) {
        if (imageFormat != ImageFormat.YUV_420_888) {
            AILog.e(TAG, "setTargetImage format " + imageFormat + "not support");
            ErrorCode errorCode = ErrorCode.kErrorInvalidParam;
            setError(errorCode);
            return errorCode.value();
        }
        cleanExistFrameUnit();
        AILog.d(TAG, "setTargetImage with buffer: " + i + ", " + i2 + ". " + imageFormat);
        int[] iArr = new int[4];
        if (rect != null) {
            iArr[0] = rect.left;
            iArr[1] = rect.top;
            iArr[2] = rect.right;
            iArr[3] = rect.bottom;
        }
        try {
            return transErrorCode(setData(FrameUnit.yuv2RGB2(i, i2, iArr, byteBuffer, byteBuffer2, byteBuffer3, i3, i4, 1), i, i2, ImageFormat.RGB, DEFAULT_INPUT_TAG)).value();
        } catch (Throwable th) {
            AILog.e(TAG, "setTargetImage trans err: " + th.getMessage());
            return transErrorCode(-3).value();
        }
    }

    public int setTargetImage(int i, int i2, ImageFormat imageFormat, Rect rect, @NonNull byte[] bArr, @NonNull byte[] bArr2, @NonNull byte[] bArr3, int i3, int i4) {
        if (imageFormat != ImageFormat.YUV_420_888) {
            AILog.e(TAG, "setTargetImage format " + imageFormat + "not support");
            ErrorCode errorCode = ErrorCode.kErrorInvalidParam;
            setError(errorCode);
            return errorCode.value();
        }
        cleanExistFrameUnit();
        AILog.d(TAG, "setTargetImage with byte[]: " + i + ", " + i2 + ". " + imageFormat);
        int[] iArr = new int[4];
        if (rect != null) {
            iArr[0] = rect.left;
            iArr[1] = rect.top;
            iArr[2] = rect.right;
            iArr[3] = rect.bottom;
        }
        try {
            return transErrorCode(setData(FrameUnit.yuv2RGB(i, i2, iArr, bArr, bArr2, bArr3, i3, i4, 1), i, i2, ImageFormat.RGB, DEFAULT_INPUT_TAG)).value();
        } catch (Throwable th) {
            AILog.e(TAG, "setTargetImage trans err: " + th.getMessage());
            return transErrorCode(-3).value();
        }
    }
}
