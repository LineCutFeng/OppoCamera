package com.oplus.aiunit.vision;

import java.util.LinkedList;

/* compiled from: ActivityStateKeeper.java */
/* loaded from: classes10.dex */
public final class bu {
    public static bu d;

    /* renamed from: a  reason: collision with root package name */
    public final LinkedList f2519a = new LinkedList();
    public final LinkedList b = new LinkedList();
    public final LinkedList c = new LinkedList();

    public static synchronized bu a() {
        bu buVar;
        synchronized (bu.class) {
            if (d == null) {
                d = new bu();
            }
            buVar = d;
        }
        return buVar;
    }

    public final synchronized void b(au auVar) {
        if (auVar != null) {
            kg8.A("ActivityStateKeeper", "[registerActivityStateState] Register state (" + auVar.getClass().getSimpleName() + "#" + auVar.hashCode() + ") to state keeper");
            if (!this.f2519a.contains(auVar)) {
                this.f2519a.add(auVar);
            }
            kg8.A("ActivityStateKeeper", "[registerActivityStateState] Registered state size: " + this.f2519a.size());
        }
    }
}
