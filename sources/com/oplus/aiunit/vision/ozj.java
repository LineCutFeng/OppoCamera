package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.editor.PipelineEditMode;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SessionConfig.kt */
/* loaded from: classes9.dex */
public final class ozj {

    /* renamed from: a  reason: collision with root package name */
    public final String f8285a;
    public final boolean b;
    public final PipelineEditMode c;
    public final dme d;
    public final nth e;
    public final float f;
    public final int g;
    public final int h;
    public final float i;

    public ozj(String str, boolean z, PipelineEditMode pipelineEditMode, dme dme, nth nth, float f, int i, int i2, float f2) {
        Intrinsics.checkNotNullParameter(str, "sessionName");
        Intrinsics.checkNotNullParameter(pipelineEditMode, "pipelineEditMode");
        Intrinsics.checkNotNullParameter(dme, "output");
        Intrinsics.checkNotNullParameter(nth, "preview");
        this.f8285a = str;
        this.b = z;
        this.c = pipelineEditMode;
        this.d = dme;
        this.e = nth;
        this.f = f;
        this.g = i;
        this.h = i2;
        this.i = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ozj)) {
            return false;
        }
        ozj ozj = (ozj) obj;
        if (Intrinsics.areEqual(this.f8285a, ozj.f8285a) && this.b == ozj.b && this.c == ozj.c && Intrinsics.areEqual(this.d, ozj.d) && Intrinsics.areEqual(this.e, ozj.e) && Float.compare(this.f, ozj.f) == 0 && this.g == ozj.g && this.h == ozj.h && Float.compare(this.i, ozj.i) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int a2 = rd5.a(this.b, this.f8285a.hashCode() * 31, 31);
        int hashCode = this.d.hashCode();
        int hashCode2 = this.e.hashCode();
        return Float.hashCode(this.i) + l65.a(this.h, l65.a(this.g, ym4.a(this.f, (hashCode2 + ((hashCode + ((this.c.hashCode() + a2) * 31)) * 31)) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SessionConfig(sessionName=");
        sb.append(this.f8285a);
        sb.append(", isForeground=");
        sb.append(this.b);
        sb.append(", pipelineEditMode=");
        sb.append(this.c);
        sb.append(", output=");
        sb.append(this.d);
        sb.append(", preview=");
        sb.append(this.e);
        sb.append(", longPhotoMinRatio=");
        sb.append(this.f);
        sb.append(", longPhotoMemoryLimit=");
        sb.append(this.g);
        sb.append(", photoMaxLength=");
        sb.append(this.h);
        sb.append(", displayHdrSdrRatio=");
        return tue.b(sb, this.i, ')');
    }
}
