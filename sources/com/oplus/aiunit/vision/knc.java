package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.mz1;
import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaStoreDataVisitor.kt */
/* loaded from: classes9.dex */
public final class knc {

    /* renamed from: a  reason: collision with root package name */
    public static final knc f6392a = new knc();

    public static void a(Context context, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(arrayList, "deleteData");
        if (!e65.e(arrayList)) {
            kg8.i("MediaStoreDataVisitor", new jnc(arrayList), 2);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                arrayList2.add(aVar);
                lf3.c().d(aVar.F, "MediaDelete", "SyncDelete");
            }
            if (!e65.e(arrayList2)) {
                mz1.a.a(CollectionsKt.toMutableList((Collection) arrayList2), 100, inc.INSTANCE);
                List mutableList = CollectionsKt.toMutableList((Collection) arrayList2);
                ixb ixb = ixb.f5668a;
                Intrinsics.checkNotNullParameter(mutableList, "list");
                mz1.a.a(mutableList, 100, ywb.INSTANCE);
                kg8.A("MediaStoreDataVisitor", "deleteMediaAndLocal, delete records count:" + arrayList2.size());
            }
        }
    }
}
