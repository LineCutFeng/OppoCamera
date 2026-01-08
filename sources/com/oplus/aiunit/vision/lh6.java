package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.oplus.gallery.photoeditor.R$string;

/* compiled from: EditorEnhanceTextState.java */
/* loaded from: classes10.dex */
public final class lh6 extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ oh6 f6769a;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lh6(oh6 oh6, Looper looper) {
        super(looper);
        this.f6769a = oh6;
    }

    @Override // android.os.Handler
    public final void handleMessage(@NonNull Message message) {
        if (message.what == 1) {
            mtb mtb = this.f6769a.x;
            if (mtb != null) {
                mtb.b();
            }
            kg8.o("EditorEnhanceTextState", "ocr, MSG_NETWORK_TIMEOUT NETWORK_WAITING_TIME = 10000", null);
            kim.g(R$string.picture3d_enhance_text_detect_fail);
        }
    }
}
