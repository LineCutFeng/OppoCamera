package com.oplus.aiunit.vision;

import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ActionReceiver.kt */
/* loaded from: classes9.dex */
public final class xs {

    /* renamed from: a  reason: collision with root package name */
    public final String f12243a;
    public final String b;
    public final int c;

    public xs(String str, String str2, int i) {
        Intrinsics.checkNotNullParameter(str, TrackHelper.KEY_ACTION_NAME);
        this.f12243a = str;
        this.b = str2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xs)) {
            return false;
        }
        xs xsVar = (xs) obj;
        if (Intrinsics.areEqual(this.f12243a, xsVar.f12243a) && Intrinsics.areEqual(this.b, xsVar.b) && this.c == xsVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f12243a.hashCode() * 31;
        String str = this.b;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return Integer.hashCode(this.c) + ((hashCode + i) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActionReceiverProperties(action=");
        sb.append(this.f12243a);
        sb.append(", permission=");
        sb.append(this.b);
        sb.append(", flags=");
        return kj1.a(sb, this.c, ')');
    }
}
