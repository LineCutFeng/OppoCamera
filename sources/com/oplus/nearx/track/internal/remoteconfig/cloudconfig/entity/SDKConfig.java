package com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.q15;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GlobalConfigEntity.kt */
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b,\b\u0001\u0018\u0000 ;2\u00020\u0001:\u0001<B\u0007¢\u0006\u0004\b9\u0010:J\b\u0010\u0003\u001a\u00020\u0002H\u0016R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0018\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\f\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u0010R\"\u0010\u001b\u001a\u00020\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\"\u0010\u001e\u001a\u00020\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0013\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b \u0010\u0017R\"\u0010!\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b!\u0010\f\u001a\u0004\b\"\u0010\u000e\"\u0004\b#\u0010\u0010R\"\u0010$\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0005\u001a\u0004\b%\u0010\u0007\"\u0004\b&\u0010\tR\"\u0010'\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b'\u0010\f\u001a\u0004\b(\u0010\u000e\"\u0004\b)\u0010\u0010R\"\u0010*\u001a\u00020\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b*\u0010\u0013\u001a\u0004\b+\u0010\u0015\"\u0004\b,\u0010\u0017R\"\u0010-\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b-\u0010\u0005\u001a\u0004\b.\u0010\u0007\"\u0004\b/\u0010\tR\"\u00100\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b0\u0010\f\u001a\u0004\b1\u0010\u000e\"\u0004\b2\u0010\u0010R\"\u00103\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b3\u0010\u0005\u001a\u0004\b4\u0010\u0007\"\u0004\b5\u0010\tR\"\u00106\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b6\u0010\u0005\u001a\u0004\b7\u0010\u0007\"\u0004\b8\u0010\t¨\u0006="}, d2 = {"Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/SDKConfig;", "", "", "toString", "uploadHost", "Ljava/lang/String;", "getUploadHost", "()Ljava/lang/String;", "setUploadHost", "(Ljava/lang/String;)V", "", "uploadIntervalTime", "J", "getUploadIntervalTime", "()J", "setUploadIntervalTime", "(J)V", "", "uploadIntervalCount", "I", "getUploadIntervalCount", "()I", "setUploadIntervalCount", "(I)V", "accumulateIntervalTime", "getAccumulateIntervalTime", "setAccumulateIntervalTime", "accumulateIntervalCount", "getAccumulateIntervalCount", "setAccumulateIntervalCount", "clearNotCoreTimeout", "getClearNotCoreTimeout", "setClearNotCoreTimeout", "accountIntervalTime", "getAccountIntervalTime", "setAccountIntervalTime", "troubleMsg", "getTroubleMsg", "setTroubleMsg", "cwrTimeout", "getCwrTimeout", "setCwrTimeout", "expirationDate", "getExpirationDate", "setExpirationDate", "secretKey", "getSecretKey", "setSecretKey", "secretKeyID", "getSecretKeyID", "setSecretKeyID", "ntpHost", "getNtpHost", "setNtpHost", "uploadHostForTech", "getUploadHostForTech", "setUploadHostForTech", "<init>", "()V", "Companion", com.baidu.mapauto.auth.net.a.b, "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class SDKConfig {
    public static final long ACCOUNT_INTERVAL_TIME = 7200000;
    public static final int ACCUMULATE_INTERVAL_COUNT = 10;
    public static final long ACCUMULATE_INTERVAL_TIME = 300000;
    public static final long CWR_TIME = 10000;
    public static final a Companion = new a();
    public static final int EXPIRATION_DATE = 30;
    public static final int NOT_CORE_DATA_DEFAULT_OVERDUE_TIME = 7;
    public static final int UPLOAD_INTERVAL_COUNT = 100;
    public static final long UPLOAD_INTERVAL_TIME = 300000;
    private String uploadHost = "";
    private long uploadIntervalTime = 300000;
    private int uploadIntervalCount = 100;
    private long accumulateIntervalTime = 300000;
    private int accumulateIntervalCount = 10;
    private int clearNotCoreTimeout = 7;
    private long accountIntervalTime = ACCOUNT_INTERVAL_TIME;
    private String troubleMsg = "";
    private long cwrTimeout = CWR_TIME;
    private int expirationDate = 30;
    private String secretKey = "";
    private long secretKeyID = -1;
    private String ntpHost = "";
    private String uploadHostForTech = "";

    /* compiled from: GlobalConfigEntity.kt */
    /* loaded from: classes11.dex */
    public static final class a {
    }

    public final long getAccountIntervalTime() {
        return this.accountIntervalTime;
    }

    public final int getAccumulateIntervalCount() {
        return this.accumulateIntervalCount;
    }

    public final long getAccumulateIntervalTime() {
        return this.accumulateIntervalTime;
    }

    public final int getClearNotCoreTimeout() {
        return this.clearNotCoreTimeout;
    }

    public final long getCwrTimeout() {
        return this.cwrTimeout;
    }

    public final int getExpirationDate() {
        return this.expirationDate;
    }

    public final String getNtpHost() {
        return this.ntpHost;
    }

    public final String getSecretKey() {
        return this.secretKey;
    }

    public final long getSecretKeyID() {
        return this.secretKeyID;
    }

    public final String getTroubleMsg() {
        return this.troubleMsg;
    }

    public final String getUploadHost() {
        return this.uploadHost;
    }

    public final String getUploadHostForTech() {
        return this.uploadHostForTech;
    }

    public final int getUploadIntervalCount() {
        return this.uploadIntervalCount;
    }

    public final long getUploadIntervalTime() {
        return this.uploadIntervalTime;
    }

    public final void setAccountIntervalTime(long j) {
        this.accountIntervalTime = j;
    }

    public final void setAccumulateIntervalCount(int i) {
        this.accumulateIntervalCount = i;
    }

    public final void setAccumulateIntervalTime(long j) {
        this.accumulateIntervalTime = j;
    }

    public final void setClearNotCoreTimeout(int i) {
        this.clearNotCoreTimeout = i;
    }

    public final void setCwrTimeout(long j) {
        this.cwrTimeout = j;
    }

    public final void setExpirationDate(int i) {
        this.expirationDate = i;
    }

    public final void setNtpHost(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.ntpHost = str;
    }

    public final void setSecretKey(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.secretKey = str;
    }

    public final void setSecretKeyID(long j) {
        this.secretKeyID = j;
    }

    public final void setTroubleMsg(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.troubleMsg = str;
    }

    public final void setUploadHost(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.uploadHost = str;
    }

    public final void setUploadHostForTech(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.uploadHostForTech = str;
    }

    public final void setUploadIntervalCount(int i) {
        this.uploadIntervalCount = i;
    }

    public final void setUploadIntervalTime(long j) {
        this.uploadIntervalTime = j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GlobalBean(uploadHost='");
        sb.append(this.uploadHost);
        sb.append("', uploadIntervalTime=");
        sb.append(this.uploadIntervalTime);
        sb.append(", uploadIntervalCount=");
        sb.append(this.uploadIntervalCount);
        sb.append(", accumulateIntervalTime=");
        sb.append(this.accumulateIntervalTime);
        sb.append(", accumulateIntervalCount=");
        sb.append(this.accumulateIntervalCount);
        sb.append(", clearNotCoreTimeout=");
        sb.append(this.clearNotCoreTimeout);
        sb.append(", accountIntervalTime=");
        sb.append(this.accountIntervalTime);
        sb.append(", troubleMsg='");
        sb.append(this.troubleMsg);
        sb.append("', cwrTimeout=");
        sb.append(this.cwrTimeout);
        sb.append(", expirationDate=");
        sb.append(this.expirationDate);
        sb.append(", secretKey='");
        sb.append(this.secretKey);
        sb.append("', secretKeyID=");
        sb.append(this.secretKeyID);
        sb.append(", ntpHost=");
        sb.append(this.ntpHost);
        sb.append(", uploadHostForTech=");
        return q15.a(sb, this.uploadHostForTech, ')');
    }
}
