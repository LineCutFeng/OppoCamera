package com.oplus.gallery.albumsetpage.travel.viewdata;

import android.os.Bundle;
import com.oplus.aiunit.vision.ax1;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;

/* compiled from: TravelAlbumViewData.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0001\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\r\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/oplus/gallery/albumsetpage/travel/viewdata/TravelAlbumViewData;", "Lcom/oplus/gallery/basebiz/uikit/AlbumViewData;", "Lkotlin/ranges/LongRange;", "dateRange", "Lkotlin/ranges/LongRange;", "getDateRange", "()Lkotlin/ranges/LongRange;", "", "travelId", "Ljava/lang/String;", "getTravelId", "()Ljava/lang/String;", "id", "", "position", "modelType", "", "isMediaAlbum", "", "version", "totalCount", "title", "subTitle", "description", "Lcom/oplus/aiunit/vision/ax1;", "thumbnail", "Landroid/os/Bundle;", "specifiedCount", "supportedAbilities", "<init>", "(Ljava/lang/String;ILjava/lang/String;ZJILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/ax1;Landroid/os/Bundle;Landroid/os/Bundle;Lkotlin/ranges/LongRange;Ljava/lang/String;)V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class TravelAlbumViewData extends AlbumViewData {
    private final LongRange dateRange;
    private final String travelId;

    public /* synthetic */ TravelAlbumViewData(String str, int i, String str2, boolean z, long j, int i2, String str3, String str4, String str5, ax1 ax1, Bundle bundle, Bundle bundle2, LongRange longRange, String str6, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2, z, j, (i3 & 32) != 0 ? 0 : i2, (i3 & 64) != 0 ? null : str3, (i3 & 128) != 0 ? null : str4, (i3 & 256) != 0 ? null : str5, (i3 & 512) != 0 ? null : ax1, (i3 & 1024) != 0 ? null : bundle, (i3 & 2048) != 0 ? null : bundle2, (i3 & 4096) != 0 ? LongRange.Companion.getEMPTY() : longRange, (i3 & 8192) != 0 ? null : str6);
    }

    public final LongRange getDateRange() {
        return this.dateRange;
    }

    public final String getTravelId() {
        return this.travelId;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TravelAlbumViewData(String str, int i, String str2, boolean z, long j, int i2, String str3, String str4, String str5, ax1 ax1, Bundle bundle, Bundle bundle2, LongRange longRange, String str6) {
        super(str, i, str2, z, j, i2, str3, str4, str5, ax1, bundle, bundle2, 0, 4096, null);
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "modelType");
        Intrinsics.checkNotNullParameter(longRange, "dateRange");
        this.dateRange = longRange;
        this.travelId = str6;
    }
}
