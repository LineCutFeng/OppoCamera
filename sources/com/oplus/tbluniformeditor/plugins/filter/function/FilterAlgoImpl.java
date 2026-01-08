package com.oplus.tbluniformeditor.plugins.filter.function;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.iyl;
import com.oplus.dmp.sdk.analyzer.timeextractor.TimeNerCollection;
import com.oplus.tbluniformeditor.common.gl.OpenGlUtil;
import com.oplus.tbluniformeditor.meicam.bean.NveRational;
import com.oplus.tbluniformeditor.meicam.bean.NveSize;
import com.oplus.tbluniformeditor.meicam.bean.NveSourceInfo;
import com.oplus.tbluniformeditor.meicam.bean.asset.NveAssetJsonItem;
import com.oplus.tbluniformeditor.meicam.data.NveRenderInput;
import com.oplus.tbluniformeditor.meicam.editor.NveEditor;
import com.oplus.tbluniformeditor.meicam.effect.NveFx;
import com.oplus.tbluniformeditor.plugins.filter.data.Const;
import com.oplus.tbluniformeditor.plugins.filter.utils.FilterUtil;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.PluginContext;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.text.Typography;

/* loaded from: classes2.dex */
public class FilterAlgoImpl implements IPluginFuncDelegate {
    private static final String FILTER_JSON_FILE_PATH = "tbluniformeditor/filter/tbl_uniform_editor_filter_information.json";
    private static final String FILTER_PACKAGE_DIRECTORY = "tbluniformeditor/filter";
    private static final String TAG = e93.d("FilterAlgoImpl");
    private static final int TBL_PIXEL_FORMAT_RGBA = 2;
    private final PluginContext mContext;
    private NveEditor mEditor;
    private NveFx mFx;
    private final HashMap<String, NveAssetJsonItem> mNveAssetItemsMap = new HashMap<>();
    private final HashMap<String, NveFx> mNveEffectsMap = new HashMap<>();
    private ArrayList<NveAssetJsonItem> mAssetJsonItems = new ArrayList<>();
    private volatile boolean mHasInitialized = false;
    private volatile boolean mHasCanceled = false;

    private FilterAlgoImpl(@NonNull PluginContext pluginContext) {
        this.mContext = pluginContext;
    }

    private boolean doFilter(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull String str) {
        boolean equals = str.equals(Const.CMD_FILTER_LUT);
        Float valueOf = Float.valueOf(0.0f);
        if (equals) {
            String str2 = (String) iPluginArgumentsAccessor.getArg(Const.KEY_FILTER_LUT_PATH, null);
            float floatValue = ((Float) iPluginArgumentsAccessor.getArg(Const.KEY_FILTER_LUT_INTENSITY, valueOf)).floatValue();
            if (iyl.a(str2) || this.mFx == null) {
                return false;
            }
            this.mEditor.removeAllEffects();
            this.mFx.setStringValue(Const.NVE_KEY_LUT_PATH, str2);
            this.mFx.setFilterIntensity(floatValue);
            this.mEditor.addEffect(this.mFx);
            return true;
        }
        String fxKey = getFxKey(str);
        if (fxKey == null) {
            cj0.f(TAG, "[doFilter] fail: invalid command", null);
            return false;
        }
        NveFx nveFx = this.mNveEffectsMap.get(fxKey);
        if (nveFx == null) {
            cj0.f(TAG, "[doFilter] fail: invalid curFxKey", null);
            return false;
        }
        this.mEditor.removeAllEffects();
        nveFx.setFilterIntensity(((Float) iPluginArgumentsAccessor.getArg(fxKey, valueOf)).floatValue());
        this.mEditor.addEffect(nveFx);
        return true;
    }

