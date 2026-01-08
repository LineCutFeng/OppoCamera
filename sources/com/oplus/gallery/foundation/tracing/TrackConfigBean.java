package com.oplus.gallery.foundation.tracing;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.rd5;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TrackConfigBean.kt */
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u001c\b\b\u0018\u0000 -2\u00020\u0001:\u0001.BU\u0012\u001c\b\u0002\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n¢\u0006\u0004\b*\u0010+B\t\b\u0017¢\u0006\u0004\b*\u0010,J\u001d\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0004\u0018\u00010\u0002HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J\t\u0010\b\u001a\u00020\u0006HÆ\u0003J\t\u0010\t\u001a\u00020\u0006HÆ\u0003J\u0011\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nHÆ\u0003JW\u0010\u0011\u001a\u00020\u00002\u001c\b\u0002\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0004\u0018\u00010\u00022\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00062\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nHÆ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0013HÖ\u0001J\u0013\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003R6\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\u000e\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u001c\u001a\u0004\b!\u0010\u001e\"\u0004\b\"\u0010 R\"\u0010\u000f\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001c\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R*\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006/"}, d2 = {"Lcom/oplus/gallery/foundation/tracing/TrackConfigBean;", "", "", "", "", "component1", "", "component2", "component3", "component4", "", "component5", "maskConfig", "enableNet", "enableSingleTrack", "enableStatisticTrack", "disableTrackTypes", "copy", "toString", "", "hashCode", "other", "equals", "Ljava/util/Map;", "getMaskConfig", "()Ljava/util/Map;", "setMaskConfig", "(Ljava/util/Map;)V", "Z", "getEnableNet", "()Z", "setEnableNet", "(Z)V", "getEnableSingleTrack", "setEnableSingleTrack", "getEnableStatisticTrack", "setEnableStatisticTrack", "Ljava/util/Set;", "getDisableTrackTypes", "()Ljava/util/Set;", "setDisableTrackTypes", "(Ljava/util/Set;)V", "<init>", "(Ljava/util/Map;ZZZLjava/util/Set;)V", "()V", "Companion", com.baidu.mapauto.auth.net.a.b, "libtracing_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class TrackConfigBean {
    public static final a Companion = new a();
    private static final TrackConfigBean NoTrackConfigBean = new TrackConfigBean();
    @SerializedName("disableTrackTypes")
    private Set<String> disableTrackTypes;
    @SerializedName("enableNet")
    private boolean enableNet;
    @SerializedName("enableSingleTrack")
    private boolean enableSingleTrack;
    @SerializedName("enableStatisticTrack")
    private boolean enableStatisticTrack;
    @SerializedName("maskConfig")
    private Map<String, ? extends List<String>> maskConfig;

    /* compiled from: TrackConfigBean.kt */
    /* loaded from: classes9.dex */
    public static final class a {
    }

    public TrackConfigBean(Map<String, ? extends List<String>> map, boolean z, boolean z2, boolean z3, Set<String> set) {
        this.maskConfig = map;
        this.enableNet = z;
        this.enableSingleTrack = z2;
        this.enableStatisticTrack = z3;
        this.disableTrackTypes = set;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.oplus.gallery.foundation.tracing.TrackConfigBean */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TrackConfigBean copy$default(TrackConfigBean trackConfigBean, Map map, boolean z, boolean z2, boolean z3, Set set, int i, Object obj) {
        if ((i & 1) != 0) {
            map = trackConfigBean.maskConfig;
        }
        if ((i & 2) != 0) {
            z = trackConfigBean.enableNet;
        }
        if ((i & 4) != 0) {
            z2 = trackConfigBean.enableSingleTrack;
        }
        if ((i & 8) != 0) {
            z3 = trackConfigBean.enableStatisticTrack;
        }
        if ((i & 16) != 0) {
            set = trackConfigBean.disableTrackTypes;
        }
        return trackConfigBean.copy(map, z, z2, z3, set);
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: java.util.Map<java.lang.String, ? extends java.util.List<java.lang.String>>, java.util.Map<java.lang.String, java.util.List<java.lang.String>> */
    public final Map<String, List<String>> component1() {
        return this.maskConfig;
    }

    public final boolean component2() {
        return this.enableNet;
    }

    public final boolean component3() {
        return this.enableSingleTrack;
    }

    public final boolean component4() {
        return this.enableStatisticTrack;
    }

    public final Set<String> component5() {
        return this.disableTrackTypes;
    }

    public final TrackConfigBean copy(Map<String, ? extends List<String>> map, boolean z, boolean z2, boolean z3, Set<String> set) {
        return new TrackConfigBean(map, z, z2, z3, set);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrackConfigBean)) {
            return false;
        }
        TrackConfigBean trackConfigBean = (TrackConfigBean) obj;
        if (Intrinsics.areEqual(this.maskConfig, trackConfigBean.maskConfig) && this.enableNet == trackConfigBean.enableNet && this.enableSingleTrack == trackConfigBean.enableSingleTrack && this.enableStatisticTrack == trackConfigBean.enableStatisticTrack && Intrinsics.areEqual(this.disableTrackTypes, trackConfigBean.disableTrackTypes)) {
            return true;
        }
        return false;
    }

    public final Set<String> getDisableTrackTypes() {
        return this.disableTrackTypes;
    }

    public final boolean getEnableNet() {
        return this.enableNet;
    }

    public final boolean getEnableSingleTrack() {
        return this.enableSingleTrack;
    }

    public final boolean getEnableStatisticTrack() {
        return this.enableStatisticTrack;
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: java.util.Map<java.lang.String, ? extends java.util.List<java.lang.String>>, java.util.Map<java.lang.String, java.util.List<java.lang.String>> */
    public final Map<String, List<String>> getMaskConfig() {
        return this.maskConfig;
    }

    public int hashCode() {
        int i;
        Map<String, ? extends List<String>> map = this.maskConfig;
        int i2 = 0;
        if (map == null) {
            i = 0;
        } else {
            i = map.hashCode();
        }
        int a2 = rd5.a(this.enableStatisticTrack, rd5.a(this.enableSingleTrack, rd5.a(this.enableNet, i * 31, 31), 31), 31);
        Set<String> set = this.disableTrackTypes;
        if (set != null) {
            i2 = set.hashCode();
        }
        return a2 + i2;
    }

    public final void setDisableTrackTypes(Set<String> set) {
        this.disableTrackTypes = set;
    }

    public final void setEnableNet(boolean z) {
        this.enableNet = z;
    }

    public final void setEnableSingleTrack(boolean z) {
        this.enableSingleTrack = z;
    }

    public final void setEnableStatisticTrack(boolean z) {
        this.enableStatisticTrack = z;
    }

    public final void setMaskConfig(Map<String, ? extends List<String>> map) {
        this.maskConfig = map;
    }

    public String toString() {
        return "TrackConfigBean(maskConfig=" + this.maskConfig + ", enableNet=" + this.enableNet + ", enableSingleTrack=" + this.enableSingleTrack + ", enableStatisticTrack=" + this.enableStatisticTrack + ", disableTrackTypes=" + this.disableTrackTypes + ')';
    }

    public /* synthetic */ TrackConfigBean(Map map, boolean z, boolean z2, boolean z3, Set set, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : map, (i & 2) != 0 ? false : z, (i & 4) != 0 ? true : z2, (i & 8) != 0 ? true : z3, (i & 16) != 0 ? null : set);
    }

    @Keep
    public TrackConfigBean() {
        this(null, false, true, true, null);
    }
}
