package com.oplus.aiunit.core.data;

import android.os.Bundle;
import com.oplus.aiunit.core.data.AIConfig;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.vision.irl;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 >2\u00020\u0001:\u0001>B\u0017\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0017\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tB\u000f\b\u0002\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\b\u00104\u001a\u00020,H\u0002J\u0006\u00105\u001a\u00020\u0005J\u001a\u00106\u001a\u0016\u0012\u0004\u0012\u000208\u0018\u000107j\n\u0012\u0004\u0012\u000208\u0018\u0001`9J\b\u0010:\u001a\u00020\bH\u0002J\u0006\u0010;\u001a\u00020<J\b\u0010=\u001a\u00020\u0003H\u0016R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u000bR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u001a\u0010\u0018\u001a\u00020\u0019X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001f\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010 \"\u0004\b$\u0010\"R\u001a\u0010%\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\"R$\u0010'\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b(\u0010)\u001a\u0004\b'\u0010 \"\u0004\b*\u0010\"R\u001a\u0010+\u001a\u00020,X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001a\u00101\u001a\u00020,X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010.\"\u0004\b3\u00100¨\u0006?"}, d2 = {"Lcom/oplus/aiunit/core/data/DetectData;", "", "name", "", "data", "Landroid/os/Bundle;", "(Ljava/lang/String;Landroid/os/Bundle;)V", "available", "", "(Ljava/lang/String;Z)V", "detectName", "(Ljava/lang/String;)V", "configList", "", "Lcom/oplus/aiunit/core/data/AIConfig;", "getConfigList", "()Ljava/util/List;", "setConfigList", "(Ljava/util/List;)V", "custom", "getCustom", "()Ljava/lang/String;", "setCustom", "getDetectName", "downloadSize", "", "getDownloadSize", "()J", "setDownloadSize", "(J)V", "inData", "isAvailable", "()Z", "setAvailable", "(Z)V", "isLLM", "setLLM", GalleryOpenProvider.IS_SUPPORT, "setSupport", "isUnavailableBySelf", "isUnavailableBySelf$annotations", "()V", "setUnavailableBySelf", "runType", "", "getRunType", "()I", "setRunType", "(I)V", "state", "getState", "setState", "defaultRunType", "getData", "getUnitInfoList", "Ljava/util/ArrayList;", "Lcom/oplus/aiunit/core/data/SimpleUnitInfo;", "Lkotlin/collections/ArrayList;", "isDefaultLlm", "toDetectInfo", "Lcom/oplus/aiunit/core/data/DetectInfo;", "toString", "Companion", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class DetectData {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "DetectData";
    private List<AIConfig> configList;
    private String custom;
    private final String detectName;
    private long downloadSize;
    private Bundle inData;
    private boolean isAvailable;
    private boolean isLLM;
    private boolean isSupport;
    private boolean isUnavailableBySelf;
    private int runType;
    private int state;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/core/data/DetectData$Companion;", "", "()V", "TAG", "", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private DetectData(String str) {
        this.detectName = str;
        this.inData = new Bundle();
    }

    private final int defaultRunType() {
        return isDefaultLlm() ? 1 : 0;
    }

    private final boolean isDefaultLlm() {
        if (Intrinsics.areEqual(this.detectName, DetectName.NLP_CALL_SUMMARY) || Intrinsics.areEqual(this.detectName, "aigc_sdinpainting") || Intrinsics.areEqual(this.detectName, DetectName.AIGC_ARTICLE_SUMMARY) || Intrinsics.areEqual(this.detectName, "aigc_segmentation") || Intrinsics.areEqual(this.detectName, DetectName.AUDIO_ASR)) {
            return true;
        }
        return false;
    }

    public final List<AIConfig> getConfigList() {
        return this.configList;
    }

    public final String getCustom() {
        return this.custom;
    }

    public final Bundle getData() {
        return this.inData;
    }

    public final String getDetectName() {
        return this.detectName;
    }

    public final long getDownloadSize() {
        return this.downloadSize;
    }

    public final int getRunType() {
        return this.runType;
    }

    public final int getState() {
        return this.state;
    }

    public final ArrayList<SimpleUnitInfo> getUnitInfoList() {
        try {
            return this.inData.getParcelableArrayList(ParamsKt.PARAM_KEY_DETECT_DATA_UNIT_INFO_LIST);
        } catch (Throwable th) {
            AILog.e(TAG, "getUnitInfoList " + th.getMessage());
            return null;
        }
    }

    public final boolean isAvailable() {
        return this.isAvailable;
    }

    public final boolean isLLM() {
        return this.isLLM;
    }

    public final boolean isSupport() {
        return this.isSupport;
    }

    public final boolean isUnavailableBySelf() {
        return this.isUnavailableBySelf;
    }

    public final void setAvailable(boolean z) {
        this.isAvailable = z;
    }

    public final void setConfigList(List<AIConfig> list) {
        this.configList = list;
    }

    public final void setCustom(String str) {
        this.custom = str;
    }

    public final void setDownloadSize(long j) {
        this.downloadSize = j;
    }

    public final void setLLM(boolean z) {
        this.isLLM = z;
    }

    public final void setRunType(int i) {
        this.runType = i;
    }

    public final void setState(int i) {
        this.state = i;
    }

    public final void setSupport(boolean z) {
        this.isSupport = z;
    }

    public final void setUnavailableBySelf(boolean z) {
        this.isUnavailableBySelf = z;
    }

    public final DetectInfo toDetectInfo() {
        ArrayList arrayList;
        try {
            arrayList = this.inData.getParcelableArrayList(ParamsKt.PARAM_KEY_DETECT_DATA_UNIT_INFO_LIST);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
        } catch (Throwable th) {
            AILog.e(TAG, "toDetectInfo " + th.getMessage());
            arrayList = new ArrayList();
        }
        if (!arrayList.isEmpty()) {
            return new DetectInfo(this.detectName, arrayList);
        }
        return new DetectInfo(this.detectName, this.isAvailable, this.isSupport);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DetectData(name=");
        sb.append(this.detectName);
        sb.append(", state=");
        sb.append(this.state);
        sb.append(", support=");
        sb.append(this.isSupport);
        sb.append(", available=");
        sb.append(this.isAvailable);
        sb.append(", config=");
        return irl.a(sb, this.configList, ')');
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public DetectData(String str, Bundle bundle) {
        this(str);
        Object obj;
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(bundle, "data");
        this.inData = bundle;
        bundle.setClassLoader(DetectData.class.getClassLoader());
        this.state = bundle.getInt(ParamsKt.PARAM_KEY_DETECT_DATA_STATE, 0);
        this.isAvailable = bundle.getBoolean(ParamsKt.PARAM_KEY_DETECT_DATA_AVAILABLE, false);
        this.isUnavailableBySelf = bundle.getBoolean(ParamsKt.PARAM_KEY_DETECT_DATA_UNAVAILABLE_SELF, false);
        this.isSupport = bundle.getBoolean(ParamsKt.PARAM_KEY_UNIT_CHECK_SUPPORTED_RESULT, false);
        boolean z = true;
        if (bundle.containsKey(ParamsKt.PARAM_KEY_UNIT_CHECK_SUPPORTED_RESULT) && !this.isSupport && !this.isUnavailableBySelf) {
            this.isSupport = true;
        }
        if (!this.isSupport && this.isAvailable) {
            this.isSupport = true;
        }
        this.isLLM = bundle.getBoolean(ParamsKt.PARAM_KEY_DETECT_DATA_LLM, false);
        int i = bundle.getInt(ParamsKt.PARAM_KEY_DETECT_DATA_RUN_TYPE, -1);
        this.runType = i;
        if (i == -1) {
            int defaultRunType = defaultRunType();
            this.runType = defaultRunType;
            bundle.putInt(ParamsKt.PARAM_KEY_DETECT_DATA_RUN_TYPE, defaultRunType);
        }
        this.downloadSize = bundle.getLong(ParamsKt.PARAM_KEY_DETECT_DOWNLOAD_SIZE, 0);
        this.custom = bundle.getString(ParamsKt.PARAM_KEY_UNIT_CUSTOM, null);
        String string = bundle.getString(ParamsKt.PARAM_KEY_CONFIG_LIST, "");
        if (!(string == null || string.length() == 0)) {
            z = false;
        }
        if (!z) {
            ArrayList arrayList = new ArrayList();
            try {
                Result.Companion companion = Result.Companion;
                JSONArray jSONArray = new JSONArray(string);
                int length = jSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    AIConfig.Companion companion2 = AIConfig.Companion;
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                    arrayList.add(companion2.parse(jSONObject));
                }
                this.configList = arrayList;
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r6 = Result.m102exceptionOrNullimpl(obj);
            if (r6 != null) {
                AILog.e(TAG, "AIConfig parse failed " + r6.getMessage());
                this.configList = CollectionsKt.emptyList();
            }
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public DetectData(String str, boolean z) {
        this(str);
        Intrinsics.checkNotNullParameter(str, "name");
        this.isAvailable = z;
        this.state = z ? 1 : 0;
        this.isUnavailableBySelf = !z ? 1 : 0;
        this.isSupport = z;
        this.isLLM = isDefaultLlm();
        this.runType = defaultRunType();
        Bundle bundle = new Bundle();
        bundle.setClassLoader(DetectData.class.getClassLoader());
        bundle.putBoolean(ParamsKt.PARAM_KEY_DETECT_DATA_AVAILABLE, this.isAvailable);
        bundle.putInt(ParamsKt.PARAM_KEY_DETECT_DATA_STATE, this.state);
        bundle.putBoolean(ParamsKt.PARAM_KEY_DETECT_DATA_UNAVAILABLE_SELF, this.isUnavailableBySelf);
        bundle.putBoolean(ParamsKt.PARAM_KEY_UNIT_CHECK_SUPPORTED_RESULT, this.isSupport);
        bundle.putBoolean(ParamsKt.PARAM_KEY_DETECT_DATA_LLM, this.isLLM);
        bundle.putInt(ParamsKt.PARAM_KEY_DETECT_DATA_RUN_TYPE, this.runType);
        this.inData = bundle;
    }

    @Deprecated(message = "replace with isSupport, isSupport等价于!isUnavailableBySelf")
    public static /* synthetic */ void isUnavailableBySelf$annotations() {
    }
}
