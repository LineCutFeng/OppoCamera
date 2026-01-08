package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;

/* compiled from: SessionSceneDataRepository.java */
/* loaded from: classes.dex */
public final class s0k implements uw0 {

    /* renamed from: a  reason: collision with root package name */
    public final Object f9714a;

    public s0k() {
        this.f9714a = new ki2(1);
    }

    @Override // com.oplus.aiunit.vision.uw0
    public final pq1 a() {
        Object obj = this.f9714a;
        if (((efb) ((List) obj).get(0)).c()) {
            return new ehh((List) obj);
        }
        return new oue((List) obj);
    }

    @Override // com.oplus.aiunit.vision.uw0
    public final List b() {
        return (List) this.f9714a;
    }

    public final void c(String str, ffj ffj) {
        ((ki2) this.f9714a).a(str, ffj);
    }

    public final ffj d(String str, String str2) {
        return ((ki2) this.f9714a).b(str, str2);
    }

    @Override // com.oplus.aiunit.vision.uw0
    public final boolean isStatic() {
        Object obj = this.f9714a;
        if (((List) obj).size() != 1 || !((efb) ((List) obj).get(0)).c()) {
            return false;
        }
        return true;
    }

    public s0k(ArrayList arrayList) {
        this.f9714a = arrayList;
    }
}
