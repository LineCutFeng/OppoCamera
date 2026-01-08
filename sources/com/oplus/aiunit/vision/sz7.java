package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pel;
import java.nio.ByteOrder;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FilterFileOperator.kt */
/* loaded from: classes10.dex */
public final class sz7 extends pel {

    /* renamed from: a  reason: collision with root package name */
    public final pel.c f10152a = new pel.c();
    public final pel.g b = new pel.g();
    public final pel.g c = new pel.g();
    public final pel.g d = new pel.g();
    public final pel.g e = new pel.g();
    public final pel.g f = new pel.g();
    public final pel.g g = new pel.g();
    public final pel.j h = new pel.j(100);
    public final pel.c i = new pel.c();
    public final pel.c j = new pel.c();
    public final pel.c k = new pel.c();

    @Override // com.oplus.aiunit.vision.pel
    public final ByteOrder byteOrder() {
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        Intrinsics.checkNotNullExpressionValue(byteOrder, "LITTLE_ENDIAN");
        return byteOrder;
    }
}
