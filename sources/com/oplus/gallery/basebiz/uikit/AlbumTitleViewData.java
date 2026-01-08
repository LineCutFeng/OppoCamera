package com.oplus.gallery.basebiz.uikit;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlbumTitleViewData.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/basebiz/uikit/AlbumTitleViewData;", "Lcom/oplus/gallery/basebiz/uikit/AlbumViewData;", "id", "", "position", "", "modelType", "version", "", "title", "albumId", "(Ljava/lang/String;ILjava/lang/String;JLjava/lang/String;I)V", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class AlbumTitleViewData extends AlbumViewData {
    public /* synthetic */ AlbumTitleViewData(String str, int i, String str2, long j, String str3, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2, j, (i3 & 16) != 0 ? null : str3, (i3 & 32) != 0 ? 0 : i2);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumTitleViewData(String str, int i, String str2, long j, String str3, int i2) {
        super(str, i, str2, false, j, 0, str3, null, null, null, null, null, i2, 4000, null);
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "modelType");
    }
}
