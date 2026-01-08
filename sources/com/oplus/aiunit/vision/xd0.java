package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: AlbumConfigAccessorImpl.kt */
@SourceDebugExtension({"SMAP\nAlbumConfigAccessorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumConfigAccessorImpl.kt\ncom/oplus/gallery/framework/abilities/album/AlbumConfigAccessorImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,157:1\n1#2:158\n1855#3,2:159\n*S KotlinDebug\n*F\n+ 1 AlbumConfigAccessorImpl.kt\ncom/oplus/gallery/framework/abilities/album/AlbumConfigAccessorImpl\n*L\n124#1:159,2\n*E\n"})
/* loaded from: classes9.dex */
public final class xd0 implements u2a {
    public static String d(String str, String str2, HashSet hashSet, String str3) {
        boolean z;
        if (!(StringsKt__StringsJVMKt.startsWith$default(str2, str3, false, 2, null))) {
            return null;
        }
        int length = str3.length();
        String substring = str2.substring(length);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        if (substring.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z || !hashSet.contains(substring)) {
            return null;
        }
        String substring2 = str.substring(length);
        Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
        return substring2;
    }

    @Override // com.oplus.aiunit.vision.u2a
    public final boolean a() {
        return fk0.t();
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:9:0x004d */
    /* JADX DEBUG: Multi-variable search result rejected for r5v6, resolved type: java.util.ArrayList */
    /* JADX DEBUG: Multi-variable search result rejected for r5v7, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r5v8, resolved type: java.util.ArrayList */
    /* JADX DEBUG: Multi-variable search result rejected for r5v9, resolved type: java.util.ArrayList */
    /* JADX DEBUG: Multi-variable search result rejected for r5v11, resolved type: java.util.ArrayList */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.u2a
    public final Triple<String, List<Integer>, Set<String>> b(int i, String str) {
        ArrayList arrayList;
        Object obj;
        Set<String> set;
        Intrinsics.checkNotNullParameter(str, "bucketPath");
        zb0 q = zb0.q();
        q.getClass();
        HashMap hashMap = q.m;
        HashMap hashMap2 = new HashMap(hashMap);
        String lowerCase = str.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str2 = (String) hashMap2.get(lowerCase);
        HashMap hashMap3 = q.l;
        Triple<String, List<Integer>, Set<String>> triple = null;
        ArrayList arrayList2 = 0;
        Set set2 = null;
        if (str2 == null || (set = (Set) new HashMap(hashMap3).get(str2)) == null) {
            String str3 = (String) new HashMap(q.k).get(Integer.valueOf(i));
            if (str3 == null || (arrayList = (ArrayList) new HashMap(q.j).get(str3)) == null) {
                HashSet hashSet = zb0.q().q;
                String lowerCase2 = str.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                String str4 = kj0.d;
                Intrinsics.checkNotNull(hashSet);
                String d = d(str, lowerCase2, hashSet, str4);
                if (d == null) {
                    d = d(str, lowerCase2, hashSet, kj0.e);
                }
                if (d == null) {
                    d = d(str, lowerCase2, hashSet, kj0.f);
                }
                if (d != null) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    linkedHashSet.add(d);
                    linkedHashSet.add(kj0.f6343a + d);
                    linkedHashSet.add(kj0.b + d);
                    linkedHashSet.add(kj0.c + d);
                    ArrayList arrayList3 = new ArrayList();
                    String[] a2 = OplusEnvironment.a();
                    Intrinsics.checkNotNull(a2);
                    for (String str5 : a2) {
                        Iterator it = linkedHashSet.iterator();
                        while (it.hasNext()) {
                            arrayList3.add(Integer.valueOf(a.e(str5 + ((String) it.next()))));
                        }
                    }
                    triple = new Triple<>(d, arrayList3, linkedHashSet);
                }
                return triple;
            }
            if (TextUtils.isEmpty(str3)) {
                obj = Collections.emptySet();
            } else {
                String str6 = (String) hashMap.get(str3.toLowerCase());
                if (str6 != null) {
                    set2 = (Set) hashMap3.get(str6);
                }
                if (set2 == null) {
                    obj = Collections.emptySet();
                } else {
                    obj = new HashSet(set2);
                }
            }
            return new Triple<>(str3, arrayList, obj);
        }
        List<Integer> r = q.r(Integer.valueOf(i));
        Intrinsics.checkNotNull(r);
        if (!r.isEmpty()) {
            arrayList2 = r;
        }
        if (arrayList2 == 0) {
            String str7 = a.f15554a;
            String[] a3 = OplusEnvironment.a();
            arrayList2 = new ArrayList();
            for (String str8 : set) {
                for (String str9 : a3) {
                    int e = a.e(str9 + str8);
                    if (e != -1) {
                        arrayList2.add(Integer.valueOf(e));
                    }
                }
            }
        }
        Intrinsics.checkNotNull(arrayList2);
        return new Triple<>(str2, arrayList2, set);
    }

    @Override // com.oplus.aiunit.vision.u2a
    public final String[] c() {
        String[] c = v1b.c();
        Intrinsics.checkNotNullExpressionValue(c, "getCShotInAlbumDirPaths(...)");
        return c;
    }
}
