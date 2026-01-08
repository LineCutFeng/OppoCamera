package com.oplus.aiunit.vision;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MyAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class qjk {

    /* renamed from: a  reason: collision with root package name */
    public final Set<Integer> f9025a;
    public final Set<fue> b;

    public qjk(LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2) {
        Intrinsics.checkNotNullParameter(linkedHashSet, "shortcutAlbumSetIds");
        Intrinsics.checkNotNullParameter(linkedHashSet2, "shortcutAlbumSetPaths");
        this.f9025a = linkedHashSet;
        this.b = linkedHashSet2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qjk)) {
            return false;
        }
        qjk qjk = (qjk) obj;
        if (Intrinsics.areEqual(this.f9025a, qjk.f9025a) && Intrinsics.areEqual(this.b, qjk.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f9025a.hashCode() * 31);
    }

    public final String toString() {
        return "ShortCutAlbumSetInfo(shortcutAlbumSetIds=" + this.f9025a + ", shortcutAlbumSetPaths=" + this.b + ')';
    }
}
