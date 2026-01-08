package com.oplus.gallery.pictureeditorpage;

import android.content.Context;
import com.oplus.aiunit.vision.csd;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m51;
import com.oplus.aiunit.vision.n9l;
import com.oplus.aiunit.vision.q9l;
import com.oplus.aiunit.vision.y9l;
import com.oplus.aiunit.vision.ydb;
import com.oplus.gallery.business_lib.api.IStickerDM;
import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import com.oplus.gallery.photoeditor.editingvvm.sticker.db.StickerDatabase;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: StickerDM.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/StickerDM;", "Lcom/oplus/gallery/business_lib/api/IStickerDM;", "<init>", "()V", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nStickerDM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerDM.kt\ncom/oplus/gallery/pictureeditorpage/StickerDM\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,87:1\n766#2:88\n857#2,2:89\n1549#2:91\n1620#2,3:92\n766#2:95\n857#2,2:96\n1549#2:98\n1620#2,3:99\n*S KotlinDebug\n*F\n+ 1 StickerDM.kt\ncom/oplus/gallery/pictureeditorpage/StickerDM\n*L\n47#1:88\n47#1:89,2\n55#1:91\n55#1:92,3\n62#1:95\n62#1:96,2\n74#1:98\n74#1:99,3\n*E\n"})
/* loaded from: classes10.dex */
public final class StickerDM implements IStickerDM {

    /* renamed from: a  reason: collision with root package name */
    public n9l.a f15248a;
    public List<StickerItem> b;

    @Override // com.oplus.gallery.business_lib.api.IStickerDM
    public final boolean a() {
        n9l.a aVar = this.f15248a;
        if (aVar == null) {
            return false;
        }
        n9l n9l = n9l.f7499a;
        int a2 = aVar.a();
        n9l.getClass();
        if (4 >= a2) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.business_lib.api.IStickerDM
    public final String b(ArrayList arrayList) {
        ArrayList arrayList2;
        List<StickerItem> b;
        Intrinsics.checkNotNullParameter(arrayList, "backupFailedFileNames");
        if (arrayList.isEmpty()) {
            return ydb.h(this.f15248a);
        }
        n9l.a aVar = this.f15248a;
        if (aVar == null || (b = aVar.b()) == null) {
            arrayList2 = null;
        } else {
            arrayList2 = new ArrayList();
            for (Object obj : b) {
                if (!arrayList.contains(((StickerItem) obj).getDisplayName())) {
                    arrayList2.add(obj);
                }
            }
        }
        n9l.a aVar2 = this.f15248a;
        if (aVar2 != null) {
            aVar2.f(arrayList2);
        }
        return ydb.h(this.f15248a);
    }

    @Override // com.oplus.gallery.business_lib.api.IStickerDM
    public final ArrayList c() {
        List<StickerItem> b;
        n9l.a aVar = this.f15248a;
        if (aVar == null || (b = aVar.b()) == null) {
            return null;
        }
        List<StickerItem> list = b;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (StickerItem stickerItem : list) {
            arrayList.add(stickerItem.getDisplayName());
        }
        return arrayList;
    }

    @Override // com.oplus.gallery.business_lib.api.IStickerDM
    public final ArrayList d(Context context) {
        List<StickerItem> list;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        n9l.a aVar = this.f15248a;
        ArrayList arrayList = null;
        if (aVar != null) {
            list = aVar.b();
            n9l n9l = n9l.f7499a;
            Intrinsics.checkNotNullParameter(context, "context");
            StickerDatabase.Companion companion = StickerDatabase.f15028a;
            y9l d = companion.a(context).d();
            q9l c = companion.a(context).c();
            Intrinsics.checkNotNullParameter(d, "stickerItemDao");
            Intrinsics.checkNotNullParameter(c, "stickerCategoryDao");
            Intrinsics.checkNotNullParameter("custom", "categoryId");
            ArrayList<StickerItem> a2 = d.a();
            if (a2.size() >= 300) {
                list = CollectionsKt.emptyList();
            } else if (!a2.isEmpty()) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(a2, 10));
                for (StickerItem stickerItem : a2) {
                    arrayList2.add(stickerItem.getDisplayName());
                }
                HashSet hashSet = CollectionsKt___CollectionsKt.toHashSet(arrayList2);
                int size = 300 - a2.size();
                if (size <= 0) {
                    list = CollectionsKt.emptyList();
                } else {
                    List<StickerItem> list2 = list;
                    if (list2 == null || list2.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        list = CollectionsKt.emptyList();
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : list) {
                            if (!hashSet.contains(((StickerItem) obj).getDisplayName())) {
                                arrayList3.add(obj);
                            }
                        }
                        list = CollectionsKt.takeLast(arrayList3, size);
                    }
                }
            }
        } else {
            list = null;
        }
        this.b = list;
        if (list != null) {
            List<StickerItem> list3 = list;
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
            for (StickerItem stickerItem2 : list3) {
                arrayList.add(stickerItem2.getDisplayName());
            }
        }
        return arrayList;
    }

    @Override // com.oplus.gallery.business_lib.api.IStickerDM
    public final boolean e(String str) {
        Intrinsics.checkNotNullParameter(str, "dbJson");
        n9l.a aVar = (n9l.a) ydb.c(str, n9l.a.class);
        this.f15248a = aVar;
        if (aVar != null) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.business_lib.api.IStickerDM
    public final boolean f(Context context, ArrayList arrayList) {
        boolean b;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(arrayList, "restoreFailedFileNames");
        List<StickerItem> list = this.b;
        if (list != null) {
            if (arrayList.isEmpty()) {
                n9l.f7499a.getClass();
                b = n9l.b(context, list);
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    if (!arrayList.contains(((StickerItem) obj).getDisplayName())) {
                        arrayList2.add(obj);
                    }
                }
                n9l.f7499a.getClass();
                b = n9l.b(context, arrayList2);
            }
            return b;
        }
        kg8.e("StickerDM", "[restoreStickerDB] migrateStickers is null, ignore restore DB", null);
        return true;
    }

    @Override // com.oplus.gallery.business_lib.api.IStickerDM
    public final boolean g(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        n9l n9l = n9l.f7499a;
        Intrinsics.checkNotNullParameter(context, "context");
        StickerDatabase.Companion companion = StickerDatabase.f15028a;
        y9l d = companion.a(context).d();
        q9l c = companion.a(context).c();
        Intrinsics.checkNotNullParameter(d, "stickerItemDao");
        Intrinsics.checkNotNullParameter(c, "stickerCategoryDao");
        Intrinsics.checkNotNullParameter("custom", "categoryId");
        ArrayList a2 = d.a();
        n9l.a aVar = new n9l.a();
        aVar.h(csd.a());
        aVar.d(m51.d(context));
        aVar.c(m51.b(context));
        aVar.g(companion.a(context).getOpenHelper().getReadableDatabase().getVersion());
        aVar.e();
        aVar.f(a2);
        n9l.a aVar2 = (n9l.a) ydb.c(ydb.h(aVar), n9l.a.class);
        this.f15248a = aVar2;
        if (aVar2 != null) {
            return true;
        }
        return false;
    }
}
