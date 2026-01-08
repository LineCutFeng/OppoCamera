package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.gstartup.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GStartup.kt */
/* loaded from: classes9.dex */
public final class ki8 extends Lambda implements Function0<Unit> {
    public static final ki8 INSTANCE = new ki8();

    public ki8() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        synchronized (a.d) {
            while (!a.f) {
                try {
                    a.d.wait();
                } catch (InterruptedException e) {
                    kg8.P("GStartup", e, null, 4);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }
}
