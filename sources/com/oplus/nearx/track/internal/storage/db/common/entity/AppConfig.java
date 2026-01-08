package com.oplus.nearx.track.internal.storage.db.common.entity;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.d75;
import com.oplus.aiunit.vision.e75;
import com.oplus.aiunit.vision.u8b;
import com.oplus.aiunit.vision.vdo;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: AppConfig.kt */
@d75(tableName = "app_config")
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\b\b\u0018\u0000 #2\u00020\u0001:\u0001$B/\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b!\u0010\"J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0005HÆ\u0003J1\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\t\u0010\r\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\"\u0010\n\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u000b\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001e¨\u0006%"}, d2 = {"Lcom/oplus/nearx/track/internal/storage/db/common/entity/AppConfig;", "", "", "component1", "component2", "", "component3", "component4", "_id", "appId", "channel", "customHead", "copy", "toString", "", "hashCode", "other", "", "equals", "J", "get_id", "()J", "set_id", "(J)V", "getAppId", "setAppId", "Ljava/lang/String;", "getChannel", "()Ljava/lang/String;", "setChannel", "(Ljava/lang/String;)V", "getCustomHead", "setCustomHead", "<init>", "(JJLjava/lang/String;Ljava/lang/String;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class AppConfig {
    public static final String APP_ID = "app_id";
    public static final String CHANNEL = "channel";
    public static final String CUSTOM_HEAD = "custom_head";
    public static final a Companion = new a();
    public static final String ID = "_id";
    private long _id;
    @e75
    private long appId;
    @e75
    private String channel;
    @e75
    private String customHead;

    /* compiled from: AppConfig.kt */
    /* loaded from: classes11.dex */
    public static final class a {
        public static AppConfig a(String str) {
            Object obj;
            Intrinsics.checkParameterIsNotNull(str, "jsonString");
            try {
                Result.Companion companion = Result.Companion;
                JSONObject jSONObject = new JSONObject(str);
                long optLong = jSONObject.optLong("_id");
                long optLong2 = jSONObject.optLong("appId");
                String optString = jSONObject.optString("channel");
                Intrinsics.checkExpressionValueIsNotNull(optString, "jsonObj.optString(AppConfig::channel.name)");
                String optString2 = jSONObject.optString("customHead");
                Intrinsics.checkExpressionValueIsNotNull(optString2, "jsonObj.optString(AppConfig::customHead.name)");
                obj = Result.m99constructorimpl(new AppConfig(optLong, optLong2, optString, optString2));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            return (AppConfig) obj;
        }

        public static JSONObject b(AppConfig appConfig) {
            Intrinsics.checkParameterIsNotNull(appConfig, "config");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("_id", appConfig.get_id());
            jSONObject.put("appId", appConfig.getAppId());
            jSONObject.put("channel", appConfig.getChannel());
            jSONObject.put("customHead", appConfig.getCustomHead());
            return jSONObject;
        }
    }

    public AppConfig() {
        this(0, 0, null, null, 15, null);
    }

    public static /* synthetic */ AppConfig copy$default(AppConfig appConfig, long j, long j2, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = appConfig._id;
        }
        if ((i & 2) != 0) {
            j2 = appConfig.appId;
        }
        if ((i & 4) != 0) {
            str = appConfig.channel;
        }
        if ((i & 8) != 0) {
            str2 = appConfig.customHead;
        }
        return appConfig.copy(j, j2, str, str2);
    }

    public final long component1() {
        return this._id;
    }

    public final long component2() {
        return this.appId;
    }

    public final String component3() {
        return this.channel;
    }

    public final String component4() {
        return this.customHead;
    }

    public final AppConfig copy(long j, long j2, String str, String str2) {
        Intrinsics.checkParameterIsNotNull(str, "channel");
        Intrinsics.checkParameterIsNotNull(str2, "customHead");
        return new AppConfig(j, j2, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppConfig)) {
            return false;
        }
        AppConfig appConfig = (AppConfig) obj;
        if (this._id != appConfig._id || this.appId != appConfig.appId || !Intrinsics.areEqual(this.channel, appConfig.channel) || !Intrinsics.areEqual(this.customHead, appConfig.customHead)) {
            return false;
        }
        return true;
    }

    public final long getAppId() {
        return this.appId;
    }

    public final String getChannel() {
        return this.channel;
    }

    public final String getCustomHead() {
        return this.customHead;
    }

    public final long get_id() {
        return this._id;
    }

    public int hashCode() {
        int i;
        int a2 = u8b.a(this.appId, Long.hashCode(this._id) * 31, 31);
        String str = this.channel;
        int i2 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i3 = (a2 + i) * 31;
        String str2 = this.customHead;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return i3 + i2;
    }

    public final void setAppId(long j) {
        this.appId = j;
    }

    public final void setChannel(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.channel = str;
    }

    public final void setCustomHead(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.customHead = str;
    }

    public final void set_id(long j) {
        this._id = j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AppConfig(_id=");
        sb.append(this._id);
        sb.append(", appId=");
        sb.append(this.appId);
        sb.append(", channel=");
        sb.append(this.channel);
        sb.append(", customHead=");
        return vdo.a(sb, this.customHead, ")");
    }

    public AppConfig(long j, long j2, String str, String str2) {
        Intrinsics.checkParameterIsNotNull(str, "channel");
        Intrinsics.checkParameterIsNotNull(str2, "customHead");
        this._id = j;
        this.appId = j2;
        this.channel = str;
        this.customHead = str2;
    }

    public /* synthetic */ AppConfig(long j, long j2, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0 : j, (i & 2) != 0 ? -1 : j2, (i & 4) != 0 ? "" : str, (i & 8) != 0 ? "" : str2);
    }
}
