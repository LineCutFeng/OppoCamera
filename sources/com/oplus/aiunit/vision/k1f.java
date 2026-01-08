package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PersonPetGroupAlbumSetModel.kt */
/* loaded from: classes9.dex */
public final class k1f extends vi0 {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f6125a;

    public k1f(boolean z) {
        super(w1l.b, "/PersonPet/PersonPetGroupAlbumSet", z);
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final void prepareCoverItems(int i, int i2) {
        z0f z0f;
        int i3;
        Object obj;
        Cursor b;
        Cursor cursor;
        fue fue;
        qlc qlc;
        n0f n0f;
        n0f n0f2;
        int i4 = i;
        wmc mediaSet = getMediaSet();
        if (mediaSet instanceof z0f) {
            z0f = (z0f) mediaSet;
        } else {
            z0f = null;
        }
        if (z0f != null) {
            List<wmc> list = z0f.r;
            int size = list.size();
            int i5 = i4 + i2;
            int i6 = 3;
            if (i4 < 0 || i2 < 1 || i5 > size) {
                kg8.H("PersonPetGroupAlbumSet", 3, new d1f(i4, i2, size));
                return;
            }
            ArrayList arrayList = new ArrayList();
            while (i4 < i5) {
                wmc wmc = list.get(i4);
                List<qlc> s = wmc.s();
                Intrinsics.checkNotNullExpressionValue(s, "getCoverItems(...)");
                List<qlc> listOf = CollectionsKt.listOf(CollectionsKt.firstOrNull((List<? extends Object>) s));
                if (wmc instanceof n0f) {
                    n0f2 = (n0f) wmc;
                } else {
                    n0f2 = null;
                }
                if (n0f2 != null) {
                    n0f2.C0(listOf);
                }
                if (list.get(i4).e.isEmpty()) {
                    arrayList.add(list.get(i4));
                }
                i4++;
            }
            if (!arrayList.isEmpty()) {
                u1f u1f = u1f.f10616a;
                Intrinsics.checkNotNullParameter(arrayList, "mediaSetList");
                long currentTimeMillis = System.currentTimeMillis();
                u1f.f10616a.getClass();
                HashMap hashMap = new HashMap();
                try {
                    Result.Companion companion = Result.Companion;
                    b = u1f.b(arrayList);
                    cursor = b;
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                if (!(cursor == null || cursor.getCount() == 0)) {
                    kg8.c("PersonPetGroupDataHelper", 3, new z1f(cursor));
                    fue fue2 = w1l.c;
                    int columnIndex = cursor.getColumnIndex("_id");
                    int columnIndex2 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
                    int columnIndex3 = cursor.getColumnIndex("media_type");
                    int columnIndex4 = cursor.getColumnIndex("merge_group_id");
                    while (cursor.moveToNext()) {
                        int i7 = cursor.getInt(columnIndex);
                        int i8 = cursor.getInt(columnIndex2);
                        int i9 = cursor.getInt(columnIndex3);
                        int i10 = cursor.getInt(columnIndex4);
                        if (i9 == i6) {
                            fue = w1l.e.c(i7);
                        } else {
                            fue = w1l.d.c(i7);
                        }
                        Intrinsics.checkNotNull(fue);
                        MediaObject g = j45.g(fue);
                        if (g instanceof qlc) {
                            qlc = (qlc) g;
                        } else {
                            qlc = null;
                        }
                        if (qlc instanceof f2f) {
                            ((f2f) qlc).m0(cursor, Boolean.FALSE);
                            hashMap.put(Integer.valueOf(i8), qlc);
                        }
                        fue c = fue2.c(i10);
                        Intrinsics.checkNotNullExpressionValue(c, "getChild(...)");
                        MediaObject g2 = j45.g(c);
                        if (g2 instanceof n0f) {
                            n0f = (n0f) g2;
                        } else {
                            n0f = null;
                        }
                        if (n0f != null) {
                            n0f.C0(CollectionsKt.listOf(qlc));
                        } else {
                            kg8.H("PersonPetGroupDataHelper", 3, new a2f(c));
                        }
                        i6 = 3;
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(b, null);
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                    Throwable r0 = Result.m102exceptionOrNullimpl(obj);
                    if (r0 != null) {
                        i3 = 3;
                        kg8.s("PersonPetGroupDataHelper", 3, null, new b2f(r0), 4);
                        m99.l(hashMap);
                        kg8.c("PersonPetGroupDataHelper", i3, new x1f(currentTimeMillis));
                    }
                    i3 = 3;
                    m99.l(hashMap);
                    kg8.c("PersonPetGroupDataHelper", i3, new x1f(currentTimeMillis));
                }
                kg8.s("PersonPetGroupDataHelper", 3, null, y1f.INSTANCE, 4);
                CloseableKt.closeFinally(b, null);
                i3 = 3;
                m99.l(hashMap);
                kg8.c("PersonPetGroupDataHelper", i3, new x1f(currentTimeMillis));
            }
        }
    }
}
