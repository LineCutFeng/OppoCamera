package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.albumsetpage.allalbum.ui.albumgroupsort.AlbumGroupSortFragment;
import com.oplus.gallery.albumsetpage.allalbum.ui.albumgroupsort.a;
import com.oplus.gallery.albumsetpage.allalbum.ui.albumgroupsort.b;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlbumGroupSortFragment.kt */
/* loaded from: classes8.dex */
public final class yf0 extends lk {
    public final ArrayList b;

    public yf0(AlbumGroupSortFragment albumGroupSortFragment) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Context context = albumGroupSortFragment.getContext();
        if (context != null) {
            Intrinsics.checkNotNull(context);
            arrayList2.add(new dbb(kg0.class, new b(context, new a(albumGroupSortFragment))));
        }
        arrayList.addAll(arrayList2);
        this.b = arrayList;
    }

    @Override // com.oplus.aiunit.vision.lk
    public final ArrayList d() {
        return this.b;
    }
}
