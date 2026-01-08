package com.oplus.gallery.foundation.database.album.entry;

import android.database.Cursor;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.cx7;
import com.oplus.aiunit.vision.dm0;
import com.oplus.aiunit.vision.m65;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.foundation.database.album.entry.CoverItem;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BucketEntry.kt */
@SourceDebugExtension({"SMAP\nBucketEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BucketEntry.kt\ncom/oplus/gallery/foundation/database/album/entry/BucketEntry\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,323:1\n1#2:324\n1855#3,2:325\n*S KotlinDebug\n*F\n+ 1 BucketEntry.kt\ncom/oplus/gallery/foundation/database/album/entry/BucketEntry\n*L\n181#1:325,2\n*E\n"})
/* loaded from: classes9.dex */
public class b {
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public final int f13971a;
    @JvmField
    public String b;
    @JvmField
    public String c;
    @JvmField
    public final String d;
    @JvmField
    public final List<Integer> e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    @JvmField
    public CoverItem n;

    public b(int i, String str, String str2, String str3) {
        cx7.a(str, "bucketName", str2, "bucketPath", str3, MapBundleKey.MapObjKey.OBJ_DIR);
        this.f13971a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = CollectionsKt.mutableListOf(Integer.valueOf(i));
        a(i);
    }

    public final void a(int i) {
        Integer valueOf = Integer.valueOf(i);
        List<Integer> list = this.e;
        if (!list.contains(valueOf)) {
            list.add(Integer.valueOf(i));
        }
    }

    public final void b(b bVar, int i, int i2) {
        Intrinsics.checkNotNullParameter(bVar, "other");
        int i3 = this.g + bVar.g;
        boolean z = false;
        if (i3 < 0) {
            i3 = 0;
        }
        this.g = i3;
        e(this.i + bVar.i);
        f(this.j + bVar.j);
        int i4 = this.h + bVar.h;
        if (i4 < 0) {
            i4 = 0;
        }
        this.h = i4;
        int i5 = this.k + bVar.k;
        if (i5 < 0) {
            i5 = 0;
        }
        this.k = i5;
        int i6 = this.l + bVar.l;
        if (i6 < 0) {
            i6 = 0;
        }
        this.l = i6;
        int i7 = this.m + bVar.m;
        if (i7 < 0) {
            i7 = 0;
        }
        this.m = i7;
        CoverItem coverItem = this.n;
        if (coverItem != null && dm0.q(coverItem, bVar.n, i, i2)) {
            z = true;
        }
        if (z) {
            this.n = bVar.n;
        }
    }

