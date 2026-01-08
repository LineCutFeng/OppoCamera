package com.platform.usercenter.account.ams.trace;

import android.content.Context;
import androidx.annotation.Keep;
import com.heytap.httpdns.dnsList.AddressInfo;
import com.oplus.aiunit.eraser.data.RequestParamConstant;
import com.oplus.aiunit.vision.cx7;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.platform.usercenter.common.util.AcAppHelper;
import com.platform.usercenter.common.util.AcEnvUtil;
import com.platform.usercenter.common.util.AcJsonUtils;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FilenameUtils;

/* compiled from: AcChainManager.kt */
@Keep
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 02\u00020\u0001:\u00010B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006Ji\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010%2\u0006\u0010&\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020\u00032\b\u0010)\u001a\u0004\u0018\u00010\u00032\b\u0010*\u001a\u0004\u0018\u00010\u00032\b\u0010+\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010,\u001a\u0004\u0018\u00010-¢\u0006\u0002\u0010.J\b\u0010/\u001a\u00020\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\b\"\u0004\b\u0011\u0010\u0012R9\u0010\u0013\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00150\u0014j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0015`\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\bR\u000e\u0010\u001a\u001a\u00020\u0003XD¢\u0006\u0002\n\u0000R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\b¨\u00061"}, d2 = {"Lcom/platform/usercenter/account/ams/trace/Chain;", "", "traceId", "", EventType.EventAssociationExtra.BUSINESS_ID, "logParentId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBusinessId", "()Ljava/lang/String;", "curLogId", "", "getCurLogId", "()I", "setCurLogId", "(I)V", "curLogSpanId", "getCurLogSpanId", "setCurLogSpanId", "(Ljava/lang/String;)V", "list", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getList", "()Ljava/util/ArrayList;", "getLogParentId", "terminal", AddressInfo.COLUMN_TIMESTAMP, "", "getTimestamp", "()J", "getTraceId", "add", "", "context", "Landroid/content/Context;", "map", "", "startMillis", "endMillis", "methodId", "eventId", "requestBody", "responseBody", "result", "", "(Landroid/content/Context;Ljava/util/Map;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "toString", "Companion", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class Chain {
    private static final Companion Companion = new Companion(null);
    @Deprecated
    private static final String RESULT_FAIL;
    @Deprecated
    private static final String RESULT_SUCCESS;
    @Deprecated
    private static final String TERMINAL_SDK;
    private final String businessId;
    private transient int curLogId;
    private transient String curLogSpanId;
    private final ArrayList<Map<String, Object>> list;
    private final transient String logParentId;
    private final String terminal;
    private final long timestamp;
    private final String traceId;

    /* compiled from: AcChainManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/platform/usercenter/account/ams/trace/Chain$Companion;", "", "()V", "RESULT_FAIL", "", "RESULT_SUCCESS", "TERMINAL_SDK", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public Chain(String str, String str2, String str3) {
        cx7.a(str, "traceId", str2, EventType.EventAssociationExtra.BUSINESS_ID, str3, "logParentId");
        this.traceId = str;
        this.businessId = str2;
        this.logParentId = str3;
        this.list = new ArrayList<>();
        this.timestamp = System.currentTimeMillis();
        this.terminal = TERMINAL_SDK;
        this.curLogSpanId = "";
    }

    public static /* synthetic */ void add$default(Chain chain, Context context, Map map, long j, long j2, String str, String str2, String str3, String str4, Boolean bool, int i, Object obj) {
        Boolean bool2;
        if ((i & 256) != 0) {
            bool2 = null;
        } else {
            bool2 = bool;
        }
        chain.add(context, map, j, j2, str, str2, str3, str4, bool2);
    }

    public final void add(Context context, Map<String, Object> map, long j, long j2, String str, String str2, String str3, String str4, Boolean bool) {
        String str5;
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(str, "methodId");
        this.curLogId++;
        if (Intrinsics.areEqual(this.logParentId, "0")) {
            str5 = String.valueOf(this.curLogId);
        } else {
            str5 = this.logParentId + FilenameUtils.EXTENSION_SEPARATOR + this.curLogId;
        }
        this.curLogSpanId = str5;
        map.put("logSpanId", str5);
        map.put("logParentId", this.logParentId);
        map.put("startMillis", String.valueOf(j));
        map.put("endMillis", String.valueOf(j2));
        map.put("methodId", str);
        if (str2 != null) {
            map.put("eventId", str2);
        }
        if (str3 != null) {
            map.put("requestBody", str3);
        }
        if (str4 != null) {
            map.put("responseBody", str4);
        }
        map.put(RequestParamConstant.PARAM_KEY_APP_VERSION, AcEnvUtil.getPkgVersion(context));
        Object sdkVersionName = AcAppHelper.getSdkVersionName();
        Intrinsics.checkNotNullExpressionValue(sdkVersionName, "getSdkVersionName()");
        map.put("sdkVersion", sdkVersionName);
        if (bool != null) {
            if (bool.booleanValue()) {
                obj = RESULT_SUCCESS;
            } else {
                obj = RESULT_FAIL;
            }
            map.put("_result", obj);
        }
        this.list.add(map);
    }

    public final String getBusinessId() {
        return this.businessId;
    }

    public final int getCurLogId() {
        return this.curLogId;
    }

    public final String getCurLogSpanId() {
        return this.curLogSpanId;
    }

    public final ArrayList<Map<String, Object>> getList() {
        return this.list;
    }

    public final String getLogParentId() {
        return this.logParentId;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final String getTraceId() {
        return this.traceId;
    }

    public final void setCurLogId(int i) {
        this.curLogId = i;
    }

    public final void setCurLogSpanId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.curLogSpanId = str;
    }

    public String toString() {
        return AcJsonUtils.toJson(this);
    }

    public /* synthetic */ Chain(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? "0" : str3);
    }
}
