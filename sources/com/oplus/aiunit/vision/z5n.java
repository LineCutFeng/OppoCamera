package com.oplus.aiunit.vision;

import androidx.annotation.VisibleForTesting;
import com.oplus.gallery.framework.abilities.cast.action.CastSlideTo;

/* compiled from: UpdateContentAction.kt */
/* loaded from: classes9.dex */
public final class z5n implements r5a {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f12855a;
    public final boolean b;
    public final CastSlideTo c;
    public final boolean d;
    public final boolean e;
    public final int f;

    /* compiled from: UpdateContentAction.kt */
    @VisibleForTesting(otherwise = 3)
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public boolean f12856a;
        public boolean b;
        public boolean d;
        public boolean f;
        public CastSlideTo c = CastSlideTo.SLIDE_TO_NONE;
        public int e = -1;
    }

    public z5n(a aVar) {
        this.f12855a = aVar.f12856a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.f;
        this.f = aVar.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UpdateContentAction(");
        sb.append(super.toString());
        sb.append(", requestId=0, replay=");
        sb.append(this.f12855a);
        sb.append(", updateCurrent=");
        sb.append(this.b);
        sb.append(", slideTo=");
        sb.append(this.c);
        sb.append(", allowDuplicateRes=");
        sb.append(this.d);
        sb.append(", slot=");
        return kj1.a(sb, this.f, ')');
    }
}
