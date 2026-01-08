package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.aiunit.vision.h6n;
import java.util.ArrayList;
import java.util.List;

/* compiled from: AlbumsBRComponent.java */
/* loaded from: classes9.dex */
public final class un0 extends mz1<String> {
    public final /* synthetic */ ContentValues d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public un0(List list, ContentValues contentValues) {
        super(list, 900);
        this.d = contentValues;
    }

    @Override // com.oplus.aiunit.vision.mz1
    public final List<String> b(List<? extends String> list) {
        h6n.a aVar = new h6n.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = new ut4(this.d);
        aVar.g = m65.G(list.size(), "_data");
        aVar.h = (String[]) list.toArray(new String[0]);
        Integer a2 = aVar.a().a();
        kg8.b("AlbumsBRComponent", 3, "updateData, processOneBatch,favorite Count=" + list.size() + " to " + a2);
        return new ArrayList();
    }
}
