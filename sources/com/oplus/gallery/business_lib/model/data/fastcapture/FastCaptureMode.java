package com.oplus.gallery.business_lib.model.data.fastcapture;

import com.oplus.aiunit.filllight.data.RequestParamConstant;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FastCaptureDetector.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\b\u0002\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0019B\u0019\b\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0010\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001d¨\u0006\u001e"}, d2 = {"Lcom/oplus/gallery/business_lib/model/data/fastcapture/FastCaptureMode;", "", "", "isNormal", "isCShot", "isSuperResolution", "isSuperClear", "", "toString", "", RequestParamConstant.RSP_KEY_MODE, "I", "getMode", "()I", "setMode", "(I)V", "shortModelName", "Ljava/lang/String;", "getShortModelName", "()Ljava/lang/String;", "setShortModelName", "(Ljava/lang/String;)V", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "NORMAL", "CSHOT", "SUPER_RESOLUTION", "SUPER_CLEAR", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class FastCaptureMode extends Enum<FastCaptureMode> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FastCaptureMode[] $VALUES;
    private int mode;
    private String shortModelName;
    public static final FastCaptureMode NORMAL = new FastCaptureMode("NORMAL", 0, 1, "");
    public static final FastCaptureMode CSHOT = new FastCaptureMode("CSHOT", 1, 2, "burst000_cover_00");
    public static final FastCaptureMode SUPER_RESOLUTION = new FastCaptureMode("SUPER_RESOLUTION", 2, 4, "sr");
    public static final FastCaptureMode SUPER_CLEAR = new FastCaptureMode("SUPER_CLEAR", 3, 8, "sc");
    public static final a Companion = new a();

    /* compiled from: FastCaptureDetector.kt */
    /* loaded from: classes8.dex */
    public static final class a {
    }

    private static final /* synthetic */ FastCaptureMode[] $values() {
        return new FastCaptureMode[]{NORMAL, CSHOT, SUPER_RESOLUTION, SUPER_CLEAR};
    }

    static {
        FastCaptureMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private FastCaptureMode(String str, int i, int i2, String str2) {
        this.mode = i2;
        this.shortModelName = str2;
    }

    public static EnumEntries<FastCaptureMode> getEntries() {
        return $ENTRIES;
    }

    public static FastCaptureMode valueOf(String str) {
        return (FastCaptureMode) Enum.valueOf(FastCaptureMode.class, str);
    }

    public static FastCaptureMode[] values() {
        return (FastCaptureMode[]) $VALUES.clone();
    }

    public final int getMode() {
        return this.mode;
    }

    public final String getShortModelName() {
        return this.shortModelName;
    }

    public final boolean isCShot() {
        if (CSHOT.mode == this.mode) {
            return true;
        }
        return false;
    }

    public final boolean isNormal() {
        if (NORMAL.mode == this.mode) {
            return true;
        }
        return false;
    }

    public final boolean isSuperClear() {
        if (SUPER_CLEAR.mode == this.mode) {
            return true;
        }
        return false;
    }

    public final boolean isSuperResolution() {
        if (SUPER_RESOLUTION.mode == this.mode) {
            return true;
        }
        return false;
    }

    public final void setMode(int i) {
        this.mode = i;
    }

    public final void setShortModelName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.shortModelName = str;
    }

    @Override // java.lang.Enum, java.lang.Object
    public String toString() {
        return "isNormal=" + isNormal() + ", isCShot=" + isCShot() + ", isSuperResolution=isSuperResolution()}, isSuperClear=" + isSuperClear();
    }
}
