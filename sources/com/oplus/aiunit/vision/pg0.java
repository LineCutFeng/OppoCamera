package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShortcutViewData.kt */
/* loaded from: classes8.dex */
public class pg0 extends uln {

    /* renamed from: a  reason: collision with root package name */
    public final int f8489a;

    public pg0(int i, int i2, int i3) {
        super(String.valueOf(i), i2, "");
        this.f8489a = i3;
    }

    @Override // com.oplus.aiunit.vision.uln
    public boolean needUpdateUI(uln uln) {
        if (!(uln instanceof pg0)) {
            return true;
        }
        if (this == uln) {
            return false;
        }
        pg0 pg0 = (pg0) uln;
        if (Intrinsics.areEqual(getId(), pg0.getId()) && getPosition() == pg0.getPosition() && this.f8489a == pg0.f8489a) {
            return false;
        }
        return true;
    }
}
