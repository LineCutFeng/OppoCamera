package com.oplus.aiunit.vision;

import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LocationEntry.kt */
/* loaded from: classes8.dex */
public final class fyb implements Comparable<fyb> {
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public String f4340a;
    @JvmField
    public String b;
    @JvmField
    public String c;
    @JvmField
    public tw4 d;
    @JvmField
    public int e;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.lang.Comparable
    public final int compareTo(fyb fyb) {
        fyb fyb2 = fyb;
        Intrinsics.checkNotNullParameter(fyb2, TrackHelper.KEY_ENTRY);
        return Integer.compare(fyb2.e, this.e);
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
