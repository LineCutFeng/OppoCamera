package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: GuideEventDispatcher.kt */
/* loaded from: classes9.dex */
public final class tg9 {

    /* renamed from: a  reason: collision with root package name */
    public final String f10342a = "GOOGLE_PHOTO";
    public final boolean b;

    public tg9(boolean z) {
        Intrinsics.checkNotNullParameter("GOOGLE_PHOTO", "guideType");
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tg9)) {
            return false;
        }
        tg9 tg9 = (tg9) obj;
        if (Intrinsics.areEqual(this.f10342a, tg9.f10342a) && this.b == tg9.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f10342a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GuideEvent(guideType=");
        sb.append(this.f10342a);
        sb.append(", firstEnterGallery=");
        return lg2.c(sb, this.b, ')');
    }
}
