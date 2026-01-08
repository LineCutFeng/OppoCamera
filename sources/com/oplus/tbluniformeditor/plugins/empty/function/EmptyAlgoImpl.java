package com.oplus.tbluniformeditor.plugins.empty.function;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.iyl;
import com.oplus.aiunit.vision.onb;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.tbluniformeditor.plugins.empty.Const;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.PluginContext;

/* loaded from: classes2.dex */
public class EmptyAlgoImpl implements IPluginFuncDelegate {
    private static final int ROAD_COUNT = 1;
    private static final int ROAD_MAP_COUNT = 1;
    private static final String TAG = e93.d("EmptyAlgoImpl");
    private final PluginContext mContext;
    private volatile boolean mHasInitialized = false;

    private EmptyAlgoImpl(@NonNull PluginContext pluginContext) {
        this.mContext = pluginContext;
    }

    private boolean checkInputSourceMapSize(int[] iArr, int[] iArr2, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr == null || iArr.length != i) {
            setResultInfo(iPluginArgumentsAccessor, 1104);
            return false;
        } else if (iArr2 != null && iArr2.length == i) {
            return true;
        } else {
            setResultInfo(iPluginArgumentsAccessor, 1105);
            return false;
        }
    }

    private boolean checkOutputSourceMap(Object[] objArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (objArr != null && objArr.length == i) {
            return true;
        }
        setResultInfo(iPluginArgumentsAccessor, Const.EMPTY_CODE_OUTPUT_MAP_INVALID);
        return false;
    }

    private boolean checkOutputSourceMapIndex(int[] iArr, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        if (iArr != null && iArr.length == i) {
            return true;
        }
        setResultInfo(iPluginArgumentsAccessor, Const.EMPTY_CODE_OUTPUT_MAP_INDEX_INVALID);
        return false;
    }

    private String getErrorMessage(int i) {
        if (i == 0) {
            return "success";
        }
        switch (i) {
            case 1101:
                return "command null";
            case 1102:
                return "unsupported command";
            case 1103:
                return "road count invalid";
            case 1104:
                return "input map width invalid";
            case 1105:
                return "input map height invalid";
            case Const.EMPTY_CODE_OUTPUT_MAP_INDEX_INVALID:
                return "output map index invalid";
            case Const.EMPTY_CODE_OUTPUT_MAP_INVALID:
                return "output map invalid";
            case 1108:
                return Const.EMPTY_MSG_NEW_BITMAP_NULL;
            default:
                return onb.a("Excepted error (code: ", i, ")");
        }
    }

    private Bitmap getOutputBitmap(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        int intValue = ((Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_COUNT, null)).intValue();
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_INDEX, null);
        if (!checkOutputSourceMapIndex(iArr, iPluginArgumentsAccessor, intValue)) {
            return null;
        }
        int i = iArr[0];
        Object[] objArr = (Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP, null);
        if (!checkOutputSourceMap(objArr, iPluginArgumentsAccessor, intValue)) {
            return null;
        }
        return (Bitmap) objArr[i];
    }

    private boolean setInputArguments(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (((Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COUNT, 0)).intValue() != 1) {
            setResultInfo(iPluginArgumentsAccessor, 1103);
            return false;
        }
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, new int[]{1});
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, new int[][]{new int[]{0}});
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, new String[]{"bitmap"});
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY});
        return true;
    }

    private boolean setOutputArguments(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_COUNT, 1);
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
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_COUNT, 1);
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_INDEX, new int[]{0});
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_PACKAGE, new String[]{"bitmap"});
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY});
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_FORMAT, null);
        if (iArr != null && iArr.length > 0) {
            iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_FORMAT, iArr);
        }
        int[] iArr2 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_WIDTH, null);
        int[] iArr3 = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_HEIGHT, null);
        if (!checkInputSourceMapSize(iArr2, iArr3, iPluginArgumentsAccessor, 1)) {
            return false;
        }
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, iArr2);
        iPluginArgumentsAccessor.setStoreAbleArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, iArr3);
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
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean execute(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, "");
        String str2 = TAG;
        cj0.c(str2, "[execute] command: " + str);
        if (TextUtils.isEmpty(str)) {
            setResultInfo(iPluginArgumentsAccessor, 1101);
            return false;
        }
        str.getClass();
        if (!str.equals(Const.EMPTY_CMD_PASS_THROUGH)) {
            setResultInfo(iPluginArgumentsAccessor, 1102);
            return false;
        }
        Bitmap outputBitmap = getOutputBitmap(iPluginArgumentsAccessor);
        if (outputBitmap == null) {
            return false;
        }
        Bitmap bitmap = (Bitmap) iPluginArgumentsAccessor.getArg(Const.EMPTY_KEY_NEW_BITMAP, null);
        if (bitmap == null) {
            setResultInfo(iPluginArgumentsAccessor, 1108);
            return false;
        }
        new Canvas(outputBitmap).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        cj0.c(str2, "[execute] success!");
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
        String str2 = TAG;
        cj0.c(str2, "[getInputInfo] command: " + str);
        if (iyl.a(str)) {
            setResultInfo(iPluginArgumentsAccessor, 1101);
            return false;
        }
        str.getClass();
        if (!str.equals(Const.EMPTY_CMD_PASS_THROUGH)) {
            setResultInfo(iPluginArgumentsAccessor, 1102);
            return false;
        } else if (!setInputArguments(iPluginArgumentsAccessor)) {
            return false;
        } else {
            setResultInfo(iPluginArgumentsAccessor, 0);
            return true;
        }
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getOutputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, "");
        String str2 = TAG;
        cj0.c(str2, "[getOutputInfo] command: " + str);
        if (iyl.a(str)) {
            setResultInfo(iPluginArgumentsAccessor, 1101);
            return false;
        }
        str.getClass();
        if (!str.equals(Const.EMPTY_CMD_PASS_THROUGH)) {
            setResultInfo(iPluginArgumentsAccessor, 1102);
            return false;
        } else if (!setOutputArguments(iPluginArgumentsAccessor)) {
            return false;
        } else {
            setResultInfo(iPluginArgumentsAccessor, 0);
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
    public boolean initialize(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        cj0.c(TAG, "initialize");
        this.mHasInitialized = true;
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public void release() {
    }
}
