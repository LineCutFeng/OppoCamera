package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.database.album.entry.b;
import com.oplus.gallery.foundation.database.trigger.operator.entry.UseType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AlbumCacheDataUpdater.kt */
@SourceDebugExtension({"SMAP\nAlbumCacheDataUpdater.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumCacheDataUpdater.kt\ncom/oplus/gallery/foundation/database/trigger/operator/task/AlbumCacheDataUpdater\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,560:1\n1855#2,2:561\n1855#2,2:563\n1855#2,2:565\n1855#2,2:567\n1855#2:569\n1855#2,2:570\n1856#2:572\n1855#2,2:573\n1855#2,2:578\n1855#2,2:580\n1855#2,2:582\n1855#2,2:584\n1855#2,2:586\n1855#2,2:588\n1855#2,2:590\n1855#2,2:592\n215#3,2:575\n1#4:577\n*S KotlinDebug\n*F\n+ 1 AlbumCacheDataUpdater.kt\ncom/oplus/gallery/foundation/database/trigger/operator/task/AlbumCacheDataUpdater\n*L\n125#1:561,2\n157#1:563,2\n161#1:565,2\n169#1:567,2\n203#1:569\n204#1:570,2\n203#1:572\n225#1:573,2\n359#1:578,2\n375#1:580,2\n402#1:582,2\n418#1:584,2\n434#1:586,2\n453#1:588,2\n490#1:590,2\n541#1:592,2\n296#1:575,2\n*E\n"})
/* loaded from: classes9.dex */
public final class mc0 {

    /* renamed from: a  reason: collision with root package name */
    public static final mc0 f7111a = new mc0();

    public static void a(ArrayList arrayList, List list, List list2, List list3) {
        dge dge;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar instanceof dge) {
                dge = (dge) bVar;
            } else {
                dge = null;
            }
            if (dge != null) {
                UseType useType = dge.o;
                if (useType == UseType.INSERT) {
                    list.add(dge);
                } else if (useType == UseType.UPDATE) {
                    if (dge.g > 0) {
                        list2.add(dge);
                    } else {
                        list3.add(dge);
                    }
                } else if (useType == UseType.DELETE) {
                    list3.add(dge);
                }
            }
        }
    }
}
