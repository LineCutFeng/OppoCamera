package com.oplus.gallery.framework.abilities.cloudsync;

import androidx.annotation.Keep;
import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mu7;
import com.oplus.aiunit.vision.u8b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudStorageSpaceInfo.kt */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\b\u0018\u0000  2\u00020\u0001:\u0001!B1\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0004HÆ\u0003J\t\u0010\b\u001a\u00020\u0004HÆ\u0003J;\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u0004HÆ\u0001J\t\u0010\u0010\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u001d\u0010\u001a¨\u0006\""}, d2 = {"Lcom/oplus/gallery/framework/abilities/cloudsync/CloudStorageSpaceInfo;", "", "", "component1", "", "component2", "component3", "component4", "component5", "pageType", "usageStorage", "availableStorage", "allStorage", "cacheTime", "copy", "", "toString", "hashCode", "other", "", "equals", "I", "getPageType", "()I", "J", "getUsageStorage", "()J", "getAvailableStorage", "getAllStorage", "getCacheTime", "<init>", "(IJJJJ)V", "Companion", "b", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class CloudStorageSpaceInfo {
    public static final b Companion = new b();
    private static final Lazy<CloudStorageSpaceInfo> DEFAULT$delegate = LazyKt.lazy(a.INSTANCE);
    private static final String TAG;
    private final long allStorage;
    private final long availableStorage;
    private final long cacheTime;
    private final int pageType;
    private final long usageStorage;

    /* compiled from: CloudStorageSpaceInfo.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<CloudStorageSpaceInfo> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final CloudStorageSpaceInfo invoke() {
            return new CloudStorageSpaceInfo(2, 0, 0, 0, 0, 16, null);
        }
    }

    /* compiled from: CloudStorageSpaceInfo.kt */
    /* loaded from: classes9.dex */
    public static final class b {
        public static CloudStorageSpaceInfo a(String str) {
            boolean z;
            if (str == null || str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return null;
            }
            try {
                return (CloudStorageSpaceInfo) new Gson().fromJson(str, (Class<Object>) CloudStorageSpaceInfo.class);
            } catch (JsonIOException e) {
                kg8.l(CloudStorageSpaceInfo.TAG, 3, "parse error:", e);
                return null;
            }
        }
    }

    public CloudStorageSpaceInfo(int i, long j, long j2, long j3, long j4) {
        this.pageType = i;
        this.usageStorage = j;
        this.availableStorage = j2;
        this.allStorage = j3;
        this.cacheTime = j4;
    }

    public static /* synthetic */ CloudStorageSpaceInfo copy$default(CloudStorageSpaceInfo cloudStorageSpaceInfo, int i, long j, long j2, long j3, long j4, int i2, Object obj) {
        int i3;
        long j5;
        long j6;
        long j7;
        long j8;
        if ((i2 & 1) != 0) {
            i3 = cloudStorageSpaceInfo.pageType;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            j5 = cloudStorageSpaceInfo.usageStorage;
        } else {
            j5 = j;
        }
        if ((i2 & 4) != 0) {
            j6 = cloudStorageSpaceInfo.availableStorage;
        } else {
            j6 = j2;
        }
        if ((i2 & 8) != 0) {
            j7 = cloudStorageSpaceInfo.allStorage;
        } else {
            j7 = j3;
        }
        if ((i2 & 16) != 0) {
            j8 = cloudStorageSpaceInfo.cacheTime;
        } else {
            j8 = j4;
        }
        return cloudStorageSpaceInfo.copy(i3, j5, j6, j7, j8);
    }

    public final int component1() {
        return this.pageType;
    }

    public final long component2() {
        return this.usageStorage;
    }

    public final long component3() {
        return this.availableStorage;
    }

    public final long component4() {
        return this.allStorage;
    }

    public final long component5() {
        return this.cacheTime;
    }

    public final CloudStorageSpaceInfo copy(int i, long j, long j2, long j3, long j4) {
        return new CloudStorageSpaceInfo(i, j, j2, j3, j4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CloudStorageSpaceInfo)) {
            return false;
        }
        CloudStorageSpaceInfo cloudStorageSpaceInfo = (CloudStorageSpaceInfo) obj;
        if (this.pageType == cloudStorageSpaceInfo.pageType && this.usageStorage == cloudStorageSpaceInfo.usageStorage && this.availableStorage == cloudStorageSpaceInfo.availableStorage && this.allStorage == cloudStorageSpaceInfo.allStorage && this.cacheTime == cloudStorageSpaceInfo.cacheTime) {
            return true;
        }
        return false;
    }

    public final long getAllStorage() {
        return this.allStorage;
    }

    public final long getAvailableStorage() {
        return this.availableStorage;
    }

    public final long getCacheTime() {
        return this.cacheTime;
    }

    public final int getPageType() {
        return this.pageType;
    }

    public final long getUsageStorage() {
        return this.usageStorage;
    }

    public int hashCode() {
        return Long.hashCode(this.cacheTime) + u8b.a(this.allStorage, u8b.a(this.availableStorage, u8b.a(this.usageStorage, Integer.hashCode(this.pageType) * 31, 31), 31), 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CloudStorageSpaceInfo(pageType=");
        sb.append(this.pageType);
        sb.append(", usageStorage=");
        sb.append(this.usageStorage);
        sb.append(", availableStorage=");
        sb.append(this.availableStorage);
        sb.append(", allStorage=");
        sb.append(this.allStorage);
        sb.append(", cacheTime=");
        return mu7.a(sb, this.cacheTime, ')');
    }

    public /* synthetic */ CloudStorageSpaceInfo(int i, long j, long j2, long j3, long j4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, j, j2, j3, (i2 & 16) != 0 ? System.currentTimeMillis() : j4);
    }
}
