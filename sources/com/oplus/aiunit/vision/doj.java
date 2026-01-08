package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.archv2.section.Section;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SectionSpec.kt */
/* loaded from: classes9.dex */
public final class doj {

    /* renamed from: a  reason: collision with root package name */
    public final Class<? extends Section> f3367a;

    public doj(Class<? extends Section> cls) {
        Intrinsics.checkNotNullParameter(cls, "sectionClazz");
        this.f3367a = cls;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof doj) && Intrinsics.areEqual(this.f3367a, ((doj) obj).f3367a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f3367a.hashCode();
    }

    public final String toString() {
        return "SectionSpec(sectionClazz=" + this.f3367a + ')';
    }
}
