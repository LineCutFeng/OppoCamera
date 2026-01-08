package com.oplus.gallery.business_lib.model.data.fastcapture;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: FastCaptureDetector.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0013B\u0011\b\u0002\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0002J\u0006\u0010\u0007\u001a\u00020\u0002J\b\u0010\t\u001a\u00020\bH\u0016R\"\u0010\n\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fj\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, d2 = {"Lcom/oplus/gallery/business_lib/model/data/fastcapture/FastCaptureFormat;", "", "", "isTmp", "isDJQuick", "isQuick", "isFastCapture", "isOriginal", "", "toString", "suffix", "Ljava/lang/String;", "getSuffix", "()Ljava/lang/String;", "setSuffix", "(Ljava/lang/String;)V", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "TMP", "QUICK", "DJQUICK", "ORIGINAL", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class FastCaptureFormat extends Enum<FastCaptureFormat> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FastCaptureFormat[] $VALUES;
    private String suffix;
    public static final FastCaptureFormat TMP = new FastCaptureFormat("TMP", 0, "tmp");
    public static final FastCaptureFormat QUICK = new FastCaptureFormat("QUICK", 1, "quick");
    public static final FastCaptureFormat DJQUICK = new FastCaptureFormat("DJQUICK", 2, "djquick");
    public static final FastCaptureFormat ORIGINAL = new FastCaptureFormat("ORIGINAL", 3, "");
    public static final a Companion = new a();

    /* compiled from: FastCaptureDetector.kt */
    /* loaded from: classes8.dex */
    public static final class a {
    }

    private static final /* synthetic */ FastCaptureFormat[] $values() {
        return new FastCaptureFormat[]{TMP, QUICK, DJQUICK, ORIGINAL};
    }

    static {
        FastCaptureFormat[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private FastCaptureFormat(String str, int i, String str2) {
        this.suffix = str2;
    }

    public static EnumEntries<FastCaptureFormat> getEntries() {
        return $ENTRIES;
    }

    public static FastCaptureFormat valueOf(String str) {
        return (FastCaptureFormat) Enum.valueOf(FastCaptureFormat.class, str);
    }

    public static FastCaptureFormat[] values() {
        return (FastCaptureFormat[]) $VALUES.clone();
    }

    public final String getSuffix() {
        return this.suffix;
    }

    public final boolean isDJQuick() {
        return StringsKt__StringsJVMKt.equals(DJQUICK.suffix, this.suffix, true);
    }

    public final boolean isFastCapture() {
        if (isTmp() || isQuick()) {
            return true;
        }
        return false;
    }

    public final boolean isOriginal() {
        return StringsKt__StringsJVMKt.equals(ORIGINAL.suffix, this.suffix, true);
    }

    public final boolean isQuick() {
        if ((StringsKt__StringsJVMKt.equals(QUICK.suffix, this.suffix, true)) || (StringsKt__StringsJVMKt.equals(DJQUICK.suffix, this.suffix, true))) {
            return true;
        }
        return false;
    }

    public final boolean isTmp() {
        return StringsKt__StringsJVMKt.equals(TMP.suffix, this.suffix, true);
    }

    public final void setSuffix(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.suffix = str;
    }

    @Override // java.lang.Enum, java.lang.Object
    public String toString() {
        return "isTemporary=" + isFastCapture() + ", isTmp=" + isTmp() + ", isDJQuick=" + isDJQuick() + ", isQuick=" + isQuick() + ", isOriginal=" + isOriginal();
    }
}
