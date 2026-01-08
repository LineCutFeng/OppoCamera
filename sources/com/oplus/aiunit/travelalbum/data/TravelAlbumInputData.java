package com.oplus.aiunit.travelalbum.data;

import android.graphics.Bitmap;
import android.net.Uri;
import com.oplus.aiunit.vision.l65;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class TravelAlbumInputData implements ClusterInputData {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f1732a;
    public final int b;
    public final Uri c;
    public final List<AlbumFaceInfo> d;

    public TravelAlbumInputData() {
        this(null, 0, null, null, 15, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.aiunit.travelalbum.data.TravelAlbumInputData */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TravelAlbumInputData copy$default(TravelAlbumInputData travelAlbumInputData, Bitmap bitmap, int i, Uri uri, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bitmap = travelAlbumInputData.f1732a;
        }
        if ((i2 & 2) != 0) {
            i = travelAlbumInputData.b;
        }
        if ((i2 & 4) != 0) {
            uri = travelAlbumInputData.c;
        }
        if ((i2 & 8) != 0) {
            list = travelAlbumInputData.d;
        }
        return travelAlbumInputData.copy(bitmap, i, uri, list);
    }

    public final Bitmap component1() {
        return this.f1732a;
    }

    public final int component2() {
        return this.b;
    }

    public final Uri component3() {
        return this.c;
    }

    public final List<AlbumFaceInfo> component4() {
        return this.d;
    }

    public final TravelAlbumInputData copy(Bitmap bitmap, int i, Uri uri, List<AlbumFaceInfo> list) {
        return new TravelAlbumInputData(bitmap, i, uri, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TravelAlbumInputData)) {
            return false;
        }
        TravelAlbumInputData travelAlbumInputData = (TravelAlbumInputData) obj;
        if (Intrinsics.areEqual(this.f1732a, travelAlbumInputData.f1732a) && this.b == travelAlbumInputData.b && Intrinsics.areEqual(this.c, travelAlbumInputData.c) && Intrinsics.areEqual(this.d, travelAlbumInputData.d)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.travelalbum.data.ClusterInputData
    public Bitmap getBitmap() {
        return this.f1732a;
    }

    public final List<AlbumFaceInfo> getFaceInfos() {
        return this.d;
    }

    @Override // com.oplus.aiunit.travelalbum.data.ClusterInputData
    public int getOrientation() {
        return this.b;
    }

    @Override // com.oplus.aiunit.travelalbum.data.ClusterInputData
    public Uri getUri() {
        return this.c;
    }

    public int hashCode() {
        int i;
        int i2;
        Bitmap bitmap = this.f1732a;
        int i3 = 0;
        if (bitmap == null) {
            i = 0;
        } else {
            i = bitmap.hashCode();
        }
        int a2 = l65.a(this.b, i * 31, 31);
        Uri uri = this.c;
        if (uri == null) {
            i2 = 0;
        } else {
            i2 = uri.hashCode();
        }
        int i4 = (a2 + i2) * 31;
        List<AlbumFaceInfo> list = this.d;
        if (list != null) {
            i3 = list.hashCode();
        }
        return i4 + i3;
    }

    public String toString() {
        Bitmap bitmap = this.f1732a;
        int i = this.b;
        Uri uri = this.c;
        List<AlbumFaceInfo> list = this.d;
        return "TravelAlbumInputData(bitmap=" + bitmap + ", orientation=" + i + ", uri=" + uri + ", faceInfos=" + list + ")";
    }

    public TravelAlbumInputData(Bitmap bitmap, int i, Uri uri, List<AlbumFaceInfo> list) {
        this.f1732a = bitmap;
        this.b = i;
        this.c = uri;
        this.d = list;
    }

    public /* synthetic */ TravelAlbumInputData(Bitmap bitmap, int i, Uri uri, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : bitmap, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? null : uri, (i2 & 8) != 0 ? null : list);
    }
}
