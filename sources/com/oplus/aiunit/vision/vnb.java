package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import androidx.annotation.StyleRes;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.an1;
import com.support.dialog.R$style;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ListDialog.kt */
/* loaded from: classes9.dex */
public final class vnb extends an1<vnb> {
    public final a f;

    public vnb(a aVar) {
        super(aVar);
        this.f = aVar;
    }

    @Override // com.oplus.aiunit.vision.an1
    public final void l() {
        a aVar = this.f;
        boolean z = aVar.h;
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
        if (!z) {
            cOUIAlertDialogBuilder.setNegativeButton(aVar.f, aVar.g);
        } else {
            cOUIAlertDialogBuilder.setNegativeButton(aVar.f, aVar.g);
        }
    }

    /* compiled from: ListDialog.kt */
    /* loaded from: classes9.dex */
    public static final class a extends an1.a<vnb> {
        public CharSequence f;
        public DialogInterface.OnClickListener g;
        public boolean h;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, @StyleRes int i) {
            super(context, i);
            Intrinsics.checkNotNullParameter(context, "context");
            this.h = true;
        }

        @Override // com.oplus.aiunit.vision.pn1
        public final tm1 a() {
            this.f8573a.setBlurBackgroundDrawable(false);
            return new vnb(this);
        }

        public final void l(int i, DialogInterface.OnClickListener onClickListener) {
            this.f = c().getText(i);
            this.g = onClickListener;
        }

        /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            this(context, R$style.COUIAlertDialog_Bottom);
            Intrinsics.checkNotNullParameter(context, "context");
        }
    }
}
