package com.oplus.deepthinker.sdk.app.aidl.proton.intentdecision;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.irl;
import com.oplus.aiunit.vision.k3f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppData.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B9\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J=\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\tHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/aidl/proton/intentdecision/AppData;", "", "packageName", "", "appName", "appScore", "", "appChannel", "", "", "(Ljava/lang/String;Ljava/lang/String;DLjava/util/List;)V", "getAppChannel", "()Ljava/util/List;", "getAppName", "()Ljava/lang/String;", "getAppScore", "()D", "getPackageName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class AppData {
    @SerializedName("app_channel")
    private final List<Integer> appChannel;
    @SerializedName("app_name")
    private final String appName;
    @SerializedName("app_score")
    private final double appScore;
    @SerializedName("package_name")
    private final String packageName;

    public AppData() {
        this(null, null, 0.0d, null, 15, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.oplus.deepthinker.sdk.app.aidl.proton.intentdecision.AppData */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AppData copy$default(AppData appData, String str, String str2, double d, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = appData.packageName;
        }
        if ((i & 2) != 0) {
            str2 = appData.appName;
        }
        if ((i & 4) != 0) {
            d = appData.appScore;
        }
        if ((i & 8) != 0) {
            list = appData.appChannel;
        }
        return appData.copy(str, str2, d, list);
    }

    public final String component1() {
        return this.packageName;
    }

    public final String component2() {
        return this.appName;
    }

    public final double component3() {
        return this.appScore;
    }

    public final List<Integer> component4() {
        return this.appChannel;
    }

    public final AppData copy(String str, String str2, double d, List<Integer> list) {
        return new AppData(str, str2, d, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppData)) {
            return false;
        }
        AppData appData = (AppData) obj;
        if (Intrinsics.areEqual(this.packageName, appData.packageName) && Intrinsics.areEqual(this.appName, appData.appName) && Intrinsics.areEqual((Object) Double.valueOf(this.appScore), (Object) Double.valueOf(appData.appScore)) && Intrinsics.areEqual(this.appChannel, appData.appChannel)) {
            return true;
        }
        return false;
    }

    public final List<Integer> getAppChannel() {
        return this.appChannel;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final double getAppScore() {
        return this.appScore;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public int hashCode() {
        int i;
        int i2;
        String str = this.packageName;
        int i3 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i4 = i * 31;
        String str2 = this.appName;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int a2 = k3f.a(this.appScore, (i4 + i2) * 31, 31);
        List<Integer> list = this.appChannel;
        if (list != null) {
            i3 = list.hashCode();
        }
        return a2 + i3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AppData(packageName=");
        sb.append((Object) this.packageName);
        sb.append(", appName=");
        sb.append((Object) this.appName);
        sb.append(", appScore=");
        sb.append(this.appScore);
        sb.append(", appChannel=");
        return irl.a(sb, this.appChannel, ')');
    }

    public AppData(String str, String str2, double d, List<Integer> list) {
        this.packageName = str;
        this.appName = str2;
        this.appScore = d;
        this.appChannel = list;
    }

    public /* synthetic */ AppData(String str, String str2, double d, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? 0.0d : d, (i & 8) != 0 ? null : list);
    }
}
