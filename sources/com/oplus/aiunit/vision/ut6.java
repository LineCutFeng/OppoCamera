package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import com.oplus.gallery.videoeditorpage.memories.resource.manager.b;
import com.oplus.gallery.videoeditorpage.resource.room.bean.ThemeItem;
import java.util.List;

/* compiled from: EditorThemeState.java */
/* loaded from: classes11.dex */
public final class ut6 extends yfj {
    public final /* synthetic */ st6 c;

    public ut6(st6 st6) {
        this.c = st6;
    }

    @Override // com.oplus.aiunit.vision.pae
    public final void j(int i, @Nullable List<ThemeItem> list) {
        st6 st6 = this.c;
        te6 te6 = st6.d;
        if (te6 instanceof zt6) {
            ((zt6) te6).B(list);
        }
        b.v().B();
        st6.G();
    }
}
