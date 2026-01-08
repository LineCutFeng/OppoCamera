package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.albumsetpage.shortcutalbum.ShortcutAlbumSetViewModel;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import java.util.ArrayList;

/* compiled from: BaseShortcutRVSection.kt */
/* loaded from: classes8.dex */
public final class yv1 extends lk {
    public final ArrayList b;

    public yv1(Context context, tv1<ShortcutAlbumSetViewModel> tv1) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dbb(AlbumViewData.class, new akk(context, tv1.d(context), false, tv1.b.e)));
        this.b = arrayList;
    }

    @Override // com.oplus.aiunit.vision.lk
    public final ArrayList d() {
        return this.b;
    }
}
