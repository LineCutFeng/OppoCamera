package com.oplus.gallery.framework.abilities.mediadbsync.parse.expand;

import com.oplus.aiunit.vision.a7o;
import com.oplus.aiunit.vision.l6o;
import com.oplus.aiunit.vision.rce;
import com.oplus.aiunit.vision.u6o;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OpCaptureMode.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/framework/abilities/mediadbsync/parse/expand/OpCaptureMode;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", com.baidu.mapauto.auth.net.a.b, "NONE", "PANORAMA", "mediadbsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class OpCaptureMode extends Enum<OpCaptureMode> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OpCaptureMode[] $VALUES;
    public static final OpCaptureMode NONE = new OpCaptureMode("NONE", 0);
    public static final OpCaptureMode PANORAMA = new OpCaptureMode("PANORAMA", 1);
    public static final a Companion = new a();

    /* compiled from: OpCaptureMode.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        @JvmStatic
        public static OpCaptureMode a(a7o a7o) {
            String str;
            if (a7o != null) {
                u6o a2 = a7o.a(rce.f9370a);
                if (a2 != null) {
                    str = ((l6o) a2).a();
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual("Panorama", str)) {
                    return OpCaptureMode.PANORAMA;
                }
            }
            return OpCaptureMode.NONE;
        }
    }

    private static final /* synthetic */ OpCaptureMode[] $values() {
        return new OpCaptureMode[]{NONE, PANORAMA};
    }

    static {
        OpCaptureMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private OpCaptureMode(String str, int i) {
    }

    @JvmStatic
    public static final OpCaptureMode from(a7o a7o) {
        Companion.getClass();
        return a.a(a7o);
    }

    public static EnumEntries<OpCaptureMode> getEntries() {
        return $ENTRIES;
    }

    public static OpCaptureMode valueOf(String str) {
        return (OpCaptureMode) Enum.valueOf(OpCaptureMode.class, str);
    }

    public static OpCaptureMode[] values() {
        return (OpCaptureMode[]) $VALUES.clone();
    }
}
