package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.basebiz.widget.SlotView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TalkBackHelper.kt */
/* loaded from: classes8.dex */
public final class qd5 {

    /* renamed from: a  reason: collision with root package name */
    public View f8930a;
    public final int b;
    public final int c;
    public final long d;
    public final long e;
    public final boolean f;

    public qd5(SlotView slotView, int i, int i2, long j, long j2, boolean z) {
        this.f8930a = slotView;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = j2;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qd5)) {
            return false;
        }
        qd5 qd5 = (qd5) obj;
        if (Intrinsics.areEqual(this.f8930a, qd5.f8930a) && this.b == qd5.b && this.c == qd5.c && this.d == qd5.d && this.e == qd5.e && this.f == qd5.f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        View view = this.f8930a;
        if (view == null) {
            i = 0;
        } else {
            i = view.hashCode();
        }
        return Boolean.hashCode(this.f) + u8b.a(this.e, u8b.a(this.d, l65.a(this.c, l65.a(this.b, i * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DescriptionRequest(view=");
        sb.append(this.f8930a);
        sb.append(", position=");
        sb.append(this.b);
        sb.append(", mediaType=");
        sb.append(this.c);
        sb.append(", dateTaken=");
        sb.append(this.d);
        sb.append(", duration=");
        sb.append(this.e);
        sb.append(", isChecked=");
        return lg2.c(sb, this.f, ')');
    }
}
