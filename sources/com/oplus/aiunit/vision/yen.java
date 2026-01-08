package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.ehm;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoEncoder.kt */
/* loaded from: classes8.dex */
public final class yen {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f12530a;
    public final int b;
    public final ehm c;
    public final gin d;

    public yen() {
        this(null, null, null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yen)) {
            return false;
        }
        yen yen = (yen) obj;
        if (Intrinsics.areEqual(this.f12530a, yen.f12530a) && this.b == yen.b && Intrinsics.areEqual(this.c, yen.c) && Intrinsics.areEqual(this.d, yen.d) && Intrinsics.areEqual((Object) null, (Object) null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = (this.c.hashCode() + l65.a(this.b, this.f12530a.hashCode() * 31, 31)) * 31;
        gin gin = this.d;
        if (gin == null) {
            i = 0;
        } else {
            i = gin.hashCode();
        }
        return ((hashCode + i) * 31) + 0;
    }

    public final String toString() {
        return "VideoExportConfigs(exportUri=" + this.f12530a + ", exportFormat=" + this.b + ", duration=" + this.c + ", videoSpec=" + this.d + ", audioSpec=null)";
    }

    public yen(Uri uri, ehm ehm, gin gin, int i) {
        if ((i & 1) != 0) {
            uri = Uri.EMPTY;
            Intrinsics.checkNotNullExpressionValue(uri, "EMPTY");
        }
        ehm = (i & 4) != 0 ? ehm.c.f3696a : ehm;
        gin = (i & 8) != 0 ? null : gin;
        Intrinsics.checkNotNullParameter(uri, "exportUri");
        Intrinsics.checkNotNullParameter(ehm, "duration");
        this.f12530a = uri;
        this.b = 0;
        this.c = ehm;
        this.d = gin;
    }
}
