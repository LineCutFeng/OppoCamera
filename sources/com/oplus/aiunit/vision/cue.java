package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.eliminate.passerby.PasserbyState;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PasserbyListener.kt */
/* loaded from: classes10.dex */
public final class cue {

    /* renamed from: a  reason: collision with root package name */
    public final PasserbyState f2997a;
    public final zte b;
    public final List<Integer> c;
    public final due d;
    public final boolean e;

    public cue(PasserbyState passerbyState, zte zte, List<Integer> list, due due, boolean z) {
        Intrinsics.checkNotNullParameter(passerbyState, "state");
        this.f2997a = passerbyState;
        this.b = zte;
        this.c = list;
        this.d = due;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        cue cue;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof cue) && this.f2997a == (cue = (cue) obj).f2997a && Intrinsics.areEqual(this.b, cue.b) && Intrinsics.areEqual(this.c, cue.c) && Intrinsics.areEqual(this.d, cue.d) && this.e == cue.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int hashCode = this.f2997a.hashCode() * 31;
        int i3 = 0;
        zte zte = this.b;
        if (zte == null) {
            i = 0;
        } else {
            i = zte.hashCode();
        }
        int i4 = (hashCode + i) * 31;
        List<Integer> list = this.c;
        if (list == null) {
            i2 = 0;
        } else {
            i2 = list.hashCode();
        }
        int i5 = (i4 + i2) * 31;
        due due = this.d;
        if (due != null) {
            i3 = due.hashCode();
        }
        return Boolean.hashCode(this.e) + ((i5 + i3) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PasserbyStatus(state=");
        sb.append(this.f2997a);
        sb.append(", layers=");
        sb.append(this.b);
        sb.append(", layerIds=");
        sb.append(this.c);
        sb.append(", passerbyTips=");
        sb.append(this.d);
        sb.append(", isDetectResult=");
        return lg2.c(sb, this.e, ')');
    }
}
