package com.oplus.aiunit.vision;

import android.database.MatrixCursor;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Pair;
import com.oplus.gallery.framework.abilities.search.entry.KeywordEntry;
import com.oplus.gallery.framework.abilities.search.entry.SearchResultEntry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MultiQueryResult.kt */
@SourceDebugExtension({"SMAP\nMultiQueryResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiQueryResult.kt\ncom/oplus/gallery/framework/abilities/search/result/MultiQueryResult\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,517:1\n1#2:518\n1855#3:519\n1855#3,2:520\n1856#3:522\n37#4,2:523\n*S KotlinDebug\n*F\n+ 1 MultiQueryResult.kt\ncom/oplus/gallery/framework/abilities/search/result/MultiQueryResult\n*L\n147#1:519\n148#1:520,2\n147#1:522\n236#1:523,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ucd {
    public static final String[] d = {amj.e0, amj.f0, amj.j0, amj.l0, amj.n0, amj.p0, amj.q0, amj.r0, amj.S, amj.i0, amj.h0, amj.g0, amj.o0, amj.m0};

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f10752a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public gsk c;

    public static void b(MatrixCursor matrixCursor, gsk gsk) {
        int i;
        Iterator it = gsk.b.iterator();
        while (it.hasNext()) {
            c(matrixCursor, (SearchResultEntry) it.next());
        }
        Iterator it2 = gsk.c.iterator();
        while (it2.hasNext()) {
            c(matrixCursor, (SearchResultEntry) it2.next());
        }
        Iterator it3 = gsk.g.iterator();
        while (it3.hasNext()) {
            c(matrixCursor, (SearchResultEntry) it3.next());
        }
        Iterator it4 = gsk.d.iterator();
        while (it4.hasNext()) {
            c(matrixCursor, (SearchResultEntry) it4.next());
        }
        Iterator it5 = gsk.e.iterator();
        while (it5.hasNext()) {
            c(matrixCursor, (SearchResultEntry) it5.next());
        }
        Iterator it6 = gsk.f.iterator();
        while (true) {
            i = 0;
            if (!it6.hasNext()) {
                break;
            }
            SearchResultEntry searchResultEntry = (SearchResultEntry) it6.next();
            Pair<Integer, Integer> a2 = m99.a((long) searchResultEntry.groupId);
            Integer num = (Integer) a2.first;
            if (num == null || num.intValue() != -1) {
                Integer num2 = (Integer) a2.first;
                Intrinsics.checkNotNull(num2);
                searchResultEntry.coverPersonId = num2.intValue();
                matrixCursor.addRow(new Object[]{Integer.valueOf(searchResultEntry.groupId), num2, searchResultEntry.name, a2.second, searchResultEntry.idStr, Integer.valueOf(searchResultEntry.type), Integer.valueOf(searchResultEntry.albumType), Long.valueOf(searchResultEntry.coverDateTaken), Integer.valueOf(searchResultEntry.coverMediaType), Integer.valueOf(searchResultEntry.coverPersonId), 0, 0, searchResultEntry.galleryIdStr, a2.second});
                Bundle bundle = new Bundle(matrixCursor.getExtras());
                Bundle extras = matrixCursor.getExtras();
                String str = amj.s0;
                ArrayList<? extends Parcelable> parcelableArrayList = extras.getParcelableArrayList(str);
                if (parcelableArrayList == null) {
                    parcelableArrayList = new ArrayList<>();
                }
                parcelableArrayList.add(new KeywordEntry(searchResultEntry.type, searchResultEntry.name, searchResultEntry.groupId, searchResultEntry.albumType, false));
                bundle.putParcelableArrayList(str, parcelableArrayList);
                matrixCursor.setExtras(bundle);
            }
        }
        Iterator it7 = gsk.j.iterator();
        while (it7.hasNext()) {
            c(matrixCursor, (SearchResultEntry) it7.next());
        }
        Iterator it8 = gsk.h.iterator();
        while (it8.hasNext()) {
            c(matrixCursor, (SearchResultEntry) it8.next());
        }
        Iterator it9 = gsk.i.iterator();
        while (it9.hasNext()) {
            SearchResultEntry searchResultEntry2 = (SearchResultEntry) it9.next();
            if (searchResultEntry2.coverId != -1) {
                matrixCursor.addRow(new Object[]{Integer.valueOf(searchResultEntry2.groupId), Integer.valueOf(searchResultEntry2.coverId), searchResultEntry2.name, Integer.valueOf(searchResultEntry2.localCount), searchResultEntry2.idStr, Integer.valueOf(searchResultEntry2.type), Integer.valueOf(searchResultEntry2.albumType), Long.valueOf(searchResultEntry2.coverDateTaken), Integer.valueOf(searchResultEntry2.coverMediaType), Integer.valueOf(i), Integer.valueOf(searchResultEntry2.coverMemoriesId), Integer.valueOf(i), searchResultEntry2.galleryIdStr, Integer.valueOf(searchResultEntry2.count)});
                Bundle bundle2 = new Bundle(matrixCursor.getExtras());
                Bundle extras2 = matrixCursor.getExtras();
                String str2 = amj.s0;
                ArrayList<? extends Parcelable> parcelableArrayList2 = extras2.getParcelableArrayList(str2);
                if (parcelableArrayList2 == null) {
                    parcelableArrayList2 = new ArrayList<>();
                }
                parcelableArrayList2.add(new KeywordEntry(searchResultEntry2.type, searchResultEntry2.name, searchResultEntry2.groupId, searchResultEntry2.albumType, false));
                bundle2.putParcelableArrayList(str2, parcelableArrayList2);
                matrixCursor.setExtras(bundle2);
            }
            i = 0;
        }
        Iterator it10 = gsk.k.iterator();
        while (it10.hasNext()) {
            c(matrixCursor, (SearchResultEntry) it10.next());
        }
        Iterator it11 = gsk.l.iterator();
        while (it11.hasNext()) {
            c(matrixCursor, (SearchResultEntry) it11.next());
        }
        Iterator it12 = gsk.m.iterator();
        while (it12.hasNext()) {
            c(matrixCursor, (SearchResultEntry) it12.next());
        }
    }

    public static void c(MatrixCursor matrixCursor, SearchResultEntry searchResultEntry) {
        if (searchResultEntry.coverId != -1) {
            matrixCursor.addRow(new Object[]{Integer.valueOf(searchResultEntry.groupId), Integer.valueOf(searchResultEntry.coverId), searchResultEntry.name, Integer.valueOf(searchResultEntry.localCount), searchResultEntry.idStr, Integer.valueOf(searchResultEntry.type), Integer.valueOf(searchResultEntry.albumType), Long.valueOf(searchResultEntry.coverDateTaken), Integer.valueOf(searchResultEntry.coverMediaType), 0, 0, Integer.valueOf(searchResultEntry.coverGalleryId), searchResultEntry.galleryIdStr, Integer.valueOf(searchResultEntry.count)});
            Bundle bundle = new Bundle(matrixCursor.getExtras());
            Bundle extras = matrixCursor.getExtras();
            String str = amj.s0;
            ArrayList<? extends Parcelable> parcelableArrayList = extras.getParcelableArrayList(str);
            if (parcelableArrayList == null) {
                parcelableArrayList = new ArrayList<>();
            }
            parcelableArrayList.add(new KeywordEntry(searchResultEntry.type, searchResultEntry.name, searchResultEntry.groupId, searchResultEntry.albumType, false));
            bundle.putParcelableArrayList(str, parcelableArrayList);
            matrixCursor.setExtras(bundle);
        }
    }

    public static String e(SearchResultEntry searchResultEntry, SearchResultEntry searchResultEntry2) {
        StringBuffer stringBuffer = new StringBuffer();
        String str = searchResultEntry.name;
        if (str == null && searchResultEntry2.name == null) {
            String stringBuffer2 = stringBuffer.toString();
            Intrinsics.checkNotNullExpressionValue(stringBuffer2, "toString(...)");
            return stringBuffer2;
        }
        if (str == null) {
            stringBuffer.append(searchResultEntry2.name);
        } else if (searchResultEntry2.name == null) {
            stringBuffer.append(str);
        } else {
            stringBuffer.append(searchResultEntry.name + ' ' + searchResultEntry2.name);
        }
        String stringBuffer3 = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(stringBuffer3, "toString(...)");
        return stringBuffer3;
    }

    public final void a(gsk gsk) {
        Intrinsics.checkNotNullParameter(gsk, "result");
        this.b.add(new Pair(gsk.f4730a, gsk));
    }

    public final MatrixCursor d() {
        gsk gsk;
        boolean z;
        ArrayList arrayList;
        Iterator it;
        Iterator it2;
        ArrayList arrayList2;
        Throwable th;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i;
        boolean z2;
        Integer num;
        Integer num2;
        boolean z3;
        Boolean bool;
        int i2;
        long currentTimeMillis = System.currentTimeMillis();
        MatrixCursor matrixCursor = new MatrixCursor(d);
        Iterator it3 = this.b.iterator();
        gsk gsk2 = null;
        gsk gsk3 = null;
        while (it3.hasNext()) {
            gsk gsk4 = (gsk) ((Pair) it3.next()).second;
            if (gsk4 != null) {
                if (gsk2 == null) {
                    gsk2 = gsk4;
                } else {
                    gsk3 = gsk4;
                }
            }
        }
        if (gsk2 == null) {
            kg8.e("Search.MultiQueryResult", "[buildQueryResultForCursor] firstQueryResult is null", null);
        } else if (gsk3 == null) {
            b(matrixCursor, gsk2);
        } else {
            ArrayList arrayList5 = new ArrayList();
            arrayList5.addAll(gsk2.c);
            arrayList5.addAll(gsk2.f);
            arrayList5.addAll(gsk2.g);
            arrayList5.addAll(gsk2.d);
            arrayList5.addAll(gsk2.e);
            arrayList5.addAll(gsk2.h);
            arrayList5.addAll(gsk2.j);
            arrayList5.addAll(gsk2.k);
            arrayList5.addAll(gsk2.l);
            arrayList5.addAll(gsk2.m);
            kg8.e("Search.MultiQueryResult", "[takeIntersectionFromResult] firstResultList size:" + arrayList5.size(), null);
            ArrayList arrayList6 = new ArrayList();
            arrayList6.addAll(gsk3.c);
            arrayList6.addAll(gsk3.f);
            arrayList6.addAll(gsk3.g);
            arrayList6.addAll(gsk3.d);
            arrayList6.addAll(gsk3.e);
            arrayList6.addAll(gsk3.h);
            arrayList6.addAll(gsk3.j);
            arrayList6.addAll(gsk3.k);
            arrayList6.addAll(gsk3.l);
            arrayList6.addAll(gsk3.m);
            ra3.b(arrayList6, new StringBuilder("[takeIntersectionFromResult], secondResultList size:"), "Search.MultiQueryResult", null);
            ArrayList arrayList7 = this.f10752a;
            arrayList7.clear();
            Iterator it4 = arrayList5.iterator();
            while (it4.hasNext()) {
                SearchResultEntry searchResultEntry = (SearchResultEntry) it4.next();
                Iterator it5 = arrayList6.iterator();
                while (it5.hasNext()) {
                    SearchResultEntry searchResultEntry2 = (SearchResultEntry) it5.next();
                    boolean z4 = false;
                    if (searchResultEntry.isChildLabelEntry() || searchResultEntry2.isChildLabelEntry() || searchResultEntry.isGuideLabelEntry() || searchResultEntry2.isGuideLabelEntry() || searchResultEntry.isRecycleAlbum() || searchResultEntry2.isRecycleAlbum() || searchResultEntry.isMemoriesAlbumEntry() || searchResultEntry2.isMemoriesAlbumEntry()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        if (!searchResultEntry.isFaceEntry() || !searchResultEntry2.isFaceEntry() || (i2 = searchResultEntry.groupId) != searchResultEntry2.groupId) {
                            arrayList2 = arrayList6;
                            it2 = it4;
                            it = it5;
                            if (searchResultEntry.mediaIdEntryList == null || searchResultEntry2.mediaIdEntryList == null) {
                                kg8.e("Search.MultiQueryResult", "[takeIntersectionFromEntry] firstResultEntryList or secondResultEntryList is null", null);
                                th = null;
                            } else {
                                String e = e(searchResultEntry, searchResultEntry2);
                                if (((!searchResultEntry.isLocationEntry() || !searchResultEntry2.isFaceEntry()) && (!searchResultEntry.isFaceEntry() || !searchResultEntry2.isLocationEntry())) || ((String[]) yj3.b("\\s+", e, 0).toArray(new String[0])).length <= 3) {
                                    z4 = true;
                                }
                                th = null;
                            }
                            if (!z4) {
                                kg8.e("Search.MultiQueryResult", "[takeIntersectionFromEntry] isNeedTaskIntersection false", th);
                            } else {
                                List<jlc> list = searchResultEntry.mediaIdEntryList;
                                if (list != null) {
                                    arrayList3 = new ArrayList(list);
                                } else {
                                    arrayList3 = new ArrayList();
                                }
                                List<jlc> list2 = searchResultEntry2.mediaIdEntryList;
                                if (list2 != null) {
                                    arrayList4 = new ArrayList(list2);
                                } else {
                                    arrayList4 = new ArrayList();
                                }
                                long currentTimeMillis2 = System.currentTimeMillis();
                                arrayList4.retainAll(arrayList3);
                                StringBuilder sb = new StringBuilder("[takeIntersectionFromEntry] retainAll cost time:");
                                kg8 kg8 = kg8.f6299a;
                                sb.append(System.currentTimeMillis() - currentTimeMillis2);
                                kg8.e("Search.MultiQueryResult", sb.toString(), null);
                                if (!arrayList4.isEmpty()) {
                                    kg8.e("Search.MultiQueryResult", "[takeIntersectionFromEntry] find one combination : firstResultEntry.name  = " + searchResultEntry.name + ";secondResultEntry.name = " + searchResultEntry2.name + ";firstResultEntryList.size = " + arrayList3.size() + ";secondResultEntryList.size = " + arrayList4.size(), null);
                                    CollectionsKt.sort(arrayList4);
                                    if (!searchResultEntry.isFaceEntry() || !searchResultEntry2.isFaceEntry() || searchResultEntry.groupId != searchResultEntry2.groupId) {
                                        i = 256;
                                    } else {
                                        i = 2;
                                    }
                                    KeywordEntry keywordEntry = new KeywordEntry(searchResultEntry.type, searchResultEntry.name, searchResultEntry.groupId, searchResultEntry.albumType, true);
                                    String e2 = e(searchResultEntry, searchResultEntry2);
                                    SearchResultEntry.a aVar = new SearchResultEntry.a();
                                    aVar.d = e2;
                                    aVar.e = vmj.c(arrayList4);
                                    aVar.f = vmj.a(arrayList4);
                                    aVar.g = arrayList4;
                                    aVar.b = arrayList4.size();
                                    aVar.c = vmj.b(arrayList4);
                                    aVar.f14238a = i;
                                    SearchResultEntry a2 = aVar.a();
                                    Iterator it6 = arrayList7.iterator();
                                    while (true) {
                                        if (!it6.hasNext()) {
                                            z2 = false;
                                            break;
                                        }
                                        SearchResultEntry searchResultEntry3 = (SearchResultEntry) it6.next();
                                        List<jlc> list3 = searchResultEntry3.mediaIdEntryList;
                                        if (list3 != null) {
                                            num = Integer.valueOf(list3.size());
                                        } else {
                                            num = null;
                                        }
                                        List<jlc> list4 = a2.mediaIdEntryList;
                                        if (list4 != null) {
                                            num2 = Integer.valueOf(list4.size());
                                        } else {
                                            num2 = null;
                                        }
                                        if (Intrinsics.areEqual(num, num2)) {
                                            List<jlc> list5 = a2.mediaIdEntryList;
                                            if (list5 != null) {
                                                List<jlc> list6 = searchResultEntry3.mediaIdEntryList;
                                                if (list6 != null) {
                                                    bool = Boolean.valueOf(list6.containsAll(list5));
                                                } else {
                                                    bool = null;
                                                }
                                                z3 = Intrinsics.areEqual(bool, Boolean.TRUE);
                                            } else {
                                                z3 = false;
                                            }
                                            if (z3) {
                                                z2 = true;
                                                break;
                                            }
                                        }
                                    }
                                    if (!z2) {
                                        arrayList7.add(a2);
                                        ArrayList<? extends Parcelable> arrayList8 = new ArrayList<>();
                                        arrayList8.add(searchResultEntry);
                                        arrayList8.add(searchResultEntry2);
                                        if (a2.coverId != -1) {
                                            arrayList = arrayList7;
                                            matrixCursor.addRow(new Object[]{Integer.valueOf(a2.groupId), Integer.valueOf(a2.coverId), a2.name, Integer.valueOf(a2.localCount), a2.idStr, Integer.valueOf(a2.type), Integer.valueOf(a2.albumType), Long.valueOf(a2.coverDateTaken), Integer.valueOf(a2.coverMediaType), 0, 0, Integer.valueOf(a2.coverGalleryId), a2.galleryIdStr, Integer.valueOf(a2.count)});
                                            Bundle bundle = new Bundle(matrixCursor.getExtras());
                                            Bundle extras = matrixCursor.getExtras();
                                            String str = amj.s0;
                                            ArrayList<? extends Parcelable> parcelableArrayList = extras.getParcelableArrayList(str);
                                            if (parcelableArrayList == null) {
                                                parcelableArrayList = new ArrayList<>();
                                            }
                                            parcelableArrayList.add(keywordEntry);
                                            bundle.putParcelableArrayList(str, parcelableArrayList);
                                            if (!arrayList8.isEmpty()) {
                                                kg8.e("Search.MultiQueryResult", "[addRowToCursorFromQueryEntry] name = " + a2.name + ", hashCode = " + a2.hashCode() + ", resultEntries = " + arrayList8 + ", count = " + a2.count + ", localCount = " + a2.localCount + ", idStr = " + a2.idStr, null);
                                                bundle.putParcelableArrayList(amj.k0 + a2.hashCode(), arrayList8);
                                            }
                                            matrixCursor.setExtras(bundle);
                                        }
                                    }
                                }
                            }
                        } else {
                            Pair<Integer, Integer> a3 = m99.a((long) i2);
                            Integer num3 = (Integer) a3.first;
                            if (num3 != null && num3.intValue() == -1) {
                                arrayList2 = arrayList6;
                                it2 = it4;
                                it = it5;
                            } else {
                                Integer num4 = (Integer) a3.first;
                                arrayList2 = arrayList6;
                                it2 = it4;
                                matrixCursor.addRow(new Object[]{Integer.valueOf(searchResultEntry.groupId), num4, searchResultEntry.name, a3.second, searchResultEntry.idStr, Integer.valueOf(searchResultEntry.type), Integer.valueOf(searchResultEntry.albumType), Long.valueOf(searchResultEntry.coverDateTaken), Integer.valueOf(searchResultEntry.coverMediaType), num4, 0, 0, searchResultEntry.galleryIdStr, a3.second});
                                Bundle bundle2 = new Bundle(matrixCursor.getExtras());
                                Bundle extras2 = matrixCursor.getExtras();
                                String str2 = amj.s0;
                                ArrayList<? extends Parcelable> parcelableArrayList2 = extras2.getParcelableArrayList(str2);
                                if (parcelableArrayList2 == null) {
                                    parcelableArrayList2 = new ArrayList<>();
                                }
                                it = it5;
                                parcelableArrayList2.add(new KeywordEntry(searchResultEntry.type, searchResultEntry.name, searchResultEntry.groupId, searchResultEntry.albumType, true));
                                bundle2.putParcelableArrayList(str2, parcelableArrayList2);
                                matrixCursor.setExtras(bundle2);
                            }
                        }
                        arrayList = arrayList7;
                    } else {
                        arrayList = arrayList7;
                        arrayList2 = arrayList6;
                        it2 = it4;
                        it = it5;
                    }
                    arrayList6 = arrayList2;
                    it4 = it2;
                    it5 = it;
                    arrayList7 = arrayList;
                }
            }
        }
        if (!f() && (gsk = this.c) != null) {
            b(matrixCursor, gsk);
        }
        xn.c(currentTimeMillis, new StringBuilder("[buildQueryResultForCursor] costTime:"), "Search.MultiQueryResult", null);
        return matrixCursor;
    }

    public final boolean f() {
        boolean z;
        gsk gsk = this.c;
        if (gsk == null) {
            return true;
        }
        if (gsk == null || !gsk.f()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return true;
        }
        return false;
    }

    public final String toString() {
        Boolean bool;
        boolean z;
        StringBuilder sb = new StringBuilder("MultiQueryResult(intersectionResult.size=");
        u4c.b(this.f10752a, sb, ", multiKeywordResult.size=");
        ArrayList arrayList = this.b;
        u4c.b(arrayList, sb, ", ocrQueryResult.isEmpty=");
        gsk gsk = this.c;
        if (gsk != null) {
            bool = Boolean.valueOf(gsk.f());
        } else {
            bool = null;
        }
        sb.append(bool);
        sb.append(", isOcrEmpty=");
        sb.append(f());
        sb.append(", MultiQueryResult.isEmpty=");
        if (!arrayList.isEmpty() || !f()) {
            z = false;
        } else {
            z = true;
        }
        return lg2.c(sb, z, ')');
    }
}
