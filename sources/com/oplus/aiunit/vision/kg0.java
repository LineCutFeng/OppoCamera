package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlbumGroupSortViewData.kt */
/* loaded from: classes8.dex */
public final class kg0 extends uln {

    /* renamed from: a  reason: collision with root package name */
    public final bg0 f6292a;

    public kg0(int i) {
        this(-1, "", new bg0("", i, 12));
    }

    public final kg0 b() {
        int position = getPosition();
        String modelType = getModelType();
        bg0 bg0 = this.f6292a;
        return new kg0(position, modelType, new bg0(bg0.f2347a, bg0.b, bg0.c, bg0.d));
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kg0(int i, String str, bg0 bg0) {
        super(String.valueOf(bg0.f2347a), i, str);
        Intrinsics.checkNotNullParameter(str, "modelType");
        Intrinsics.checkNotNullParameter(bg0, "groupInfo");
        this.f6292a = bg0;
    }
}
