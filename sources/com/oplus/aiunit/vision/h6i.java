package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import androidx.annotation.StyleRes;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.progressbar.COUIHorizontalProgressBar;
import com.support.dialog.R$id;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProgressDialog.kt */
/* loaded from: classes9.dex */
public final class h6i extends tm1<h6i> {
    public int e;
    public COUIHorizontalProgressBar f;

    public h6i(a aVar, int i) {
        super(aVar);
        this.e = i;
    }

    public final boolean l() {
        COUIHorizontalProgressBar cOUIHorizontalProgressBar;
        if (this.f == null) {
            AlertDialog alertDialog = this.b;
            if (alertDialog != null) {
                cOUIHorizontalProgressBar = (COUIHorizontalProgressBar) alertDialog.findViewById(R$id.progress);
            } else {
                cOUIHorizontalProgressBar = null;
            }
            this.f = cOUIHorizontalProgressBar;
        }
        if (this.f != null) {
            return true;
        }
        return false;
    }

    public final int m() {
        COUIHorizontalProgressBar cOUIHorizontalProgressBar = this.f;
        if (cOUIHorizontalProgressBar != null) {
            return cOUIHorizontalProgressBar.getProgress();
        }
        return 0;
    }

    public final void n(int i) {
        this.e = i;
        if (l()) {
            COUIHorizontalProgressBar cOUIHorizontalProgressBar = this.f;
            if (cOUIHorizontalProgressBar != null) {
                cOUIHorizontalProgressBar.setMax(i);
                return;
            }
            return;
        }
        kg8.e("ProgressDialog", "setMaxProgress: progressBar uninit", null);
    }

    public final void o(int i) {
        if (l()) {
            COUIHorizontalProgressBar cOUIHorizontalProgressBar = this.f;
            if (cOUIHorizontalProgressBar != null) {
                cOUIHorizontalProgressBar.setProgress(i);
                return;
            }
            return;
        }
        kg8.e("ProgressDialog", "setProgress: progressBar uninit", null);
    }

    /* renamed from: p */
    public final void k() {
        super.k();
        n(this.e);
    }

    /* compiled from: ProgressDialog.kt */
    /* loaded from: classes9.dex */
    public static final class a extends pn1<h6i> {
        public int e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(@StyleRes int i, Context context, @StyleRes Integer num) {
            super(i, context, num);
            Intrinsics.checkNotNullParameter(context, "context");
            this.e = 100;
        }

        /* renamed from: k */
        public final h6i a() {
            return new h6i(this, this.e);
        }

        public final void l(String str, DialogInterface.OnClickListener onClickListener) {
            this.f8573a.setPositiveButton((CharSequence) str, onClickListener);
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public a(android.content.Context r2, boolean r3) {
            /*
                r1 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                if (r3 == 0) goto L_0x000a
                int r3 = com.support.dialog.R$style.COUIAlertDialog_Progress_Cancelable
                goto L_0x000c
            L_0x000a:
                int r3 = com.support.dialog.R$style.COUIAlertDialog_Progress
            L_0x000c:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                r0 = 0
                r1.<init>(r3, r2, r0)
                r2 = 100
                r1.e = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.h6i.a.<init>(android.content.Context, boolean):void");
        }
    }
}
