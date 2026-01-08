package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ps5;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class qs5 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9143a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qs5(Object obj, int i) {
        this.f9143a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f9143a) {
            case 0:
                ps5.d dVar = (ps5.d) this.b;
                ps5.b bVar = dVar.f8668a;
                synchronized (ps5.this.b) {
                    bVar.b.remove(dVar);
                    if (bVar.b.isEmpty()) {
                        bVar.c.cancel(false);
                        ps5.this.b.remove(bVar.f8666a);
                    }
                }
                synchronized (dVar) {
                    dVar.b = true;
                    dVar.notifyAll();
                }
                return null;
            default:
                return "insertOrUpdateScreenShotLabel,  Update count: " + ((oz1[]) this.b).length;
        }
    }
}
