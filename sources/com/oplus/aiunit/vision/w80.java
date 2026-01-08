package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.photoeditor.editingvvm.repair.c;

/* compiled from: AiRepairEditor.java */
/* loaded from: classes10.dex */
public final class w80 implements x41<Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ zae f11596a;
    public final /* synthetic */ c b;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public w80(c cVar, zae zae) {
        this.b = cVar;
        this.f11596a = zae;
    }

    @Override // com.oplus.aiunit.vision.x41
    public final void onFailed(int i, String str) {
        c cVar = this.b;
        cVar.b();
        if (i == 399) {
            kg8.n("AiRepairEditor", "onSuccess, requestRepair, Key expired!");
            i = c.a(cVar, i, str);
        } else {
            kg8.n("AiRepairEditor", "onFailed, requestRepair, code=" + i + ", msg=" + str);
        }
        this.f11596a.onFail(i, str);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.x41
    public final void onSuccess(Bitmap bitmap) {
        this.b.b();
        System.currentTimeMillis();
        this.f11596a.onFinish(bitmap);
    }
}