    private String getFxKey(@NonNull String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -2128530970:
                if (str.equals(Const.CMD_FILTER_FLAMINGO)) {
                    c = 0;
                    break;
                }
                break;
            case -2099007813:
                if (str.equals(Const.CMD_FILTER_CYBERPUNK)) {
                    c = 1;
                    break;
                }
                break;
            case -2096053704:
                if (str.equals(Const.CMD_FILTER_FADE)) {
                    c = 2;
                    break;
                }
                break;
            case -2096053703:
                if (str.equals(Const.CMD_FILTER_CITY)) {
                    c = 3;
                    break;
                }
                break;
            case -2096053702:
                if (str.equals(Const.CMD_FILTER_COOL)) {
                    c = 4;
                    break;
                }
                break;
            case -2068223989:
                if (str.equals(Const.CMD_FILTER_MIST)) {
                    c = 5;
                    break;
                }
                break;
            case -2015672725:
                if (str.equals(Const.CMD_FILTER_VOYAGE)) {
                    c = 6;
                    break;
                }
                break;
            case -1908601300:
                if (str.equals(Const.CMD_FILTER_AUTUMN)) {
                    c = 7;
                    break;
                }
                break;
            case -1835456038:
                if (str.equals(Const.CMD_CAMERA_FILTER_SERENITY)) {
                    c = '\b';
                    break;
                }
                break;
            case -1321618257:
                if (str.equals(Const.CMD_CAMERA_FILTER_EMERALD)) {
                    c = '\t';
                    break;
                }
                break;
            case -1186436459:
                if (str.equals(Const.CMD_FILTER_WARM)) {
                    c = '\n';
                    break;
                }
                break;
            case -1038418475:
                if (str.equals(Const.CMD_FILTER_CONTRAST)) {
                    c = 11;
                    break;
                }
                break;
            case -1029475097:
                if (str.equals(Const.CMD_FILTER_COUNTRY)) {
                    c = '\f';
                    break;
                }
                break;
            case -639922475:
                if (str.equals(Const.CMD_FILTER_SUNSET)) {
                    c = '\r';
                    break;
                }
                break;
            case -530802689:
                if (str.equals(Const.CMD_CAMERA_FILTER_VIVID_COOL)) {
                    c = 14;
                    break;
                }
                break;
            case -530220229:
                if (str.equals(Const.CMD_CAMERA_FILTER_VIVID_WARM)) {
                    c = 15;
                    break;
                }
                break;
            case -420407556:
                if (str.equals(Const.CMD_FILTER_FILM)) {
                    c = 16;
                    break;
                }
                break;
            case -318036004:
                if (str.equals(Const.CMD_FILTER_JIANG_WEN_ONE)) {
                    c = 17;
                    break;
                }
                break;
            case -318036003:
                if (str.equals(Const.CMD_FILTER_JIANG_WEN_TWO)) {
                    c = 18;
                    break;
                }
                break;
            case -155661163:
                if (str.equals(Const.CMD_CAMERA_FILTER_VIVID_LUT)) {
                    c = 19;
                    break;
                }
                break;
            case 393050357:
                if (str.equals(Const.CMD_CAMERA_FILTER_KODAK)) {
                    c = 20;
                    break;
                }
                break;
            case 525435074:
                if (str.equals(Const.CMD_CAMERA_FILTER_GOURMET)) {
                    c = 21;
                    break;
                }
                break;
            case 821425857:
                if (str.equals(Const.CMD_FILTER_FOREST)) {
                    c = 22;
                    break;
                }
                break;
            case 1064156440:
                if (str.equals(Const.CMD_CAMERA_FILTER_RADIANCE)) {
                    c = 23;
                    break;
                }
                break;
            case 1249402432:
                if (str.equals(Const.CMD_FILTER_MODERN)) {
                    c = 24;
                    break;
                }
                break;
            case 1257335184:
                if (str.equals(Const.CMD_CAMERA_FILTER_NEON_2020)) {
                    c = 25;
                    break;
                }
                break;
            case 1270119974:
                if (str.equals(Const.CMD_CAMERA_FILTER_CYBERPUNK)) {
                    c = 26;
                    break;
                }
                break;
            case 1552213773:
                if (str.equals(Const.CMD_CAMERA_FILTER_MORANDI)) {
                    c = 27;
                    break;
                }
                break;
            case 1603688123:
                if (str.equals(Const.CMD_FILTER_FRESH)) {
                    c = 28;
                    break;
                }
                break;
            case 1603688125:
                if (str.equals(Const.CMD_FILTER_CLEAR)) {
                    c = 29;
                    break;
                }
                break;
            case 1603688126:
                if (str.equals(Const.CMD_FILTER_VINTAGE)) {
                    c = 30;
                    break;
                }
                break;
            case 1603688127:
                if (str.equals(Const.CMD_FILTER_BKANDWH)) {
                    c = TimeNerCollection.TIME_SPLIT_CHAR;
                    break;
                }
                break;
            case 1603688128:
                if (str.equals(Const.CMD_FILTER_GRAY)) {
                    c = ' ';
                    break;
                }
                break;
            case 1607487595:
                if (str.equals(Const.CMD_CAMERA_FILTER_FUJI_ETERNA)) {
                    c = '!';
                    break;
                }
                break;
            case 1713000204:
                if (str.equals(Const.CMD_CAMERA_FILTER_BLACK_AND_WHITE)) {
                    c = Typography.quote;
                    break;
                }
                break;
            case 1758421164:
                if (str.equals(Const.CMD_FILTER_FOOD)) {
                    c = '#';
                    break;
                }
                break;
            case 1813651363:
                if (str.equals(Const.CMD_CAMERA_FILTER_FUJI)) {
                    c = Typography.dollar;
                    break;
                }
                break;
            case 1813854264:
                if (str.equals(Const.CMD_CAMERA_FILTER_MONO)) {
                    c = '%';
                    break;
                }
                break;
            case 2041355956:
                if (str.equals(Const.CMD_CAMERA_FILTER_NATURAL)) {
                    c = Typography.amp;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return Const.KEY_FILTER_FLAMINGO;
            case 1:
                return Const.KEY_FILTER_CYBERPUNK;
            case 2:
                return Const.KEY_FILTER_FADE;
            case 3:
                return Const.KEY_FILTER_CITY;
            case 4:
                return Const.KEY_FILTER_COOL;
            case 5:
                return Const.KEY_FILTER_MIST;
            case 6:
                return Const.KEY_FILTER_VOYAGE;
            case 7:
                return Const.KEY_FILTER_AUTUMN;
            case '\b':
                return Const.KEY_CAMERA_FILTER_SERENITY;
            case '\t':
                return Const.KEY_CAMERA_FILTER_EMERALD;
            case '\n':
                return Const.KEY_FILTER_WARM;
            case 11:
                return Const.KEY_FILTER_CONTRAST;
            case '\f':
                return Const.KEY_FILTER_COUNTRY;
            case '\r':
                return Const.KEY_FILTER_SUNSET;
            case 14:
                return Const.KEY_CAMERA_FILTER_VIVID_COOL;
            case 15:
                return Const.KEY_CAMERA_FILTER_VIVID_WARM;
            case 16:
                return Const.KEY_FILTER_FILM;
            case 17:
                return Const.KEY_FILTER_JIANG_WEN_ONE;
            case 18:
                return Const.KEY_FILTER_JIANG_WEN_TWO;
            case 19:
                return Const.KEY_CAMERA_FILTER_VIVID_LUT;
            case 20:
                return Const.KEY_CAMERA_FILTER_KODAK;
            case 21:
                return Const.KEY_CAMERA_FILTER_GOURMET;
            case 22:
                return Const.KEY_FILTER_FOREST;
            case 23:
                return Const.KEY_CAMERA_FILTER_RADIANCE;
            case 24:
                return Const.KEY_FILTER_MODERN;
            case 25:
                return Const.KEY_CAMERA_FILTER_NEON_2020;
            case 26:
                return Const.KEY_CAMERA_FILTER_CYBERPUNK;
            case 27:
                return Const.KEY_CAMERA_FILTER_MORANDI;
            case 28:
                return Const.KEY_FILTER_FRESH;
            case 29:
                return Const.KEY_FILTER_CLEAR;
            case 30:
                return Const.KEY_FILTER_VINTAGE;
            case 31:
                return Const.KEY_FILTER_BKANDWH;
            case ' ':
                return Const.KEY_FILTER_GRAY;
            case '!':
                return Const.KEY_CAMERA_FILTER_FUJI_ETERNA;
            case '\"':
                return Const.KEY_CAMERA_FILTER_BLACK_AND_WHITE;
            case '#':
                return Const.KEY_FILTER_FOOD;
            case '$':
                return Const.KEY_CAMERA_FILTER_FUJI;
            case '%':
                return Const.KEY_CAMERA_FILTER_MONO;
            case '&':
                return Const.KEY_CAMERA_FILTER_NATURAL;
            default:
                return null;
        }
    }

