package com.oplus.gallery.business_lib.model.data.fastcapture;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FastCaptureDetector.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0002\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0015B\u0019\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0003\u001a\u00020\u0002H\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"¨\u0006#"}, d2 = {"Lcom/oplus/gallery/business_lib/model/data/fastcapture/FastCaptureType;", "", "", "toString", "Lcom/oplus/gallery/business_lib/model/data/fastcapture/FastCaptureMode;", "captureMode", "Lcom/oplus/gallery/business_lib/model/data/fastcapture/FastCaptureMode;", "getCaptureMode", "()Lcom/oplus/gallery/business_lib/model/data/fastcapture/FastCaptureMode;", "setCaptureMode", "(Lcom/oplus/gallery/business_lib/model/data/fastcapture/FastCaptureMode;)V", "Lcom/oplus/gallery/business_lib/model/data/fastcapture/FastCaptureFormat;", "captureFormat", "Lcom/oplus/gallery/business_lib/model/data/fastcapture/FastCaptureFormat;", "getCaptureFormat", "()Lcom/oplus/gallery/business_lib/model/data/fastcapture/FastCaptureFormat;", "setCaptureFormat", "(Lcom/oplus/gallery/business_lib/model/data/fastcapture/FastCaptureFormat;)V", "<init>", "(Ljava/lang/String;ILcom/oplus/gallery/business_lib/model/data/fastcapture/FastCaptureMode;Lcom/oplus/gallery/business_lib/model/data/fastcapture/FastCaptureFormat;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "ORIGINAL", "NORMAL_TMP", "NORMAL_QUICK", "NORMAL_DJQUICK", "CSHOT_TMP", "CSHOT_QUICK", "CSHOT_DJQUICK", "SUPER_RESOLUTION_TMP", "SUPER_RESOLUTION_QUICK", "SUPER_RESOLUTION_DJQUICK", "SUPER_CLEAR_TMP", "SUPER_CLEAR_QUICK", "SUPER_CLEAR_DJQUICK", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class FastCaptureType extends Enum<FastCaptureType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FastCaptureType[] $VALUES;
    public static final FastCaptureType CSHOT_DJQUICK;
    public static final FastCaptureType CSHOT_QUICK;
    public static final FastCaptureType CSHOT_TMP;
    public static final a Companion = new a();
    public static final FastCaptureType NORMAL_DJQUICK;
    public static final FastCaptureType NORMAL_QUICK;
    public static final FastCaptureType NORMAL_TMP;
    public static final FastCaptureType ORIGINAL;
    public static final FastCaptureType SUPER_CLEAR_DJQUICK;
    public static final FastCaptureType SUPER_CLEAR_QUICK;
    public static final FastCaptureType SUPER_CLEAR_TMP;
    public static final FastCaptureType SUPER_RESOLUTION_DJQUICK;
    public static final FastCaptureType SUPER_RESOLUTION_QUICK;
    public static final FastCaptureType SUPER_RESOLUTION_TMP;
    private FastCaptureFormat captureFormat;
    private FastCaptureMode captureMode;

    /* compiled from: FastCaptureDetector.kt */
    @SourceDebugExtension({"SMAP\nFastCaptureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FastCaptureDetector.kt\ncom/oplus/gallery/business_lib/model/data/fastcapture/FastCaptureType$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,601:1\n13309#2:602\n13310#2:604\n1#3:603\n*S KotlinDebug\n*F\n+ 1 FastCaptureDetector.kt\ncom/oplus/gallery/business_lib/model/data/fastcapture/FastCaptureType$Companion\n*L\n253#1:602\n253#1:604\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a {
    }

    private static final /* synthetic */ FastCaptureType[] $values() {
        return new FastCaptureType[]{ORIGINAL, NORMAL_TMP, NORMAL_QUICK, NORMAL_DJQUICK, CSHOT_TMP, CSHOT_QUICK, CSHOT_DJQUICK, SUPER_RESOLUTION_TMP, SUPER_RESOLUTION_QUICK, SUPER_RESOLUTION_DJQUICK, SUPER_CLEAR_TMP, SUPER_CLEAR_QUICK, SUPER_CLEAR_DJQUICK};
    }

    static {
        FastCaptureMode fastCaptureMode = FastCaptureMode.NORMAL;
        ORIGINAL = new FastCaptureType("ORIGINAL", 0, fastCaptureMode, FastCaptureFormat.ORIGINAL);
        FastCaptureFormat fastCaptureFormat = FastCaptureFormat.TMP;
        NORMAL_TMP = new FastCaptureType("NORMAL_TMP", 1, fastCaptureMode, fastCaptureFormat);
        FastCaptureFormat fastCaptureFormat2 = FastCaptureFormat.QUICK;
        NORMAL_QUICK = new FastCaptureType("NORMAL_QUICK", 2, fastCaptureMode, fastCaptureFormat2);
        FastCaptureFormat fastCaptureFormat3 = FastCaptureFormat.DJQUICK;
        NORMAL_DJQUICK = new FastCaptureType("NORMAL_DJQUICK", 3, fastCaptureMode, fastCaptureFormat3);
        FastCaptureMode fastCaptureMode2 = FastCaptureMode.CSHOT;
        CSHOT_TMP = new FastCaptureType("CSHOT_TMP", 4, fastCaptureMode2, fastCaptureFormat);
        CSHOT_QUICK = new FastCaptureType("CSHOT_QUICK", 5, fastCaptureMode2, fastCaptureFormat2);
        CSHOT_DJQUICK = new FastCaptureType("CSHOT_DJQUICK", 6, fastCaptureMode2, fastCaptureFormat3);
        FastCaptureMode fastCaptureMode3 = FastCaptureMode.SUPER_RESOLUTION;
        SUPER_RESOLUTION_TMP = new FastCaptureType("SUPER_RESOLUTION_TMP", 7, fastCaptureMode3, fastCaptureFormat);
        SUPER_RESOLUTION_QUICK = new FastCaptureType("SUPER_RESOLUTION_QUICK", 8, fastCaptureMode3, fastCaptureFormat2);
        SUPER_RESOLUTION_DJQUICK = new FastCaptureType("SUPER_RESOLUTION_DJQUICK", 9, fastCaptureMode3, fastCaptureFormat3);
        FastCaptureMode fastCaptureMode4 = FastCaptureMode.SUPER_CLEAR;
        SUPER_CLEAR_TMP = new FastCaptureType("SUPER_CLEAR_TMP", 10, fastCaptureMode4, fastCaptureFormat);
        SUPER_CLEAR_QUICK = new FastCaptureType("SUPER_CLEAR_QUICK", 11, fastCaptureMode4, fastCaptureFormat2);
        SUPER_CLEAR_DJQUICK = new FastCaptureType("SUPER_CLEAR_DJQUICK", 12, fastCaptureMode4, fastCaptureFormat3);
        FastCaptureType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private FastCaptureType(String str, int i, FastCaptureMode fastCaptureMode, FastCaptureFormat fastCaptureFormat) {
        this.captureMode = fastCaptureMode;
        this.captureFormat = fastCaptureFormat;
    }

    public static EnumEntries<FastCaptureType> getEntries() {
        return $ENTRIES;
    }

    public static FastCaptureType valueOf(String str) {
        return (FastCaptureType) Enum.valueOf(FastCaptureType.class, str);
    }

    public static FastCaptureType[] values() {
        return (FastCaptureType[]) $VALUES.clone();
    }

    public final FastCaptureFormat getCaptureFormat() {
        return this.captureFormat;
    }

    public final FastCaptureMode getCaptureMode() {
        return this.captureMode;
    }

    public final void setCaptureFormat(FastCaptureFormat fastCaptureFormat) {
        Intrinsics.checkNotNullParameter(fastCaptureFormat, "<set-?>");
        this.captureFormat = fastCaptureFormat;
    }

    public final void setCaptureMode(FastCaptureMode fastCaptureMode) {
        Intrinsics.checkNotNullParameter(fastCaptureMode, "<set-?>");
        this.captureMode = fastCaptureMode;
    }

    @Override // java.lang.Enum, java.lang.Object
    public String toString() {
        return "captureMode: " + this.captureMode + ", temporaryType: " + this.captureFormat;
    }
}
