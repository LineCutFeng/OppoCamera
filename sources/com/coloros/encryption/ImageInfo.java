package com.coloros.encryption;

import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.gallery.business_lib.safebox.SafeBoxImageInfo;

/* loaded from: classes5.dex */
public class ImageInfo extends SafeBoxImageInfo {
    public static final Parcelable.Creator<ImageInfo> CREATOR = new a();

    /* loaded from: classes5.dex */
    public class a implements Parcelable.Creator<ImageInfo> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ImageInfo createFromParcel(Parcel parcel) {
            return new ImageInfo(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ImageInfo[] newArray(int i) {
            return new ImageInfo[i];
        }
    }

    public ImageInfo() {
    }

    public ImageInfo(Parcel parcel) {
        super(parcel);
    }
}
