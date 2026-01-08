package com.oplus.sharealbum.bean;

import androidx.annotation.Keep;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.aiunit.vision.lg2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: ChangeSharedAlbumAttributeResponse.kt */
@Keep
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/oplus/sharealbum/bean/ChangeSharedAlbumAttributeResponse;", "", RequestParamConstant.PARAM_KEY_FLAG, "", "(Z)V", "getFlag", "()Z", "setFlag", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ChangeSharedAlbumAttributeResponse {
    private boolean flag;

    public ChangeSharedAlbumAttributeResponse() {
        this(false, 1, null);
    }

    public static /* synthetic */ ChangeSharedAlbumAttributeResponse copy$default(ChangeSharedAlbumAttributeResponse changeSharedAlbumAttributeResponse, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = changeSharedAlbumAttributeResponse.flag;
        }
        return changeSharedAlbumAttributeResponse.copy(z);
    }

    public final boolean component1() {
        return this.flag;
    }

    public final ChangeSharedAlbumAttributeResponse copy(boolean z) {
        return new ChangeSharedAlbumAttributeResponse(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ChangeSharedAlbumAttributeResponse) && this.flag == ((ChangeSharedAlbumAttributeResponse) obj).flag) {
            return true;
        }
        return false;
    }

    public final boolean getFlag() {
        return this.flag;
    }

    public int hashCode() {
        return Boolean.hashCode(this.flag);
    }

    public final void setFlag(boolean z) {
        this.flag = z;
    }

    public String toString() {
        return lg2.c(new StringBuilder("ChangeSharedAlbumAttributeResponse(flag="), this.flag, ')');
    }

    public ChangeSharedAlbumAttributeResponse(boolean z) {
        this.flag = z;
    }

    public /* synthetic */ ChangeSharedAlbumAttributeResponse(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }
}
