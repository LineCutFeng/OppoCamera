package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.na1;
import com.oplus.aiunit.vision.zd6;

/* compiled from: EnhanceTextEffectSheet.java */
/* loaded from: classes10.dex */
public final class m97 implements na1.c<Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ zd6.b f7088a;
    public final /* synthetic */ k97 b;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public m97(k97 k97, zd6.b bVar) {
        this.b = k97;
        this.f7088a = bVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.na1.c
    public final void a(Bitmap bitmap) {
        boolean z;
        Bitmap bitmap2 = bitmap;
        k97 k97 = this.b;
        if (bitmap2 != null) {
            vn6 vn6 = k97.c;
            if (vn6.g.e(bitmap2, vn6.b.d)) {
                z = true;
                k97.q(this.f7088a, z);
            }
        } else {
            kg8.K("EnhanceTextEffectSheet", "summitSaveTask, bitmap is null!", null);
        }
        z = false;
        k97.q(this.f7088a, z);
    }
}
