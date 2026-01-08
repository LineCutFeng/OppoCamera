package com.oplus.sharealbum.bean;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.irl;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumAddItemResponse.kt */
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B;\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0011\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/oplus/sharealbum/bean/SharedAlbumAddItemResponse;", "", "failIds", "", "", "matchIds", "", "expireIds", "(Ljava/util/List;Ljava/util/Map;Ljava/util/List;)V", "getExpireIds", "()Ljava/util/List;", "getFailIds", "getMatchIds", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SharedAlbumAddItemResponse {
    private final List<String> expireIds;
    private final List<String> failIds;
    private final Map<String, String> matchIds;

    public SharedAlbumAddItemResponse(List<String> list, Map<String, String> map, List<String> list2) {
        this.failIds = list;
        this.matchIds = map;
        this.expireIds = list2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.sharealbum.bean.SharedAlbumAddItemResponse */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SharedAlbumAddItemResponse copy$default(SharedAlbumAddItemResponse sharedAlbumAddItemResponse, List list, Map map, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = sharedAlbumAddItemResponse.failIds;
        }
        if ((i & 2) != 0) {
            map = sharedAlbumAddItemResponse.matchIds;
        }
        if ((i & 4) != 0) {
            list2 = sharedAlbumAddItemResponse.expireIds;
        }
        return sharedAlbumAddItemResponse.copy(list, map, list2);
    }

    public final List<String> component1() {
        return this.failIds;
    }

    public final Map<String, String> component2() {
        return this.matchIds;
    }

    public final List<String> component3() {
        return this.expireIds;
    }

    public final SharedAlbumAddItemResponse copy(List<String> list, Map<String, String> map, List<String> list2) {
        return new SharedAlbumAddItemResponse(list, map, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SharedAlbumAddItemResponse)) {
            return false;
        }
        SharedAlbumAddItemResponse sharedAlbumAddItemResponse = (SharedAlbumAddItemResponse) obj;
        if (Intrinsics.areEqual(this.failIds, sharedAlbumAddItemResponse.failIds) && Intrinsics.areEqual(this.matchIds, sharedAlbumAddItemResponse.matchIds) && Intrinsics.areEqual(this.expireIds, sharedAlbumAddItemResponse.expireIds)) {
            return true;
        }
        return false;
    }

    public final List<String> getExpireIds() {
        return this.expireIds;
    }

    public final List<String> getFailIds() {
        return this.failIds;
    }

    public final Map<String, String> getMatchIds() {
        return this.matchIds;
    }

    public int hashCode() {
        int i;
        int i2;
        List<String> list = this.failIds;
        int i3 = 0;
        if (list == null) {
            i = 0;
        } else {
            i = list.hashCode();
        }
        int i4 = i * 31;
        Map<String, String> map = this.matchIds;
        if (map == null) {
            i2 = 0;
        } else {
            i2 = map.hashCode();
        }
        int i5 = (i4 + i2) * 31;
        List<String> list2 = this.expireIds;
        if (list2 != null) {
            i3 = list2.hashCode();
        }
        return i5 + i3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SharedAlbumAddItemResponse(failIds=");
        sb.append(this.failIds);
        sb.append(", matchIds=");
        sb.append(this.matchIds);
        sb.append(", expireIds=");
        return irl.a(sb, this.expireIds, ')');
    }
}
