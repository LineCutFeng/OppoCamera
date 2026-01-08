package com.oplus.aiunit.vision;

import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SourceConstants.kt */
/* loaded from: classes8.dex */
public final class y1l {
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public static final fue f12362a;
    @JvmField
    public static final fue b;
    @JvmField
    public static final fue c;
    @JvmField
    public static final fue d;

    static {
        fue b2 = fue.b("/picked/album/yearMonth/any");
        Intrinsics.checkNotNullExpressionValue(b2, "fromString(...)");
        f12362a = b2;
        fue b3 = fue.b("/picked/album/day/any");
        Intrinsics.checkNotNullExpressionValue(b3, "fromString(...)");
        b = b3;
        fue b4 = fue.b("/picked/item/image");
        Intrinsics.checkNotNullExpressionValue(b4, "fromString(...)");
        c = b4;
        fue b5 = fue.b("/picked/item/video");
        Intrinsics.checkNotNullExpressionValue(b5, "fromString(...)");
        d = b5;
    }
}
