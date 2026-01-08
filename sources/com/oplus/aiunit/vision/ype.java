package com.oplus.aiunit.vision;

import androidx.annotation.VisibleForTesting;

/* compiled from: PageScrollAction.kt */
/* loaded from: classes9.dex */
public final class ype implements r5a {

    /* renamed from: a  reason: collision with root package name */
    public final int f12660a;
    public final float b;

    /* compiled from: PageScrollAction.kt */
    @VisibleForTesting(otherwise = 3)
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public int f12661a = -1;
        public float b;
    }

    public ype(a aVar) {
        this.f12660a = aVar.f12661a;
        this.b = aVar.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PageScrollAction(");
        sb.append(super.toString());
        sb.append(", requestId=0, position=");
        sb.append(this.f12660a);
        sb.append(", positionOffset=");
        return tue.b(sb, this.b, ')');
    }
}
