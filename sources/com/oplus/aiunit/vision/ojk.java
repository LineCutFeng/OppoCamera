package com.oplus.aiunit.vision;

import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShootPerson.kt */
/* loaded from: classes9.dex */
public final class ojk implements Comparable<ojk> {
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public int f8090a;
    @JvmField
    public String b;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.lang.Comparable
    public final int compareTo(ojk ojk) {
        ojk ojk2 = ojk;
        Intrinsics.checkNotNullParameter(ojk2, TrackHelper.KEY_ENTRY);
        return -((int) Math.signum((float) (this.f8090a - ojk2.f8090a)));
    }

    @Override // java.lang.Object
    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // java.lang.Object
    public final int hashCode() {
        return super.hashCode();
    }
}
