package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Size;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import com.oplus.gallery.framework.abilities.watermarkmaster.WatermarkStyleOperatorImpl;
import com.oplus.gallery.framework.abilities.watermarkmaster.d;

/* compiled from: IWatermarkMasterAbility.kt */
/* loaded from: classes9.dex */
public interface fqa extends AutoCloseable {

    /* compiled from: IWatermarkMasterAbility.kt */
    /* loaded from: classes9.dex */
    public static final class a {
    }

    void D8(String str);

    WatermarkStyleOperatorImpl E(WatermarkMasterStyle watermarkMasterStyle);

    void R3(float f, String str);

    Bitmap R5(int i, RectF rectF, Bitmap bitmap, Size size, boolean z);

    boolean T0(String str);

    pqn b(Bitmap bitmap, jsn jsn);

    Bitmap c6(int i, Rect rect, Bitmap bitmap, Bitmap bitmap2);

    void clearCache();

    d m4();

    Bitmap r(Bitmap bitmap, Uri uri, int i, int i2, int i3);

    orn x(Uri uri, OpenFileMode openFileMode);

    orn z4(ParcelFileDescriptor parcelFileDescriptor, OpenFileMode openFileMode);
}
