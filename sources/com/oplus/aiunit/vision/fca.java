package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.util.Size;
import java.io.Closeable;
import kotlin.coroutines.Continuation;

/* compiled from: IInfo.kt */
/* loaded from: classes10.dex */
public interface fca extends Closeable {

    /* compiled from: IInfo.kt */
    /* loaded from: classes10.dex */
    public static final class a {
    }

    Size H2();

    Object Y3(long j, int i, Bitmap.Config config, ColorSpace colorSpace, Continuation<? super Bitmap> continuation);

    fgn y6();
}
