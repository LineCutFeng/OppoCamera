package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.heytap.accessory.nfc.sdk.NfcScenes;
import com.heytap.accessory.nfc.sdk.ipc.NfcEventIpcCallback;
import com.heytap.accessory.nfc.sdk.ipc.data.NfcEventParcelize;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes6.dex */
public final class njd extends Lambda implements Function0<Bundle> {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ ljd f7619a;
    final /* synthetic */ NfcEventParcelize b;
    final /* synthetic */ NfcScenes c;
    final /* synthetic */ Function1<Bundle, Boolean> d;

    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function1<Bundle, Boolean> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function1<Bundle, Boolean> f7620a;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super android.os.Bundle, java.lang.Boolean> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function1<? super Bundle, Boolean> function1) {
            super(1);
            this.f7620a = function1;
        }

        public final Boolean invoke(Bundle bundle) {
            return this.f7620a.invoke(bundle);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super android.os.Bundle, java.lang.Boolean> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public njd(ljd ljd, NfcEventParcelize nfcEventParcelize, NfcScenes nfcScenes, Function1<? super Bundle, Boolean> function1) {
        super(0);
        this.f7619a = ljd;
        this.b = nfcEventParcelize;
        this.c = nfcScenes;
        this.d = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Bundle invoke() {
        Context context = this.f7619a.f6798a;
        Bundle bundle = new Bundle();
        NfcEventParcelize nfcEventParcelize = this.b;
        NfcScenes nfcScenes = this.c;
        Function1<Bundle, Boolean> function1 = this.d;
        bundle.putInt("sdk_version", 1);
        bundle.putParcelable("data_parcel", nfcEventParcelize);
        bundle.putInt("key_scenes", nfcScenes.getValue());
        bundle.putBinder("call_process_binder", new NfcEventIpcCallback("registerEvent", new a(function1)).asBinder());
        Unit unit = Unit.INSTANCE;
        return hel.g(context, "registerEvent", bundle);
    }
}
