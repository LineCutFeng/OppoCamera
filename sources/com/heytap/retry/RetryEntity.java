package com.heytap.retry;

import com.heytap.nearx.cloudconfig.anotation.FieldIndex;
import com.oplus.aiunit.vision.eeb;
import com.oplus.aiunit.vision.vdo;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RetryEntity.kt */
@Deprecated(message = "move to okhttp3_extension module", replaceWith = @ReplaceWith(expression = "com.heytap.okhttp.extension.retry.RetryEntity", imports = {}))
@eeb
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/heytap/retry/RetryEntity;", "", "", "retryUrl", "Ljava/lang/String;", "getRetryUrl", "()Ljava/lang/String;", "retryCount", "getRetryCount", "com.heytap.nearx.common"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class RetryEntity {
    @FieldIndex(index = 1)
    private final String retryUrl = "";
    @FieldIndex(index = 2)
    private final String retryCount = "";

    public RetryEntity() {
        Intrinsics.checkNotNullParameter("", "retryUrl");
        Intrinsics.checkNotNullParameter("", "retryCount");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RetryEntity)) {
            return false;
        }
        RetryEntity retryEntity = (RetryEntity) obj;
        if (!Intrinsics.areEqual(this.retryUrl, retryEntity.retryUrl) || !Intrinsics.areEqual(this.retryCount, retryEntity.retryCount)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        String str = this.retryUrl;
        int i2 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i3 = i * 31;
        String str2 = this.retryCount;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RetryEntity(retryUrl=");
        sb.append(this.retryUrl);
        sb.append(", retryCount=");
        return vdo.a(sb, this.retryCount, ")");
    }
}
