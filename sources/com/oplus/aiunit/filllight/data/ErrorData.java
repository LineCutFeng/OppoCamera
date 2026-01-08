package com.oplus.aiunit.filllight.data;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ErrorData {

    /* renamed from: a  reason: collision with root package name */
    public final int f1688a;
    public final String b;

    public ErrorData(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "errorMsg");
        this.f1688a = i;
        this.b = str;
    }

    public static /* synthetic */ ErrorData copy$default(ErrorData errorData, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = errorData.f1688a;
        }
        if ((i2 & 2) != 0) {
            str = errorData.b;
        }
        return errorData.copy(i, str);
    }

    public final int component1() {
        return this.f1688a;
    }

    public final String component2() {
        return this.b;
    }

    public final ErrorData copy(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "errorMsg");
        return new ErrorData(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ErrorData)) {
            return false;
        }
        ErrorData errorData = (ErrorData) obj;
        if (this.f1688a == errorData.f1688a && Intrinsics.areEqual(this.b, errorData.b)) {
            return true;
        }
        return false;
    }

    public final int getErrorCode() {
        return this.f1688a;
    }

    public final String getErrorMsg() {
        return this.b;
    }

    public int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f1688a) * 31);
    }

    public String toString() {
        int i = this.f1688a;
        String str = this.b;
        return "ErrorData(errorCode=" + i + ", errorMsg=" + str + ")";
    }
}
