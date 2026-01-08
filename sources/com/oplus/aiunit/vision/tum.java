package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.gallery.basebiz.transition.b;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoTransitionMaker.kt */
/* loaded from: classes8.dex */
public final class tum {

    /* renamed from: a  reason: collision with root package name */
    public final RectF f10531a;
    public final RectF b;
    public final boolean c;
    public final boolean d;
    public final String e;
    public final boolean f;
    public final b g;
    public final b h;

    public tum() {
        this((RectF) null, false, false, (String) null, false, (b) null, (b) null, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tum)) {
            return false;
        }
        tum tum = (tum) obj;
        if (Intrinsics.areEqual(this.f10531a, tum.f10531a) && Intrinsics.areEqual(this.b, tum.b) && this.c == tum.c && this.d == tum.d && Intrinsics.areEqual(this.e, tum.e) && this.f == tum.f && Intrinsics.areEqual(this.g, tum.g) && Intrinsics.areEqual(this.h, tum.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.b.hashCode();
        int a2 = rd5.a(this.d, rd5.a(this.c, (hashCode + (this.f10531a.hashCode() * 31)) * 31, 31), 31);
        String str = this.e;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int a3 = rd5.a(this.f, (a2 + i) * 31, 31);
        return this.h.hashCode() + ((this.g.hashCode() + a3) * 31);
    }

    public final String toString() {
        return "Transition(remoteSourceBounds=" + this.f10531a + ", localSourceBounds=" + this.b + ", isEnterTransitionAnimationEnabled=" + this.c + ", isExitTransitionAnimationEnabled=" + this.d + ", positionControllerKey=" + this.e + ", isForceFinishActivity=" + this.f + ", enterTransition=" + this.g + ", exitTransition=" + this.h + ')';
    }

    public tum(RectF rectF, RectF rectF2, boolean z, boolean z2, String str, boolean z3, b bVar, b bVar2) {
        Intrinsics.checkNotNullParameter(rectF, "remoteSourceBounds");
        Intrinsics.checkNotNullParameter(rectF2, "localSourceBounds");
        Intrinsics.checkNotNullParameter(bVar, "enterTransition");
        Intrinsics.checkNotNullParameter(bVar2, "exitTransition");
        this.f10531a = rectF;
        this.b = rectF2;
        this.c = z;
        this.d = z2;
        this.e = str;
        this.f = z3;
        this.g = bVar;
        this.h = bVar2;
    }

    public /* synthetic */ tum(RectF rectF, boolean z, boolean z2, String str, boolean z3, b bVar, b bVar2, int i) {
        this((i & 1) != 0 ? new RectF() : rectF, (i & 2) != 0 ? new RectF() : null, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? null : str, (i & 32) == 0 ? z3 : false, (i & 64) != 0 ? new b(null) : bVar, (i & 128) != 0 ? new b(null) : bVar2);
    }
}
