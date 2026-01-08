package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.template.editor.adapter.ImageMenuAdapter;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiIDPhotoBackgroundSheet.kt */
/* loaded from: classes10.dex */
public final class k40 implements o2a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l40 f6146a;
    public final /* synthetic */ p6f b;
    public final /* synthetic */ boolean c = true;

    public k40(l40 l40, p6f p6f) {
        this.f6146a = l40;
        this.b = p6f;
    }

    @Override // com.oplus.aiunit.vision.o2a
    public final void a(int i) {
        kg8.G(3, "AiIDPhotoBackgroundSheet", "onFailed: code = " + i);
        l40 l40 = this.f6146a;
        l40.f0().post(new Runnable(this.c) { // from class: com.oplus.aiunit.vision.j40
            public final /* synthetic */ boolean b;

            {
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                l40 l402 = l40.this;
                Intrinsics.checkNotNullParameter(l402, "this$0");
                if (!l402.w) {
                    xb6 xb6 = l402.z;
                    if (xb6 != null) {
                        xb6.E = xb6.D;
                        ImageMenuAdapter imageMenuAdapter = xb6.B;
                        if (imageMenuAdapter == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                            imageMenuAdapter = null;
                        }
                        imageMenuAdapter.L(xb6.E);
                    }
                    if (this.b && l402.t() != null) {
                        kim.g(R$string.picture3d_aiidphoto_toast_process_fail);
                    }
                    xb6 xb62 = l402.z;
                    if (xb62 != null) {
                        xb62.y0(true);
                    }
                }
            }
        });
    }

    @Override // com.oplus.aiunit.vision.o2a
    public final void b(vy4 vy4, int i) {
        Intrinsics.checkNotNullParameter(vy4, "cropRect");
        l40 l40 = this.f6146a;
        l40.f0().post(new i40(0, l40, this.b, vy4));
    }
}
