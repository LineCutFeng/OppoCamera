package com.oplus.aiunit.vision;

import kotlin.UInt;

/* compiled from: AbsScrollerAnimControl.kt */
/* loaded from: classes10.dex */
public final class ux0 {

    /* renamed from: a  reason: collision with root package name */
    public int f11010a;

    public final int a() {
        switch (UInt.m194constructorimpl(this.f11010a & 7)) {
            case 0:
                return 0;
            case 1:
            case 5:
                return 1;
            case 2:
            case 3:
            case 6:
            case 7:
                return 2;
            case 4:
                return 3;
            default:
                throw new IllegalMonitorStateException("Animation state bits is overflow, check your state flow mask");
        }
    }
}
