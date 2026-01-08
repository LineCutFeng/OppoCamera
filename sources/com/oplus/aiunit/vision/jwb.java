package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import androidx.annotation.NonNull;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;

/* compiled from: LocalMediaDataManager.java */
/* loaded from: classes9.dex */
public final class jwb {
    public static final jwb c = new jwb();
    public final Context b = zt4.f13129a;

    /* renamed from: a  reason: collision with root package name */
    public final zbm f6073a = new zbm();

    /* compiled from: LocalMediaDataManager.java */
    /* loaded from: classes9.dex */
    public static final class a {
        public static final String[] u = {GalleryOpenProvider.COLUMN_MEDIA_ID, "_data", "media_type", "mime_type", "datetaken", GalleryOpenProvider.COLUMN_ITEM_MODIFIED, "latitude", "longitude", "tagflags", "description", "orientation", "resolution", "duration", "sync_status", "bit_format", "title", "scan_error", "codec_type", "ext_tag_flags", "extra_msg"};

        /* renamed from: a  reason: collision with root package name */
        public int f6074a;
        public String b;
        public long c;
        public int d;
        public String e;
        public String f;
        public int g;
        public long h;
        public double i;
        public double j;
        public int k;
        public String l;
        public Long m;
        public int n;
        public int o;
        public String p;
        public int q;
        public String r;
        public long s;
        public String t;

        public static a a(Cursor cursor) {
            a aVar = new a();
            aVar.f6074a = cursor.getInt(0);
            aVar.b = cursor.getString(1);
            aVar.d = cursor.getInt(2);
            aVar.e = cursor.getString(3);
            aVar.c = cursor.getLong(4);
            aVar.h = cursor.getLong(5);
            aVar.i = cursor.getDouble(6);
            aVar.j = cursor.getDouble(7);
            aVar.m = Long.valueOf(cursor.getLong(8));
            aVar.l = cursor.getString(9);
            aVar.k = cursor.getInt(10);
            aVar.f = cursor.getString(11);
            aVar.g = cursor.getInt(12);
            aVar.n = cursor.getInt(13);
            aVar.o = cursor.getInt(14);
            aVar.p = cursor.getString(15);
            aVar.q = cursor.getInt(16);
            aVar.r = cursor.getString(17);
            aVar.s = cursor.getLong(18);
            aVar.t = cursor.getString(19);
            return aVar;
        }

        @NonNull
        public final String toString() {
            StringBuilder sb = new StringBuilder("Entry{id: ");
            sb.append(this.f6074a);
            sb.append(", type: ");
            sb.append(this.d);
            sb.append(", mimeType: ");
            sb.append(this.e);
            sb.append(", tagFlags: ");
            sb.append(this.m);
            sb.append(", orientation: ");
            sb.append(this.k);
            sb.append(", description: ");
            sb.append(this.l);
            sb.append(", resolution: ");
            sb.append(this.f);
            sb.append(", duration: ");
            sb.append(this.g);
            sb.append(", dateTaken: ");
            sb.append(this.c);
            sb.append(", dateModified: ");
            sb.append(this.h);
            sb.append(", mBitFormat: ");
            sb.append(this.o);
            sb.append(", mTitle: ");
            sb.append(this.p);
            sb.append(", mScanError: ");
            sb.append(this.q);
            sb.append(", mCodecType: ");
            sb.append(this.r);
            sb.append(", mExtTagFlags: ");
            sb.append(this.s);
            sb.append(", mExtraMsg: ");
            return vdo.a(sb, this.t, "}");
        }
    }
}
