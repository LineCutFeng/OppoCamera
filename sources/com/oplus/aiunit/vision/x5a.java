package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.sig;
import com.oplus.gallery.photo_page.ui.section.castingsection.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: ICastService.kt */
/* loaded from: classes9.dex */
public interface x5a extends AutoCloseable {

    /* compiled from: ICastService.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public static /* synthetic */ void a(x5a x5a, boolean z, boolean z2, int i) {
            if ((i & 2) != 0) {
                z2 = false;
            }
            x5a.C3(null, z, z2);
        }
    }

    void C3(Function0 function0, boolean z, boolean z2);

    void C6(r5a r5a, Function3<? super Integer, ? super r5a, ? super String, Unit> function3);

    boolean L5();

    void M(sig.g gVar);

    void U5(b bVar, boolean z);

    void Z0(sig.e eVar);

    void j0();

    boolean k8(t5a t5a);

    void l5(z5a z5a);

    void m1();

    boolean m5(String str);

    boolean p(int i);

    void q(t5a t5a);

    void q6(sig.f fVar);

    void stopSearch();

    void v3(z5a z5a);

    void w3(sig.f fVar);

    boolean w5();
}
