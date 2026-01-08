package com.oplus.aiunit.vision;

import android.util.Size;
import com.oplus.gallery.business_lib.aiunitdownload.RefuseNextAction;

/* compiled from: EditorPreviewState.java */
/* loaded from: classes10.dex */
public final class ko6 implements rb7 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Size f6401a;
    public final /* synthetic */ no6 b;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public ko6(no6 no6, Size size) {
        this.b = no6;
        this.f6401a = size;
    }

    @Override // com.oplus.aiunit.vision.rb7
    public final void a(RefuseNextAction refuseNextAction) {
        kg8.d("EditorPreviewState", "onEliminatePenClick [onRefused]");
    }

    @Override // com.oplus.aiunit.vision.rb7
    public final void b() {
        kg8.d("EditorPreviewState", "onEliminatePenClick [onEnter]");
        no6 no6 = this.b;
        no6.l(new ug6(no6.d, no6.f, no6.c));
    }

    @Override // com.oplus.aiunit.vision.rb7
    public final void c() {
        kg8.d("EditorPreviewState", "onEliminatePenClick [onRetryLoadSo]");
        no6 no6 = this.b;
        no6.x.a(this.f6401a, no6.b.O.t(), this);
    }
}
