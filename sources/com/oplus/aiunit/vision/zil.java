package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SuperTextOptions.kt */
/* loaded from: classes9.dex */
public final class zil extends BitmapFactory.Options {

    /* renamed from: a  reason: collision with root package name */
    public boolean f13017a;
    public final Bitmap.CompressFormat b = Bitmap.CompressFormat.JPEG;
    public final cjl c;
    public int d;

    public zil(cjl cjl) {
        Intrinsics.checkNotNullParameter(cjl, "properties");
        this.c = cjl;
    }
}
