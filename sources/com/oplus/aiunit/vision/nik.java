package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.oplus.aiunit.vision.ebi;
import com.oplus.gallery.business_lib.api.ISharedSyncDM;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedMediaItem.kt */
/* loaded from: classes8.dex */
public final class nik extends qlc {
    public static final /* synthetic */ int g0 = 0;
    public String V;
    public String W;
    public String X;
    public String Y;
    public String Z;
    public boolean a0;
    public int b0;
    public String c0;
    public lxb d0;
    public long e0 = -1;
    public volatile boolean f0;

    /* compiled from: SharedMediaItem.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        /* JADX WARNING: Code restructure failed: missing block: B:31:0x0170, code lost:
            if (com.oplus.aiunit.vision.bl5.c(new com.oplus.aiunit.vision.ora(r6, com.oplus.gallery.business_lib.cache.CacheType.IMAGE_BLOB_CACHE, 1, 0)) == true) goto L_0x0174;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static com.oplus.aiunit.vision.nik a(android.database.Cursor r11) {
            /*
            // Method dump skipped, instructions count: 375
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.nik.a.a(android.database.Cursor):com.oplus.aiunit.vision.nik");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nik(fue fue) {
        super(MediaObject.k());
        Intrinsics.checkNotNullParameter(fue, "path");
        fue.j(this);
        this.b = fue;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final Bundle N(Bundle bundle) {
        Bundle N = super.N(bundle);
        N.putBoolean("key_shared_thumbnail_downloaded", this.a0);
        N.putBoolean("key_shared_video_downloaded", h0());
        N.putBoolean("key_shared_file", true);
        Intrinsics.checkNotNullExpressionValue(N, "apply(...)");
        return N;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final boolean S() {
        boolean z;
        String str = this.G;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final boolean W() {
        return !TextUtils.isEmpty(this.j);
    }

    @Override // com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final Uri e() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        return wnc.i(context, this.j, String.valueOf(this.g), false);
    }

    public final lxb g0() {
        boolean z;
        lxb lxb;
        if (this.f0) {
            String str = this.Z;
            if (str == null || str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                ISharedSyncDM l = e01.l();
                String str2 = this.Z;
                Intrinsics.checkNotNull(str2);
                String h = l.h(str2);
                if (h == null) {
                    h = this.j;
                }
                String[] h0 = qwb.h0();
                Intrinsics.checkNotNullExpressionValue(h0, "getProjection(...)");
                Intrinsics.checkNotNull(h);
                Intrinsics.checkNotNullParameter(h0, "projection");
                Intrinsics.checkNotNullParameter(h, "filePath");
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 0;
                aVar.f = h0;
                aVar.g = "_data = ?";
                aVar.h = new String[]{h};
                aVar.m = new wlc();
                Object a2 = aVar.b().a();
                Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
                qlc qlc = (qlc) CollectionsKt.firstOrNull((List<? extends Object>) ((List) a2));
                if (qlc instanceof lxb) {
                    lxb = (lxb) qlc;
                } else {
                    lxb = null;
                }
                this.d0 = lxb;
            }
            this.f0 = false;
        }
        return this.d0;
    }

    @Override // com.oplus.aiunit.vision.qlc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        long j;
        long j2 = this.e0;
        if (j2 != -1) {
            return j2;
        }
        int i = this.b0;
        boolean z = true;
        if (i == 0 || i == 1) {
            j = 3298534883328L;
        } else {
            j = 3848290697216L;
        }
        String c0 = e01.c().c0();
        if (c0 != null && !TextUtils.equals(c0, this.X) && !TextUtils.equals(c0, this.Y)) {
            j &= -1099511627777L;
        }
        String str = this.G;
        if (!(str == null || str.length() == 0)) {
            z = false;
        }
        if (z) {
            j &= -2199023255553L;
        }
        this.e0 = j;
        return j;
    }

    public final boolean h0() {
        String str;
        boolean z;
        boolean z2;
        lxb g02 = g0();
        if (g02 != null) {
            str = g02.w();
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return false;
        }
        tt7 tt7 = new tt7(str);
        if (tt7.e()) {
            String str2 = this.G;
            if (str2 == null || str2.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 || tt7.t() == this.k) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final String w() {
        String str;
        lxb g02 = g0();
        if (g02 != null) {
            str = g02.w();
        } else {
            str = null;
        }
        if (str != null) {
            return str;
        }
        String str2 = this.j;
        Intrinsics.checkNotNullExpressionValue(str2, "getFilePath(...)");
        return str2;
    }
}
