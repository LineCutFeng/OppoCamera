package com.platform.usercenter.account.ams.ipc;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.q15;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Beans.kt */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/platform/usercenter/account/ams/ipc/TraceLogBean;", "", "level", "", "(Ljava/lang/String;)V", "getLevel", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "account-service-ipc_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class TraceLogBean {
    private final String level;

    public TraceLogBean(String str) {
        Intrinsics.checkNotNullParameter(str, "level");
        this.level = str;
    }

    public static /* synthetic */ TraceLogBean copy$default(TraceLogBean traceLogBean, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = traceLogBean.level;
        }
        return traceLogBean.copy(str);
    }

    public final String component1() {
        return this.level;
    }

    public final TraceLogBean copy(String str) {
        Intrinsics.checkNotNullParameter(str, "level");
        return new TraceLogBean(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof TraceLogBean) && Intrinsics.areEqual(this.level, ((TraceLogBean) obj).level)) {
            return true;
        }
        return false;
    }

    public final String getLevel() {
        return this.level;
    }

    public int hashCode() {
        return this.level.hashCode();
    }

    public String toString() {
        return q15.a(new StringBuilder("TraceLogBean(level="), this.level, ')');
    }
}
