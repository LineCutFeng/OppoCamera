package com.heytap.accessory.nfc.sdk.ipc;

import android.os.Bundle;
import com.heytap.accessory.nfc.sdk.INfcEventIpcCallback;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NfcEventIpcCallback extends INfcEventIpcCallback.Stub {

    /* renamed from: a  reason: collision with root package name */
    private final String f1486a;
    private final Function1<Bundle, Boolean> b;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super android.os.Bundle, java.lang.Boolean> */
    /* JADX WARN: Multi-variable type inference failed */
    public NfcEventIpcCallback(String str, Function1<? super Bundle, Boolean> function1) {
        this.f1486a = str;
        this.b = function1;
    }

    @Override // com.heytap.accessory.nfc.sdk.INfcEventIpcCallback
    public boolean callback(String str, Bundle bundle) {
        if (!Intrinsics.areEqual(str, this.f1486a)) {
            return false;
        }
        Function1<Bundle, Boolean> function1 = this.b;
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        return function1.invoke(bundle).booleanValue();
    }
}
