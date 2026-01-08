package com.oplus.aiunit.vision;

import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SourceConstants.kt */
/* loaded from: classes8.dex */
public final class d2l {
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public static final fue f3098a;
    @JvmField
    public static final fue b;
    @JvmField
    public static final fue c;

    static {
        fue b2 = fue.b("/uri/album/all/any");
        Intrinsics.checkNotNullExpressionValue(b2, "fromString(...)");
        f3098a = b2;
        fue b3 = fue.b("/uri/item/image");
        Intrinsics.checkNotNullExpressionValue(b3, "fromString(...)");
        b = b3;
        fue b4 = fue.b("/uri/item/video");
        Intrinsics.checkNotNullExpressionValue(b4, "fromString(...)");
        c = b4;
    }
}
