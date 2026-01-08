package com.oplus.aiunit.vision;

import android.content.IntentFilter;
import android.os.Handler;
import com.videoeditor.requestconverter.utils.VideoUtils;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReceiverData.kt */
/* loaded from: classes9.dex */
public final class qgi {

    /* renamed from: a  reason: collision with root package name */
    public final ske f8985a;
    public final IntentFilter b;
    public final String c;
    public final Handler d;

    public qgi(ske ske, IntentFilter intentFilter, String str, Handler handler) {
        Intrinsics.checkNotNullParameter(ske, VideoUtils.STRING_VIDEO_ASPECT_RATIO_ORIGINAL);
        Intrinsics.checkNotNullParameter(intentFilter, "filter");
        this.f8985a = ske;
        this.b = intentFilter;
        this.c = str;
        this.d = handler;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qgi)) {
            return false;
        }
        qgi qgi = (qgi) obj;
        if (Intrinsics.areEqual(this.f8985a, qgi.f8985a) && Intrinsics.areEqual(this.d, qgi.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f8985a.hashCode() * 31;
        Handler handler = this.d;
        if (handler != null) {
            i = handler.hashCode();
        } else {
            i = 0;
        }
        return hashCode + i;
    }

    public final String toString() {
        return "ReceiverData(original=" + this.f8985a + ", filter=" + this.b + ", permission=" + this.c + ", scheduler=" + this.d + ')';
    }
}
