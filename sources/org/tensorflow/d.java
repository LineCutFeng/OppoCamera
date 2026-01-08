package org.tensorflow;

import com.oplus.tblplayer.Constants;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private long[] f16398a;

    public d(long[] jArr) {
        this.f16398a = jArr;
    }

    public long a(int i) {
        return this.f16398a[i];
    }

    public String toString() {
        long[] jArr = this.f16398a;
        if (jArr == null) {
            return "<unknown>";
        }
        return Arrays.toString(jArr).replace("-1", Constants.STRING_VALUE_UNSET);
    }
}
