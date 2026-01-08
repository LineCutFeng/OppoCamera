package com.oplus.gallery.foundation.database.album.entry;

import android.database.Cursor;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.aiunit.vision.dm0;
import com.oplus.aiunit.vision.em0;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m65;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.foundation.database.album.entry.CoverItem;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.json.JSONArray;

/* compiled from: AlbumEntry.kt */
@SourceDebugExtension({"SMAP\nAlbumEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumEntry.kt\ncom/oplus/gallery/foundation/database/album/entry/AlbumEntry\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,232:1\n1855#2,2:233\n1855#2,2:235\n1#3:237\n*S KotlinDebug\n*F\n+ 1 AlbumEntry.kt\ncom/oplus/gallery/foundation/database/album/entry/AlbumEntry\n*L\n162#1:233,2\n177#1:235,2\n*E\n"})
/* loaded from: classes9.dex */
public class a {
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public final int f13970a;
    @JvmField
    public String b;
    @JvmField
    public String c;
    @JvmField
    public int d;
    @JvmField
    public final ArrayList e;
    @JvmField
    public final LinkedHashSet f;
    @JvmField
    public final ArrayList g;
    public int h;
    public int i;
    @JvmField
    public int j;
    @JvmField
    public int k;
    @JvmField
    public long l;
    @JvmField
    public long m;
    @JvmField
    public CoverItem n;
    @JvmField
    public boolean o;
    @JvmField
    public int p;

    public /* synthetic */ a() {
        throw null;
    }

    public a(int i, int i2, String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "albumPath");
        this.f13970a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = new ArrayList();
        this.f = new LinkedHashSet();
        this.g = new ArrayList();
        this.k = -1;
    }

    public final void a(b bVar) {
        d(bVar.c);
        ArrayList arrayList = this.g;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((b) it.next()).f13971a == bVar.f13971a) {
                return;
            }
        }
        arrayList.add(bVar);
    }

    public final void b(int i) {
        ArrayList arrayList = this.e;
        if (!arrayList.contains(Integer.valueOf(i))) {
            arrayList.add(Integer.valueOf(i));
        }
    }

    public final void c(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "idList");
        for (Number number : list) {
            b(number.intValue());
        }
    }

    public final void d(String str) {
        if (str != null) {
            this.f.add(str);
        }
    }

    public final void e(Collection<String> collection) {
        Intrinsics.checkNotNullParameter(collection, "bucketPaths");
        this.f.addAll(collection);
    }

    public final void f(int i) {
        if (i < 0) {
            i = 0;
        }
        this.i = i;
    }

    public final void g(int i) {
        if (i < 0) {
            i = 0;
        }
        this.h = i;
    }

    public final void h(Cursor cursor, LinkedHashMap linkedHashMap) {
        long j;
        List list;
        boolean z;
        Object obj;
        Intrinsics.checkNotNullParameter(linkedHashMap, "columnIndexMap");
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        g(m65.B((Integer) linkedHashMap.get("trashed_count"), cursor));
        f(m65.B((Integer) linkedHashMap.get("total_count"), cursor));
        this.p = m65.B((Integer) linkedHashMap.get("item_sort_type"), cursor);
        this.j = m65.B((Integer) linkedHashMap.get("ordered_position"), cursor);
        this.k = m65.B((Integer) linkedHashMap.get("ordered_sub_position"), cursor);
        Integer num = (Integer) linkedHashMap.get("date_taken");
        long j2 = 0;
        if (m65.J(num)) {
            j = cursor.getLong(num.intValue());
        } else {
            j = 0;
        }
        this.l = j;
        Integer num2 = (Integer) linkedHashMap.get(GalleryOpenProvider.COLUMN_ITEM_MODIFIED);
        if (m65.J(num2)) {
            j2 = cursor.getLong(num2.intValue());
        }
        this.m = j2;
        this.e.addAll(dm0.c(m65.j((Integer) linkedHashMap.get("bucket_ids"), cursor)));
        LinkedHashSet linkedHashSet = this.f;
        String j3 = m65.j((Integer) linkedHashMap.get("bucket_paths"), cursor);
        String str = this.b;
        if (j3 == null) {
            list = CollectionsKt.emptyList();
        } else {
            boolean z2 = true;
            if (StringsKt.trim((CharSequence) j3).toString().length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                list = CollectionsKt.emptyList();
            } else {
                ArrayList arrayList = new ArrayList();
                try {
                    Result.Companion companion = Result.Companion;
                    JSONArray jSONArray = new JSONArray(j3);
                    if (jSONArray.length() <= 0) {
                        z2 = false;
                    }
                    Unit unit = null;
                    if (!z2) {
                        jSONArray = null;
                    }
                    if (jSONArray != null) {
                        int length = jSONArray.length();
                        for (int i = 0; i < length; i++) {
                            String string = jSONArray.getString(i);
                            if (string != null) {
                                Intrinsics.checkNotNull(string);
                                arrayList.add(string);
                            }
                        }
                        unit = Unit.INSTANCE;
                    }
                    obj = Result.m99constructorimpl(unit);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r4 = Result.m102exceptionOrNullimpl(obj);
                if (r4 != null) {
                    kg8.m("AlbumSetSyncUtil", 3, r4, new em0(str, j3));
                }
                list = arrayList;
            }
        }
        linkedHashSet.addAll(list);
        CoverItem.a aVar = CoverItem.Companion;
        String u = m65.u((Integer) linkedHashMap.get("cover_info"), cursor);
        Intrinsics.checkNotNullExpressionValue(u, "getNotNullString(...)");
        aVar.getClass();
        this.n = CoverItem.a.b(u);
    }

    public final String toString() {
        return "A(" + this.f13970a + FileHighlighter.PARAMS_DIVIDER + this.b + FileHighlighter.PARAMS_DIVIDER + this.c + ",f=" + this.d + FileHighlighter.PARAMS_DIVIDER + this.i + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + this.h + ",p=" + this.j + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + this.k + FileHighlighter.PARAMS_DIVIDER + this.f.size() + FileHighlighter.PARAMS_DIVIDER + this.e + ") ";
    }
}
