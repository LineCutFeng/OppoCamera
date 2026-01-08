package com.oplus.encryption;

import android.os.IBinder;
import com.oplus.aiunit.vision.gv1;
import com.oplus.aiunit.vision.hv1;
import com.oplus.aiunit.vision.iv1;
import com.oplus.aiunit.vision.qka;
import com.oplus.aiunit.vision.rka;
import com.oplus.encryption.EncyptionInterface;
import com.oplus.encryption.IEncryptProgressListener;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OplusSafeBox.kt */
/* loaded from: classes5.dex */
public final class a extends gv1<EncyptionInterface> {
    @Override // com.oplus.aiunit.vision.gv1, com.oplus.aiunit.vision.pka
    public final boolean b(int i, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "srcFileUri");
        Intrinsics.checkNotNullParameter(str2, "editPath");
        EncyptionInterface encyptionInterface = (EncyptionInterface) this.f4762a;
        if (encyptionInterface == null || encyptionInterface.saveEditPhoto(str, str2, i) != 0) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.pka
    public final void d() {
        EncyptionInterface encyptionInterface = (EncyptionInterface) this.f4762a;
        if (encyptionInterface != null) {
            encyptionInterface.setStopEncryption(true);
        }
    }

    @Override // com.oplus.aiunit.vision.pka
    public final boolean isConfigurationComplete() {
        EncyptionInterface encyptionInterface = (EncyptionInterface) this.f4762a;
        if (encyptionInterface != null) {
            return encyptionInterface.isConfigurationComplete();
        }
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
        EncyptionInterface encyptionInterface = (EncyptionInterface) this.f4762a;
        if (encyptionInterface == null) {
            return 0;
        }
        encyptionInterface.setStopEncryption(false);
        return encyptionInterface.encryptionFoldersTasks(list, false, new IEncryptProgressListener.Stub() { // from class: com.oplus.encryption.OplusSafeBox$startMoveAlbumToSafeBox$1$1
            @Override // com.oplus.encryption.IEncryptProgressListener
            public void onFinished(int i, int i2) {
                rka rka = rka.this;
                if (rka != null) {
                    rka.onFinished(i, i2);
                }
            }

            @Override // com.oplus.encryption.IEncryptProgressListener
            public void onProgress(int i) {
                rka rka = rka.this;
                if (rka != null) {
                    rka.onProgress(i);
                }
            }

            @Override // com.oplus.encryption.IEncryptProgressListener
            public void onStarted() {
                rka rka = rka.this;
                if (rka != null) {
                    rka.onStarted();
                }
            }
        });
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
        return encyptionInterface.encryptionTasks(list, iArr, false, new IEncryptProgressListener.Stub() { // from class: com.oplus.encryption.OplusSafeBox$startMoveToSafeBox$1$1
            @Override // com.oplus.encryption.IEncryptProgressListener
            public void onFinished(int i, int i2) {
                rka rka = rka.this;
                if (rka != null) {
                    rka.onFinished(i, i2);
                }
            }

            @Override // com.oplus.encryption.IEncryptProgressListener
            public void onProgress(int i) {
                rka rka = rka.this;
                if (rka != null) {
                    rka.onProgress(i);
                }
            }

            @Override // com.oplus.encryption.IEncryptProgressListener
            public void onStarted() {
                rka rka = rka.this;
                if (rka != null) {
                    rka.onStarted();
                }
            }
        });
    }

    @Override // com.oplus.aiunit.vision.gv1, com.oplus.aiunit.vision.pka
    public final boolean restoreEditPhoto(String str) {
        Intrinsics.checkNotNullParameter(str, "srcFileUri");
        EncyptionInterface encyptionInterface = (EncyptionInterface) this.f4762a;
        if (encyptionInterface == null || encyptionInterface.restoreEditPhoto(str) != 0) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.gv1, com.oplus.aiunit.vision.pka
    public final boolean saveEditVideo(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "srcFileUri");
        Intrinsics.checkNotNullParameter(str2, "editPath");
        EncyptionInterface encyptionInterface = (EncyptionInterface) this.f4762a;
        if (encyptionInterface == null || encyptionInterface.saveEditVideo(str, str2) != 0) {
            return false;
        }
        return true;
    }
}
