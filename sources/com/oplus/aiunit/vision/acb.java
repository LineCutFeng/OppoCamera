package com.oplus.aiunit.vision;

import com.oplus.aiunit.core.protocol.common.ErrorCode;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class acb {

    /* renamed from: a  reason: collision with root package name */
    public ErrorCode f1864a;
    public String b;
    public Object c;

    public /* synthetic */ acb() {
        this(ErrorCode.kErrorNone, null, null);
    }

    public acb(ErrorCode errorCode, String str, Object obj) {
        Intrinsics.checkNotNullParameter(errorCode, "code");
        this.f1864a = errorCode;
        this.b = str;
        this.c = obj;
    }
}
