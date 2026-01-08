package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.g48;
import com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/* compiled from: TimelineAlbum.java */
/* loaded from: classes8.dex */
public class abm extends shc {
    public static final fue F = t1l.O0.e("PersonalFilter");
    public static final Uri[] G = {jt8.b, j45.c, Uri.parse("content://com.oplus.gallery.database.provider.gallery/album_hide_on_time_line_page")};
    public boolean A;
    public boolean B;
    public String C;
    public String D;
    public Locale E;
    public final ConcurrentHashMap y;
    public final int z;

    public abm(Context context, int i) {
        super(context);
        this.y = new ConcurrentHashMap();
        this.A = true;
        this.B = true;
        this.z = i;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String E() {
        String G2 = G();
        if (G2 != null) {
            this.C = G2;
        }
        return this.C;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String G() {
        if (!this.A) {
            return null;
        }
        Locale a2 = xxb.a(this.c);
        if (this.E != a2 || this.A) {
            this.E = a2;
            I0();
        }
        return this.C;
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public String H() {
        return " CASE  WHEN (datetaken IS NOT NULL AND datetaken > 0 ) THEN datetaken ELSE date_modified * 1000 END DESC, local_media._id DESC";
    }

    public final void I0() {
        boolean z;
        String str;
        List<Integer> b = eg2.b();
        boolean z2 = false;
        if (!b.isEmpty()) {
            this.C = g48.p().q((long) b.get(0).intValue());
            this.k = g48.p().o((long) b.get(0).intValue());
            g48.a aVar = g48.p().k.get(Long.valueOf((long) b.get(0).intValue()));
            if (aVar != null) {
                str = aVar.a();
            } else {
                str = null;
            }
            this.l = str;
        }
        if (this.C != null) {
            z = true;
        } else {
            z = false;
        }
        this.A = z;
        if (this.k != null) {
            z2 = true;
        }
        this.B = z2;
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public synchronized Bundle L(Bundle bundle) {
        return super.L(bundle);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public List<qlc> M(int i, int i2) {
        boolean z;
        try {
            String H = H();
            int i3 = this.s;
            if (i3 < 2000 || i <= i3 / 2) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                i2 = Math.min(i3 - i, i2);
                i = Math.max(0, (this.s - i) - i2);
                H = " CASE  WHEN (datetaken IS NOT NULL AND datetaken > 0 ) THEN datetaken ELSE date_modified * 1000 END ASC, local_media._id ASC";
                kg8.d("TIMELINE.TimelineAlbum", "getSubMediaItem needRevert, start:" + i + ", count:" + i2 + ", totalCount:" + this.s);
            }
            long currentTimeMillis = System.currentTimeMillis();
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.f = qwb.h0();
            aVar.g = R();
            aVar.k = H;
            aVar.l = i + "," + i2;
            aVar.m = new wlc();
            List<qlc> list = (List) aVar.b().a();
            if (list != null) {
                if (z) {
                    Collections.reverse(list);
                }
                StringBuilder sb = new StringBuilder("getSubMediaItem,  cost time:");
                kg8 kg8 = kg8.f6299a;
                sb.append(System.currentTimeMillis() - currentTimeMillis);
                kg8.d("TIMELINE.TimelineAlbum", sb.toString());
                return list;
            }
        } catch (Exception e) {
            kg8.o("TIMELINE.TimelineAlbum", nx9.a("getSubMediaItem, start: ", i, ", count: ", i2, ", error:"), e);
        }
        return new ArrayList();
    }

    @Override // com.oplus.aiunit.vision.wmc
    public String Q() {
        return "TIMELINE.TimelineAlbum";
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final String R() {
        boolean z;
        if (TextUtils.isEmpty(this.D)) {
            if (!t1l.O0.equals(this.b)) {
                if (!F.equals(this.b) && !y1l.b.equals(this.b) && !y1l.f12362a.equals(this.b)) {
                    z = false;
                    this.D = MediaSetUtils.d(this.c, this.z, z);
                }
            }
            z = true;
            this.D = MediaSetUtils.d(this.c, this.z, z);
        }
        return m65.b(this.D, super.R());
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final void c0(String str) {
        boolean z;
        this.k = str;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        this.B = z;
        this.C = null;
        this.A = true;
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        return 1029;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<Integer> p() {
        return eg2.b();
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String t() {
        if (!this.A || !this.B) {
            return null;
        }
        if (this.k == null) {
            I0();
        }
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String v() {
        String G2 = G();
        if (G2 != null) {
            this.C = G2;
        }
        String str = this.l;
        if (str != null) {
            return str;
        }
        return this.C;
    }

    @Override // com.oplus.aiunit.vision.shc
    public void w0() {
        super.w0();
        this.y.clear();
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final int x(fue fue, int i) {
        return ((Integer) this.y.computeIfAbsent(fue, new Function(i) { // from class: com.oplus.aiunit.vision.yam
            public final /* synthetic */ int b;

            {
                this.b = r2;
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return abm.G0(abm.this, this.b, (fue) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.shc
    public void x0() {
        this.D = null;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final int z(int i, fue fue) {
        return ((Integer) this.y.computeIfAbsent(fue, new Function(i) { // from class: com.oplus.aiunit.vision.zam
            public final /* synthetic */ int b;

            {
                this.b = r2;
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return abm.H0(abm.this, this.b, (fue) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.shc
    public int[] z0() {
        long currentTimeMillis = System.currentTimeMillis();
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = m65.k();
        aVar.g = R();
        aVar.i = "media_type";
        aVar.m = new iw4();
        int[] iArr = (int[]) aVar.b().a();
        StringBuilder sb = new StringBuilder("querySubMediaItemTypeCount, time: ");
        kg8 kg8 = kg8.f6299a;
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        sb.append(", counts: ");
        sb.append(Arrays.toString(iArr));
        kg8.d("TIMELINE.TimelineAlbum", sb.toString());
        return iArr;
    }

    public abm(int i, Context context, fue fue) {
        this(context, z1n.d(i, fue));
        fue.j(this);
        this.b = fue;
        Z(G);
    }
}
