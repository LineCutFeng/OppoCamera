package com.oplus.aiunit.core.data;

import android.os.Bundle;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0014\b\b\u0018\u0000 )2\u00020\u0001:\u0001)B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J'\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010%\u001a\u00020\u00162\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0005HÖ\u0001J\b\u0010(\u001a\u00020\u0003H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\u0016X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000f\"\u0004\b\u001c\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006*"}, d2 = {"Lcom/oplus/aiunit/core/data/AIConfig;", "", "detectName", "", ConfigKt.COLUMN_UNIT_ID, "", "unitVersion", "", "(Ljava/lang/String;IJ)V", "getDetectName", "()Ljava/lang/String;", "setDetectName", "(Ljava/lang/String;)V", "minApi", "getMinApi", "()I", "setMinApi", "(I)V", "minSdk", "getMinSdk", "setMinSdk", "support", "", "getSupport", "()Z", "setSupport", "(Z)V", "getUnitId", "setUnitId", "getUnitVersion", "()J", "setUnitVersion", "(J)V", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "Companion", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class AIConfig {
    public static final Companion Companion = new Companion(null);
    private String detectName;
    private int minApi;
    private int minSdk;
    private boolean support = true;
    private int unitId;
    private long unitVersion;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/core/data/AIConfig$Companion;", "", "()V", "get", "Lcom/oplus/aiunit/core/data/AIConfig;", "info", "Landroid/os/Bundle;", "parse", "json", "Lorg/json/JSONObject;", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final AIConfig get(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "info");
            String string = bundle.getString(ParamsKt.PARAM_KEY_DETECT_NAME_NEW, "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            AIConfig aIConfig = new AIConfig(string, bundle.getInt(ParamsKt.PARAM_KEY_UNIT_ID, 0), bundle.getLong(ParamsKt.PARAM_KEY_UNIT_VERSION, 0));
            aIConfig.setSupport(bundle.getBoolean(ParamsKt.PARAM_KEY_UNIT_CHECK_SUPPORTED_RESULT, true));
            aIConfig.setMinSdk(bundle.getInt(ParamsKt.PARAM_KEY_SDK_VERSION, -1));
            if (aIConfig.getMinSdk() < 0) {
                aIConfig.setMinSdk(bundle.getInt(ParamsKt.PARAM_KEY_CLIENT_PROTOCOL, 0));
            }
            aIConfig.setMinApi(bundle.getInt(ParamsKt.PARAM_KEY_API_LEVEL, 0));
            return aIConfig;
        }

        @JvmStatic
        public final AIConfig parse(JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(jSONObject, "json");
            String optString = jSONObject.optString("detectName", "");
            Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
            AIConfig aIConfig = new AIConfig(optString, jSONObject.optInt(ConfigKt.COLUMN_UNIT_ID, 0), jSONObject.optLong("unitVersion", 0));
            aIConfig.setSupport(jSONObject.optBoolean("support", true));
            aIConfig.setMinSdk(jSONObject.optInt("minSdk", 0));
            aIConfig.setMinApi(jSONObject.optInt("minApi", 0));
            return aIConfig;
        }
    }

    public AIConfig(String str, int i, long j) {
        Intrinsics.checkNotNullParameter(str, "detectName");
        this.detectName = str;
        this.unitId = i;
        this.unitVersion = j;
    }

    public static /* synthetic */ AIConfig copy$default(AIConfig aIConfig, String str, int i, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = aIConfig.detectName;
        }
        if ((i2 & 2) != 0) {
            i = aIConfig.unitId;
        }
        if ((i2 & 4) != 0) {
            j = aIConfig.unitVersion;
        }
        return aIConfig.copy(str, i, j);
    }

    @JvmStatic
    public static final AIConfig get(Bundle bundle) {
        return Companion.get(bundle);
    }

    @JvmStatic
    public static final AIConfig parse(JSONObject jSONObject) {
        return Companion.parse(jSONObject);
    }

    public final String component1() {
        return this.detectName;
    }

    public final int component2() {
        return this.unitId;
    }

    public final long component3() {
        return this.unitVersion;
    }

    public final AIConfig copy(String str, int i, long j) {
        Intrinsics.checkNotNullParameter(str, "detectName");
        return new AIConfig(str, i, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIConfig)) {
            return false;
        }
        AIConfig aIConfig = (AIConfig) obj;
        if (Intrinsics.areEqual(this.detectName, aIConfig.detectName) && this.unitId == aIConfig.unitId && this.unitVersion == aIConfig.unitVersion) {
            return true;
        }
        return false;
    }

    public final String getDetectName() {
        return this.detectName;
    }

    public final int getMinApi() {
        return this.minApi;
    }

    public final int getMinSdk() {
        return this.minSdk;
    }

    public final boolean getSupport() {
        return this.support;
    }

    public final int getUnitId() {
        return this.unitId;
    }

    public final long getUnitVersion() {
        return this.unitVersion;
    }

    public int hashCode() {
        return Long.hashCode(this.unitVersion) + l65.a(this.unitId, this.detectName.hashCode() * 31, 31);
    }

    public final void setDetectName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.detectName = str;
    }

    public final void setMinApi(int i) {
        this.minApi = i;
    }

    public final void setMinSdk(int i) {
        this.minSdk = i;
    }

    public final void setSupport(boolean z) {
        this.support = z;
    }

    public final void setUnitId(int i) {
        this.unitId = i;
    }

    public final void setUnitVersion(long j) {
        this.unitVersion = j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AI(detectName=");
        sb.append(this.detectName);
        sb.append(", unitId=");
        sb.append(this.unitId);
        sb.append(", unitVersion=");
        sb.append(this.unitVersion);
        sb.append(", support=");
        sb.append(this.support);
        sb.append(", minSdk=");
        sb.append(this.minSdk);
        sb.append(", minApi=");
        return kj1.a(sb, this.minApi, ')');
    }
}
