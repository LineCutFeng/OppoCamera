package com.oplus.aiunit.vision;

import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.progressbar.COUIHorizontalProgressBar;
import com.support.dialog.R$id;

/* compiled from: ProgressDialog.kt */
/* loaded from: classes11.dex */
public final class i6i extends tm1<i6i> {
    public int e;
    public COUIHorizontalProgressBar f;

    /* compiled from: ProgressDialog.kt */
    /* loaded from: classes11.dex */
    public static final class a extends pn1<i6i> {
        public final int e = 100;

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public a(android.content.Context r3) {
            /*
                r2 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                int r1 = com.support.dialog.R$style.COUIAlertDialog_Progress_Cancelable
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                r0 = 0
                r2.<init>(r1, r3, r0)
                r3 = 100
                r2.e = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.i6i.a.<init>(android.content.Context):void");
        }

        /* Return type fixed from 'com.oplus.aiunit.vision.tm1' to match base method */
        @Override // com.oplus.aiunit.vision.pn1
        public final i6i a() {
            return new i6i(this, this.e);
        }
    }

    public i6i(a aVar, int i) {
        super(aVar);
        this.e = i;
    }

    /* renamed from: l */
    public final void k() {
        boolean z;
        COUIHorizontalProgressBar cOUIHorizontalProgressBar;
        super.k();
        int i = this.e;
        this.e = i;
        if (this.f == null) {
            AlertDialog alertDialog = this.b;
            if (alertDialog != null) {
                cOUIHorizontalProgressBar = (COUIHorizontalProgressBar) alertDialog.findViewById(R$id.progress);
            } else {
                cOUIHorizontalProgressBar = null;
            }
            this.f = cOUIHorizontalProgressBar;
        }
        COUIHorizontalProgressBar cOUIHorizontalProgressBar2 = this.f;
        if (cOUIHorizontalProgressBar2 != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            kg8.e("ProgressDialog", "setMaxProgress: progressBar uninit", null);
        } else if (cOUIHorizontalProgressBar2 != null) {
            cOUIHorizontalProgressBar2.setMax(i);
        }
    }
}
