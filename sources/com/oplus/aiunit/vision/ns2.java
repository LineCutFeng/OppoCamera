package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.ebi;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.business_lib.model.data.local.utils.DBCoverUtils;
import com.oplus.gallery.foundation.database.album.entry.CoverItem;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CacheAlbumBackupRestore.kt */
@SourceDebugExtension({"SMAP\nCacheAlbumBackupRestore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheAlbumBackupRestore.kt\ncom/oplus/gallery/business_lib/model/sortablemodel/br/CacheAlbumBackupRestore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,722:1\n1855#2,2:723\n1620#2,3:725\n1855#2:728\n1856#2:730\n1855#2,2:731\n1855#2,2:733\n1620#2,3:735\n1855#2,2:738\n288#2,2:740\n1855#2,2:742\n1864#2,3:744\n1864#2,3:747\n1855#2,2:750\n1620#2,3:752\n1855#2,2:755\n1855#2,2:757\n1#3:729\n*S KotlinDebug\n*F\n+ 1 CacheAlbumBackupRestore.kt\ncom/oplus/gallery/business_lib/model/sortablemodel/br/CacheAlbumBackupRestore\n*L\n128#1:723,2\n156#1:725,3\n172#1:728\n172#1:730\n189#1:731,2\n199#1:733,2\n256#1:735,3\n272#1:738,2\n308#1:740,2\n321#1:742,2\n410#1:744,3\n537#1:747,3\n604#1:750,2\n612#1:752,3\n673#1:755,2\n694#1:757,2\n*E\n"})
/* loaded from: classes8.dex */
public final class ns2 {

    /* renamed from: a  reason: collision with root package name */
    public final String f7740a;
    public final String[] b = {"_id", "album_id", "album_path", GalleryOpenProvider.COLUMN_DISPLAY_NAME, "bucket_ids", "item_sort_type", "total_count", "trashed_count", Downloads.Impl.COLUMN_FLAGS, "ordered_position", "ordered_sub_position", "date_taken", GalleryOpenProvider.COLUMN_ITEM_MODIFIED, "cover_info"};
    public final Lazy c = LazyKt.lazy(new a(this));

    /* compiled from: CacheAlbumBackupRestore.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<HandlerC0357a> {
        final /* synthetic */ ns2 this$0;

