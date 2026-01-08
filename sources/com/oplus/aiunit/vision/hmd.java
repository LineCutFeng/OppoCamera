package com.oplus.aiunit.vision;

import com.oplus.backup.sdk.common.utils.Constants;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NotifierChannelImpl.kt */
/* loaded from: classes9.dex */
public final class hmd<R> implements gmd<R> {

    /* renamed from: a  reason: collision with root package name */
    public final kui<R> f5139a;

    public hmd(kui<R> kui) {
        Intrinsics.checkNotNullParameter(kui, "replierChannel");
        this.f5139a = kui;
    }

    @Override // com.oplus.aiunit.vision.gmd
    public final R a(Object... objArr) {
        Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
        return this.f5139a.a(Arrays.copyOf(objArr, objArr.length));
    }
}
