package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.repair.c;

/* compiled from: AiRepairEditor.java */
/* loaded from: classes10.dex */
public final class x80 implements bae {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Long[] f12005a;
    public final /* synthetic */ c b;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public x80(c cVar, Long[] lArr) {
        this.b = cVar;
        this.f12005a = lArr;
    }

    @Override // com.oplus.aiunit.vision.fae
    public final void a(long j, long j2) {
        Long valueOf = Long.valueOf(j);
        Long[] lArr = this.f12005a;
        lArr[0] = valueOf;
        lArr[1] = Long.valueOf(j2);
    }

    @Override // com.oplus.aiunit.vision.bae
    public final void c(boolean z) {
        if (z) {
            kg8.e("AiRepairEditor", "downloadProgress, requestRepair done!", null);
        }
    }

    @Override // com.oplus.aiunit.vision.bae
    public final void d(boolean z) {
        if (z) {
            System.currentTimeMillis();
            this.b.getClass();
            kg8.e("AiRepairEditor", "uploadProgress, requestRepair done!", null);
        }
    }

    @Override // com.oplus.aiunit.vision.abe
    public final void onError(int i, String str) {
        kg8.d("AiRepairEditor", "onError, requestRepair, errorCode=" + i + ",msg=" + str);
    }

    @Override // com.oplus.aiunit.vision.abe
    public final void onSuccess() {
        kg8.d("AiRepairEditor", "onSuccess, requestRepair");
    }
}
