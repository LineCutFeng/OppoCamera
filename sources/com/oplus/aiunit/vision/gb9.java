package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pel;
import java.nio.ByteOrder;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GroupPhotoFileOperator.kt */
/* loaded from: classes9.dex */
public final class gb9 extends pel {

    /* renamed from: a  reason: collision with root package name */
    public final pel.c f4506a = new pel.c();
    public final pel.b b = new pel.b();
    public final pel.j c = new pel.j(92);

    @Override // com.oplus.aiunit.vision.pel
    public final ByteOrder byteOrder() {
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        Intrinsics.checkNotNullExpressionValue(byteOrder, "LITTLE_ENDIAN");
        return byteOrder;
    }
}
