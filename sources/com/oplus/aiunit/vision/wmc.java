package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gfi;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.foundation.database.album.entry.CoverItem;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Pattern;

/* compiled from: MediaSet.java */
/* loaded from: classes8.dex */
public abstract class wmc extends MediaObject {
    public String j;
    public String k;
    public String l;
    public String m;
    public u93 o;
    public volatile boolean p;
    public final CopyOnWriteArrayList e = new CopyOnWriteArrayList();
    public final Object f = new Object();
    public final WeakHashMap<qs4, Object> g = new WeakHashMap<>();
    public String h = " CASE  WHEN (datetaken IS NOT NULL AND datetaken > 0 ) THEN datetaken ELSE date_modified * 1000 END ASC, local_media._id ASC";
    public List<fue> i = new ArrayList();
    public boolean n = true;

    public wmc(long j) {
        super(j);
    }

    public static int w(fue fue, List list) {
        if (list == null || list.isEmpty()) {
            return -1;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((qlc) list.get(i)).b == fue) {
                return i;
            }
        }
        return -1;
    }

    public final int A(fue fue, boolean z) {
        String str;
        long currentTimeMillis = System.currentTimeMillis();
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = new String[]{GalleryOpenProvider.COLUMN_ITEM_MODIFIED};
        Pattern pattern = m65.f7057a;
        aVar.g = "_id = " + fue.b + " AND (invalid IN (0,4))";
        aVar.m = new e93();
        aVar.l = "1";
        Cursor cursor = (Cursor) aVar.b().a();
        try {
            if (cursor == null) {
                kg8.n("MediaSet", "getIndexOfItemWhenFixOrder, cursor is null!");
                if (cursor != null) {
                    cursor.close();
                }
                return -1;
            } else if (cursor.moveToFirst()) {
                long j = cursor.getLong(0);
                cursor.close();
                StringBuilder sb = new StringBuilder(" SELECT count(_id) FROM local_media WHERE ");
                Long valueOf = Long.valueOf(j);
                if (z) {
                    str = " < ";
                } else {
                    str = " > ";
                }
                sb.append("((date_modified" + str + valueOf + ") OR ((date_modified = " + valueOf + ") AND (_id" + str + ((Object) fue.b) + ")))");
                sb.append(" AND (invalid IN (0,4)) AND ");
                sb.append(m65.q("local_media"));
                String R = R();
                if (!TextUtils.isEmpty(R)) {
                    mu4.c(sb, " AND (", R, ")");
                }
                gfi.a aVar2 = new gfi.a();
                aVar2.f6623a = 0;
                aVar2.b = 20;
                aVar2.h = new e93();
                aVar2.f = sb.toString();
                cursor = (Cursor) aVar2.a().a();
                try {
                    if (cursor == null) {
                        kg8.n("MediaSet", "getIndexOfItemWhenFixOrder query fail");
                        if (cursor != null) {
                            cursor.close();
                        }
                        return -1;
                    } else if (!cursor.moveToFirst()) {
                        kg8.n("MediaSet", "getIndexOfItemWhenFixOrder moveToFirst fail");
                        cursor.close();
                        return -1;
                    } else {
                        int i = cursor.getInt(0);
                        StringBuilder sb2 = new StringBuilder("getIndexOfItemWhenFixOrder index:");
                        sb2.append(i);
                        sb2.append(", cost:");
                        kg8 kg8 = kg8.f6299a;
                        sb2.append(System.currentTimeMillis() - currentTimeMillis);
                        kg8.d("MediaSet", sb2.toString());
                        cursor.close();
                        return i;
                    }
                } finally {
                }
            } else {
                kg8.d("MediaSet", "getIndexOfItemWhenFixOrder, query dateModified, removed!");
                cursor.close();
                return -1;
            }
        } finally {
        }
    }

    public kda B() {
        return null;
    }

    public int C() {
        return ((shc) this).n0(false);
    }

    public List<qlc> D(int i, int i2) {
        return M(i, i2);
    }

    public String E() {
        return this.m;
    }

    public Uri[] F(int i, int i2) {
        return null;
    }

    public String G() {
        return this.j;
    }

    public String H() {
        return this.h;
    }

    public List<fue> I(int i, int i2) {
        return new ArrayList();
    }

    public int J() {
        return 0;
    }

    public int K() {
        return 0;
    }

    public Bundle L(Bundle bundle) {
        return new Bundle();
    }

    public List<qlc> M(int i, int i2) {
        return new ArrayList();
    }

    public wmc N(int i) {
        throw new IndexOutOfBoundsException();
    }

    public List<wmc> O(int i, int i2) {
        return new ArrayList();
    }

    public int P() {
        return 0;
    }

    public String Q() {
        return "MediaSet";
    }

    @Nullable
    public String R() {
        return null;
    }

    public boolean S() {
        u93 u93 = this.o;
        if (u93 == null || !u93.b.compareAndSet(true, false)) {
            return false;
        }
        return true;
    }

    public abstract boolean T();

    public boolean U() {
        return false;
    }

    public boolean V() {
        return this instanceof ngb;
    }

    public void W(@Nullable Uri uri) {
        synchronized (this.f) {
            int size = this.g.size();
            qs4[] qs4Arr = new qs4[size];
            this.g.keySet().toArray(qs4Arr);
            for (int i = 0; i < size; i++) {
                qs4 qs4 = qs4Arr[i];
                if (qs4 != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    qs4.onContentDirty(uri);
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    if (currentTimeMillis2 > 5) {
                        kg8.I("MediaSet", "notifyContentChanged cost so many time:" + currentTimeMillis2 + ", mediaSet:" + this + ", listener:" + qs4);
                    }
                }
            }
        }
    }

    public boolean X(boolean z) {
        return false;
    }

    public final void Y(qs4 qs4) {
        synchronized (this.f) {
            if (this.g.containsKey(qs4)) {
                kg8.d("MediaSet", "addContentListener, already add this listener");
            } else {
                this.g.put(qs4, null);
            }
        }
    }

    public final void Z(Uri[] uriArr) {
        this.o = new u93(this, uriArr, false);
    }

    public abstract long a0();

    public boolean b0(List<CoverItem> list) {
        return false;
    }

    public void c0(String str) {
        this.k = str;
    }

    public void d0(kda kda) {
        throw new UnsupportedOperationException();
    }

    public void e0(String str) {
        this.m = str;
    }

    public boolean f0(int i) {
        return false;
    }

    public final void g0(qs4 qs4) {
        synchronized (this.f) {
            if (!this.g.containsKey(qs4)) {
                kg8.d("MediaSet", "removeContentListener, listener do not exist");
            } else {
                this.g.remove(qs4);
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.model.data.base.MediaObject
    public long h() {
        return 0;
    }

    @Override // com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final boolean i() {
        return false;
    }

    public final void l() {
        u93 u93 = this.o;
        if (u93 != null) {
            u93.b.compareAndSet(true, false);
        }
    }

    public void m(wmc wmc) {
        if (B() != null) {
            wmc.d0(B().f(null));
        }
        WeakHashMap<qs4, Object> weakHashMap = this.g;
        if (!weakHashMap.isEmpty()) {
            wmc.g.clear();
            wmc.g.putAll(weakHashMap);
        }
        String str = this.m;
        if (str != null) {
            wmc.e0(str);
        }
    }

    public final void n() {
        u93 u93 = this.o;
        if (u93 != null) {
            u93.b.compareAndSet(false, true);
        }
    }

    public synchronized List<fue> o() {
        if (this.n) {
            this.n = false;
            this.i = I(0, q());
        }
        if (this.i == null) {
            kg8.H("MediaSet", 3, new vmc(0));
            return new ArrayList();
        }
        return new ArrayList(this.i);
    }

    public void onContentDirty(@Nullable Uri uri) {
        W(uri);
    }

    public List<Integer> p() {
        return new ArrayList();
    }

    public int q() {
        return 0;
    }

    public int r() {
        int q = q();
        if (q <= 0 || B() == null) {
            return 0;
        }
        String order = B().getOrder();
        if (TextUtils.isEmpty(order)) {
            return 0;
        }
        String upperCase = order.toUpperCase();
        int indexOf = upperCase.indexOf("DESC");
        int indexOf2 = upperCase.indexOf("ASC");
        if (indexOf2 <= -1) {
            return 0;
        }
        if (indexOf == -1 || indexOf2 < indexOf) {
            return q - 1;
        }
        return 0;
    }

    public List<qlc> s() {
        List<qlc> s;
        List<qlc> M = M(r(), 1);
        if (!M.isEmpty()) {
            return new ArrayList(M);
        }
        int P = P();
        for (int i = 0; i < P; i++) {
            wmc N = N(i);
            if (!(N == null || (s = N.s()) == null)) {
                return new ArrayList(s);
            }
        }
        return new ArrayList();
    }

    public String t() {
        return this.k;
    }

    public String u(boolean z) {
        return H();
    }

    public String v() {
        return this.m;
    }

    public int x(fue fue, int i) {
        int i2 = 0;
        int max = Math.max(0, i - 1250);
        int w = w(fue, M(max, 2500));
        if (w != -1) {
            return max + w;
        }
        if (max == 0) {
            i2 = 2500;
        }
        List<qlc> M = M(i2, 2500);
        while (true) {
            int w2 = w(fue, M);
            if (w2 != -1) {
                return i2 + w2;
            }
            if (M.size() < 2500) {
                return -1;
            }
            i2 += 2500;
            M = M(i2, 2500);
        }
    }

    public final int y(fue fue) {
        long currentTimeMillis = System.currentTimeMillis();
        gfi.a aVar = new gfi.a();
        int i = 0;
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new e93();
        StringBuilder sb = new StringBuilder("select group_concat(_id,',') from (select _id FROM local_media WHERE (invalid IN (0,4)) AND ");
        sb.append(m65.q("local_media"));
        String R = R();
        if (!TextUtils.isEmpty(R)) {
            mu4.c(sb, " AND (", R, ")");
        }
        String H = H();
        if (!TextUtils.isEmpty(H)) {
            sb.append(" ORDER BY ");
            sb.append(H);
        }
        sb.append(")");
        aVar.f = sb.toString();
        aVar.g = null;
        Cursor cursor = (Cursor) cg2.a(aVar);
        try {
            if (cursor == null) {
                kg8.o("MediaSet", "getIndexOfItemByPath query fail", null);
                if (cursor != null) {
                    cursor.close();
                }
                return -1;
            } else if (!cursor.moveToFirst()) {
                kg8.o("MediaSet", "getIndexOfItemByPath moveToFirst fail", null);
                cursor.close();
                return -1;
            } else {
                String string = cursor.getString(0);
                kg8 kg8 = kg8.f6299a;
                long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                if (TextUtils.isEmpty(string)) {
                    kg8.o("MediaSet", "getIndexOfItemByPath mediaIdsStr isEmpty", null);
                    cursor.close();
                    return -1;
                }
                String[] split = string.split(",");
                if (split.length <= 0) {
                    kg8.o("MediaSet", "getIndexOfItemByPath mediaIds.len:" + split.length, null);
                    cursor.close();
                    return -1;
                }
                String str = fue.b;
                if (bi8.g()) {
                    kg8.e("MediaSet", "getIndexOfItemByPath mediaId:" + Arrays.toString(split) + ", mediaIds len:" + split.length, null);
                }
                if (!str.equals(split[0])) {
                    i = -1;
                }
                int i2 = 1;
                int length = split.length - 1;
                if (i == -1 && length != 0 && str.equals(split[length])) {
                    i = length;
                }
                if (i == -1) {
                    while (true) {
                        if (i2 >= length) {
                            break;
                        } else if (str.equals(split[i2])) {
                            i = i2;
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
                if (bi8.f2380a) {
                    kg8.e("MediaSet", "getIndexOfItemByPath, index:" + i + ", queryCost:" + currentTimeMillis2 + ", allCostTime:" + (System.currentTimeMillis() - currentTimeMillis), null);
                }
                cursor.close();
                return i;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                try {
                    cursor.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public int z(int i, fue fue) {
        try {
            String H = H();
            if (H.equals("date_modified ASC, local_media._id ASC")) {
                return A(fue, true);
            }
            if (H.equals("date_modified DESC, local_media._id DESC")) {
                return A(fue, false);
            }
            return y(fue);
        } catch (Exception e) {
            kg8.o("MediaSet", "getIndexOfItem error:", e);
            return x(fue, i);
        }
    }
}
