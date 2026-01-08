package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import com.oplus.gallery.cast_page.PresentationCustomContent;
import com.oplus.gallery.framework.abilities.cast.CastType;

/* compiled from: ICastSourceAdapter.kt */
/* loaded from: classes9.dex */
public interface y5a {
    String a(int i);

    Uri b(int i);

    int c(int i);

    long d();

    void e(s5a s5a);

    long f();

    Bitmap g(int i);

    String getFilePath();

    String getName();

    boolean h(int i);

    PresentationCustomContent i(CastType castType);

    int j(int i);
}
