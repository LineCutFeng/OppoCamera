package com.oplus.aiunit.vision;

import kotlin.jvm.JvmInline;

/* compiled from: StickerViewModel.kt */
@JvmInline
/* loaded from: classes10.dex */
public final class jkh {

    /* renamed from: a  reason: collision with root package name */
    public final int f5934a;

    public /* synthetic */ jkh(int i) {
        this.f5934a = i;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof jkh) && this.f5934a == ((jkh) obj).f5934a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f5934a);
    }

    public final String toString() {
        return kj1.a(new StringBuilder("Position(number="), this.f5934a, ')');
    }
}
