package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;

/* compiled from: IWatermarkAbility.kt */
/* loaded from: classes9.dex */
public interface aqa extends AutoCloseable {

    /* compiled from: IWatermarkAbility.kt */
    /* loaded from: classes9.dex */
    public static final class a {
    }

    Bitmap Y4(int i, Rect rect, Bitmap bitmap, Bitmap bitmap2);

    Bitmap a8(int i, RectF rectF, Bitmap bitmap);

    pqn b(Bitmap bitmap, jsn jsn);

    orn h1();

    Boolean j5(long j, long j2);

    eqa n3(String str, OpenFileMode openFileMode);

    Bitmap r(Bitmap bitmap, Uri uri, int i, int i2, int i3);

    u3i u3();

    orn x(Uri uri, OpenFileMode openFileMode);

    pqn y(Bitmap bitmap, jsn jsn, Bitmap bitmap2);

    boolean y7(long j);
}
