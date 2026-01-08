package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.memories.resource.manager.b;

/* compiled from: ThemeSourceManager.java */
/* loaded from: classes11.dex */
public final class j0m implements dt5 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5712a;
    public final /* synthetic */ b b;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public j0m(b bVar, int i) {
        this.b = bVar;
        this.f5712a = i;
    }

    @Override // com.oplus.aiunit.vision.dt5
    public final void a(int i, String str) {
        kg8.d("Memories.ThemeSourceManager", "downloadTheme onFinish " + str);
        if (i == 0) {
            i = 33;
        }
        this.b.m(2, i, this.f5712a, false);
    }

    @Override // com.oplus.aiunit.vision.dt5
    public final void onError(int i) {
        hx2.b("downloadZip onError errCode = ", i, "Memories.ThemeSourceManager");
        this.b.m(4, i, this.f5712a, false);
    }

    @Override // com.oplus.aiunit.vision.dt5
    public final void onProgress(int i) {
        this.b.n(this.f5712a, i);
    }
}
