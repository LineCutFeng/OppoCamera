package com.oplus.gallery.foundation.tracing.track;

import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.cx7;
import com.oplus.aiunit.vision.hmm;
import com.oplus.aiunit.vision.kom;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Track.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0011\b&\u0018\u0000 #2\u00020\u0001:\u0001$B)\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0007\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b!\u0010\"J\u000f\u0010\u0005\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0006\u001a\u00020\u0002H$R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\"\u0010\u0011\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\t\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001b\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\t\u001a\u0004\b\u001c\u0010\u000b\"\u0004\b\u001d\u0010\rR\"\u0010\u001e\u001a\u00020\u00148\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001a¨\u0006%"}, d2 = {"Lcom/oplus/gallery/foundation/tracing/track/Track;", "Ljava/io/Serializable;", "Lcom/oplus/aiunit/vision/hmm;", "pack$libtracing_opporealmeDeviceallDomesticApilevelallRelease", "()Lcom/oplus/aiunit/vision/hmm;", "pack", "dealPack", "", NotificationCompat.CATEGORY_EVENT, "Ljava/lang/String;", "getEvent", "()Ljava/lang/String;", "setEvent", "(Ljava/lang/String;)V", "type", "getType", "setType", "trackId", "getTrackId", "setTrackId", "", "autoSaveWhenLaunch", "Z", "getAutoSaveWhenLaunch", "()Z", "setAutoSaveWhenLaunch", "(Z)V", "className", "getClassName", "setClassName", "isComplete", "isComplete$libtracing_opporealmeDeviceallDomesticApilevelallRelease", "setComplete$libtracing_opporealmeDeviceallDomesticApilevelallRelease", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "Companion", com.baidu.mapauto.auth.net.a.b, "libtracing_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public abstract class Track implements Serializable {
    public static final a Companion = new a();
    public static final String NONE_EVENT = "none_event";
    public static final String NONE_TYPE = "none_type";
    @SerializedName("autoSaveWhenLaunch")
    private boolean autoSaveWhenLaunch;
    @SerializedName("className")
    private String className;
    @SerializedName(NotificationCompat.CATEGORY_EVENT)
    private String event;
    @SerializedName("isComplete")
    private boolean isComplete;
    @SerializedName("trackId")
    private String trackId;
    @SerializedName("type")
    private String type;

    /* compiled from: Track.kt */
    /* loaded from: classes9.dex */
    public static final class a {
    }

    public Track(String str, String str2, String str3, boolean z) {
        cx7.a(str, NotificationCompat.CATEGORY_EVENT, str2, "type", str3, "trackId");
        this.event = str;
        this.type = str2;
        this.trackId = str3;
        this.autoSaveWhenLaunch = z;
        String name = getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        this.className = name;
    }

    public abstract hmm dealPack();

    public final boolean getAutoSaveWhenLaunch() {
        return this.autoSaveWhenLaunch;
    }

    public final String getClassName() {
        return this.className;
    }

    public final String getEvent() {
        return this.event;
    }

    public final String getTrackId() {
        return this.trackId;
    }

    public final String getType() {
        return this.type;
    }

    public final boolean isComplete$libtracing_opporealmeDeviceallDomesticApilevelallRelease() {
        return this.isComplete;
    }

    public final hmm pack$libtracing_opporealmeDeviceallDomesticApilevelallRelease() {
        hmm dealPack = dealPack();
        Map<String, Object> map = dealPack.c;
        kom.f6412a.getClass();
        map.putAll((Map) kom.c.invoke());
        return dealPack;
    }

    public final void setAutoSaveWhenLaunch(boolean z) {
        this.autoSaveWhenLaunch = z;
    }

    public final void setClassName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.className = str;
    }

    public final void setComplete$libtracing_opporealmeDeviceallDomesticApilevelallRelease(boolean z) {
        this.isComplete = z;
    }

    public final void setEvent(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.event = str;
    }

    public final void setTrackId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.trackId = str;
    }

    public final void setType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ Track(java.lang.String r1, java.lang.String r2, java.lang.String r3, boolean r4, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
        /*
            r0 = this;
            r5 = r5 & 4
            if (r5 == 0) goto L_0x0012
            java.util.UUID r3 = java.util.UUID.randomUUID()
            java.lang.String r3 = r3.toString()
            java.lang.String r5 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r5)
        L_0x0012:
            r0.<init>(r1, r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.tracing.track.Track.<init>(java.lang.String, java.lang.String, java.lang.String, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
