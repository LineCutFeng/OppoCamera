package com.oplus.deepthinker.sdk.app.userprofile.labels;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.mu7;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppPreferenceLabel.kt */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B%\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0015\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0004HÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR&\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/userprofile/labels/AppPreferenceLabel;", "", "result", "", "", "", "generateTime", "", "(Ljava/util/Map;J)V", "getGenerateTime", "()J", "setGenerateTime", "(J)V", "getResult", "()Ljava/util/Map;", "setResult", "(Ljava/util/Map;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class AppPreferenceLabel {
    private long generateTime;
    private Map<String, Double> result;

    public AppPreferenceLabel() {
        this(null, 0, 3, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.deepthinker.sdk.app.userprofile.labels.AppPreferenceLabel */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AppPreferenceLabel copy$default(AppPreferenceLabel appPreferenceLabel, Map map, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            map = appPreferenceLabel.result;
        }
        if ((i & 2) != 0) {
            j = appPreferenceLabel.generateTime;
        }
        return appPreferenceLabel.copy(map, j);
    }

    public final Map<String, Double> component1() {
        return this.result;
    }

    public final long component2() {
        return this.generateTime;
    }

    public final AppPreferenceLabel copy(Map<String, Double> map, long j) {
        Intrinsics.checkNotNullParameter(map, "result");
        return new AppPreferenceLabel(map, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppPreferenceLabel)) {
            return false;
        }
        AppPreferenceLabel appPreferenceLabel = (AppPreferenceLabel) obj;
        if (Intrinsics.areEqual(this.result, appPreferenceLabel.result) && this.generateTime == appPreferenceLabel.generateTime) {
            return true;
        }
        return false;
    }

    public final long getGenerateTime() {
        return this.generateTime;
    }

    public final Map<String, Double> getResult() {
        return this.result;
    }

    public int hashCode() {
        return Long.hashCode(this.generateTime) + (this.result.hashCode() * 31);
    }

    public final void setGenerateTime(long j) {
        this.generateTime = j;
    }

    public final void setResult(Map<String, Double> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.result = map;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AppPreferenceLabel(result=");
        sb.append(this.result);
        sb.append(", generateTime=");
        return mu7.a(sb, this.generateTime, ')');
    }

    public AppPreferenceLabel(Map<String, Double> map, long j) {
        Intrinsics.checkNotNullParameter(map, "result");
        this.result = map;
        this.generateTime = j;
    }

    public /* synthetic */ AppPreferenceLabel(Map map, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? MapsKt.emptyMap() : map, (i & 2) != 0 ? 0 : j);
    }
}
