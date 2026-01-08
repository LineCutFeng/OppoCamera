package com.oplus.gallery.foundation.ai;

import android.content.Context;
import com.oplus.aiunit.eraser.client.ImageDefectClient;
import com.oplus.aiunit.vision.vp1;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FlawDetectApi.kt */
@SourceDebugExtension({"SMAP\nFlawDetectApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlawDetectApi.kt\ncom/oplus/gallery/foundation/ai/FlawDetectApi\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,163:1\n17#2,6:164\n*S KotlinDebug\n*F\n+ 1 FlawDetectApi.kt\ncom/oplus/gallery/foundation/ai/FlawDetectApi\n*L\n36#1:164,6\n*E\n"})
/* loaded from: classes9.dex */
public final class FlawDetectApi {

    /* renamed from: a  reason: collision with root package name */
    public final ImageDefectClient f13944a;

    /* compiled from: FlawDetectApi.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/foundation/ai/FlawDetectApi$FlawFlag;", "", "(Ljava/lang/String;I)V", "NOT_RECOMMEND", "RECOMMEND", "libai_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class FlawFlag extends Enum<FlawFlag> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ FlawFlag[] $VALUES;
        public static final FlawFlag NOT_RECOMMEND = new FlawFlag("NOT_RECOMMEND", 0);
        public static final FlawFlag RECOMMEND = new FlawFlag("RECOMMEND", 1);

        private static final /* synthetic */ FlawFlag[] $values() {
            return new FlawFlag[]{NOT_RECOMMEND, RECOMMEND};
        }

        static {
            FlawFlag[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private FlawFlag(String str, int i) {
        }

        public static EnumEntries<FlawFlag> getEntries() {
            return $ENTRIES;
        }

        public static FlawFlag valueOf(String str) {
            return (FlawFlag) Enum.valueOf(FlawFlag.class, str);
        }

        public static FlawFlag[] values() {
            return (FlawFlag[]) $VALUES.clone();
        }
    }

    /* compiled from: FlawDetectApi.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/foundation/ai/FlawDetectApi$FlawType;", "", "(Ljava/lang/String;I)V", "PASSERBY", "DEBLUR", "DEREFLECTION", "BESTTAKE", "AI_LIGHTING", "libai_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class FlawType extends Enum<FlawType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ FlawType[] $VALUES;
        public static final FlawType PASSERBY = new FlawType("PASSERBY", 0);
        public static final FlawType DEBLUR = new FlawType("DEBLUR", 1);
        public static final FlawType DEREFLECTION = new FlawType("DEREFLECTION", 2);
        public static final FlawType BESTTAKE = new FlawType("BESTTAKE", 3);
        public static final FlawType AI_LIGHTING = new FlawType("AI_LIGHTING", 4);

        private static final /* synthetic */ FlawType[] $values() {
            return new FlawType[]{PASSERBY, DEBLUR, DEREFLECTION, BESTTAKE, AI_LIGHTING};
        }

        static {
            FlawType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private FlawType(String str, int i) {
        }

        public static EnumEntries<FlawType> getEntries() {
            return $ENTRIES;
        }

        public static FlawType valueOf(String str) {
            return (FlawType) Enum.valueOf(FlawType.class, str);
        }

        public static FlawType[] values() {
            return (FlawType[]) $VALUES.clone();
        }
    }

    /* compiled from: FlawDetectApi.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final FlawFlag f13945a;
        public final FlawFlag b;
        public final FlawFlag c;
        public final FlawFlag d;

        public a(FlawFlag flawFlag, FlawFlag flawFlag2, FlawFlag flawFlag3, FlawFlag flawFlag4) {
            Intrinsics.checkNotNullParameter(flawFlag, "passerbyFlag");
            Intrinsics.checkNotNullParameter(flawFlag2, "deblurFlag");
            Intrinsics.checkNotNullParameter(flawFlag3, "dereflectionFlag");
            Intrinsics.checkNotNullParameter(flawFlag4, "aiLightingFlag");
            this.f13945a = flawFlag;
            this.b = flawFlag2;
            this.c = flawFlag3;
            this.d = flawFlag4;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f13945a == (aVar = (a) obj).f13945a && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            int hashCode2 = this.c.hashCode();
            return this.d.hashCode() + ((hashCode2 + ((hashCode + (this.f13945a.hashCode() * 31)) * 31)) * 31);
        }

        public final String toString() {
            return "FlawResult(passerbyFlag=" + this.f13945a + ", deblurFlag=" + this.b + ", dereflectionFlag=" + this.c + ", aiLightingFlag=" + this.d + ')';
        }
    }

    public FlawDetectApi(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ImageDefectClient imageDefectClient = new ImageDefectClient(context);
        this.f13944a = imageDefectClient;
        long currentTimeMillis = System.currentTimeMillis();
        imageDefectClient.initSync();
        vp1.d("init cost:", System.currentTimeMillis() - currentTimeMillis, "FlawDetectApi", 5);
    }
}
