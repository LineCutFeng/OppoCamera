package com.oplus.gallery.albumsetpage.cardcase.ui;

import android.annotation.SuppressLint;
import android.os.Bundle;
import com.oplus.aiunit.vision.ax1;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CardCaseBannerViewData.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0001\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\b\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001c\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u001f\u001a\u00020\u0010¢\u0006\u0004\b \u0010!R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\""}, d2 = {"Lcom/oplus/gallery/albumsetpage/cardcase/ui/CardCaseBannerViewData;", "Lcom/oplus/gallery/basebiz/uikit/AlbumViewData;", "", "isBannerVisible", "Z", "()Z", "setBannerVisible", "(Z)V", "", "bannerDesc", "Ljava/lang/String;", "getBannerDesc", "()Ljava/lang/String;", "setBannerDesc", "(Ljava/lang/String;)V", "id", "", "position", "modelType", "isMediaAlbum", "", "version", "totalCount", "title", "subTitle", "description", "Lcom/oplus/aiunit/vision/ax1;", "thumbnail", "Landroid/os/Bundle;", "specifiedCount", "supportedAbilities", "alumId", "<init>", "(Ljava/lang/String;ILjava/lang/String;ZJILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/ax1;Landroid/os/Bundle;Landroid/os/Bundle;ZLjava/lang/String;I)V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SuppressLint({"ParcelCreator"})
/* loaded from: classes8.dex */
public final class CardCaseBannerViewData extends AlbumViewData {
    private String bannerDesc;
    private boolean isBannerVisible;

    public /* synthetic */ CardCaseBannerViewData(String str, int i, String str2, boolean z, long j, int i2, String str3, String str4, String str5, ax1 ax1, Bundle bundle, Bundle bundle2, boolean z2, String str6, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2, z, j, (i4 & 32) != 0 ? 0 : i2, (i4 & 64) != 0 ? null : str3, (i4 & 128) != 0 ? null : str4, (i4 & 256) != 0 ? null : str5, (i4 & 512) != 0 ? null : ax1, (i4 & 1024) != 0 ? null : bundle, (i4 & 2048) != 0 ? null : bundle2, z2, (i4 & 8192) != 0 ? "" : str6, i3);
    }

    public final String getBannerDesc() {
        return this.bannerDesc;
    }

    public final boolean isBannerVisible() {
        return this.isBannerVisible;
    }

    public final void setBannerDesc(String str) {
        this.bannerDesc = str;
    }

    public final void setBannerVisible(boolean z) {
        this.isBannerVisible = z;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CardCaseBannerViewData(String str, int i, String str2, boolean z, long j, int i2, String str3, String str4, String str5, ax1 ax1, Bundle bundle, Bundle bundle2, boolean z2, String str6, int i3) {
        super(str, i, str2, z, j, i2, str3, str4, str5, ax1, bundle, bundle2, i3);
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "modelType");
        this.isBannerVisible = z2;
        this.bannerDesc = str6;
    }
}
