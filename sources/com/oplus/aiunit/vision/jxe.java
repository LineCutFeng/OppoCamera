package com.oplus.aiunit.vision;

import com.oplus.gallery.explorepage.person.PersonAlbumSetFragment;
import java.util.ArrayList;

/* compiled from: PersonAlbumSetFragment.kt */
/* loaded from: classes8.dex */
public final class jxe extends lk {
    public final ArrayList b;

    public jxe(PersonAlbumSetFragment personAlbumSetFragment) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(personAlbumSetFragment.F3());
        this.b = arrayList;
    }

    @Override // com.oplus.aiunit.vision.lk
    public final ArrayList d() {
        return this.b;
    }
}
