package com.oplus.aiunit.vision;

import android.net.Uri;
import android.os.Handler;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CaptureOptions.kt */
/* loaded from: classes9.dex */
public final class e53 {

    /* renamed from: a  reason: collision with root package name */
    public final long f3545a;
    public final Uri b;
    public final String c;
    public final Handler d = null;

    public e53(long j, Uri uri, String str) {
        Intrinsics.checkNotNullParameter(uri, "contentUri");
        this.f3545a = j;
        this.b = uri;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e53)) {
            return false;
        }
        e53 e53 = (e53) obj;
        if (this.f3545a == e53.f3545a && Intrinsics.areEqual(this.b, e53.b) && Intrinsics.areEqual(this.c, e53.c) && Intrinsics.areEqual(this.d, e53.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = (this.b.hashCode() + (Long.hashCode(this.f3545a) * 31)) * 31;
        int i2 = 0;
        String str = this.c;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i3 = (hashCode + i) * 31;
        Handler handler = this.d;
        if (handler != null) {
            i2 = handler.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "CaptureOptions(frameAtTimeUs=" + this.f3545a + ", contentUri=" + this.b + ", codecType=" + this.c + ", callbackHandler=" + this.d + ')';
    }
}
