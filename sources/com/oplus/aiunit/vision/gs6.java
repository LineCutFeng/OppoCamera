package com.oplus.aiunit.vision;

import android.util.Size;
import com.oplus.gallery.business_lib.aiunitdownload.RefuseNextAction;

/* compiled from: EditorStateManager.java */
/* loaded from: classes10.dex */
public final class gs6 implements rb7 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v07 f4724a;
    public final /* synthetic */ Size b;
    public final /* synthetic */ cy8 c;
    public final /* synthetic */ hs6 d;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public gs6(hs6 hs6, v07 v07, Size size, cy8 cy8) {
        this.d = hs6;
        this.f4724a = v07;
        this.b = size;
        this.c = cy8;
    }

    @Override // com.oplus.aiunit.vision.rb7
    public final void a(RefuseNextAction refuseNextAction) {
        kg8.d("EditorStateManager", "onEliminatePenClick [onRefused]");
    }

    @Override // com.oplus.aiunit.vision.rb7
    public final void b() {
        kg8.d("EditorStateManager", "onEliminatePenClick [onEnter]");
        hs6 hs6 = this.d;
        hs6.d(new ug6(hs6.c, hs6.d, hs6.e));
    }

    @Override // com.oplus.aiunit.vision.rb7
    public final void c() {
        kg8.d("EditorStateManager", "onEliminatePenClick [onRetryLoadSo]");
        this.f4724a.a(this.b, this.c.t(), this);
    }
}
