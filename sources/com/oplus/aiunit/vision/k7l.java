package com.oplus.aiunit.vision;

import android.os.Message;
import java.util.HashMap;

/* compiled from: State.java */
/* loaded from: classes9.dex */
public class k7l implements vma {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f6205a = new HashMap();

    public boolean c(Message message) {
        return false;
    }

    public boolean d(Message message) {
        return ((Boolean) this.f6205a.getOrDefault(Integer.valueOf(message.what), Boolean.FALSE)).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.vma
    public String getName() {
        String name = getClass().getName();
        return name.substring(name.lastIndexOf(36) + 1);
    }

    public void a() {
    }

    public void b() {
    }
}
