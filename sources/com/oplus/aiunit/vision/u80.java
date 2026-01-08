package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.r0m;

/* compiled from: AiRepairEditor.java */
/* loaded from: classes10.dex */
public final class u80 implements r0m.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Thread f10692a;

    public u80(Thread thread) {
        this.f10692a = thread;
    }

    @Override // com.oplus.aiunit.vision.r0m.a
    public final void onCancel() {
        try {
            this.f10692a.interrupt();
        } catch (Exception e) {
            kg8.o("AiRepairEditor", "onCancel", e);
        }
    }
}