        /* compiled from: CacheAlbumBackupRestore.kt */
        /* renamed from: com.oplus.aiunit.vision.ns2$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class HandlerC0357a extends Handler {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ ns2 f7741a;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public HandlerC0357a(ns2 ns2, Looper looper) {
                super(looper);
                this.f7741a = ns2;
            }

            /* JADX WARN: Type inference failed for: r6v1, types: [T, java.lang.StringBuilder] */
            /* JADX WARN: Type inference failed for: r7v3, types: [T, java.lang.StringBuilder] */
            /* JADX WARN: Type inference failed for: r8v12, types: [T, java.lang.StringBuilder] */
            /* JADX WARN: Type inference failed for: r9v10, types: [T, java.lang.StringBuilder] */
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                String str;
                String str2;
                String filePath;
                Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
                int i = message.what;
                ns2 ns2 = this.f7741a;
                if (i == 1) {
                    Object obj = message.obj;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.oplus.gallery.framework.abilities.album.AlbumOrderInfo>");
                    List<hh0> list = (List) obj;
                    List<hh0> e = ns2.e();
                    for (hh0 hh0 : list) {
                        int c = hh0.c();
                        if (pr4.d() == c) {
                            c = pr4.e();
                        }
                        hh0.i(c);
                    }
                    if (e.isEmpty()) {
                        ns2.j(SetsKt.emptySet(), list, false);
                        return;
                    }
                    ArrayList g = ns2.g(e, list);
                    HashSet hashSet = new HashSet();
                    for (hh0 hh02 : e) {
                        hashSet.add(Integer.valueOf(hh02.c()));
                    }
                    ns2.j(hashSet, g, false);
                } else if (i == 2) {
                    Object obj2 = message.obj;
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.List<com.oplus.gallery.framework.abilities.album.AlbumOrderInfo>");
                    List<hh0> list2 = (List) obj2;
                    List<hh0> d = ns2.d(true);
                    ArrayList arrayList = new ArrayList();
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = new StringBuilder(list2.size());
                    List<hh0> list3 = list2;
                    Iterator it = list3.iterator();
                    while (true) {
                        boolean hasNext = it.hasNext();
                        str = ns2.f7740a;
                        if (!hasNext) {
                            break;
                        }
                        hh0 hh03 = (hh0) it.next();
                        int c2 = hh03.c();
                        if (pr4.d() == c2) {
                            c2 = pr4.e();
                        }
                        hh03.i(c2);
                        String a2 = hh03.a();
                        if (a2 != null) {
                            if (!(!TextUtils.isEmpty(a2))) {
                                a2 = null;
                            }
                            if (a2 != null) {
                                CoverItem.Companion.getClass();
                                CoverItem b = CoverItem.a.b(a2);
                                StringBuilder sb = (StringBuilder) objectRef.element;
                                StringBuilder sb2 = new StringBuilder(" : ");
                                if (b != null) {
                                    str2 = b.getFilePath();
                                } else {
                                    str2 = null;
                                }
                                sb2.append(f87.f(str2));
                                sb2.append(' ');
                                sb.append(sb2.toString());
                                if (((StringBuilder) objectRef.element).length() >= 800) {
                                    kg8.c(str, 3, new rs2(objectRef));
                                    objectRef.element = new StringBuilder(800);
                                }
                                if (!(b == null || (filePath = b.getFilePath()) == null)) {
                                    arrayList.add(filePath);
                                }
                            }
                        }
                    }
                    kg8.c(str, 3, new ss2(objectRef));
                    DBCoverUtils.d(arrayList);
                    objectRef.element = new StringBuilder(800);
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ((StringBuilder) objectRef.element).append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + f87.f((String) it2.next()) + ' ');
                        if (((StringBuilder) objectRef.element).length() >= 800) {
                            kg8.H(str, 3, new ts2(objectRef));
                            objectRef.element = new StringBuilder(800);
                        }
                    }
                    kg8.c(str, 3, new us2(objectRef));
                    if (!arrayList.isEmpty()) {
                        for (hh0 hh04 : list3) {
                            String a3 = hh04.a();
                            if (a3 != null) {
                                if (!(!TextUtils.isEmpty(a3))) {
                                    a3 = null;
                                }
                                if (a3 != null && arrayList.contains(a3)) {
                                    hh04.g(null);
                                }
                            }
                        }
                    }
                    if (d.isEmpty()) {
                        ns2.j(SetsKt.emptySet(), list2, true);
                        return;
                    }
                    ArrayList f = ns2.f(d, list2);
                    HashSet hashSet2 = new HashSet();
                    for (hh0 hh05 : d) {
                        hashSet2.add(Integer.valueOf(hh05.c()));
                    }
                    ns2.j(hashSet2, f, true);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ns2 ns2) {
            super(0);
            this.this$0 = ns2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final HandlerC0357a invoke() {
            return new HandlerC0357a(this.this$0, ((HandlerThread) dm0.f3326a.getValue()).getLooper());
        }
    }

    /* compiled from: CacheAlbumBackupRestore.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isSyncAlbumToTable;
        final /* synthetic */ List<hh0> $oldPhoneAllAlbumOrders;
        final /* synthetic */ ns2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z, ns2 ns2, List<hh0> list) {
            super(0);
            this.$isSyncAlbumToTable = z;
            this.this$0 = ns2;
            this.$oldPhoneAllAlbumOrders = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "restoreAllAlbumSetOrders, isSyncAlbumToTable=" + this.$isSyncAlbumToTable + " oldPhoneAllAlbumOrders=" + ns2.a(this.this$0, this.$oldPhoneAllAlbumOrders);
        }
    }

    /* compiled from: CacheAlbumBackupRestore.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isSyncAlbumToTable;
        final /* synthetic */ List<hh0> $oldPhoneOtherAlbumOrders;
        final /* synthetic */ ns2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z, ns2 ns2, List<hh0> list) {
            super(0);
            this.$isSyncAlbumToTable = z;
            this.this$0 = ns2;
            this.$oldPhoneOtherAlbumOrders = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "restoreOtherAlbumSetOrders, isSyncAlbumToTable=" + this.$isSyncAlbumToTable + ", oldPhoneOtherAlbumOrders=" + ns2.a(this.this$0, this.$oldPhoneOtherAlbumOrders);
        }
    }

    /* compiled from: CacheAlbumBackupRestore.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Set<Integer> $newIds;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Set<Integer> set) {
            super(0);
            this.$newIds = set;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateToTable, newIds=" + this.$newIds;
        }
    }

    /* compiled from: CacheAlbumBackupRestore.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ List<hh0> $updateAllAlbumOrders;
        final /* synthetic */ ns2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(ns2 ns2, List<hh0> list) {
            super(0);
            this.this$0 = ns2;
            this.$updateAllAlbumOrders = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateToTable, updateToTable=" + ns2.a(this.this$0, this.$updateAllAlbumOrders);
        }
    }

    /* compiled from: CacheAlbumBackupRestore.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateToTable, err ";
        }
    }

    /* compiled from: CacheAlbumBackupRestore.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ List<hh0> $updateAllAlbumOrders;
        final /* synthetic */ Ref.IntRef $updateCount;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Ref.IntRef intRef, List<hh0> list) {
            super(0);
            this.$updateCount = intRef;
            this.$updateAllAlbumOrders = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("updateToTable size: ");
            sb.append(this.$updateCount.element);
            sb.append(", input size: ");
            return dic.a(this.$updateAllAlbumOrders, sb);
        }
    }

    public ns2(String str) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        this.f7740a = str;
    }

    public static final String a(ns2 ns2, List list) {
        ns2.getClass();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            hh0 hh0 = (hh0) obj;
            sb.append("<" + i + '|' + hh0.b() + '|' + hh0.d() + '|' + que.b.a(hh0.e()) + '|' + hh0.c() + '|' + hh0.f() + "> ");
            i = i2;
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    public static final void b(ns2 ns2, hh0 hh0, List list) {
        ns2.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hh0 hh02 = (hh0) it.next();
            if (hh02.c() == hh0.c()) {
                if (hh0.d() > 0) {
                    hh02.j(hh0.d());
                }
                String a2 = hh0.a();
                if (a2 != null) {
                    boolean z = true;
                    if (!(!TextUtils.isEmpty(a2))) {
                        a2 = null;
                    }
                    if (a2 != null) {
                        CoverItem.Companion.getClass();
                        CoverItem b2 = CoverItem.a.b(a2);
                        if (b2 == null || !b2.isCustom()) {
                            z = false;
                        }
                        if (z) {
                            hh02.g(hh0.a());
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    public final int c(List<hh0> list) {
        boolean isEmpty = list.isEmpty();
        String str = this.f7740a;
        if (isEmpty) {
            kg8.e(str, "findMoreTitleIndex, list is empty.", null);
            return -1;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (list.get(i).c() == pr4.y()) {
                return i;
            }
        }
        kg8.e(str, "findMoreTitleIndex, list not found moreTitleItem.", null);
        return -1;
    }

    public final List<hh0> d(boolean z) {
        try {
            Result.Companion companion = Result.Companion;
            StringBuilder sb = new StringBuilder();
            if (!z) {
                sb.append("album_id != " + ((Number) pr4.l.getValue()).intValue());
            }
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 4;
            aVar.b = 1;
            aVar.g = sb.toString();
            aVar.k = "ordered_position, ordered_sub_position";
            aVar.f = this.b;
            aVar.m = new ds2();
            List<hh0> list = (List) new ebi(aVar).a();
            Intrinsics.checkNotNull(list);
            return list;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c2 = vp1.c(th);
            if (c2 != null) {
                kg8.K(this.f7740a, "[getAllCacheAlbumData] e= ", c2);
            }
            return new ArrayList();
        }
    }

    public final List<hh0> e() {
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 4;
            aVar.b = 1;
            aVar.g = "album_id != " + pr4.y() + " AND album_id != " + ((Number) pr4.l.getValue()).intValue();
            aVar.i = "album_id";
            aVar.k = "ordered_position, ordered_sub_position";
            aVar.f = this.b;
            aVar.m = new bs2(0);
            List<hh0> list = (List) new ebi(aVar).a();
            Intrinsics.checkNotNull(list);
            return list;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c2 = vp1.c(th);
            if (c2 != null) {
                kg8.K(this.f7740a, "[getOtherCacheAlbumData] e= ", c2);
            }
            return CollectionsKt.emptyList();
        }
    }

    public final ArrayList f(List list, List list2) {
        hh0 hh0;
        boolean z;
        es2 es2 = new es2(this, list);
        String str = this.f7740a;
        kg8.i(str, es2, 2);
        int c2 = c(list);
        int c3 = c(list2);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        hh0 hh02 = null;
        if (c3 > 0) {
            arrayList.addAll(list2.subList(0, c3));
            int i = c3 + 1;
            if (i < list2.size()) {
                arrayList2.addAll(list2.subList(i, list2.size()));
            }
            hh0 = (hh0) list2.get(c3);
        } else {
            arrayList.addAll(list2);
            hh0 = null;
        }
        if (c2 > 0) {
            arrayList3.addAll(list.subList(0, c2));
            int i2 = c2 + 1;
            if (i2 < list.size()) {
                arrayList4.addAll(list.subList(i2, list.size()));
            }
            hh0 = (hh0) list.get(c2);
        } else {
            arrayList3.addAll(list);
        }
        List<hh0> list3 = list2;
        HashSet hashSet = new HashSet();
        for (hh0 hh03 : list3) {
            hashSet.add(Integer.valueOf(hh03.c()));
        }
        arrayList3.removeIf(new czj(new fs2(hashSet, this, arrayList), 1));
        arrayList4.removeIf(new dzj(new gs2(hashSet, this, arrayList2), 1));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (hh0 hh04 : list3) {
            linkedHashMap.put(Integer.valueOf(hh04.c()), hh04);
        }
        arrayList3.removeIf(new tyi(new qs2(linkedHashMap), 1));
        arrayList4.removeIf(new tyi(new qs2(linkedHashMap), 1));
        ArrayList arrayList5 = new ArrayList();
        arrayList5.addAll(arrayList);
        arrayList5.addAll(arrayList3);
        kg8.i(str, new hs2(this, arrayList), 2);
        kg8.i(str, new is2(this, arrayList2), 2);
        kg8.i(str, new js2(this, arrayList3), 2);
        kg8.i(str, new ks2(this, arrayList4), 2);
        if (hh0 != null) {
            arrayList5.add(hh0);
        }
        Iterator it = arrayList4.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((hh0) next).c() == pr4.e()) {
                z = true;
                continue;
            } else {
                z = false;
                continue;
            }
            if (z) {
                hh02 = next;
                break;
            }
        }
        hh0 hh05 = hh02;
        if (hh05 != null) {
            arrayList4.remove(hh05);
            arrayList5.add(hh05);
        }
        arrayList5.addAll(arrayList2);
        arrayList5.addAll(arrayList4);
        return arrayList5;
    }

    public final ArrayList g(List list, List list2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            hh0 hh0 = (hh0) it.next();
            linkedHashMap.put(Integer.valueOf(hh0.c()), hh0);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        arrayList.removeIf(new tyi(new qs2(linkedHashMap), 1));
        ls2 ls2 = new ls2(this, list);
        String str = this.f7740a;
        kg8.i(str, ls2, 2);
        kg8.i(str, new ms2(this, arrayList), 2);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(list2);
        arrayList2.addAll(arrayList);
        return arrayList2;
    }

    public final void h(List<hh0> list) {
        Intrinsics.checkNotNullParameter(list, "oldPhoneAllAlbumOrders");
        boolean isEmpty = list.isEmpty();
        String str = this.f7740a;
        if (isEmpty) {
            kg8.e(str, "restoreAllAlbumSetOrders, old phone has no all album set order", null);
            return;
        }
        boolean t = fk0.t();
        kg8.i(str, new b(t, this, list), 2);
        if (t) {
            Message obtain = Message.obtain();
            obtain.what = 2;
            obtain.obj = list;
            ((Handler) this.c.getValue()).sendMessage(obtain);
            return;
        }
        for (hh0 hh0 : list) {
            hh0.k();
        }
        hj0 hj0 = hj0.f5100a;
        List mutableList = CollectionsKt.toMutableList((Collection) hj0.c());
        kg8.i(str, new ps2(this, mutableList), 2);
        if (mutableList.isEmpty()) {
            hj0.e(list);
        } else {
            hj0.e(f(mutableList, list));
        }
    }

    public final void i(List<hh0> list) {
        Intrinsics.checkNotNullParameter(list, "oldPhoneOtherAlbumOrders");
        boolean isEmpty = list.isEmpty();
        String str = this.f7740a;
        if (isEmpty) {
            kg8.e(str, "restoreOtherAlbumSetOrders, old phone has no other album set order", null);
            return;
        }
        boolean t = fk0.t();
        kg8.i(str, new c(t, this, list), 2);
        if (t) {
            Message obtain = Message.obtain();
            obtain.what = 1;
            obtain.obj = list;
            ((Handler) this.c.getValue()).sendMessage(obtain);
            return;
        }
        for (hh0 hh0 : list) {
            hh0.k();
        }
        hj0 hj0 = hj0.f5100a;
        List mutableList = CollectionsKt.toMutableList((Collection) hj0.d());
        if (mutableList.isEmpty()) {
            hj0.f(list);
        } else {
            hj0.f(g(mutableList, list));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x00c9  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00d2  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00d4  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00d9  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0185  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x018e  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0190  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j(java.util.Set<java.lang.Integer> r19, java.util.List<com.oplus.aiunit.vision.hh0> r20, boolean r21) {
        /*
        // Method dump skipped, instructions count: 428
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ns2.j(java.util.Set, java.util.List, boolean):void");
    }
}
