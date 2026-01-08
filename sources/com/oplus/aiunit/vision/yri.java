package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.na1;
import com.oplus.aiunit.vision.zd6;

/* compiled from: RenderSheet.java */
/* loaded from: classes10.dex */
public final class yri implements na1.c<yyl> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ zd6.b f12683a;
    public final /* synthetic */ xri b;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public yri(xri xri, zd6.b bVar) {
        this.b = xri;
        this.f12683a = bVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.na1.c
    public final void a(yyl yyl) {
        yyl yyl2 = yyl;
        zd6.b bVar = this.f12683a;
        xri xri = this.b;
        if (yyl2 != null) {
            xri.getClass();
            if (bVar != null) {
                bVar.onPrepared();
            }
            xri.Y(yyl2, new wri(xri, bVar));
            return;
        }
        xri.q(bVar, false);
    }
}
