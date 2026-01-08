package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveTrimView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class tqd implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10472a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tqd(int i, int i2, Object obj) {
        this.f10472a = i2;
        this.c = obj;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f10472a;
        int i2 = this.b;
        Object obj = this.c;
        switch (i) {
            case 0:
                OLiveTrimView.a((OLiveTrimView) obj, i2);
                return;
            default:
                m50 m50 = (m50) obj;
                Intrinsics.checkNotNullParameter(m50, "this$0");
                m50.getClass();
                m50.r0(i2);
                return;
        }
    }
}
