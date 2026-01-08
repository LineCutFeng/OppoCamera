package com.oplus.aiunit.vision;

import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SourceConstants.kt */
/* loaded from: classes8.dex */
public final class z1l {
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public static final fue f12809a;
    @JvmField
    public static final fue b;
    @JvmField
    public static final fue c;

    static {
        fue b2 = fue.b("/recycle/album/all/any");
        Intrinsics.checkNotNullExpressionValue(b2, "fromString(...)");
        f12809a = b2;
        fue b3 = fue.b("/recycle/item/image");
        Intrinsics.checkNotNullExpressionValue(b3, "fromString(...)");
        b = b3;
        fue b4 = fue.b("/recycle/item/video");
        Intrinsics.checkNotNullExpressionValue(b4, "fromString(...)");
        c = b4;
    }
}
