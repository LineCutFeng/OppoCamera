package com.oplus.gallery.explorepage.person;

import android.annotation.SuppressLint;
import android.os.Bundle;
import com.oplus.aiunit.vision.ax1;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PersonAlbumViewData.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0001\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u001a"}, d2 = {"Lcom/oplus/gallery/explorepage/person/PersonAlbumViewData;", "Lcom/oplus/gallery/basebiz/uikit/AlbumViewData;", "", "personId", "J", "getPersonId", "()J", "", "id", "", "position", "modelType", "", "isMediaAlbum", "version", "totalCount", "title", "subTitle", "description", "Lcom/oplus/aiunit/vision/ax1;", "thumbnail", "Landroid/os/Bundle;", "specifiedCount", "supportedAbilities", "<init>", "(Ljava/lang/String;ILjava/lang/String;ZJILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/ax1;Landroid/os/Bundle;Landroid/os/Bundle;J)V", "explorepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SuppressLint({"ParcelCreator"})
/* loaded from: classes8.dex */
public final class PersonAlbumViewData extends AlbumViewData {
    private final long personId;

    public /* synthetic */ PersonAlbumViewData(String str, int i, String str2, boolean z, long j, int i2, String str3, String str4, String str5, ax1 ax1, Bundle bundle, Bundle bundle2, long j2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2, z, j, (i3 & 32) != 0 ? 0 : i2, (i3 & 64) != 0 ? null : str3, (i3 & 128) != 0 ? null : str4, (i3 & 256) != 0 ? null : str5, (i3 & 512) != 0 ? null : ax1, (i3 & 1024) != 0 ? null : bundle, (i3 & 2048) != 0 ? null : bundle2, j2);
    }

    public final long getPersonId() {
        return this.personId;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PersonAlbumViewData(String str, int i, String str2, boolean z, long j, int i2, String str3, String str4, String str5, ax1 ax1, Bundle bundle, Bundle bundle2, long j2) {
        super(str, i, str2, z, j, i2, str3, str4, str5, ax1, bundle, bundle2, 0, 4096, null);
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "modelType");
        this.personId = j2;
    }
}
