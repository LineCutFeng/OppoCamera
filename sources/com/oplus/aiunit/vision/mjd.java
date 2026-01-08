package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.heytap.accessory.nfc.sdk.ipc.data.NfcEventCallbackParcelize;
import com.heytap.accessory.nfc.sdk.logger.Logger;
import com.heytap.accessory.nfc.sdk.logger.b;
import com.oplus.aiunit.vision.ljd;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes6.dex */
public final class mjd extends Lambda implements Function1<Bundle, Boolean> {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ ljd f7205a;
    final /* synthetic */ hea b;

    /* loaded from: classes6.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f7206a;

        static {
            int[] iArr = new int[ljd.a.values().length];
            try {
                iArr[ljd.a.ON_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ljd.a.ON_REGISTERED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ljd.a.ON_TRANSMIT_READY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ljd.a.ON_NFC_CONTRACT_EVENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f7206a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mjd(ljd ljd, hea hea) {
        super(1);
        this.f7205a = ljd;
        this.b = hea;
    }

    public final Boolean invoke(Bundle bundle) {
        ljd.a aVar;
        int i;
        bundle.setClassLoader(NfcEventCallbackParcelize.class.getClassLoader());
        NfcEventCallbackParcelize nfcEventCallbackParcelize = (NfcEventCallbackParcelize) bundle.getParcelable("data_parcel");
        boolean z = true;
        if (nfcEventCallbackParcelize != null) {
            ljd ljd = this.f7205a;
            hea hea = this.b;
            ljd.a[] values = ljd.a.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    aVar = null;
                    break;
                }
                aVar = values[i2];
                if (aVar.getValue() == nfcEventCallbackParcelize.getType()) {
                    break;
                }
                i2++;
            }
            b bVar = ljd.b;
            bVar.getClass();
            bVar.a("receive event callback: " + aVar, Logger.Level.INFO);
            if (aVar == null) {
                i = -1;
            } else {
                i = a.f7206a[aVar.ordinal()];
            }
            if (i == 1) {
                hea.onError(nfcEventCallbackParcelize.getErrorCode());
            } else if (i == 2) {
                hea.k(nfcEventCallbackParcelize.getResult());
            } else if (i == 3) {
                hea.b();
                hea.j(nfcEventCallbackParcelize.getBundle());
            } else if (i != 4) {
                String str = "unknown event callback type: " + nfcEventCallbackParcelize.getType();
                b bVar2 = ljd.b;
                bVar2.getClass();
                bVar2.a(str, Logger.Level.ERROR);
            } else {
                z = hea.a(nfcEventCallbackParcelize.getBundle());
            }
        }
        return Boolean.valueOf(z);
    }
}
