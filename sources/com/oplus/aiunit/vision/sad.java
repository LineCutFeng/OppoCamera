package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.collection.ArrayMap;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;

/* compiled from: MtpSource.java */
/* loaded from: classes8.dex */
public final class sad extends ymc {
    public final lad g = new lad(this.f12615a);

    public sad() {
        super("mtp");
        this.b.put(u1l.f10621a, 0);
        ArrayMap<fue, Integer> arrayMap = this.c;
        arrayMap.put(u1l.b, 1);
        arrayMap.put(u1l.c, 2);
        g();
    }

    @Override // com.oplus.aiunit.vision.mda
    public final MediaObject a(fue fue) {
        rue rue = this.d;
        int b = rue.b(fue);
        Context context = this.f12615a;
        lad lad = this.g;
        if (b == 0) {
            return new had(fue, context, lad);
        }
        if (b == 1) {
            return new gad(fue, context, Integer.parseInt(rue.f9633a.get().get(0)), lad);
        }
        if (b == 2) {
            String[] m = fue.m(fue.b);
            if (m.length == 2) {
                return new pad(fue, Integer.parseInt(m[0]), lad);
            }
            throw new IllegalArgumentException("MTP_ITEM path illegal:" + fue);
        }
        throw new RuntimeException("bad path: " + fue);
    }

    @Override // com.oplus.aiunit.vision.ymc
    public final void e() {
        lad lad = this.g;
        lad.d = false;
        kad kad = lad.c;
        if (kad != null) {
            synchronized (kad.b) {
                kad.b.remove(lad);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ymc
    public final void f() {
        lad lad = this.g;
        lad.d = true;
        kad kad = lad.c;
        if (kad != null) {
            synchronized (kad.b) {
                if (!kad.b.contains(lad)) {
                    kad.b.add(lad);
                }
            }
        }
        lad.d();
    }
}
