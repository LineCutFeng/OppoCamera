package com.coloros.encryption;

import android.os.IBinder;
import com.coloros.encryption.EncyptionInterface;
import com.coloros.encryption.IEncryptProgressListener;
import com.oplus.aiunit.vision.gv1;
import com.oplus.aiunit.vision.hv1;
import com.oplus.aiunit.vision.iv1;
import com.oplus.aiunit.vision.qka;
import com.oplus.aiunit.vision.rka;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ColorSafeBox.kt */
/* loaded from: classes5.dex */
public final class a extends gv1<EncyptionInterface> {
    @Override // com.oplus.aiunit.vision.pka
    public final void d() {
        EncyptionInterface encyptionInterface = (EncyptionInterface) this.f4762a;
        if (encyptionInterface != null) {
            encyptionInterface.setStopEncryption(true);
        }
    }

    @Override // com.oplus.aiunit.vision.pka
    public final boolean isConfigurationComplete() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.gv1
    public final qka j(String str, long j, String str2, String str3) {
        EncyptionInterface encyptionInterface = (EncyptionInterface) this.f4762a;
        if (encyptionInterface != null) {
            return encyptionInterface.getSafeFile(str, j, 0, str2, str3);
        }
        return null;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gv1
    public final EncyptionInterface k(IBinder iBinder) {
        Intrinsics.checkNotNullParameter(iBinder, "binder");
        return EncyptionInterface.Stub.asInterface(iBinder);
    }

    @Override // com.oplus.aiunit.vision.gv1
    public final int m(List list, hv1 hv1) {
        Intrinsics.checkNotNullParameter(list, "albumInfoList");
        return 0;
    }

    @Override // com.oplus.aiunit.vision.gv1
    public final int n(List list, int[] iArr, iv1 iv1) {
        Intrinsics.checkNotNullParameter(list, "sources");
        Intrinsics.checkNotNullParameter(iArr, "imageTypes");
        EncyptionInterface encyptionInterface = (EncyptionInterface) this.f4762a;
        if (encyptionInterface == null) {
            return 0;
        }
        encyptionInterface.setStopEncryption(false);
        return encyptionInterface.encryptionTasks(list, iArr, false, new IEncryptProgressListener.Stub() { // from class: com.coloros.encryption.ColorSafeBox$startMoveToSafeBox$1$1
            @Override // com.coloros.encryption.IEncryptProgressListener
            public void onFinished(int i, int i2) {
                rka rka = rka.this;
                if (rka != null) {
                    rka.onFinished(i, i2);
                }
            }

            @Override // com.coloros.encryption.IEncryptProgressListener
            public void onProgress(int i) {
                rka rka = rka.this;
                if (rka != null) {
                    rka.onProgress(i);
                }
            }

            @Override // com.coloros.encryption.IEncryptProgressListener
            public void onStarted() {
                rka rka = rka.this;
                if (rka != null) {
                    rka.onStarted();
                }
            }
        });
    }
}
