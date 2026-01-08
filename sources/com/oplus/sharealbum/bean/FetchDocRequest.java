package com.oplus.sharealbum.bean;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.q15;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FetchDocRequest.kt */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/oplus/sharealbum/bean/FetchDocRequest;", "", "appName", "", "bizName", "(Ljava/lang/String;Ljava/lang/String;)V", "getAppName", "()Ljava/lang/String;", "setAppName", "(Ljava/lang/String;)V", "getBizName", "setBizName", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class FetchDocRequest {
    private String appName;
    private String bizName;

    public FetchDocRequest() {
        this(null, null, 3, null);
    }

    public static /* synthetic */ FetchDocRequest copy$default(FetchDocRequest fetchDocRequest, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fetchDocRequest.appName;
        }
        if ((i & 2) != 0) {
            str2 = fetchDocRequest.bizName;
        }
        return fetchDocRequest.copy(str, str2);
    }

    public final String component1() {
        return this.appName;
    }

    public final String component2() {
        return this.bizName;
    }

    public final FetchDocRequest copy(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "appName");
        Intrinsics.checkNotNullParameter(str2, "bizName");
        return new FetchDocRequest(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FetchDocRequest)) {
            return false;
        }
        FetchDocRequest fetchDocRequest = (FetchDocRequest) obj;
        if (Intrinsics.areEqual(this.appName, fetchDocRequest.appName) && Intrinsics.areEqual(this.bizName, fetchDocRequest.bizName)) {
            return true;
        }
        return false;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getBizName() {
        return this.bizName;
    }

    public int hashCode() {
        return this.bizName.hashCode() + (this.appName.hashCode() * 31);
    }

    public final void setAppName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.appName = str;
    }

    public final void setBizName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bizName = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FetchDocRequest(appName=");
        sb.append(this.appName);
        sb.append(", bizName=");
        return q15.a(sb, this.bizName, ')');
    }

    public FetchDocRequest(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "appName");
        Intrinsics.checkNotNullParameter(str2, "bizName");
        this.appName = str;
        this.bizName = str2;
    }

    public /* synthetic */ FetchDocRequest(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "atlas" : str, (i & 2) != 0 ? "atlas_faq" : str2);
    }
}
