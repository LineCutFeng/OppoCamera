package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.output.SaveType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SaveData.kt */
/* loaded from: classes10.dex */
public final class yh7 {

    /* renamed from: a  reason: collision with root package name */
    public final String f12557a;
    public final SaveType b;
    public boolean c;

    public /* synthetic */ yh7() {
        throw null;
    }

    public yh7(String str, SaveType saveType, boolean z) {
        Intrinsics.checkNotNullParameter(str, "extendData");
        Intrinsics.checkNotNullParameter(saveType, "saveType");
        this.f12557a = str;
        this.b = saveType;
        this.c = z;
    }

    public final SaveType a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yh7)) {
            return false;
        }
        yh7 yh7 = (yh7) obj;
        if (Intrinsics.areEqual(this.f12557a, yh7.f12557a) && this.b == yh7.b && this.c == yh7.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        return Boolean.hashCode(this.c) + ((hashCode + (this.f12557a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExportData(extendData=");
        sb.append(this.f12557a);
        sb.append(", saveType=");
        sb.append(this.b);
        sb.append(", hasContentEdit=");
        return lg2.c(sb, this.c, ')');
    }
}
