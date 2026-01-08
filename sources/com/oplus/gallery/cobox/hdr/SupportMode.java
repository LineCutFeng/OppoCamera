package com.oplus.gallery.cobox.hdr;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CoBoxHdrTransformFactory.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/gallery/cobox/hdr/SupportMode;", "", "", "value", "I", "getValue", "()I", "<init>", "(Ljava/lang/String;II)V", "Companion", com.baidu.mapauto.auth.net.a.b, "COBOX_BUILTIN", "COBOX_PlLATFORM", "NOT_SUPPORT", "libcobox_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class SupportMode extends Enum<SupportMode> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SupportMode[] $VALUES;
    private final int value;
    public static final SupportMode COBOX_BUILTIN = new SupportMode("COBOX_BUILTIN", 0, 0);
    public static final SupportMode COBOX_PlLATFORM = new SupportMode("COBOX_PlLATFORM", 1, 1);
    public static final SupportMode NOT_SUPPORT = new SupportMode("NOT_SUPPORT", 2, -1);
    public static final a Companion = new a();

    /* compiled from: CoBoxHdrTransformFactory.kt */
    @SourceDebugExtension({"SMAP\nCoBoxHdrTransformFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoBoxHdrTransformFactory.kt\ncom/oplus/gallery/cobox/hdr/SupportMode$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,99:1\n1#2:100\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a {
    }

    private static final /* synthetic */ SupportMode[] $values() {
        return new SupportMode[]{COBOX_BUILTIN, COBOX_PlLATFORM, NOT_SUPPORT};
    }

    static {
        SupportMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SupportMode(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumEntries<SupportMode> getEntries() {
        return $ENTRIES;
    }

    public static SupportMode valueOf(String str) {
        return (SupportMode) Enum.valueOf(SupportMode.class, str);
    }

    public static SupportMode[] values() {
        return (SupportMode[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
