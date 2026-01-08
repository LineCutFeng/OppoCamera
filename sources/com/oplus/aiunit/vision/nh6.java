package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.oplus.gallery.photoeditor.R$string;

/* compiled from: EditorEnhanceTextState.java */
/* loaded from: classes10.dex */
public final class nh6 implements yil {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ oh6 f7599a;

    public nh6(oh6 oh6) {
        this.f7599a = oh6;
    }

    @Override // com.oplus.aiunit.vision.yil
    public final void a(@NonNull o90 o90) {
        this.f7599a.f.post(new yn2(1, this, o90));
    }

    @Override // com.oplus.aiunit.vision.yil
    public final void onError(int i) {
        this.f7599a.f.post(new Runnable(i) { // from class: com.oplus.aiunit.vision.mh6
            public final /* synthetic */ int b;

            {
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                oh6 oh6 = nh6.this.f7599a;
                oh6.z = false;
                gf2.a(new StringBuilder("clickOcr, ocrImage onError code = "), this.b, "EditorEnhanceTextState", null);
                oh6.w.removeMessages(1);
                mtb mtb = oh6.x;
                if (mtb != null) {
                    mtb.b();
                }
                kim.g(R$string.picture3d_enhance_text_detect_fail);
            }
        });
    }
}
