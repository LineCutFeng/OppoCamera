package com.oplus.tbluniformeditor.plugins.beauty.function;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.tbluniformeditor.plugins.beauty.data.ArcSourceInfo;
import com.oplus.tbluniformeditor.plugins.beauty.data.Const;
import com.oplus.tbluniformeditor.plugins.beauty.engine.BeautyEngine;
import com.oplus.tbluniformeditor.plugins.beauty.engine.BeautyFacePreProcessEngine;
import com.oplus.tbluniformeditor.plugins.beauty.entry.BeautyEntry;
import com.oplus.tbluniformeditor.plugins.beauty.utils.BeautyUtil;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.PluginContext;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class BeautyAlgoImpl implements IPluginFuncDelegate {
    private static final int BEAUTY_DEBLEMISH_MAX_PROGRESS = 80;
    private static final int BEAUTY_DEPOUCH_MAX_PROGRESS = 88;
    private static final int BEAUTY_ENLARGEMENT_EYE_MAX_PROGRESS = 60;
    private static final int BEAUTY_EYE_BRIGHT_MAX_PROGRESS = 80;
    private static final int BEAUTY_MAX_PROGRESS = 100;
    private static final int BEAUTY_MIDDLE_PROGRESS = 50;
    private static final int BEAUTY_MIN_PROGRESS = 0;
    private static final int BEAUTY_SKIN_BRIGHT_MAX_PROGRESS = 10;
    private static final int BEAUTY_SKIN_SOFTEN_MAX_PROGRESS = 65;
    private static final int BEAUTY_SLENDER_FACE_MAX_PROGRESS = 45;
    private static final int DEFAULT_BEAUTY_PROGRESS = 0;
    private static final float MAX_FLOAT_VALUE = Float.MAX_VALUE;
    private BeautyFacePreProcessEngine mBFEngine;
    private BeautyEngine mBeautyEngine;
    private final PluginContext mContext;
    private static final String TAG = e93.d("BeautyAlgoImpl");
    public static final String[] EFFECTS_INDEX_LIST = {Const.KEY_BEAUTY_SKIN_SOFTEN, Const.KEY_BEAUTY_DEBLEMISH, Const.KEY_BEAUTY_SLENDER_FACE, Const.KEY_BEAUTY_ENLARGEMENT_EYE, Const.KEY_BEAUTY_EYE_BRIGHT, Const.KEY_BEAUTY_DEPOUCH, Const.KEY_BEAUTY_TEETH_WHITE, Const.KEY_BEAUTY_SKIN_BRIGHT};
    private final HashMap<String, BeautyEntry> mArcEffectsMap = new HashMap<>();
    private volatile boolean mHasInitialized = false;
    private volatile boolean mHasCanceled = false;
    private volatile boolean mHasBindGL = false;

    private BeautyAlgoImpl(@NonNull PluginContext pluginContext) {
        this.mContext = pluginContext;
    }

    private void calculateEntryValue(@NonNull BeautyEntry beautyEntry, int i) {
        beautyEntry.setCurrentLevel(beautyEntry.calculateLinerValue(i));
        beautyEntry.setCurrentProgress((int) (((beautyEntry.getOneKeyBeautyMaxProgress() * ((float) i)) / 100.0f) + 0.5f));
    }

    private boolean doBeauty(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull String str, @NonNull ArcSourceInfo arcSourceInfo) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1994837126:
                if (str.equals("cmd_one_key_beauty")) {
                    c = 0;
                    break;
                }
                break;
            case -1701514097:
                if (str.equals("cmd_normal_beauty")) {
                    c = 1;
                    break;
                }
                break;
            case 541007048:
                if (str.equals("cmd_face_detection")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                doOneKeyBeauty(iPluginArgumentsAccessor);
                return true;
            case 1:
                doNormalBeauty(iPluginArgumentsAccessor);
                return true;
            case 2:
                if (this.mBFEngine.hasInitialized()) {
                    if (this.mBFEngine.detectFace(arcSourceInfo.getThumbBitmap()) == 0) {
                        iPluginArgumentsAccessor.setStoreAbleArg("key_face_detection", Boolean.TRUE);
                    } else {
                        iPluginArgumentsAccessor.setStoreAbleArg("key_face_detection", Boolean.FALSE);
                    }
                    return true;
                }
                BeautyUtil.setResultInfo(iPluginArgumentsAccessor, 801);
                return false;
            default:
                BeautyUtil.setResultInfo(iPluginArgumentsAccessor, 802);
                return false;
        }
    }

    private void doNormalBeauty(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String[] strArr = EFFECTS_INDEX_LIST;
        for (String str : strArr) {
            BeautyEntry beautyEntry = this.mArcEffectsMap.get(str);
            if (beautyEntry != null) {
                float floatValue = ((Number) iPluginArgumentsAccessor.getArg(str, Float.valueOf(Float.MAX_VALUE))).floatValue();
                if (floatValue != Float.MAX_VALUE) {
                    beautyEntry.setCurrentProgress((int) (floatValue * 1.0f));
                    beautyEntry.calcLevel();
                }
            }
        }
    }

    private void doOneKeyBeauty(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        int floatValue = (int) (((Number) iPluginArgumentsAccessor.getArg(Const.KEY_BEAUTY_ONE_KEY_BEAUTY, Float.valueOf(0.0f))).floatValue() * 1.0f);
        for (Map.Entry<String, BeautyEntry> entry : this.mArcEffectsMap.entrySet()) {
            BeautyEntry value = entry.getValue();
            calculateEntryValue(value, floatValue);
            value.setBeautyState(BeautyEntry.BeautyState.ENABLE);
            iPluginArgumentsAccessor.setImmediateArg(entry.getKey(), Float.valueOf(((float) value.getCurrentLevel()) * 1.0f));
        }
    }

    private BeautyEntry getBeautyEntry(@NonNull String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1771810195:
                if (str.equals(Const.KEY_BEAUTY_SLENDER_FACE)) {
                    c = 0;
                    break;
                }
                break;
            case -1709206662:
                if (str.equals(Const.KEY_BEAUTY_DEPOUCH)) {
                    c = 1;
                    break;
                }
                break;
            case -1510606005:
                if (str.equals(Const.KEY_BEAUTY_DEBLEMISH)) {
                    c = 2;
                    break;
                }
                break;
            case -770348846:
                if (str.equals(Const.KEY_BEAUTY_TEETH_WHITE)) {
                    c = 3;
                    break;
                }
                break;
            case 24409628:
                if (str.equals(Const.KEY_BEAUTY_SKIN_BRIGHT)) {
                    c = 4;
                    break;
                }
                break;
            case 508257653:
                if (str.equals(Const.KEY_BEAUTY_SKIN_SOFTEN)) {
                    c = 5;
                    break;
                }
                break;
            case 629526184:
                if (str.equals(Const.KEY_BEAUTY_EYE_BRIGHT)) {
                    c = 6;
                    break;
                }
                break;
            case 1442980898:
                if (str.equals(Const.KEY_BEAUTY_ENLARGEMENT_EYE)) {
                    c = 7;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return new BeautyEntry(BeautyEntry.BeautyType.SLENDER_FACE, 0, 100, 50, 0, 45.0f);
            case 1:
                return new BeautyEntry(BeautyEntry.BeautyType.DEPOUCH, 0, 100, 50, 0, 88.0f);
            case 2:
                return new BeautyEntry(BeautyEntry.BeautyType.DEBLEMISH, 0, 100, 50, 0, 80.0f);
            case 3:
                return new BeautyEntry(BeautyEntry.BeautyType.TEETH_WHITE, 0, 100, 50, 0, 100.0f);
            case 4:
                return new BeautyEntry(BeautyEntry.BeautyType.SKIN_BRIGHT, 0, 100, 50, 0, 10.0f);
            case 5:
                return new BeautyEntry(BeautyEntry.BeautyType.SKIN_SOFTEN, 0, 100, 50, 0, 65.0f);
            case 6:
                return new BeautyEntry(BeautyEntry.BeautyType.EYE_BRIGHT, 0, 100, 50, 0, 80.0f);
            case 7:
                return new BeautyEntry(BeautyEntry.BeautyType.ENLARGEMENT_EYE, 0, 100, 50, 0, 60.0f);
            default:
                cj0.f(TAG, "[getBeautyEntry] return null: invalid index", null);
                return null;
        }
    }

    private void initArcEffectsMap() {
        String[] strArr = EFFECTS_INDEX_LIST;
        for (String str : strArr) {
            BeautyEntry beautyEntry = getBeautyEntry(str);
            if (beautyEntry != null) {
                this.mArcEffectsMap.put(str, beautyEntry);
            }
        }
    }

    private boolean onRenderEffects(@NonNull ArcSourceInfo arcSourceInfo) {
        return this.mBeautyEngine.process(this.mBFEngine, arcSourceInfo.getInTexId(), arcSourceInfo.getInSrcWidth(), arcSourceInfo.getInSrcHeight(), arcSourceInfo.getOutTexId(), this.mArcEffectsMap);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean cancel(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        this.mHasCanceled = true;
        BeautyUtil.setResultInfo(iPluginArgumentsAccessor, 0);
        return true;
    }

    public boolean doRecoverFace() {
        if (this.mBeautyEngine == null || !this.mBFEngine.hasInitialized()) {
            return false;
        }
        return this.mBFEngine.recoverFace();
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean execute(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        ArcSourceInfo checkAndGetSourceFromPipeline;
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null);
        if (BeautyUtil.checkCommandError(str, iPluginArgumentsAccessor) || (checkAndGetSourceFromPipeline = BeautyUtil.checkAndGetSourceFromPipeline(iPluginArgumentsAccessor)) == null) {
            return false;
        }
        boolean doBeauty = doBeauty(iPluginArgumentsAccessor, str, checkAndGetSourceFromPipeline);
        if (str.equals("cmd_face_detection") && doBeauty) {
            new Canvas(checkAndGetSourceFromPipeline.getOutputBitmap()).drawBitmap(checkAndGetSourceFromPipeline.getInputBitmap(), 0.0f, 0.0f, (Paint) null);
            BeautyUtil.setResultInfo(iPluginArgumentsAccessor, 0);
            return true;
        } else if (!doBeauty) {
            return false;
        } else {
            if (onRenderEffects(checkAndGetSourceFromPipeline)) {
                BeautyUtil.setResultInfo(iPluginArgumentsAccessor, 0);
                return true;
            }
            BeautyUtil.setResultInfo(iPluginArgumentsAccessor, 801);
            return false;
        }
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
        boolean argFromPipelineDuringGetInputInfo = BeautyUtil.getArgFromPipelineDuringGetInputInfo(iPluginArgumentsAccessor);
        if (argFromPipelineDuringGetInputInfo) {
            BeautyUtil.setArgToPipelineDuringGetInputInfo(iPluginArgumentsAccessor);
        }
        return argFromPipelineDuringGetInputInfo;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getOutputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        boolean argFromPipelineDuringGetOutputInfo = BeautyUtil.getArgFromPipelineDuringGetOutputInfo(iPluginArgumentsAccessor);
        if (argFromPipelineDuringGetOutputInfo) {
            return BeautyUtil.setArgToPipelineDuringGetOutputInfo(iPluginArgumentsAccessor);
        }
        return argFromPipelineDuringGetOutputInfo;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean hasInitialized() {
        return this.mHasInitialized;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean initialize(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (!this.mHasInitialized) {
            this.mBeautyEngine = new BeautyEngine();
            BeautyFacePreProcessEngine beautyFacePreProcessEngine = new BeautyFacePreProcessEngine();
            this.mBFEngine = beautyFacePreProcessEngine;
            if (iPluginArgumentsAccessor == null) {
                cj0.f(TAG, "[initialize] fail: accessor is null", null);
                return false;
            } else if (!beautyFacePreProcessEngine.initEngine() || !this.mBeautyEngine.initEngine()) {
                cj0.f(TAG, "[initialize] fail: NvsEffectSdkContext is null", null);
                return false;
            } else {
                this.mHasInitialized = true;
                initArcEffectsMap();
            }
        }
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean onBindGL(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (!this.mHasBindGL) {
            BeautyFacePreProcessEngine beautyFacePreProcessEngine = this.mBFEngine;
            if (beautyFacePreProcessEngine != null && !beautyFacePreProcessEngine.hasFaces()) {
                this.mHasBindGL = false;
                return true;
            } else if (doRecoverFace()) {
                this.mHasBindGL = true;
                return true;
            }
        }
        return this.mHasBindGL;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean onUnbindGL(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        BeautyEngine beautyEngine = this.mBeautyEngine;
        if (beautyEngine != null) {
            beautyEngine.release();
            this.mBeautyEngine = null;
        }
        BeautyFacePreProcessEngine beautyFacePreProcessEngine = this.mBFEngine;
        if (beautyFacePreProcessEngine != null) {
            beautyFacePreProcessEngine.release();
            this.mBFEngine = null;
        }
        this.mHasInitialized = false;
        return super.onUnbindGL(iPluginArgumentsAccessor);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public void release() {
        this.mHasInitialized = false;
    }
}
