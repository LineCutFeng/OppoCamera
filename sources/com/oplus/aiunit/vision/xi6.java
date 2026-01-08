package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.R$string;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class xi6 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ni6 f12130a;
    public final /* synthetic */ int b;

    public /* synthetic */ xi6(ni6 ni6, int i) {
        this.f12130a = ni6;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ni6 ni6 = this.f12130a;
        Intrinsics.checkNotNullParameter(ni6, "this$0");
        if (ni6.Y() != null) {
            int i = this.b;
            if (i == -3) {
                kim.g(R$string.common_saving_failure);
            } else if (i == -2) {
                kim.g(R$string.common_collage_low_memory_to_save);
            } else if (i == -1) {
                kim.g(R$string.common_saving_failure);
            }
        }
    }
}
