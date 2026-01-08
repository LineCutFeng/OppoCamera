package com.oplus.aiunit.vision;

import com.oplus.log.uploader.UploadManager;

/* compiled from: HLogManager.java */
/* loaded from: classes11.dex */
public final class rm9 implements UploadManager.UploaderListener {
    @Override // com.oplus.log.uploader.UploadManager.UploaderListener
    public final void onUploaderFailed(String str) {
        tmm.f10424a.a("HLog", lda.b("HLog upload Failed. reason: ", str), null, new Object[0]);
    }

    @Override // com.oplus.log.uploader.UploadManager.UploaderListener
    public final void onUploaderSuccess() {
        tmm.f10424a.a("HLog", "HLog upload Success!!!", null, new Object[0]);
    }
}
