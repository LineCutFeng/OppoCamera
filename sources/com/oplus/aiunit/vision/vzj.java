package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.u0k;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SessionNode.kt */
/* loaded from: classes10.dex */
public final class vzj {

    /* renamed from: a  reason: collision with root package name */
    public vzj f11500a;
    public vzj b;
    public final nzj<?> c;
    public int d;

    public vzj(vzj vzj, vzj vzj2, nzj nzj, int i, u0k.a aVar) {
        Intrinsics.checkNotNullParameter(nzj, "session");
        Intrinsics.checkNotNullParameter(aVar, "nodeCallback");
        this.f11500a = vzj;
        this.b = vzj2;
        this.c = nzj;
        this.d = i;
        nzj.g = new uzj(aVar, this);
    }

    public final String toString() {
        String str;
        nzj<?> nzj;
        nzj<?> nzj2;
        StringBuilder sb = new StringBuilder("SessionNode(pos=");
        sb.append(this.d);
        sb.append(", name=");
        sb.append(this.c.f7848a);
        sb.append(", prev=");
        vzj vzj = this.f11500a;
        String str2 = null;
        if (vzj == null || (nzj2 = vzj.c) == null) {
            str = null;
        } else {
            str = nzj2.f7848a;
        }
        sb.append(str);
        sb.append(", next=");
        vzj vzj2 = this.b;
        if (!(vzj2 == null || (nzj = vzj2.c) == null)) {
            str2 = nzj.f7848a;
        }
        sb.append(str2);
        sb.append(", ");
        sb.append(this.c);
        sb.append(')');
        return sb.toString();
    }
}