    public final void c(Cursor cursor, LinkedHashMap linkedHashMap) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Intrinsics.checkNotNullParameter(linkedHashMap, "columnIndexMap");
        Integer num = (Integer) linkedHashMap.get("trashedCount");
        Integer num2 = null;
        boolean z8 = true;
        int i = 0;
        if (num != null) {
            if (num.intValue() > -1) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (!z7) {
                num = null;
            }
            if (num != null) {
                int i2 = cursor.getInt(num.intValue());
                if (i2 < 0) {
                    i2 = 0;
                }
                this.f = i2;
            }
        }
        Integer num3 = (Integer) linkedHashMap.get("totalCount");
        if (num3 != null) {
            if (num3.intValue() > -1) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (!z6) {
                num3 = null;
            }
            if (num3 != null) {
                int i3 = cursor.getInt(num3.intValue());
                if (i3 < 0) {
                    i3 = 0;
                }
                this.g = i3;
            }
        }
        Integer num4 = (Integer) linkedHashMap.get("imgCount");
        if (num4 != null) {
            if (num4.intValue() > -1) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (!z5) {
                num4 = null;
            }
            if (num4 != null) {
                int i4 = cursor.getInt(num4.intValue());
                if (i4 < 0) {
                    i4 = 0;
                }
                this.h = i4;
            }
        }
        Integer num5 = (Integer) linkedHashMap.get("imgLocalCount");
        if (num5 != null) {
            if (num5.intValue() > -1) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (!z4) {
                num5 = null;
            }
            if (num5 != null) {
                e(cursor.getInt(num5.intValue()));
            }
        }
        Integer num6 = (Integer) linkedHashMap.get("videoLocalCount");
        if (num6 != null) {
            if (num6.intValue() > -1) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                num6 = null;
            }
            if (num6 != null) {
                f(cursor.getInt(num6.intValue()));
            }
        }
        Integer num7 = (Integer) linkedHashMap.get("gifCount");
        if (num7 != null) {
            if (num7.intValue() > -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                num7 = null;
            }
            if (num7 != null) {
                int i5 = cursor.getInt(num7.intValue());
                if (i5 < 0) {
                    i5 = 0;
                }
                this.k = i5;
            }
        }
        Integer num8 = (Integer) linkedHashMap.get("jpegCount");
        if (num8 != null) {
            if (num8.intValue() > -1) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                num8 = null;
            }
            if (num8 != null) {
                int i6 = cursor.getInt(num8.intValue());
                if (i6 < 0) {
                    i6 = 0;
                }
                this.l = i6;
            }
        }
        Integer num9 = (Integer) linkedHashMap.get("heifCount");
        if (num9 != null) {
            if (num9.intValue() <= -1) {
                z8 = false;
            }
            if (z8) {
                num2 = num9;
            }
            if (num2 != null) {
                int i7 = cursor.getInt(num2.intValue());
                if (i7 >= 0) {
                    i = i7;
                }
                this.m = i;
            }
        }
        CoverItem.Companion.getClass();
        this.n = CoverItem.a.a(cursor, linkedHashMap);
    }

    public final void d(Cursor cursor, LinkedHashMap linkedHashMap) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Intrinsics.checkNotNullParameter(linkedHashMap, "cacheColumnIndexMap");
        int B = m65.B((Integer) linkedHashMap.get(GalleryOpenProvider.COLUMN_COUNT), cursor);
        int i = 0;
        if (B < 0) {
            B = 0;
        }
        this.g = B;
        e(m65.B((Integer) linkedHashMap.get("local_image"), cursor));
        f(m65.B((Integer) linkedHashMap.get("local_video"), cursor));
        int B2 = m65.B((Integer) linkedHashMap.get("image"), cursor);
        if (B2 < 0) {
            B2 = 0;
        }
        this.h = B2;
        int B3 = m65.B((Integer) linkedHashMap.get("gif"), cursor);
        if (B3 < 0) {
            B3 = 0;
        }
        this.k = B3;
        int B4 = m65.B((Integer) linkedHashMap.get("jpeg"), cursor);
        if (B4 < 0) {
            B4 = 0;
        }
        this.l = B4;
        int B5 = m65.B((Integer) linkedHashMap.get("heif"), cursor);
        if (B5 >= 0) {
            i = B5;
        }
        this.m = i;
    }

    public final void e(int i) {
        if (i < 0) {
            i = 0;
        }
        this.i = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (bVar.f13971a != this.f13971a) {
            return false;
        }
        int size = bVar.e.size();
        List<Integer> list = this.e;
        if (size != list.size()) {
            return false;
        }
        for (int i = 0; i < size; i++) {
            if (bVar.e.get(i).intValue() != list.get(i).intValue()) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i) {
        if (i < 0) {
            i = 0;
        }
        this.j = i;
    }

    public final int hashCode() {
        return this.f13971a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("B(bId=");
        sb.append(this.f13971a);
        sb.append(FileHighlighter.PARAMS_DIVIDER);
        sb.append(this.c);
        sb.append(",tCount=");
        sb.append(this.f);
        sb.append(",count=");
        sb.append(this.g);
        sb.append(",img=");
        sb.append(this.h);
        sb.append(",gif=");
        sb.append(this.k);
        sb.append(",jpg=");
        sb.append(this.l);
        sb.append(",heif=");
        return cic.a(sb, this.m, ") ");
    }

    public /* synthetic */ b(String str, String str2, int i) {
        this(i, str, str2, "");
    }
}
