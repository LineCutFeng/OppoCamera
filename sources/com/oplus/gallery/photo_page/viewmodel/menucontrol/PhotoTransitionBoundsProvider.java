package com.oplus.gallery.photo_page.viewmodel.menucontrol;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Size;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.oya;
import com.oplus.gallery.foundation.ui.transition.ITransitionBoundsProvider;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoTransitionBoundsProvider.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\f\b\u0000\u0018\u0000 !2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u001e\u0010\u001fB\u0011\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010 J \u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0005J\u0018\u0010\u000e\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016J\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000bH\u0016J\u0018\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0002H\u0016J\b\u0010\u0014\u001a\u00020\u0002H\u0016R\u0014\u0010\u0015\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\"\u0010\u0018\u001a\u00020\u00178\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006#"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/menucontrol/PhotoTransitionBoundsProvider;", "Lcom/oplus/gallery/foundation/ui/transition/ITransitionBoundsProvider;", "", "width", "height", "Landroid/graphics/Rect;", "limitRect", "calculationBySizeAndLimit", "displayRect", "", "setEnterBounds", "Landroid/util/Size;", "thumbnailSize", "thumbnailContainerSize", "getExitBounds", "getEnterBounds", "Landroid/os/Parcel;", "parcel", Downloads.Impl.COLUMN_FLAGS, "writeToParcel", "describeContents", "enterDisplayRect", "Landroid/graphics/Rect;", "", "forceDefaultExitBounds", "Z", "getForceDefaultExitBounds", "()Z", "setForceDefaultExitBounds", "(Z)V", "<init>", "()V", "(Landroid/os/Parcel;)V", "Companion", "b", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoTransitionBoundsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoTransitionBoundsProvider.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/PhotoTransitionBoundsProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,114:1\n1#2:115\n*E\n"})
/* loaded from: classes8.dex */
public final class PhotoTransitionBoundsProvider implements ITransitionBoundsProvider {
    private static final String TAG = "FullScreenPhotoPosition";
    private final Rect enterDisplayRect;
    private boolean forceDefaultExitBounds;
    public static final b Companion = new b();
    @JvmField
    public static final Parcelable.Creator<PhotoTransitionBoundsProvider> CREATOR = new a();

    /* compiled from: PhotoTransitionBoundsProvider.kt */
    /* loaded from: classes8.dex */
    public static final class a implements Parcelable.Creator<PhotoTransitionBoundsProvider> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final PhotoTransitionBoundsProvider createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PhotoTransitionBoundsProvider(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final PhotoTransitionBoundsProvider[] newArray(int i) {
            return new PhotoTransitionBoundsProvider[i];
        }
    }

    /* compiled from: PhotoTransitionBoundsProvider.kt */
    /* loaded from: classes8.dex */
    public static final class b {
    }

    public PhotoTransitionBoundsProvider() {
        this.enterDisplayRect = new Rect();
    }

    private final Rect calculationBySizeAndLimit(int i, int i2, Rect rect) {
        if (i <= 0 || i2 <= 0) {
            return rect;
        }
        float f = (float) i;
        float f2 = (float) i2;
        float j = oya.j(f, f2, (float) rect.width(), (float) rect.height(), 2);
        float f3 = (float) 2;
        float f4 = (f * j) / f3;
        float f5 = (f2 * j) / f3;
        Rect rect2 = new Rect((int) (((float) rect.centerX()) - f4), (int) (((float) rect.centerY()) - f5), (int) (((float) rect.centerX()) + f4), (int) (((float) rect.centerY()) + f5));
        kg8.e(TAG, "[calculationBySizeAndLimit] rect: " + rect2, null);
        return rect2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.oplus.gallery.foundation.ui.transition.ITransitionBoundsProvider
    public Rect getEnterBounds(Size size) {
        Intrinsics.checkNotNullParameter(size, "thumbnailContainerSize");
        Rect rect = this.enterDisplayRect;
        new Rect(rect);
        return rect;
    }

    @Override // com.oplus.gallery.foundation.ui.transition.ITransitionBoundsProvider
    public Rect getExitBounds(Size size, Size size2) {
        Intrinsics.checkNotNullParameter(size, "thumbnailSize");
        Intrinsics.checkNotNullParameter(size2, "thumbnailContainerSize");
        return calculationBySizeAndLimit(size.getWidth(), size.getHeight(), new Rect(0, 0, size2.getWidth(), size2.getHeight()));
    }

    @Override // com.oplus.gallery.foundation.ui.transition.ITransitionBoundsProvider
    public boolean getForceDefaultExitBounds() {
        return this.forceDefaultExitBounds;
    }

    public final void setEnterBounds(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "displayRect");
        this.enterDisplayRect.set(rect);
    }

    public void setForceDefaultExitBounds(boolean z) {
        this.forceDefaultExitBounds = z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeParcelable(this.enterDisplayRect, i);
        parcel.writeBoolean(getForceDefaultExitBounds());
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public PhotoTransitionBoundsProvider(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Rect rect = this.enterDisplayRect;
        Rect rect2 = (Rect) parcel.readParcelable(Rect.class.getClassLoader());
        rect.set(rect2 == null ? new Rect() : rect2);
        setForceDefaultExitBounds(parcel.readBoolean());
    }
}
