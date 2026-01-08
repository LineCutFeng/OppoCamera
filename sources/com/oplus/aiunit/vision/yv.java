package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.adjustment.AdjustmentSection;
import com.oplus.support.dmp.aiask.widget.COUIAnimateTextView;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class yv implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12727a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yv(int i, int i2, Object obj) {
        this.f12727a = i2;
        this.c = obj;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f12727a;
        int i2 = this.b;
        Object obj = this.c;
        switch (i) {
            case 0:
                AdjustmentSection.a.invoke$lambda$1$lambda$0((AdjustmentSection) obj, i2);
                return;
            default:
                COUIAnimateTextView cOUIAnimateTextView = (COUIAnimateTextView) obj;
                cOUIAnimateTextView.p = i2;
                CharSequence charSequence = cOUIAnimateTextView.d;
                if (charSequence != null && i2 == charSequence.length() - 1) {
                    cOUIAnimateTextView.f16050a.cancel();
                    return;
                }
                return;
        }
    }
}
