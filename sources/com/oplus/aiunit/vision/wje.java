package com.oplus.aiunit.vision;

import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: OrigDownloadTask.kt */
/* loaded from: classes8.dex */
public final class wje implements tj8 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ qje f11722a;

    public wje(qje qje) {
        this.f11722a = qje;
    }

    @Override // com.oplus.aiunit.vision.tj8
    public final void a(int i) {
        CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
        if (!vid.b(false)) {
            kg8.e("OrigDownloadTask", "[onStateChanged] isAllStateAvailable return false", null);
            qje.c(this.f11722a, false);
        }
    }
}
