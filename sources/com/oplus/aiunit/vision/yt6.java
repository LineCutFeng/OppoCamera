package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import com.oplus.gallery.videoeditorpage.resource.room.bean.ThemeItem;
import java.util.List;

/* compiled from: EditorThemeUIController.java */
/* loaded from: classes11.dex */
public final class yt6 extends yfj {
    public final /* synthetic */ zt6 c;

    public yt6(zt6 zt6) {
        this.c = zt6;
    }

    @Override // com.oplus.aiunit.vision.pae
    public final void j(int i, @Nullable List<ThemeItem> list) {
        this.c.B(list);
        kg8.d("EditorThemeUIController", "updateNetworkSourceLists, loading finish, code = " + i);
    }
}
