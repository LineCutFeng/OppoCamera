package com.oplus.aiunit.vision;

import android.graphics.Rect;
import com.oplus.aiunit.vision.fx8;
import com.oplus.aiunit.vision.v8c;

/* compiled from: MapWrapper.kt */
/* loaded from: classes9.dex */
public final class l9c implements v8c.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m9c f6669a;

    public l9c(m9c m9c) {
        this.f6669a = m9c;
    }

    @Override // com.oplus.aiunit.vision.v8c.a
    public final void a(Rect rect) {
        kg8.b("MapWrapper", 3, "mapChangeListener onChange " + rect + " , this: " + this);
        fx8 fx8 = this.f6669a.c;
        if (fx8 != null && rect != null) {
            fx8.h.set(rect);
            fx8.e(rect);
            fx8.d dVar = fx8.f;
            if (dVar != null) {
                synchronized (dVar) {
                    dVar.c = true;
                    dVar.notifyAll();
                }
            }
        }
    }
}
