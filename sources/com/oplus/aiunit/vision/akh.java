package com.oplus.aiunit.vision;

import com.oplus.backup.sdk.common.utils.Constants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class akh implements kui {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ bkh f1968a;

    public /* synthetic */ akh(bkh bkh) {
        this.f1968a = bkh;
    }

    @Override // com.oplus.aiunit.vision.kui
    public final Object a(Object[] objArr) {
        bkh bkh = this.f1968a;
        Intrinsics.checkNotNullParameter(bkh, "this$0");
        Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
        Object obj = objArr[0];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
        return Float.valueOf(bkh.q(((Integer) obj).intValue()));
    }
}
