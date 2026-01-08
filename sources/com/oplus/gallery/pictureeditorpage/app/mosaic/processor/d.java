package com.oplus.gallery.pictureeditorpage.app.mosaic.processor;

import android.graphics.Bitmap;
import com.oplus.gallery.pictureeditorpage.app.mosaic.processor.MosaicEntry;
import com.oplus.stdmpp.pixelatesdk.SensitiveRegion;
import java.util.Set;

/* compiled from: IAutoMosaicEngine.kt */
/* loaded from: classes10.dex */
public interface d {
    Bitmap a(Set<? extends SensitiveRegion> set, MosaicEntry.Pattern pattern);
}
