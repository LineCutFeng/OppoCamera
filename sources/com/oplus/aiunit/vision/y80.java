package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.repair.c;

/* compiled from: AiRepairEditor.java */
/* loaded from: classes10.dex */
public final class y80 implements bae {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Long[] f12447a;
    public final /* synthetic */ c b;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public y80(c cVar, Long[] lArr) {
        this.b = cVar;
        this.f12447a = lArr;
    }

    @Override // com.oplus.aiunit.vision.fae
    public final void a(long j, long j2) {
        Long valueOf = Long.valueOf(j);
        Long[] lArr = this.f12447a;
        lArr[0] = valueOf;
        lArr[1] = Long.valueOf(j2);
    }

    @Override // com.oplus.aiunit.vision.bae
    public final void d(boolean z) {
        System.currentTimeMillis();
        this.b.getClass();
    }

    @Override // com.oplus.aiunit.vision.abe
    public final void onSuccess() {
    }

    @Override // com.oplus.aiunit.vision.bae
    public final void c(boolean z) {
    }

    @Override // com.oplus.aiunit.vision.abe
    public final void onError(int i, String str) {
    }
}
