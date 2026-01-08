package com.heytap.trace;

import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.eraser.data.RequestParamConstant;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: TraceSegment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u001d\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u00042\b\u00103\u001a\u0004\u0018\u00010\u0004J\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000405J\b\u00106\u001a\u00020\u0004H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR*\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\rj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u000eX\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0013X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR\u001c\u0010!\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\bR\u001c\u0010$\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\bR\u001a\u0010'\u001a\u00020\u0013X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017R\u001c\u0010*\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0006\"\u0004\b,\u0010\bR\u001c\u0010-\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0006\"\u0004\b/\u0010\b¨\u00067"}, d2 = {"Lcom/heytap/trace/TraceSegment;", "Ljava/io/Serializable;", "()V", "appPackage", "", "getAppPackage", "()Ljava/lang/String;", "setAppPackage", "(Ljava/lang/String;)V", RequestParamConstant.PARAM_KEY_APP_VERSION, "getAppVersion", "setAppVersion", "attachment", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", RequestData.TYPE_BRAND, "getBrand", "setBrand", "endTime", "", "getEndTime", "()J", "setEndTime", "(J)V", "errorMsg", "getErrorMsg", "setErrorMsg", "level", "getLevel", "setLevel", "methodName", "getMethodName", "setMethodName", RequestData.TYPE_MODEL, "getModel", "setModel", "serverIp", "getServerIp", "setServerIp", "startTime", "getStartTime", "setStartTime", "status", "getStatus", "setStatus", "traceId", "getTraceId", "setTraceId", "addAttachment", "", "key", "value", "getAttachment", "", "toString", "com.heytap.nearx.common"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class TraceSegment implements Serializable {
    private String appPackage;
    private String appVersion;
    private final HashMap<String, String> attachment = new HashMap<>();
    private String brand;
    private long endTime;
    private String errorMsg;
    private String level;
    private String methodName;
    private String model;
    private String serverIp;
    private long startTime;
    private String status;
    private String traceId;

    public final void addAttachment(String str, String str2) {
        boolean z;
        boolean z2 = false;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (str2 == null || str2.length() == 0) {
                z2 = true;
            }
            if (!z2) {
                this.attachment.put(str, str2);
            }
        }
    }

    public final String getAppPackage() {
        return this.appPackage;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final Map<String, String> getAttachment() {
        return this.attachment;
    }

    public final String getBrand() {
        return this.brand;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final String getLevel() {
        return this.level;
    }

    public final String getMethodName() {
        return this.methodName;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getServerIp() {
        return this.serverIp;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getTraceId() {
        return this.traceId;
    }

    public final void setAppPackage(String str) {
        this.appPackage = str;
    }

    public final void setAppVersion(String str) {
        this.appVersion = str;
    }

    public final void setBrand(String str) {
        this.brand = str;
    }

    public final void setEndTime(long j) {
        this.endTime = j;
    }

    public final void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public final void setLevel(String str) {
        this.level = str;
    }

    public final void setMethodName(String str) {
        this.methodName = str;
    }

    public final void setModel(String str) {
        this.model = str;
    }

    public final void setServerIp(String str) {
        this.serverIp = str;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final void setTraceId(String str) {
        this.traceId = str;
    }

    @Override // java.lang.Object
    public String toString() {
        return "AndroidTraceSegment{traceId='" + this.traceId + "', methodName='" + this.methodName + "', level='" + this.level + "', appPackage='" + this.appPackage + "', serverIp='" + this.serverIp + "', brand='" + this.brand + "', appVersion='" + this.appVersion + "', model='" + this.model + "', startTime=" + this.startTime + ", endTime=" + this.endTime + ", status='" + this.status + "', errorMsg='" + this.errorMsg + "', attachmentList='" + this.attachment.toString() + "}";
    }
}
