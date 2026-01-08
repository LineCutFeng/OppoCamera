package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.nz1;
import com.oplus.gallery.business_lib.api.IRecycleBinDM;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DelayRecycleScanner.kt */
@SourceDebugExtension({"SMAP\nDelayRecycleScanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DelayRecycleScanner.kt\ncom/oplus/gallery/framework/abilities/mediadbsync/sync/DelayRecycleScanner\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,374:1\n1#2:375\n*E\n"})
/* loaded from: classes9.dex */
public final class hc5 {
    public static final Lazy<hc5> b = LazyKt.lazy(a.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public boolean f5014a;

    /* compiled from: DelayRecycleScanner.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<hc5> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final hc5 invoke() {
            return new hc5();
        }
    }

    public static final void a(hc5 hc5) {
        Unit unit;
        Unit unit2;
        Cursor cursor;
        HashSet hashSet = new HashSet();
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 32;
        aVar.f = new String[]{"cshot_id"};
        aVar.g = "( cshot_id  IS NOT NULL  AND  cshot_id  != 0  )  AND  ( datetaken  +  60000  >=  " + System.currentTimeMillis() + " )  AND  ( is_trashed  =  1 )";
        aVar.m = new e93();
        Cursor cursor2 = (Cursor) qci.a(aVar);
        if (cursor2 != null) {
            cursor = cursor2;
            try {
                Cursor cursor3 = cursor;
                int columnIndex = cursor3.getColumnIndex("cshot_id");
                while (cursor3.moveToNext()) {
                    hashSet.add(Long.valueOf(cursor3.getLong(columnIndex)));
                }
                Unit unit3 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor, null);
                unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.o("DelayRecycleScanner", "queryRecentRecycleCshotId, cursor = null", null);
        }
        kg8.i("DelayRecycleScanner", new pc5(hashSet), 2);
        if (hashSet.isEmpty()) {
            kg8.i("DelayRecycleScanner", kc5.INSTANCE, 2);
            return;
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder b2 = zm7.b(m65.G(hashSet.size(), "cshot_id"), "  AND  ( datetaken  +  60000  >=  ");
        b2.append(System.currentTimeMillis());
        b2.append(" )  AND  ( is_trashed  =  0 )");
        String sb = b2.toString();
        ebi.a aVar2 = new ebi.a();
        aVar2.f6623a = 0;
        aVar2.b = 0;
        aVar2.f = new String[]{GalleryOpenProvider.COLUMN_MEDIA_ID};
        aVar2.g = sb;
        aVar2.h = m65.C(hashSet);
        aVar2.m = new e93();
        Cursor cursor4 = (Cursor) qci.a(aVar2);
        if (cursor4 != null) {
            cursor = cursor4;
            try {
                Cursor cursor5 = cursor;
                int columnIndex2 = cursor5.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
                while (cursor5.moveToNext()) {
                    arrayList.add(Long.valueOf(cursor5.getLong(columnIndex2)));
                }
                Unit unit4 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor, null);
                unit2 = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } else {
            unit2 = null;
        }
        if (unit2 == null) {
            kg8.o("DelayRecycleScanner", "queryAllCshotDataByCshotId, cursor = null", null);
        }
        kg8.i("DelayRecycleScanner", new nc5(arrayList), 2);
        if (arrayList.isEmpty()) {
            kg8.i("DelayRecycleScanner", lc5.INSTANCE, 2);
        } else {
            c("( is_trashed  =  0 )", arrayList);
        }
    }

    public static final void b(hc5 hc5) {
        String str;
        hc5.getClass();
        if (((Boolean) ps7.G0.getValue()).booleanValue()) {
            str = "( invalid  =  5 ) AND  ( is_trashed  IS   NOT NULL ) AND  ( title  NOT LIKE  \"%_tmp\" ) AND  ( title  NOT LIKE  \"%_quick\" ) AND  ( title  NOT LIKE  \"%_djquick\" )  AND  ( tagflags  &  ( 268435456 )  = 0  )";
        } else {
            str = "( invalid  =  5 ) AND  ( is_trashed  IS   NOT NULL ) AND  ( title  NOT LIKE  \"%_tmp\" ) AND  ( title  NOT LIKE  \"%_quick\" ) AND  ( title  NOT LIKE  \"%_djquick\" )";
        }
        ArrayList arrayList = new ArrayList();
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = new String[]{GalleryOpenProvider.COLUMN_MEDIA_ID};
        aVar.g = str;
        aVar.m = new e93();
        Cursor cursor = (Cursor) qci.a(aVar);
        if (cursor != null) {
            Cursor cursor2 = cursor;
            try {
                Cursor cursor3 = cursor2;
                int columnIndex = cursor3.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
                while (cursor3.moveToNext()) {
                    arrayList.add(Long.valueOf(cursor3.getLong(columnIndex)));
                }
                Unit unit = Unit.INSTANCE;
                th = null;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    CloseableKt.closeFinally(cursor2, th);
                }
            }
        }
        kg8.i("DelayRecycleScanner", new oc5(arrayList), 2);
        if (arrayList.isEmpty()) {
            kg8.i("DelayRecycleScanner", mc5.INSTANCE, 2);
        } else {
            c("( invalid  =  5 )  AND  ( is_trashed  IS   NOT NULL )", arrayList);
        }
    }

    public static void c(String str, ArrayList arrayList) {
        Integer num;
        boolean z;
        IRecycleBinDM iRecycleBinDM = (IRecycleBinDM) u6j.b.b(IRecycleBinDM.class, ga5.f4494a);
        int a2 = iRecycleBinDM.a();
        String[] C = m65.C(arrayList);
        String G = m65.G(arrayList.size(), GalleryOpenProvider.COLUMN_MEDIA_ID);
        ArrayList l = iRecycleBinDM.l(fq.a(G, "  AND  ", str), C, a2);
        if (l != null) {
            num = Integer.valueOf(l.size());
        } else {
            num = null;
        }
        nz1.a aVar = new nz1.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            long longValue = ((Number) it.next()).longValue();
            ContentValues contentValues = new ContentValues();
            contentValues.put("invalid", (Integer) 0);
            h6n.a aVar2 = new h6n.a();
            aVar2.f6623a = 0;
            aVar2.b = 0;
            aVar2.e.put("no-notify", "1");
            aVar2.g = tmc.a(new StringBuilder("( media_id  =  "), longValue, " )  AND  ( invalid  =  5 )");
            aVar2.f = new gc5(contentValues, 0);
            aVar.a(new h6n(aVar2));
        }
        oz1[] a3 = j35.b.a(new nz1(aVar));
        Intrinsics.checkNotNull(a3);
        if (a3.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            u7n.b(null, 0, 0);
        }
        kg8.i("DelayRecycleScanner", new qc5(arrayList, a3), 2);
        kg8.i("DelayRecycleScanner", new jc5(G, C, num), 2);
    }
}
