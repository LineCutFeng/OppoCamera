package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DiffedPhotoItemViewData.kt */
/* loaded from: classes7.dex */
public final class jj5 {

    /* renamed from: a  reason: collision with root package name */
    public final PhotoItemViewData f5920a;
    public final PhotoItemViewData b;

    public jj5() {
        this(null, null);
    }

    public final boolean a() {
        PhotoItemViewData photoItemViewData = this.b;
        if (photoItemViewData == null || !photoItemViewData.h(this.f5920a)) {
            return true;
        }
        return false;
    }

    public final boolean b() {
        PhotoItemViewData photoItemViewData;
        double[] dArr;
        boolean z;
        PhotoItemViewData photoItemViewData2 = this.b;
        if (photoItemViewData2 == null || (photoItemViewData = this.f5920a) == null || !Intrinsics.areEqual(photoItemViewData2.c, photoItemViewData.c) || photoItemViewData2.d != photoItemViewData.d || !Intrinsics.areEqual(photoItemViewData2.h, photoItemViewData.h) || !Intrinsics.areEqual(photoItemViewData2.f, photoItemViewData.f) || PhotoItemViewData.p(photoItemViewData2.f(), photoItemViewData.f()) || PhotoItemViewData.o(photoItemViewData2.b(), photoItemViewData.b())) {
            return true;
        }
        ExtraMap extraMap = photoItemViewData2.k;
        Object obj = extraMap.get((Object) "fileSize");
        ExtraMap extraMap2 = photoItemViewData.k;
        if (!Intrinsics.areEqual(obj, extraMap2.get((Object) "fileSize")) || !Intrinsics.areEqual(extraMap.get((Object) "dateModifiedInSec"), extraMap2.get((Object) "dateModifiedInSec")) || !Intrinsics.areEqual(extraMap.get((Object) "isFavorite"), extraMap2.get((Object) "isFavorite")) || !Intrinsics.areEqual(extraMap.get((Object) "mediaIconType"), extraMap2.get((Object) "mediaIconType")) || !Intrinsics.areEqual(extraMap.get((Object) "thumbRotation"), extraMap2.get((Object) "thumbRotation"))) {
            return true;
        }
        Object obj2 = extraMap.get((Object) "latLong");
        double[] dArr2 = null;
        if (obj2 instanceof double[]) {
            dArr = (double[]) obj2;
        } else {
            dArr = null;
        }
        if (dArr != null) {
            Object obj3 = extraMap2.get((Object) "latLong");
            if (obj3 instanceof double[]) {
                dArr2 = (double[]) obj3;
            }
            if (!Arrays.equals(dArr, dArr2)) {
                z = true;
                if (!z || !Intrinsics.areEqual(extraMap.get((Object) "codecType"), extraMap2.get((Object) "codecType")) || !Intrinsics.areEqual(extraMap.get((Object) "isYuvFormat"), extraMap2.get((Object) "isYuvFormat")) || !Intrinsics.areEqual(photoItemViewData2.o, photoItemViewData.o)) {
                    return true;
                }
                return false;
            }
        }
        z = false;
        return !z ? true : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jj5)) {
            return false;
        }
        jj5 jj5 = (jj5) obj;
        if (Intrinsics.areEqual(this.f5920a, jj5.f5920a) && Intrinsics.areEqual(this.b, jj5.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2 = 0;
        PhotoItemViewData photoItemViewData = this.f5920a;
        if (photoItemViewData == null) {
            i = 0;
        } else {
            i = photoItemViewData.hashCode();
        }
        int i3 = i * 31;
        PhotoItemViewData photoItemViewData2 = this.b;
        if (photoItemViewData2 != null) {
            i2 = photoItemViewData2.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "DiffedPhotoItemViewData(oldItem=" + this.f5920a + ", newItem=" + this.b + ')';
    }

    public jj5(PhotoItemViewData photoItemViewData, PhotoItemViewData photoItemViewData2) {
        this.f5920a = photoItemViewData;
        this.b = photoItemViewData2;
    }
}
