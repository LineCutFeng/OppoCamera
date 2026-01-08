package com.oplus.gallery.foundation.ui.transition;

import android.graphics.Rect;
import android.os.Parcelable;
import android.util.Size;
import kotlin.Metadata;

/* compiled from: ITransitionBoundsProvider.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/foundation/ui/transition/ITransitionBoundsProvider;", "Landroid/os/Parcelable;", "forceDefaultExitBounds", "", "getForceDefaultExitBounds", "()Z", "getEnterBounds", "Landroid/graphics/Rect;", "thumbnailContainerSize", "Landroid/util/Size;", "getExitBounds", "thumbnailSize", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public interface ITransitionBoundsProvider extends Parcelable {
    Rect getEnterBounds(Size size);

    Rect getExitBounds(Size size, Size size2);

    boolean getForceDefaultExitBounds();
}
