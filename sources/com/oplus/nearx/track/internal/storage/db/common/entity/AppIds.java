package com.oplus.nearx.track.internal.storage.db.common.entity;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.d75;
import com.oplus.aiunit.vision.e75;
import com.oplus.dmp.sdk.index.IndexProtocol;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: AppIds.kt */
@d75(tableName = "app_ids")
@Keep
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0014\b\u0001\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\"\u0010\u000f\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/oplus/nearx/track/internal/storage/db/common/entity/AppIds;", "", "", "_id", "J", "get_id", "()J", "set_id", "(J)V", "appId", "getAppId", "setAppId", IndexProtocol.INFO_CREATE_TIME, "getCreateTime", "setCreateTime", "updateTime", "getUpdateTime", "setUpdateTime", "<init>", "(JJJJ)V", "Companion", com.baidu.mapauto.auth.net.a.b, "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class AppIds {
    public static final String APP_ID = "app_id";
    public static final String CREATE_TIME = "create_time";
    public static final a Companion = new a();
    public static final String ID = "_id";
    public static final String UPDATE_TIME = "update_time";
    private long _id;
    @e75
    private long appId;
    @e75
    private long createTime;
    @e75
    private long updateTime;

    /* compiled from: AppIds.kt */
    /* loaded from: classes11.dex */
    public static final class a {
        public static JSONObject a(AppIds appIds) {
            Intrinsics.checkParameterIsNotNull(appIds, "appIds");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("_id", appIds.get_id());
            jSONObject.put("appId", appIds.getAppId());
            jSONObject.put(IndexProtocol.INFO_CREATE_TIME, appIds.getCreateTime());
            jSONObject.put("updateTime", appIds.getUpdateTime());
            return jSONObject;
        }
    }

    public AppIds() {
        this(0, 0, 0, 0, 15, null);
    }

    public final long getAppId() {
        return this.appId;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final long getUpdateTime() {
        return this.updateTime;
    }

    public final long get_id() {
        return this._id;
    }

    public final void setAppId(long j) {
        this.appId = j;
    }

    public final void setCreateTime(long j) {
        this.createTime = j;
    }

    public final void setUpdateTime(long j) {
        this.updateTime = j;
    }

    public final void set_id(long j) {
        this._id = j;
    }

    public AppIds(long j, long j2, long j3, long j4) {
        this._id = j;
        this.appId = j2;
        this.createTime = j3;
        this.updateTime = j4;
    }

    public /* synthetic */ AppIds(long j, long j2, long j3, long j4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0 : j, (i & 2) != 0 ? 0 : j2, (i & 4) != 0 ? 0 : j3, (i & 8) != 0 ? 0 : j4);
    }
}
