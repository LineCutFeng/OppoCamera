package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.util.Pair;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gfi;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Pattern;

/* compiled from: MemoriesAlbum.java */
/* loaded from: classes8.dex */
public final class ssc extends shc {
    public static final Uri[] B = {jt8.b, kt8.a(), mt8.a(), j45.c};
    public final int A;
    public a y = null;
    public String z = null;

    public ssc(Context context, fue fue) {
        super(context);
        this.A = -1;
        this.A = Integer.parseInt(fue.b);
        Z(B);
        fue.j(this);
        this.b = fue;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final kda B() {
        return this.y;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String E() {
        a aVar = this.y;
        if (aVar == null) {
            return null;
        }
        return aVar.f10059a;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String G() {
        return this.z;
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final List<fue> I(int i, int i2) {
        long currentTimeMillis = System.currentTimeMillis();
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.f = utc.g(i, i2, R(), this.y.f, w51.f11559a);
        aVar.g = null;
        aVar.h = new w51();
        List<fue> list = (List) cg2.a(aVar);
        xn.c(currentTimeMillis, new StringBuilder("getPaths, cost time="), "MemoriesAlbum", null);
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<qlc> M(int i, int i2) {
        long currentTimeMillis = System.currentTimeMillis();
        s6o.b();
        String[] h0 = qwb.h0();
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.f = utc.g(i, i2, R(), this.y.f, h0);
        aVar.g = null;
        aVar.h = new wlc();
        List<qlc> list = (List) cg2.a(aVar);
        n4c.a(currentTimeMillis, new StringBuilder("getSubMediaItem, cost time="), "MemoriesAlbum");
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "MemoriesAlbum";
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final boolean V() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final void d0(kda kda) {
        a aVar = (a) kda;
        this.y = aVar;
        int i = aVar.c;
        this.z = aVar.d;
        E0(aVar.e, -1, -1);
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final List<qlc> s() {
        a aVar;
        CopyOnWriteArrayList copyOnWriteArrayList = this.e;
        if (!copyOnWriteArrayList.isEmpty() || (aVar = this.y) == null) {
            return new ArrayList(copyOnWriteArrayList);
        }
        copyOnWriteArrayList.addAll(utc.c(this.A, aVar.e()));
        return new ArrayList(copyOnWriteArrayList);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String u(boolean z) {
        Pattern pattern = m65.f7057a;
        return "local_media.datetaken DESC, local_media.media_id DESC";
    }

    @Override // com.oplus.aiunit.vision.shc
    public final int[] z0() {
        String[] k = m65.k();
        if (((HashMap) j0()).isEmpty()) {
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 5;
            aVar.f = k;
            aVar.g = R();
            aVar.m = new iw4();
            aVar.i = "media_type";
            return (int[]) aVar.b().a();
        }
        gfi.a aVar2 = new gfi.a();
        aVar2.f6623a = 0;
        aVar2.b = 20;
        aVar2.f = m65.s("local_media.media_type, count(*)", new Pair("memories_setmap_view", "local_media"), new Pair("_data", "_data"), R(), "local_media.media_type");
        aVar2.g = null;
        aVar2.h = new iw4();
        return (int[]) aVar2.a().a();
    }

    /* compiled from: MemoriesAlbum.java */
    /* loaded from: classes8.dex */
    public static class a implements kda {

        /* renamed from: a  reason: collision with root package name */
        public String f10059a;
        public int b;
        public int c;
        public String d;
        public int e;
        public String f;

        public a() {
            this.b = -1;
        }

        @Override // com.oplus.aiunit.vision.kda
        public final void b(String str) {
            this.f = str;
        }

        @Override // com.oplus.aiunit.vision.kda
        public final int d() {
            return 0;
        }

        @Override // com.oplus.aiunit.vision.kda
        public final String e() {
            return "set_id = " + this.b;
        }

        @Override // com.oplus.aiunit.vision.kda
        public final kda f(kda kda) {
            a aVar = new a();
            aVar.f10059a = this.f10059a;
            aVar.b = this.b;
            aVar.c = this.c;
            aVar.d = this.d;
            aVar.e = this.e;
            aVar.f = this.f;
            return aVar;
        }

        @Override // com.oplus.aiunit.vision.kda
        public final String getOrder() {
            return this.f;
        }

        @Override // com.oplus.aiunit.vision.kda
        public final String[] getProjection() {
            return null;
        }

        public a(int i, int i2, int i3, String str, String str2, String str3, boolean z) {
            this.f10059a = str;
            this.b = i;
            this.c = i2;
            this.d = str2;
            this.e = i3;
            this.f = str3;
        }

        public a(String str, int i, int i2, String str2, boolean z) {
            this.f10059a = str;
            this.b = i;
            this.e = i2;
            this.f = str2;
        }
    }
}
