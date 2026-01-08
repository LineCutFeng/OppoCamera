package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import com.oplus.aiunit.vision.byb;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.framework.datatmp.R$string;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: LocationAlbumSet.java */
/* loaded from: classes8.dex */
public final class cyb extends uhc {
    public static final Uri[] u = {jt8.b, j45.f5743a, amj.n, j45.c};
    public ArrayList r = new ArrayList();
    public ContentResolver s;
    public String t;

    public cyb(Context context, fue fue) {
        super(MediaObject.k());
        this.s = context.getContentResolver();
        this.t = context.getResources().getString(R$string.model_location);
        this.o = new u93(this, u, true);
        fue.j(this);
        this.b = fue;
    }

    public static byb j0(fue fue, String str, int i, String str2, int i2) {
        byb byb = (byb) j45.g(fue);
        if (byb == null) {
            kg8.K("LocationAlbumSet", "createLocationAlbum locationAlbum is null, path is " + fue, null);
            return null;
        }
        byb.a0();
        byb.d0(new byb.a(str, i, str2));
        byb.E0(i2, -1, -1);
        return byb;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String E() {
        return this.t;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final synchronized wmc N(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.r;
            if (arrayList != null && i < arrayList.size()) {
                return (wmc) this.r.get(i);
            }
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final synchronized List<wmc> O(int i, int i2) {
        int i3;
        ArrayList arrayList = this.r;
        if (arrayList == null) {
            kg8.K("LocationAlbumSet", "getSubMediaSet mAlbumList is null", null);
            return null;
        }
        int size = arrayList.size();
        if (i >= 0 && i2 >= 1 && (i3 = i + i2) <= size) {
            return new ArrayList(this.r.subList(i, i3));
        }
        kg8.K("LocationAlbumSet", "getSubMediaSet exception, start:" + i + "count:" + i2, null);
        return null;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final synchronized int P() {
        int i;
        ArrayList arrayList = this.r;
        if (arrayList == null) {
            i = 0;
        } else {
            i = arrayList.size();
        }
        return i;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "LocationAlbumSet";
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x00ea A[LOOP:0: B:12:0x0086->B:25:0x00ea, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00bd A[EDGE_INSN: B:45:0x00bd->B:20:0x00bd ?: BREAK  , SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.uhc
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h0() {
        /*
        // Method dump skipped, instructions count: 303
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cyb.h0():void");
    }

    public final synchronized void i0() {
        this.r.clear();
        this.e.clear();
    }

    public final synchronized void k0(ArrayList arrayList) {
        qlc qlc;
        this.r.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            byb byb = (byb) it.next();
            if (byb != null && byb.n0(false) > 0) {
                this.r.add(byb);
            }
        }
        this.e.clear();
        for (int i = 0; i < 4; i++) {
            if (i >= this.r.size()) {
                break;
            }
            byb byb2 = (byb) this.r.get(i);
            if (!(byb2 == null || ((ArrayList) byb2.s()).isEmpty() || (qlc = (qlc) ((ArrayList) byb2.s()).get(0)) == null)) {
                this.e.add(qlc);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<qlc> s() {
        return new ArrayList(this.e);
    }
}
