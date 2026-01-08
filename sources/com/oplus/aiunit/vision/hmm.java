package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TrackEntry.kt */
/* loaded from: classes9.dex */
public final class hmm {

    /* renamed from: a  reason: collision with root package name */
    public final String f5141a;
    public final String b;
    public final Map<String, Object> c;

    public hmm(String str, String str2, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_EVENT);
        Intrinsics.checkNotNullParameter(map, "trackItems");
        this.f5141a = str;
        this.b = str2;
        this.c = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hmm)) {
            return false;
        }
        hmm hmm = (hmm) obj;
        if (Intrinsics.areEqual(this.f5141a, hmm.f5141a) && Intrinsics.areEqual(this.b, hmm.b) && Intrinsics.areEqual(this.c, hmm.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + nl.b(this.b, this.f5141a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrackEntry(type=");
        sb.append(this.f5141a);
        sb.append(", event=");
        sb.append(this.b);
        sb.append(", trackItems=");
        return q15.b(sb, this.c, ')');
    }
}
