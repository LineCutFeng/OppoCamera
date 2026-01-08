package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PersonPetAlbumSetModel.kt */
/* loaded from: classes9.dex */
public final class rze extends vi0 {
    public rze(boolean z) {
        super(w1l.f11525a, "/PersonPet/PersonPetAlbumSet", z);
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final void prepareCoverItems(int i, int i2) {
        cye cye;
        int i3;
        Object obj;
        Cursor a2;
        Cursor cursor;
        fue fue;
        qlc qlc;
        l3f l3f;
        int i4 = i;
        wmc mediaSet = getMediaSet();
        if (mediaSet instanceof cye) {
            cye = (cye) mediaSet;
        } else {
            cye = null;
        }
        if (cye != null) {
            List<wmc> list = cye.r;
            int size = list.size();
            int i5 = i4 + i2;
            int i6 = 3;
            if (i4 < 0 || i2 < 1 || i5 > size) {
                kg8.H("PersonPetAlbumSet", 3, new fye(i4, i2, size));
                return;
            }
            ArrayList arrayList = new ArrayList();
            while (i4 < i5) {
                wmc wmc = list.get(i4);
                List<qlc> s = wmc.s();
                Intrinsics.checkNotNullExpressionValue(s, "getCoverItems(...)");
                List<qlc> listOf = CollectionsKt.listOf(CollectionsKt.firstOrNull((List<? extends Object>) s));
                if (wmc instanceof uwe) {
                    ((uwe) wmc).C0(listOf);
                } else if (wmc instanceof l3f) {
                    ((l3f) wmc).C0(listOf);
                }
                if (list.get(i4).e.isEmpty()) {
                    arrayList.add(list.get(i4));
                }
                i4++;
            }
            if (!arrayList.isEmpty()) {
                uze uze = uze.f11039a;
                Intrinsics.checkNotNullParameter(arrayList, "mediaSetList");
                long currentTimeMillis = System.currentTimeMillis();
                uze.f11039a.getClass();
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    wmc wmc2 = (wmc) it.next();
                    if (wmc2 instanceof uwe) {
                        arrayList2.add(wmc2);
                    }
                }
                HashMap j = m99.j(arrayList2, (String[]) co7.y0.clone(), v1l.d);
                Intrinsics.checkNotNullExpressionValue(j, "loadFaceItemFromDb(...)");
                HashMap hashMap = new HashMap();
                try {
                    Result.Companion companion = Result.Companion;
                    a2 = uze.a(arrayList);
                    cursor = a2;
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                if (!(cursor == null || cursor.getCount() == 0)) {
                    kg8.c("PersonPetDataHelper", 3, new yze(cursor));
                    fue fue2 = x1l.b;
                    int columnIndex = cursor.getColumnIndex("_id");
                    int columnIndex2 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
                    int columnIndex3 = cursor.getColumnIndex("media_type");
                    int columnIndex4 = cursor.getColumnIndex("group_id");
                    while (cursor.moveToNext()) {
                        int i7 = cursor.getInt(columnIndex);
                        int i8 = cursor.getInt(columnIndex2);
                        int i9 = cursor.getInt(columnIndex3);
                        int i10 = cursor.getInt(columnIndex4);
                        if (i9 == i6) {
                            fue = x1l.d.c(i7);
                        } else {
                            fue = x1l.c.c(i7);
                        }
                        Intrinsics.checkNotNull(fue);
                        MediaObject g = j45.g(fue);
                        if (g instanceof qlc) {
                            qlc = (qlc) g;
                        } else {
                            qlc = null;
                        }
                        if (qlc instanceof h4f) {
                            ((h4f) qlc).m0(cursor, Boolean.FALSE);
                            hashMap.put(Integer.valueOf(i8), qlc);
                        }
                        fue c = fue2.c(i10);
                        Intrinsics.checkNotNullExpressionValue(c, "getChild(...)");
                        MediaObject g2 = j45.g(c);
                        if (g2 instanceof l3f) {
                            l3f = (l3f) g2;
                        } else {
                            l3f = null;
                        }
                        if (l3f != null) {
                            l3f.C0(CollectionsKt.listOf(qlc));
                        } else {
                            kg8.H("PersonPetDataHelper", 3, new zze(c));
                        }
                        i6 = 3;
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(a2, null);
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                    Throwable r0 = Result.m102exceptionOrNullimpl(obj);
                    if (r0 != null) {
                        i3 = 3;
                        kg8.s("PersonPetDataHelper", 3, null, new a0f(r0), 4);
                        HashMap hashMap2 = new HashMap();
                        hashMap2.putAll(j);
                        hashMap2.putAll(hashMap);
                        m99.l(hashMap2);
                        kg8.c("PersonPetDataHelper", i3, new vze(currentTimeMillis));
                    }
                    i3 = 3;
                    HashMap hashMap2 = new HashMap();
                    hashMap2.putAll(j);
                    hashMap2.putAll(hashMap);
                    m99.l(hashMap2);
                    kg8.c("PersonPetDataHelper", i3, new vze(currentTimeMillis));
                }
                kg8.s("PersonPetDataHelper", 3, null, xze.INSTANCE, 4);
                CloseableKt.closeFinally(a2, null);
                i3 = 3;
                HashMap hashMap2 = new HashMap();
                hashMap2.putAll(j);
                hashMap2.putAll(hashMap);
                m99.l(hashMap2);
                kg8.c("PersonPetDataHelper", i3, new vze(currentTimeMillis));
            }
        }
    }
}
