package com.oplus.gallery.business_lib.videoedit;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: VideoEditSpecHelper.kt */
/* loaded from: classes8.dex */
public final class VideoEditSpecHelper {

    /* renamed from: a  reason: collision with root package name */
    public final a f13721a;

    /* compiled from: VideoEditSpecHelper.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/business_lib/videoedit/VideoEditSpecHelper$EngineType;", "", "(Ljava/lang/String;I)V", "Meicam", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class EngineType extends Enum<EngineType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EngineType[] $VALUES;
        public static final EngineType Meicam = new EngineType("Meicam", 0);

        private static final /* synthetic */ EngineType[] $values() {
            return new EngineType[]{Meicam};
        }

        static {
            EngineType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private EngineType(String str, int i) {
        }

        public static EnumEntries<EngineType> getEntries() {
            return $ENTRIES;
        }

        public static EngineType valueOf(String str) {
            return (EngineType) Enum.valueOf(EngineType.class, str);
        }

        public static EngineType[] values() {
            return (EngineType[]) $VALUES.clone();
        }
    }

    public VideoEditSpecHelper(b bVar) {
        this.f13721a = bVar;
    }
}
