package com.oplus.aiunit.vision;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.LocaleList;
import androidx.annotation.NonNull;

/* compiled from: LPaint.java */
/* loaded from: classes.dex */
public final class mgb extends Paint {
    public mgb(PorterDuff.Mode mode) {
        setXfermode(new PorterDuffXfermode(mode));
    }

    public mgb(PorterDuff.Mode mode, int i) {
        super(1);
        setXfermode(new PorterDuffXfermode(mode));
    }

    @Override // android.graphics.Paint
    public final void setTextLocales(@NonNull LocaleList localeList) {
    }
}
