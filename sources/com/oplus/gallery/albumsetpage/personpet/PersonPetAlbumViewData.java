package com.oplus.gallery.albumsetpage.personpet;

import android.annotation.SuppressLint;
import android.os.Bundle;
import com.oplus.aiunit.vision.ax1;
import com.oplus.aiunit.vision.uln;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PersonPetAlbumViewData.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0001\u0012\u0006\u0010\u0015\u001a\u00020\u0007\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0007\u0012\u0006\u0010\u0019\u001a\u00020\u0004\u0012\u0006\u0010\u001a\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010!\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b$\u0010%J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006&"}, d2 = {"Lcom/oplus/gallery/albumsetpage/personpet/PersonPetAlbumViewData;", "Lcom/oplus/gallery/basebiz/uikit/AlbumViewData;", "Lcom/oplus/aiunit/vision/uln;", "other", "", "isContentEquals", "needUpdateUI", "", "oldTitle", "Ljava/lang/String;", "getOldTitle", "()Ljava/lang/String;", "setOldTitle", "(Ljava/lang/String;)V", "", "personPetId", "J", "getPersonPetId", "()J", "setPersonPetId", "(J)V", "id", "", "position", "modelType", "isMediaAlbum", "version", "totalCount", "title", "subTitle", "description", "Lcom/oplus/aiunit/vision/ax1;", "thumbnail", "Landroid/os/Bundle;", "specifiedCount", "supportedAbilities", "<init>", "(Ljava/lang/String;ILjava/lang/String;ZJILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/ax1;Landroid/os/Bundle;Landroid/os/Bundle;J)V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SuppressLint({"ParcelCreator"})
/* loaded from: classes8.dex */
public final class PersonPetAlbumViewData extends AlbumViewData {
    private String oldTitle;
    private long personPetId;

    public /* synthetic */ PersonPetAlbumViewData(String str, int i, String str2, boolean z, long j, int i2, String str3, String str4, String str5, String str6, ax1 ax1, Bundle bundle, Bundle bundle2, long j2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2, z, j, (i3 & 32) != 0 ? 0 : i2, (i3 & 64) != 0 ? null : str3, (i3 & 128) != 0 ? null : str4, (i3 & 256) != 0 ? null : str5, (i3 & 512) != 0 ? null : str6, (i3 & 1024) != 0 ? null : ax1, (i3 & 2048) != 0 ? null : bundle, (i3 & 4096) != 0 ? null : bundle2, j2);
    }

    public final String getOldTitle() {
        return this.oldTitle;
    }

    public final long getPersonPetId() {
        return this.personPetId;
    }

    @Override // com.oplus.gallery.basebiz.uikit.AlbumViewData, com.oplus.aiunit.vision.uln
    public boolean isContentEquals(uln uln) {
        if (!super.isContentEquals(uln) || !Objects.equals(this.oldTitle, getTitle())) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.gallery.basebiz.uikit.AlbumViewData, com.oplus.aiunit.vision.uln
    public boolean needUpdateUI(uln uln) {
        boolean z;
        if (super.needUpdateUI(uln) || !Objects.equals(this.oldTitle, getTitle())) {
            z = true;
        } else {
            z = false;
        }
        this.oldTitle = getTitle();
        return z;
    }

    public final void setOldTitle(String str) {
        this.oldTitle = str;
    }

    public final void setPersonPetId(long j) {
        this.personPetId = j;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PersonPetAlbumViewData(String str, int i, String str2, boolean z, long j, int i2, String str3, String str4, String str5, String str6, ax1 ax1, Bundle bundle, Bundle bundle2, long j2) {
        super(str, i, str2, z, j, i2, str3, str5, str6, ax1, bundle, bundle2, 0, 4096, null);
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "modelType");
        this.oldTitle = str4;
        this.personPetId = j2;
    }
}
