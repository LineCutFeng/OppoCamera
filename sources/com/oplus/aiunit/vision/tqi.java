package com.oplus.aiunit.vision;

import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RenameAlbumOperation.kt */
/* loaded from: classes8.dex */
public final class tqi implements k16 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ uqi f10473a;

    public tqi(uqi uqi) {
        this.f10473a = uqi;
    }

    @Override // com.oplus.aiunit.vision.k16
    public final void a() {
        kg8.e("RenameAlbumOperation", "rename album canceled", null);
        gxc.m(this.f10473a, "result_cancel", null, null, false, 14);
        this.f10473a.n = null;
    }

    @Override // com.oplus.aiunit.vision.k16
    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "text");
        uqi uqi = this.f10473a;
        uqi.k = str;
        HashMap hashMap = new HashMap();
        String str2 = uqi.k;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("targetAlbumName");
            str2 = null;
        }
        hashMap.put("album_name", str2);
        Unit unit = Unit.INSTANCE;
        gxc.m(uqi, "result_success", hashMap, null, false, 12);
        uqi.n = null;
    }
}
