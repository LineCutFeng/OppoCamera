package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.os.Bundle;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.oplus.cardwidget.util.CardDataTranslaterKt;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* compiled from: DataSnapshot.kt */
@SourceDebugExtension({"SMAP\nDataSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataSnapshot.kt\ncom/oplus/gallery/foundation/gallerypaging/bean/DataSnapshotKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,178:1\n1549#2:179\n1620#2,3:180\n*S KotlinDebug\n*F\n+ 1 DataSnapshot.kt\ncom/oplus/gallery/foundation/gallerypaging/bean/DataSnapshotKt\n*L\n130#1:179\n130#1:180,3\n*E\n"})
/* loaded from: classes9.dex */
public final class a65 implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public static int f1799a;
    public static int b;

    public static final z55 a(z55 z55, IntRange intRange) {
        Intrinsics.checkNotNullParameter(z55, "<this>");
        Intrinsics.checkNotNullParameter(intRange, "range");
        IntRange intRange2 = z55.c;
        if (!e3b.d(intRange2, intRange)) {
            return null;
        }
        int max = Math.max(intRange.getFirst(), intRange2.getFirst());
        int min = Math.min(intRange.getLast(), intRange2.getLast());
        IntRange intRange3 = new IntRange(max, min);
        if (intRange3.isEmpty()) {
            return null;
        }
        return new z55(z55.f12846a, z55.b, intRange3, z55.d.subList(max - intRange2.getFirst(), (min - intRange2.getFirst()) + 1));
    }

    public static final void b(AlbumViewData albumViewData, AlbumViewData albumViewData2) {
        Intrinsics.checkNotNullParameter(albumViewData, "<this>");
        Intrinsics.checkNotNullParameter(albumViewData2, "newData");
        albumViewData.setPosition(albumViewData2.getPosition());
        albumViewData.setModelType(albumViewData2.getModelType());
        albumViewData.setMediaAlbum(albumViewData2.isMediaAlbum());
        albumViewData.setVersion(albumViewData2.getVersion());
        albumViewData.setSpecifiedCount(albumViewData2.getSpecifiedCount());
        albumViewData.setSupportedAbilities(albumViewData2.getSupportedAbilities());
        albumViewData.setAlbumId(albumViewData2.getAlbumId());
    }

    public static final int c(String str) {
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(str, "<this>");
        int cardType = CardDataTranslaterKt.getCardType(str);
        int i = c2o.f2628a;
        boolean z4 = false;
        if (cardType == c2o.f2628a || cardType == c2o.b) {
            z = true;
        } else {
            z = false;
        }
        if (!z && cardType != c2o.c) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            return 1;
        }
        if (cardType == c2o.d || cardType == c2o.e) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 || cardType == c2o.f) {
            z4 = true;
        }
        if (z4) {
            return 2;
        }
        return 1;
    }

    @JvmStatic
    public static final bad d(List list) {
        boolean z;
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        bad bad = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            bad e = g25.e(((adb) next).a());
            if (e != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                obj = next;
                bad = e;
                break;
            }
            bad = e;
        }
        adb adb = (adb) obj;
        return bad;
    }

    @JvmStatic
    public static final Pair e(List list) {
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            adb adb = (adb) it.next();
            bad e = g25.e(adb.a());
            if (e != null) {
                return new Pair(adb, e);
            }
        }
        return null;
    }

    @JvmStatic
    public static final Pair f(List list) {
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Pair c = ddb.c((adb) it.next());
            if (c != null) {
                return c;
            }
        }
        return null;
    }

    @JvmStatic
    public static final float g(float f, float f2, int i) {
        try {
            return COUIChangeTextUtil.getSuitableFontSize(f, f2, i);
        } catch (NoClassDefFoundError e) {
            kg8.o("FontSizeUtil", "getSuitableTextSize, e=", e);
            return f;
        }
    }

    public static final boolean h(AlbumViewData albumViewData) {
        Bundle supportedAbilities;
        if (albumViewData == null || (supportedAbilities = albumViewData.getSupportedAbilities()) == null) {
            return false;
        }
        return supportedAbilities.getBoolean("isSelected", false);
    }

    public static final boolean i(AlbumViewData albumViewData, AlbumViewData albumViewData2) {
        boolean z;
        Intrinsics.checkNotNullParameter(albumViewData, "<this>");
        Intrinsics.checkNotNullParameter(albumViewData2, "viewData");
        if ((albumViewData2.getTotalCount() <= 0 && albumViewData.getAlbumId() == pr4.e() && ys2.j()) || albumViewData2.getAlbumId() == pr4.n()) {
            return false;
        }
        Bundle supportedAbilities = albumViewData2.getSupportedAbilities();
        if (supportedAbilities == null || !supportedAbilities.getBoolean("isCreateNewAlbum", false)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public Object convert(Object obj) {
        fue fue;
        Cursor cursor = (Cursor) obj;
        ArrayList a2 = pf0.a(cursor, "cursor");
        if (cursor.getCount() <= 0) {
            kg8.K("SharedMediaItemPathListConvert", "convert cursor is empty!", null);
        } else {
            while (cursor.moveToNext()) {
                String string = cursor.getString(0);
                if (cursor.getInt(1) == 3) {
                    fue = a2l.e.e(string);
                } else {
                    fue = a2l.d.e(string);
                }
                Intrinsics.checkNotNull(fue);
                a2.add(fue);
            }
        }
        return a2;
    }
}
