package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.Pair;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.goc;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.ld5;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DeleteProcessor.kt */
@SourceDebugExtension({"SMAP\nDeleteProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeleteProcessor.kt\ncom/oplus/gallery/framework/abilities/mediadbsync/sync/DeleteProcessor\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,210:1\n125#2:211\n152#2,3:212\n215#2,2:217\n1855#3,2:215\n*S KotlinDebug\n*F\n+ 1 DeleteProcessor.kt\ncom/oplus/gallery/framework/abilities/mediadbsync/sync/DeleteProcessor\n*L\n147#1:211\n147#1:212,3\n155#1:217,2\n147#1:215,2\n*E\n"})
/* loaded from: classes9.dex */
public final class sc5 {
    public static final String[] b = {GalleryOpenProvider.COLUMN_MEDIA_ID, GalleryOpenProvider.COLUMN_VOLUME_NAME, "_global_id", "_data", GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE};

    /* renamed from: a  reason: collision with root package name */
    public final goc.b f9842a;

    /* compiled from: DeleteProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public long f9843a;
        public String b;
        public String c;
        public long d;
    }

    public sc5(goc.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "statisticData");
        this.f9842a = bVar;
    }

    public static int c(int i, LinkedHashSet linkedHashSet) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("invalid", Integer.valueOf(i));
        String str = m65.p(GalleryOpenProvider.COLUMN_MEDIA_ID, linkedHashSet) + " and " + m65.q(null);
        if (Intrinsics.areEqual(e01.c().E0(), Boolean.TRUE) && i != 6) {
            str = eq.a(str, " AND (_global_id IS NULL OR _global_id IS '' OR _file_upload_status != 2)");
        }
        h6n.a aVar = new h6n.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.e.put("no-notify", "1");
        aVar.f = new ut4(contentValues);
        aVar.g = str;
        Integer a2 = new h6n(aVar).a();
        Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
        return a2.intValue();
    }

    public final void a(String str) {
        boolean z;
        Object obj;
        boolean z2;
        boolean z3;
        Unit unit;
        Intrinsics.checkNotNullParameter(str, "selection");
        if (bi8.f2380a) {
            z = ((Boolean) ci8.w0.getValue()).booleanValue();
        } else {
            z = false;
        }
        if (z) {
            if (bi8.f2380a) {
                kg8.e("SyncHelper", "batchDelete delete, force mode", null);
            }
            try {
                ld5.a aVar = new ld5.a();
                aVar.f6623a = 0;
                aVar.b = 0;
                aVar.f = str;
                int intValue = new ld5(aVar).a().intValue();
                if (bi8.f2380a) {
                    kg8.e("SyncHelper", "batchDelete delete, force mode real count:" + intValue, null);
                }
            } catch (Exception e) {
                kg8.o("SyncHelper", "batchDelete delete, force mode, error:", e);
            }
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            try {
                Result.Companion companion = Result.Companion;
                ebi.a aVar2 = new ebi.a();
                aVar2.f6623a = 0;
                aVar2.b = 0;
                aVar2.f = b;
                StringBuilder sb = new StringBuilder("invalid=0 and media_id > 0  and (");
                Pattern pattern = m65.f7057a;
                sb.append(str);
                sb.append(')');
                aVar2.g = sb.toString();
                aVar2.h = null;
                aVar2.m = new e93();
                Cursor cursor = (Cursor) new ebi(aVar2).a();
                if (cursor != null) {
                    Intrinsics.checkNotNull(cursor);
                    Cursor cursor2 = cursor;
                    Cursor cursor3 = cursor2;
                    int columnIndex = cursor3.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
                    int columnIndex2 = cursor3.getColumnIndex(GalleryOpenProvider.COLUMN_VOLUME_NAME);
                    int columnIndex3 = cursor3.getColumnIndex("_global_id");
                    int columnIndex4 = cursor3.getColumnIndex("_data");
                    int columnIndex5 = cursor3.getColumnIndex(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE);
                    while (cursor3.moveToNext()) {
                        String string = cursor3.getString(columnIndex4);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String lowerCase = string.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        a aVar3 = new a();
                        aVar3.f9843a = cursor3.getLong(columnIndex);
                        aVar3.b = cursor3.getString(columnIndex2);
                        cursor3.getString(columnIndex3);
                        aVar3.c = cursor3.getString(columnIndex4);
                        aVar3.d = cursor3.getLong(columnIndex5);
                        linkedHashMap.put(lowerCase, aVar3);
                    }
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor2, null);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    kg8.o("DeleteProcessor", "queryPrepareMarkDeleteInfo, cursor is null!", null);
                }
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                kg8.o("DeleteProcessor", "queryPrepareMarkDeleteInfo, error:", r0);
            }
            if (linkedHashMap.isEmpty()) {
                kg8.K("DeleteProcessor", "delete, deleteDatas is empty", null);
                return;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            LinkedHashSet linkedHashSet3 = new LinkedHashSet();
            ArrayList arrayList = new ArrayList(linkedHashMap.size());
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                arrayList.add(new Pair(((a) entry.getValue()).c, Long.valueOf(((a) entry.getValue()).d)));
            }
            ArrayList arrayList2 = new ArrayList();
            new j9j(arrayList, arrayList2).a();
            Intrinsics.checkNotNullExpressionValue(arrayList2, "queryExists(...)");
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                Intrinsics.checkNotNull(str2);
                String lowerCase2 = str2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                a aVar4 = (a) linkedHashMap.remove(lowerCase2);
                if (aVar4 != null) {
                    linkedHashSet.add(Long.valueOf(aVar4.f9843a));
                } else {
                    kg8.o("DeleteProcessor", "group, safe file not match, filePath:" + que.b.a(str2), null);
                }
            }
            if (!linkedHashMap.isEmpty()) {
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    a aVar5 = (a) entry2.getValue();
                    if (!TextUtils.isEmpty(aVar5.b)) {
                        String str3 = aVar5.b;
                        String str4 = OplusEnvironment.f14065a;
                        if ("external_primary".equals(str3) || "external_multi".equals(str3)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            z3 = OplusEnvironment.p();
                        } else {
                            z3 = OplusEnvironment.n();
                        }
                        if (!z3) {
                            linkedHashSet3.add(Long.valueOf(aVar5.f9843a));
                        }
                    }
                    linkedHashSet2.add(Long.valueOf(aVar5.f9843a));
                }
            }
            kg8.i("DeleteProcessor", new tc5(linkedHashMap, linkedHashSet, linkedHashSet2, linkedHashSet3), 2);
            if (!linkedHashSet.isEmpty()) {
                c(6, linkedHashSet);
            }
            boolean z4 = !linkedHashSet2.isEmpty();
            goc.b bVar = this.f9842a;
            if (z4) {
                bVar.getClass();
                linkedHashSet2.size();
                c(1, linkedHashSet2);
            }
            if (!linkedHashSet3.isEmpty()) {
                bVar.getClass();
                linkedHashSet3.size();
                c(2, linkedHashSet3);
            }
            if ((!linkedHashSet.isEmpty()) || (!linkedHashSet2.isEmpty()) || (!linkedHashSet3.isEmpty())) {
                u7n.b(null, 0, 0);
            }
        }
    }

    public final void b(HashSet hashSet) {
        boolean z;
        if (hashSet == null || hashSet.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            String p = m65.p(GalleryOpenProvider.COLUMN_MEDIA_ID, hashSet);
            Intrinsics.checkNotNullExpressionValue(p, "getExternalWhereIn(...)");
            a(p);
        }
    }
}
