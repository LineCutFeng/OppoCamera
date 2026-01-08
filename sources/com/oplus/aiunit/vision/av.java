package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.business.adjust.FxProgressType;
import com.oplus.gallery.videoeditorpage.video.business.adjust.ProgressType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AdjustAttr.kt */
/* loaded from: classes11.dex */
public final class av {

    /* renamed from: a  reason: collision with root package name */
    public final int f2097a;
    public final ProgressType b;
    public final FxProgressType c;
    public float d;
    public boolean e;

    public av(int i, ProgressType progressType, FxProgressType fxProgressType, float f, boolean z) {
        Intrinsics.checkNotNullParameter(progressType, "progressType");
        Intrinsics.checkNotNullParameter(fxProgressType, "fxProgressType");
        this.f2097a = i;
        this.b = progressType;
        this.c = fxProgressType;
        this.d = f;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        av avVar;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof av) && this.f2097a == (avVar = (av) obj).f2097a && this.b == avVar.b && this.c == avVar.c && Float.compare(this.d, avVar.d) == 0 && this.e == avVar.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        int hashCode2 = this.c.hashCode();
        return Boolean.hashCode(this.e) + ym4.a(this.d, (hashCode2 + ((hashCode + (Integer.hashCode(this.f2097a) * 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdjustAttr(order=");
        sb.append(this.f2097a);
        sb.append(", progressType=");
        sb.append(this.b);
        sb.append(", fxProgressType=");
        sb.append(this.c);
        sb.append(", currentProgress=");
        sb.append(this.d);
        sb.append(", switch=");
        return lg2.c(sb, this.e, ')');
    }

    public /* synthetic */ av(int i, ProgressType progressType, FxProgressType fxProgressType, int i2) {
        this(i, progressType, fxProgressType, 0.0f, (i2 & 16) != 0);
    }
}
