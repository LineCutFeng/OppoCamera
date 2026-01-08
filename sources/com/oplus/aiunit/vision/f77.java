package com.oplus.aiunit.vision;

import android.view.KeyEvent;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ISwitchAnimation.kt */
/* loaded from: classes8.dex */
public final class f77 implements qna, pca, t1a {

    /* renamed from: a  reason: collision with root package name */
    public static final f77 f4019a = new f77();
    public static boolean b;

    @Override // com.oplus.aiunit.vision.pca
    public boolean a(y2a y2a, int i, KeyEvent keyEvent) {
        Integer num;
        boolean z;
        w5j w5j = (w5j) y2a;
        Intrinsics.checkNotNullParameter(w5j, "alert");
        StringBuilder sb = new StringBuilder("[onKey]: 4==keyCode->");
        sb.append(i);
        sb.append(",1==");
        if (keyEvent != null) {
            num = Integer.valueOf(keyEvent.getAction());
        } else {
            num = null;
        }
        sb.append(num);
        sb.append(",alertType->");
        d3c.a(sb, w5j.c, "AiFilterDialogHelper", null);
        if (i != 4) {
            return false;
        }
        if (keyEvent == null || keyEvent.getAction() != 1) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.qna
    public void b(int i, int i2, bhh bhh) {
        Intrinsics.checkNotNullParameter(bhh, "pivot");
    }

    @Override // com.oplus.aiunit.vision.qna
    public boolean c() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.qna
    public void d(int i, int i2, bhh bhh) {
        Intrinsics.checkNotNullParameter(bhh, "pivot");
    }

    @Override // com.oplus.aiunit.vision.t1a
    public void g(boolean z) {
        b = z;
    }

    @Override // com.oplus.aiunit.vision.t1a
    public boolean isDownloading() {
        return b;
    }

    @Override // com.oplus.aiunit.vision.qna
    public void setProgress(float f) {
    }
}
