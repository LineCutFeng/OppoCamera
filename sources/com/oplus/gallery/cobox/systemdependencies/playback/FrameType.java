package com.oplus.gallery.cobox.systemdependencies.playback;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CoBoxPlaybackManager.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/cobox/systemdependencies/playback/FrameType;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", com.baidu.mapauto.auth.net.a.b, "IMAGE", "VIDEO", "libcobox_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class FrameType extends Enum<FrameType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FrameType[] $VALUES;
    public static final FrameType IMAGE = new FrameType("IMAGE", 0);
    public static final FrameType VIDEO = new FrameType("VIDEO", 1);
    public static final a Companion = new a();

    /* compiled from: CoBoxPlaybackManager.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        public static boolean a(FrameType frameType) {
            Intrinsics.checkNotNullParameter(frameType, "<this>");
            if (frameType == FrameType.IMAGE) {
                return true;
            }
            return false;
        }

        public static boolean b(FrameType frameType) {
            Intrinsics.checkNotNullParameter(frameType, "<this>");
            if (frameType == FrameType.VIDEO) {
                return true;
            }
            return false;
        }
    }

    private static final /* synthetic */ FrameType[] $values() {
        return new FrameType[]{IMAGE, VIDEO};
    }

    static {
        FrameType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private FrameType(String str, int i) {
    }

    public static EnumEntries<FrameType> getEntries() {
        return $ENTRIES;
    }

    public static FrameType valueOf(String str) {
        return (FrameType) Enum.valueOf(FrameType.class, str);
    }

    public static FrameType[] values() {
        return (FrameType[]) $VALUES.clone();
    }
}
