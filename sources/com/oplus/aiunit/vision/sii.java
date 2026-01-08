package com.oplus.aiunit.vision;

import android.os.Message;
import com.oplus.gallery.phoneclonepage.br.iosgallery.RecoveryIOSGalleryDataHelper;

/* compiled from: RecoveryIOSGalleryDataHelper.kt */
/* loaded from: classes9.dex */
public final class sii implements sae {
    @Override // com.oplus.aiunit.vision.sae
    public final void a() {
        RecoveryIOSGalleryDataHelper.f14308a.getClass();
        qii qii = RecoveryIOSGalleryDataHelper.b;
        if (qii != null) {
            qii.removeMessages(1);
        }
        Message obtain = Message.obtain();
        obtain.what = 1;
        obtain.obj = "onMediaSyncEnd";
        qii qii2 = RecoveryIOSGalleryDataHelper.b;
        if (qii2 != null) {
            qii2.sendMessageDelayed(obtain, 5000);
        }
    }

    @Override // com.oplus.aiunit.vision.sae
    public final void b() {
    }
}
