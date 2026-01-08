package com.oplus.aiunit.vision;

import java.lang.reflect.Array;

/* compiled from: ParameterHandler.java */
/* loaded from: classes3.dex */
public final class gse extends hse<Object> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ hse f4726a;

    public gse(hse hse) {
        this.f4726a = hse;
    }

    @Override // com.oplus.aiunit.vision.hse
    public final void a(rui rui, Object obj) {
        if (obj != null) {
            int length = Array.getLength(obj);
            for (int i = 0; i < length; i++) {
                this.f4726a.a(rui, Array.get(obj, i));
            }
        }
    }
}
