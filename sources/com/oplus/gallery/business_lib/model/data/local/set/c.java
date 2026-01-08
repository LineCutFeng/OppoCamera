package com.oplus.gallery.business_lib.model.data.local.set;

import android.content.Context;
import android.net.Uri;
import com.oplus.aiunit.vision.eg2;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.jt8;
import com.oplus.aiunit.vision.m65;
import com.oplus.aiunit.vision.oj5;
import com.oplus.aiunit.vision.or4;
import com.oplus.aiunit.vision.pr4;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.tv9;
import com.oplus.aiunit.vision.u93;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.zm7;
import com.oplus.gallery.business_lib.model.data.local.set.r;
import com.oplus.gallery.framework.datatmp.R$string;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CardCaseAlbum.kt */
/* loaded from: classes8.dex */
public final class c extends r {
    public static final oj5 G = or4.a();
    public static final oj5 H = (oj5) or4.c.getValue();
    public static final oj5 O = (oj5) or4.b.getValue();
    public static final oj5 P = (oj5) or4.d.getValue();
    public static final Uri[] Q = {jt8.b, Uri.parse("content://com.oplus.gallery.database.provider.gallery/scan_health"), j45.c, j45.b};
    public int F;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(int i, Context context, fue fue, boolean z) {
        super(i, context, fue);
        Intrinsics.checkNotNullParameter(context, "application");
        Intrinsics.checkNotNullParameter(fue, "path");
        this.C = new r.a(this.y, H.c(), u(!z), eg2.c());
        this.m = "卡证档案";
        this.o = new u93(this, Q, true);
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String E() {
        String string = this.c.getResources().getString(R$string.main_title_card_case);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final int J() {
        return pr4.d();
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "CardCaseAlbum";
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final String R() {
        String R = super.R();
        int i = this.F;
        if (i == 1) {
            StringBuilder b = zm7.b(R, " AND ");
            tv9.f10545a.getClass();
            b.append("_data NOT IN ( SELECT _data FROM scan_health WHERE " + tv9.c + ") AND " + m65.m("local_media"));
            return b.toString();
        } else if (i != 2) {
            return R;
        } else {
            StringBuilder b2 = zm7.b(R, " AND ");
            tv9.f10545a.getClass();
            b2.append("_data IN ( SELECT _data FROM scan_health WHERE " + tv9.c + ") AND " + m65.m("local_media"));
            return b2.toString();
        }
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final boolean U() {
        return true;
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        return ((super.h() & -268435457) | 17179869184L) & -68719476737L & -18014398509481985L;
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.shc
    public final int i0() {
        if (this.x == -1) {
            B0(pr4.e());
        }
        return this.x;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final void m(wmc wmc) {
        super.m(wmc);
        if (wmc instanceof c) {
            ((c) wmc).F = this.F;
        }
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final List<qlc> s() {
        ArrayList J0 = J0(false);
        Intrinsics.checkNotNullExpressionValue(J0, "getCoverItems(...)");
        List<qlc> mutableList = CollectionsKt.toMutableList((Collection) J0);
        if (!mutableList.isEmpty()) {
            return mutableList;
        }
        mutableList.add(qlc.U);
        return mutableList;
    }

    @Override // com.oplus.aiunit.vision.shc
    public final boolean t0(boolean z) {
        boolean z2;
        int i;
        if (z) {
            return true;
        }
        int i2 = this.u;
        if (i2 == -2 || this.t == -2) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2 || ((i = this.t) != -1 && i2 != -1 && this.s == i + i2)) {
            return false;
        }
        return true;
    }
}
