package com.oplus.aiunit.vision;

import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.eraser.data.RequestParamConstant;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PredecodeManager.kt */
@VisibleForTesting
/* loaded from: classes8.dex */
public final class vlh {

    /* renamed from: a  reason: collision with root package name */
    public final String f11319a;
    public final String b;
    public final long c;
    public final int d;

    public vlh(String str, String str2, long j, int i) {
        Intrinsics.checkNotNullParameter(str, RequestParamConstant.PARAM_KEY_IMAGE_URI);
        this.f11319a = str;
        this.b = str2;
        this.c = j;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vlh)) {
            return false;
        }
        vlh vlh = (vlh) obj;
        if (Intrinsics.areEqual(this.f11319a, vlh.f11319a) && Intrinsics.areEqual(this.b, vlh.b) && this.c == vlh.c && this.d == vlh.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f11319a.hashCode() * 31;
        String str = this.b;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return Integer.hashCode(this.d) + u8b.a(this.c, (hashCode + i) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PredecodeArgs(imageUri=");
        sb.append(this.f11319a);
        sb.append(", imagePath=");
        sb.append(this.b);
        sb.append(", imageDateInMillis=");
        sb.append(this.c);
        sb.append(", targetSize=");
        return kj1.a(sb, this.d, ')');
    }
}