    private void initNveEffectsMap() {
        NveRational nveRational = new NveRational(1, 1);
        NveFx nveFx = null;
        for (String str : this.mNveAssetItemsMap.keySet()) {
            NveAssetJsonItem nveAssetJsonItem = this.mNveAssetItemsMap.get(str);
            if (!(nveAssetJsonItem == null || nveAssetJsonItem.getFxIndex() == null)) {
                nveFx = this.mEditor.createEffect(nveAssetJsonItem.getFxIndex(), true, nveRational);
                nveFx.setStringValue(Const.NVE_KEY_LUT_PATH, nveAssetJsonItem.getFxPath());
            }
            this.mNveEffectsMap.put(str, nveFx);
        }
        if (this.mFx == null) {
            this.mFx = this.mEditor.createEffect(Const.NVE_INDEX_FX_LUT, true, nveRational);
        }
    }

    private void initReflectionMap() {
        ArrayList<NveAssetJsonItem> arrayList = this.mAssetJsonItems;
        if (arrayList == null || arrayList.isEmpty()) {
            cj0.f(TAG, "[initReflectionMap] fail: parse asset file error", null);
            return;
        }
        Iterator<NveAssetJsonItem> it = this.mAssetJsonItems.iterator();
        while (it.hasNext()) {
            NveAssetJsonItem next = it.next();
            this.mNveAssetItemsMap.put(next.getFxKey(), next);
        }
    }

