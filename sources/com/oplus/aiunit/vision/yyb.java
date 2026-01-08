package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.util.Pair;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: LocationSearchResultAssembler.kt */
@SourceDebugExtension({"SMAP\nLocationSearchResultAssembler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationSearchResultAssembler.kt\ncom/oplus/gallery/framework/abilities/search/result/assemble/LocationSearchResultAssembler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,210:1\n1855#2,2:211\n1855#2,2:213\n1855#2,2:215\n*S KotlinDebug\n*F\n+ 1 LocationSearchResultAssembler.kt\ncom/oplus/gallery/framework/abilities/search/result/assemble/LocationSearchResultAssembler\n*L\n78#1:211,2\n107#1:213,2\n140#1:215,2\n*E\n"})
/* loaded from: classes9.dex */
public final class yyb implements ukj {

    /* renamed from: a  reason: collision with root package name */
    public final qfb f12768a;
    public final hw8 b;
    public final int c = 32;

    public yyb(qfb qfb, hw8 hw8) {
        Intrinsics.checkNotNullParameter(qfb, "keywordCacheManager");
        Intrinsics.checkNotNullParameter(hw8, "geoCacheService");
        this.f12768a = qfb;
        this.b = hw8;
    }

    public static LinkedList b(Cursor cursor) {
        Object obj;
        LinkedList linkedList = new LinkedList();
        if (cursor != null && cursor.moveToFirst()) {
            try {
                Result.Companion companion = Result.Companion;
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                int columnIndex = cursor.getColumnIndex("_id");
                int columnIndex2 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
                int columnIndex3 = cursor.getColumnIndex("media_type");
                int columnIndex4 = cursor.getColumnIndex("datetaken");
                int columnIndex5 = cursor.getColumnIndex("latitude");
                int columnIndex6 = cursor.getColumnIndex("longitude");
                int columnIndex7 = cursor.getColumnIndex("gps_key");
                do {
                    jlc jlc = new jlc();
                    jlc.b = cursor.getInt(columnIndex);
                    jlc.f5943a = cursor.getInt(columnIndex2);
                    jlc.d = cursor.getLong(columnIndex4);
                    jlc.c = cursor.getInt(columnIndex3);
                    cursor.getDouble(columnIndex5);
                    cursor.getDouble(columnIndex6);
                    jlc.e = cursor.getLong(columnIndex7);
                    linkedList.add(jlc);
                } while (cursor.moveToNext());
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r12 = Result.m102exceptionOrNullimpl(obj);
            if (r12 != null) {
                kg8.o("Search.LocationSearchResultAssembler", "[getAddressList] Query media ID with gps failed!", r12);
            }
        }
        return linkedList;
    }

    @Override // com.oplus.aiunit.vision.ukj
    public final gsk a(gsk gsk, djj djj) {
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        boolean z4;
        String str;
        long j2;
        String str2;
        String[] strArr;
        boolean z5;
        Intrinsics.checkNotNullParameter(gsk, "singleQueryResult");
        Intrinsics.checkNotNullParameter(djj, "searchEntry");
        String str3 = gsk.f4730a;
        if (str3 == null) {
            return gsk;
        }
        wij wij = djj.i;
        int i = djj.b;
        Context context = null;
        kg8.e("Search.LocationSearchResultAssembler", "[assemble] singleKeyword:" + str3 + ", searchType:" + i, null);
        long currentTimeMillis = System.currentTimeMillis();
        mfb mfb = this.f12768a.d;
        List<String[]> list = mfb.c;
        if (list == null || list.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.e("Search.LocationSearchResultAssembler", "[assemble] address cache is null, updateLocationCache", null);
            this.f12768a.d(true);
            mfb = this.f12768a.d;
        }
        Pattern pattern = xij.f12138a;
        Context context2 = zt4.f13129a;
        if (context2 != null) {
            context = context2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        eyb eyb = new eyb(context, this.f12768a);
        if (this.c == i) {
            Intrinsics.checkNotNull(pattern);
            ArrayList arrayList = new ArrayList();
            int i2 = eyb.i();
            List<String[]> list2 = mfb.c;
            if (list2 != null) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    String[] strArr2 = (String[]) it.next();
                    ArrayList arrayList2 = new ArrayList();
                    int length = strArr2.length;
                    int i3 = i2;
                    while (true) {
                        if (i3 >= length) {
                            j2 = currentTimeMillis;
                            str2 = null;
                            break;
                        }
                        if (!(i3 == 2 || (str2 = strArr2[i3]) == null)) {
                            if (StringsKt.trim((CharSequence) str2).toString().length() == 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (!z5) {
                                strArr = strArr2;
                                String replaceAll = pattern.matcher(str2).replaceAll("");
                                Intrinsics.checkNotNullExpressionValue(replaceAll, "replaceAll(...)");
                                String obj = StringsKt.trim((CharSequence) replaceAll).toString();
                                j2 = currentTimeMillis;
                                String replaceAll2 = pattern.matcher(str3).replaceAll("");
                                Intrinsics.checkNotNullExpressionValue(replaceAll2, "replaceAll(...)");
                                if (StringsKt__StringsJVMKt.equals(obj, StringsKt.trim((CharSequence) replaceAll2).toString(), true)) {
                                    arrayList2.add(new Pair(Integer.valueOf(i3), str2));
                                    break;
                                }
                                i3++;
                                length = length;
                                strArr2 = strArr;
                                currentTimeMillis = j2;
                            }
                        }
                        j2 = currentTimeMillis;
                        strArr = strArr2;
                        i3++;
                        length = length;
                        strArr2 = strArr;
                        currentTimeMillis = j2;
                    }
                    if (str2 != null) {
                        njk njk = new njk();
                        njk.f7622a = StringsKt.trim((CharSequence) str2).toString();
                        njk.b = arrayList2;
                        if (!arrayList.contains(njk)) {
                            arrayList.add(njk);
                        }
                    }
                    i2 = i2;
                    it = it;
                    currentTimeMillis = j2;
                }
            }
            j = currentTimeMillis;
            Iterator it2 = arrayList.iterator();
            List<Pair<Integer, String>> list3 = null;
            while (it2.hasNext()) {
                njk njk2 = (njk) it2.next();
                String str4 = njk2.f7622a;
                if (str4 == null || str4.length() == 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (!z4 && (str = njk2.f7622a) != null) {
                    String replaceAll3 = pattern.matcher(str).replaceAll("");
                    Intrinsics.checkNotNullExpressionValue(replaceAll3, "replaceAll(...)");
                    String obj2 = StringsKt.trim((CharSequence) replaceAll3).toString();
                    String replaceAll4 = pattern.matcher(str3).replaceAll("");
                    Intrinsics.checkNotNullExpressionValue(replaceAll4, "replaceAll(...)");
                    String obj3 = StringsKt.trim((CharSequence) replaceAll4).toString();
                    String lowerCase = obj2.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (StringsKt__StringsJVMKt.equals(obj3, lowerCase, true)) {
                        list3 = njk2.b;
                    }
                }
            }
            List<Pair<Integer, String>> list4 = list3;
            if (list4 == null || list4.isEmpty()) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                hw8 hw8 = this.b;
                if (zt4.f13129a == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                hw8.getClass();
                LinkedList b = b(hw8.b());
                hw8 hw82 = this.b;
                if (zt4.f13129a == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                ArrayList c = hw82.c(list3, b);
                Intrinsics.checkNotNullExpressionValue(c, "queryMediaIdByAddress(...)");
                if (!c.isEmpty()) {
                    gsk.d(32, str3, c);
                }
            }
        } else {
            j = currentTimeMillis;
            ArrayList<njk> f = eyb.f(wij, str3);
            if (bi8.f2380a) {
                kg8.e("Search.LocationSearchResultAssembler", "[assemble] singleKeyword:" + str3 + ", completion over:" + f, null);
            }
            hw8 hw83 = this.b;
            if (zt4.f13129a == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            hw83.getClass();
            LinkedList b2 = b(hw8.b());
            for (njk njk3 : f) {
                List<Pair<Integer, String>> list5 = njk3.b;
                List<Pair<Integer, String>> list6 = list5;
                if (list6 == null || list6.isEmpty()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    hw8 hw84 = this.b;
                    if (zt4.f13129a == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                    }
                    ArrayList c2 = hw84.c(list5, b2);
                    Intrinsics.checkNotNullExpressionValue(c2, "queryMediaIdByAddress(...)");
                    if (!c2.isEmpty()) {
                        String str5 = njk3.f7622a;
                        if (str5 != null) {
                            gsk.d(32, str5, c2);
                        }
                    } else {
                        kg8.e("Search.LocationSearchResultAssembler", "failed to search addressList", null);
                    }
                }
            }
        }
        xn.c(j, new StringBuilder("[assemble] costTime:"), "Search.LocationSearchResultAssembler", null);
        return gsk;
    }
}
