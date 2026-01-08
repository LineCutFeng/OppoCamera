package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.view.Window;
import androidx.annotation.MainThread;

/* compiled from: IColorManagementAbility.kt */
/* loaded from: classes9.dex */
public interface c7a extends AutoCloseable {
    @MainThread
    Boolean B1(Window window);

    boolean N1();

    Bitmap N2(ColorSpace colorSpace, Bitmap bitmap);

    @MainThread
    boolean Q6(Window window, boolean z);

    void X5(Bitmap bitmap);

    Boolean e0(ColorSpace colorSpace, Bitmap bitmap);

    @MainThread
    void g3(Window window, boolean z);

    ColorSpace j();

    Boolean n5();
}
