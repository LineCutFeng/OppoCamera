package com.oplus.aiunit.vision;

import java.util.LinkedHashMap;

/* compiled from: StateBoard.kt */
/* loaded from: classes10.dex */
public final class ved<State> {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap f11209a = new LinkedHashMap();

    public final boolean a(Object obj) {
        Boolean bool = (Boolean) this.f11209a.get(obj);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void b(State state, boolean z) {
        this.f11209a.put(state, Boolean.valueOf(z));
    }
}