    private boolean onRenderEffects(NveSourceInfo nveSourceInfo) {
        if (nveSourceInfo == null) {
            cj0.f(TAG, "[onRenderEffects] fail: sourceInfo is null", null);
            return false;
        }
        NveRenderInput nveRenderInput = new NveRenderInput();
        nveRenderInput.setRenderMode(0);
        nveRenderInput.setPixelFormat(2);
        nveRenderInput.setTextureId(nveSourceInfo.getInTexId());
        nveRenderInput.setSize(new NveSize(nveSourceInfo.getInSrcWidth(), nveSourceInfo.getInSrcHeight()));
        nveRenderInput.setTextureType(0);
        nveRenderInput.setTextureOrientation(0);
        nveRenderInput.setPixelFormat(nveSourceInfo.texFormat);
        if (this.mEditor.renderEffects(nveRenderInput, nveSourceInfo.getOutTexId(), 0) != null) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean cancel(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        this.mHasCanceled = true;
        FilterUtil.setResultInfo(iPluginArgumentsAccessor, 0);
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean execute(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        boolean checkIsIndependent;
        String checkDynamicRangeScheme;
        NveSourceInfo checkAndGetSourceFromPipeline;
        int i;
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null);
        if (FilterUtil.checkCommandError(str, iPluginArgumentsAccessor) || (checkAndGetSourceFromPipeline = FilterUtil.checkAndGetSourceFromPipeline(iPluginArgumentsAccessor, (checkDynamicRangeScheme = FilterUtil.checkDynamicRangeScheme(iPluginArgumentsAccessor)), (checkIsIndependent = FilterUtil.checkIsIndependent(iPluginArgumentsAccessor)))) == null) {
            return false;
        }
        if (checkIsIndependent || checkDynamicRangeScheme.equals(IPluginMetaDelegate.HdrScheme.SCHEME_HDR_NONE)) {
            i = 1;
        } else {
            i = 2;
        }
        checkAndGetSourceFromPipeline.texFormat = i;
        if (str.equals(Const.CMD_FILTER_ORIGINAL)) {
            FilterUtil.setResultInfo(iPluginArgumentsAccessor, 0);
            OpenGlUtil.d(checkAndGetSourceFromPipeline.getInTexId(), checkAndGetSourceFromPipeline.getOutTexId(), checkAndGetSourceFromPipeline.getInSrcWidth(), checkAndGetSourceFromPipeline.getInSrcHeight());
            if (checkIsIndependent && !checkDynamicRangeScheme.equals(IPluginMetaDelegate.HdrScheme.SCHEME_HDR_NONE)) {
                OpenGlUtil.d(checkAndGetSourceFromPipeline.getInGainTexId(), checkAndGetSourceFromPipeline.getOutGainTexId(), checkAndGetSourceFromPipeline.getInGainWidth(), checkAndGetSourceFromPipeline.getInGainHeight());
            }
            return true;
        } else if (!doFilter(iPluginArgumentsAccessor, str)) {
            FilterUtil.setResultInfo(iPluginArgumentsAccessor, 202);
            return false;
        } else if (onRenderEffects(checkAndGetSourceFromPipeline)) {
            FilterUtil.setResultInfo(iPluginArgumentsAccessor, 0);
            if (checkIsIndependent && !checkDynamicRangeScheme.equals(IPluginMetaDelegate.HdrScheme.SCHEME_HDR_NONE)) {
                OpenGlUtil.d(checkAndGetSourceFromPipeline.getInGainTexId(), checkAndGetSourceFromPipeline.getOutGainTexId(), checkAndGetSourceFromPipeline.getInGainWidth(), checkAndGetSourceFromPipeline.getInGainHeight());
            }
            return true;
        } else {
            FilterUtil.setResultInfo(iPluginArgumentsAccessor, 201);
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
        boolean argFromPipelineDuringGetInputInfo = FilterUtil.getArgFromPipelineDuringGetInputInfo(iPluginArgumentsAccessor);
        if (argFromPipelineDuringGetInputInfo) {
            FilterUtil.setArgToPipelineDuringGetInputInfo(iPluginArgumentsAccessor, FilterUtil.checkDynamicRangeScheme(iPluginArgumentsAccessor), FilterUtil.checkIsIndependent(iPluginArgumentsAccessor));
        }
        return argFromPipelineDuringGetInputInfo;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getOutputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        boolean argFromPipelineDuringGetOutputInfo = FilterUtil.getArgFromPipelineDuringGetOutputInfo(iPluginArgumentsAccessor);
        if (!argFromPipelineDuringGetOutputInfo) {
            return argFromPipelineDuringGetOutputInfo;
        }
        return FilterUtil.setArgToPipelineDuringGetOutputInfo(iPluginArgumentsAccessor, FilterUtil.checkDynamicRangeScheme(iPluginArgumentsAccessor), FilterUtil.checkIsIndependent(iPluginArgumentsAccessor));
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean hasInitialized() {
        return this.mHasInitialized;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean initialize(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (!this.mHasInitialized) {
            if (iPluginArgumentsAccessor == null) {
                cj0.f(TAG, "[initialize] fail: accessor is null", null);
                return false;
            }
            this.mHasInitialized = true;
        }
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean onBindGL(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (this.mEditor != null) {
            return super.onBindGL(iPluginArgumentsAccessor);
        }
        String str = (String) iPluginArgumentsAccessor.getArg("meicam_licence_file_path", null);
        if (iyl.a(str)) {
            cj0.f(TAG, "[onBindGL] fail: licPath is null", null);
            return false;
        }
        NveEditor nveEditor = new NveEditor();
        this.mEditor = nveEditor;
        if (nveEditor.initEditor(this.mContext.getContext(), str)) {
            ArrayList<NveAssetJsonItem> initGetAssetItems = this.mEditor.initGetAssetItems(this.mContext.getContext(), FILTER_PACKAGE_DIRECTORY, FILTER_JSON_FILE_PATH);
            this.mAssetJsonItems = initGetAssetItems;
            if (initGetAssetItems == null || initGetAssetItems.isEmpty()) {
                cj0.f(TAG, "[onBindGL] fail: parse asset file error", null);
                return false;
            }
            initReflectionMap();
            initNveEffectsMap();
            return true;
        }
        cj0.f(TAG, "[onBindGL] fail: NvsEffectSdk is null", null);
        return false;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean onUnbindGL(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        NveEditor nveEditor = this.mEditor;
        if (nveEditor != null) {
            nveEditor.release();
            this.mEditor = null;
        }
        return super.onUnbindGL(iPluginArgumentsAccessor);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public void release() {
    }
}
