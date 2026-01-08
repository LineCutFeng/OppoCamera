package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.Nullable;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: IFileAccessInterface.java */
/* loaded from: classes9.dex */
public interface jaa {
    InputStream a(Context context, yce yce);

    ParcelFileDescriptor b(Context context, yce yce);

    @Nullable
    bw7 c(Context context, bri bri);

    boolean d(Context context, rc5 rc5);

    ParcelFileDescriptor e(Context context, Uri uri);

    OutputStream f(Context context, yce yce);

    bw7 g(Context context, gjd gjd);

    @Nullable
    bw7 h(Context context, bv4 bv4);
}
