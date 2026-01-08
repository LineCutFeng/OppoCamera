package com.oplus.sharealbum.bean;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.irl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumDeleteItemResponse.kt */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0006J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/oplus/sharealbum/bean/SharedAlbumDeleteItemResponse;", "", "failIds", "", "", "authFails", "(Ljava/util/List;Ljava/util/List;)V", "getAuthFails", "()Ljava/util/List;", "getFailIds", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SharedAlbumDeleteItemResponse {
    private final List<String> authFails;
    private final List<String> failIds;

    public SharedAlbumDeleteItemResponse(List<String> list, List<String> list2) {
        Intrinsics.checkNotNullParameter(list, "failIds");
        Intrinsics.checkNotNullParameter(list2, "authFails");
        this.failIds = list;
        this.authFails = list2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.sharealbum.bean.SharedAlbumDeleteItemResponse */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SharedAlbumDeleteItemResponse copy$default(SharedAlbumDeleteItemResponse sharedAlbumDeleteItemResponse, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = sharedAlbumDeleteItemResponse.failIds;
        }
        if ((i & 2) != 0) {
            list2 = sharedAlbumDeleteItemResponse.authFails;
        }
        return sharedAlbumDeleteItemResponse.copy(list, list2);
    }

    public final List<String> component1() {
        return this.failIds;
    }

    public final List<String> component2() {
        return this.authFails;
    }

    public final SharedAlbumDeleteItemResponse copy(List<String> list, List<String> list2) {
        Intrinsics.checkNotNullParameter(list, "failIds");
        Intrinsics.checkNotNullParameter(list2, "authFails");
        return new SharedAlbumDeleteItemResponse(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SharedAlbumDeleteItemResponse)) {
            return false;
        }
        SharedAlbumDeleteItemResponse sharedAlbumDeleteItemResponse = (SharedAlbumDeleteItemResponse) obj;
        if (Intrinsics.areEqual(this.failIds, sharedAlbumDeleteItemResponse.failIds) && Intrinsics.areEqual(this.authFails, sharedAlbumDeleteItemResponse.authFails)) {
            return true;
        }
        return false;
    }

    public final List<String> getAuthFails() {
        return this.authFails;
    }

    public final List<String> getFailIds() {
        return this.failIds;
    }

    public int hashCode() {
        return this.authFails.hashCode() + (this.failIds.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SharedAlbumDeleteItemResponse(failIds=");
        sb.append(this.failIds);
        sb.append(", authFails=");
        return irl.a(sb, this.authFails, ')');
    }
}
