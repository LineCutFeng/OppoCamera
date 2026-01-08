package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ExtCameraAlbum.kt */
/* loaded from: classes8.dex */
public final class il7 extends n8h implements qs4 {
    public n8h A;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public il7(Context context) {
        super(context, t1l.t0);
        n8h n8h;
        Intrinsics.checkNotNullParameter(context, "context");
        kg8.F("ExtCameraAlbum", "setMode isLock:false");
        wmc h = j45.h(t1l.u0);
        if (h instanceof n8h) {
            n8h = (n8h) h;
        } else {
            n8h = null;
        }
        if (n8h != null) {
            n8h n8h2 = this.A;
            if (n8h != n8h2) {
                if (n8h2 != null) {
                    n8h2.g0(this);
                }
                this.A = n8h;
                n8h.Y(this);
                return;
            }
            return;
        }
        throw new NullPointerException("getMediaSet is null!");
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String E() {
        String str;
        n8h n8h = this.A;
        if (n8h != null) {
            str = n8h.E();
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.oplus.aiunit.vision.n8h, com.oplus.aiunit.vision.wmc
    public final Uri[] F(int i, int i2) {
        n8h n8h = this.A;
        if (n8h != null) {
            return n8h.F(i, i2);
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.n8h, com.oplus.aiunit.vision.wmc
    public final List<qlc> M(int i, int i2) {
        List<qlc> list;
        n8h n8h = this.A;
        if (n8h != null) {
            list = n8h.M(i, i2);
        } else {
            list = null;
        }
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // com.oplus.aiunit.vision.n8h, com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "ExtCameraAlbum";
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final long a0() {
        n8h n8h = this.A;
        if (n8h != null) {
            return n8h.a0();
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        long j;
        n8h n8h = this.A;
        if (n8h != null) {
            j = n8h.h();
        } else {
            j = 0;
        }
        return j & -18014398509481985L;
    }

    @Override // com.oplus.aiunit.vision.shc
    public final int n0(boolean z) {
        n8h n8h = this.A;
        if (n8h != null) {
            return n8h.n0(false);
        }
        return -1;
    }

    @Override // com.oplus.aiunit.vision.n8h, com.oplus.aiunit.vision.wmc
    public final int x(fue fue, int i) {
        Intrinsics.checkNotNullParameter(fue, "path");
        n8h n8h = this.A;
        if (n8h != null) {
            return n8h.x(fue, i);
        }
        return -1;
    }
}
