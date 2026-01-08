package com.oplus.tbluniformeditor.plugins.photoframe.function;

import android.opengl.GLES20;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.iyl;
import com.oplus.aiunit.vision.onb;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.tbluniformeditor.common.gl.OpenGlUtil;
import com.oplus.tbluniformeditor.plugins.photoframe.Const;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.PluginContext;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate;

/* loaded from: classes3.dex */
public class PhotoframeAlgoImpl implements IPluginFuncDelegate {
    private static final String TAG = e93.d("PhotoframeAlgoImpl");
    private final PluginContext mContext;
    private int[] mFboIds;
    private volatile boolean mHasInitialized = false;
    private volatile boolean mHasCanceled = false;
    private int mInputFboId = -1;
    private int mOutputFboId = -1;

    private PhotoframeAlgoImpl(@NonNull PluginContext pluginContext) {
        this.mContext = pluginContext;
    }

    private boolean checkAndBindFBO(int i, int i2) {
        if (i == -1 || i2 == -1) {
            cj0.f(TAG, "input or output texture id invalid", null);
            return false;
        }
        if (this.mInputFboId == -1 || this.mOutputFboId == -1) {
            int[] iArr = new int[2];
            this.mFboIds = iArr;
            GLES20.glGenFramebuffers(2, iArr, 0);
            int[] iArr2 = this.mFboIds;
            this.mInputFboId = iArr2[0];
            this.mOutputFboId = iArr2[1];
        }
        GLES20.glBindFramebuffer(36160, this.mInputFboId);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i, 0);
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glBindFramebuffer(36160, this.mOutputFboId);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i2, 0);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16640);
        GLES20.glBindFramebuffer(36160, 0);
        return true;
    }

    private boolean checkInputSourceMapFormat(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_FORMAT, null);
        if (iArr != null && iArr.length == 1 && iArr[0] == 5) {
            return true;
        }
        setResultInfo(iPluginArgumentsAccessor, 515);
        return false;
    }

    private boolean checkInputSourceRoadCount(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (((Integer) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_COUNT, 0)).intValue() == 1) {
            return true;
        }
        setResultInfo(iPluginArgumentsAccessor, 512);
        return false;
    }

    private boolean checkInputSourceRoadDynamicRange(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null);
        if (strArr != null && strArr.length == 1 && strArr[0].equalsIgnoreCase("sdr")) {
            return true;
        }
        setResultInfo(iPluginArgumentsAccessor, 513);
        return false;
    }

    private boolean checkInputSourceRoadDynamicRangeEditScheme(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_EDIT_SCHEME, null);
        if (str != null && str.equalsIgnoreCase("none")) {
            return true;
        }
        setResultInfo(iPluginArgumentsAccessor, 511);
        return false;
    }

    private boolean checkInputSourceRoadDynamicRangeScheme(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, null);
        if (strArr != null && strArr.length == 1 && strArr[0].equalsIgnoreCase(IPluginMetaDelegate.HdrScheme.SCHEME_HDR_NONE)) {
            return true;
        }
        setResultInfo(iPluginArgumentsAccessor, 514);
        return false;
    }

    private String getErrorMessage(int i) {
        if (i == 0) {
            return Const.MSG_SUCCESS;
        }
        if (i == 550) {
            return Const.MSG_OUTPUT_MAP_INDEX_INVALID;
        }
        if (i == 551) {
            return Const.MSG_OUTPUT_MAP_INVALID;
        }
        switch (i) {
            case 501:
                return Const.MSG_CMD_NULL;
            case 502:
                return Const.MSG_UNSUPPORTED_CMD;
            case 503:
                return Const.MSG_UNSUPPORTED_TYPE;
            case 504:
                return Const.MSG_DRAW_EXCEPTION;
            case 505:
                return Const.MSG_ROAD_COUNT_INVALID;
            case 506:
                return Const.MSG_INPUT_MAP_COUNT_INVALID;
            case 507:
                return Const.MSG_INPUT_MAP_INDEX_NULL;
            case 508:
                return Const.MSG_INPUT_MAP_INDEX_INVALID;
            case 509:
                return Const.MSG_INPUT_MAP_PACKAGE_INVALID;
            case 510:
                return Const.MSG_INPUT_MAP_INVALID;
            case 511:
                return Const.MSG_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_EDIT_SCHEME_INVALID;
            case 512:
                return Const.MSG_INPUT_SOURCE_ROAD_COUNT_INVALID;
            case 513:
                return Const.MSG_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_INVALID;
            case 514:
                return Const.MSG_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME_INVALID;
            case 515:
                return Const.MSG_INPUT_SOURCE_MAP_FORMAT_INVALID;
            default:
                return onb.a("Excepted error (code: ", i, ")");
        }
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
        if (((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, "")).isEmpty()) {
            return false;
        }
        this.mHasCanceled = true;
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean execute(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null);
        if (TextUtils.isEmpty(str)) {
            setResultInfo(iPluginArgumentsAccessor, 501);
            return false;
        }
        int intValue = ((Integer) ((Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP, null))[0]).intValue();
        int intValue2 = ((Integer) ((Object[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP, null))[0]).intValue();
        int intValue3 = ((Integer) iPluginArgumentsAccessor.getArg(Const.KEY_PADDING_HEIGHT, 0)).intValue();
        int i = ((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_WIDTH, null))[0];
        int i2 = ((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_HEIGHT, null))[0];
        int i3 = ((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, null))[0];
        int i4 = ((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, null))[0];
        str.getClass();
        if (!str.equals(Const.CMD_GET)) {
            setResultInfo(iPluginArgumentsAccessor, 502);
            return false;
        } else if (!checkAndBindFBO(intValue, intValue2)) {
            cj0.f(TAG, "checkAndBindFBO failed", null);
            return false;
        } else {
            OpenGlUtil.a(this.mInputFboId, this.mOutputFboId, i, i2, intValue3, i, i2 + intValue3);
            setResultInfo(iPluginArgumentsAccessor, 0);
            return true;
        }
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public String getAlgoPluginName() {
        return this.mContext.getMeta().getName();
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getInputInfo(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (iPluginArgumentsAccessor == null) {
            cj0.f(TAG, "[getInputInfo] in photoframe plugin fail: accessor is null", null);
            return false;
        }
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, "");
        if (iyl.a(str)) {
            cj0.f(TAG, "[getInputInfo] in photoframe plugin fail: command is null", null);
            return false;
        }
        String str2 = TAG;
        cj0.c(str2, "getInputInfo, cmd: " + str);
        str.getClass();
        if (!str.equals(Const.CMD_GET)) {
            setResultInfo(iPluginArgumentsAccessor, 502);
            return false;
        } else if (!checkInputSourceRoadDynamicRangeEditScheme(iPluginArgumentsAccessor) || !checkInputSourceRoadCount(iPluginArgumentsAccessor) || !checkInputSourceRoadDynamicRange(iPluginArgumentsAccessor) || !checkInputSourceRoadDynamicRangeScheme(iPluginArgumentsAccessor) || !checkInputSourceMapFormat(iPluginArgumentsAccessor)) {
            return false;
        } else {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, new int[]{1});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, new int[][]{new int[]{0}});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, new String[]{Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE});
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY});
            return true;
        }
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getOutputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, "");
        if (TextUtils.isEmpty(str)) {
            setResultInfo(iPluginArgumentsAccessor, 501);
            return false;
        }
        String str2 = TAG;
        cj0.c(str2, "getOutputInfo, cmd: " + str);
        str.getClass();
        if (!str.equals(Const.CMD_GET)) {
            setResultInfo(iPluginArgumentsAccessor, 502);
            return false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_COUNT, 1);
        String[] strArr = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE, null);
        if (strArr != null && strArr.length > 0) {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE, strArr[0]);
        }
        String[] strArr2 = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, null);
        if (strArr2 != null && strArr2.length > 0) {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME, strArr2[0]);
        }
        String[] strArr3 = (String[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, null);
        if (strArr3 != null && strArr3.length > 0) {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_DYNAMIC_RANGE_SCHEME_ARGS, strArr3[0]);
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_COUNT, 1);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_INDEX, new int[]{0});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_PACKAGE, new String[]{Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY});
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_FORMAT, null);
        if (iArr != null && iArr.length > 0) {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_FORMAT, iArr);
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_WIDTH, null));
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, new int[]{(((Integer) iPluginArgumentsAccessor.getArg(Const.KEY_PADDING_HEIGHT, 0)).intValue() * 2) + ((int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_HEIGHT, null))[0]});
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean hasInitialized() {
        cj0.c(TAG, "hasInitialized called");
        return this.mHasInitialized;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean initialize(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String str = TAG;
        cj0.c(str, "[initialize] in photoframe plugin: init called");
        if (iPluginArgumentsAccessor == null) {
            cj0.f(str, "[initialize] in photoframe plugin fail: accessor is null", null);
            return false;
        }
        this.mHasInitialized = true;
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean onUnbindGL(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        int[] iArr = this.mFboIds;
        if (iArr == null) {
            return true;
        }
        GLES20.glDeleteFramebuffers(2, iArr, 0);
        this.mInputFboId = -1;
        this.mOutputFboId = -1;
        this.mFboIds = null;
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public void release() {
        cj0.c(TAG, "release called");
    }
}
