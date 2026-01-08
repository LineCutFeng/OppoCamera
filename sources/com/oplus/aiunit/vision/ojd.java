package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.heytap.accessory.nfc.sdk.ipc.data.NfcEventParcelize;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes6.dex */
public final class ojd extends Lambda implements Function0<Bundle> {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ ljd f8085a;
    final /* synthetic */ NfcEventParcelize b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ojd(ljd ljd, NfcEventParcelize nfcEventParcelize) {
        super(0);
        this.f8085a = ljd;
        this.b = nfcEventParcelize;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Bundle invoke() {
        Context context = this.f8085a.f6798a;
        Bundle bundle = new Bundle();
        NfcEventParcelize nfcEventParcelize = this.b;
        bundle.putInt("sdk_version", 1);
        bundle.putParcelable("data_parcel", nfcEventParcelize);
        Unit unit = Unit.INSTANCE;
        return hel.g(context, "unRegisterEvent", bundle);
    }
}
