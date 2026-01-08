package com.oplus.gallery.framework.abilities.hardware.hdr;

import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MaskAnimationManager.kt */
@SourceDebugExtension({"SMAP\nMaskAnimationManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaskAnimationManager.kt\ncom/oplus/gallery/framework/abilities/hardware/hdr/MaskAnimationManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,154:1\n1855#2,2:155\n*S KotlinDebug\n*F\n+ 1 MaskAnimationManager.kt\ncom/oplus/gallery/framework/abilities/hardware/hdr/MaskAnimationManager\n*L\n127#1:155,2\n*E\n"})
/* loaded from: classes9.dex */
public final class MaskAnimationManager {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f14150a = LazyKt.lazy(b.INSTANCE);

    /* compiled from: MaskAnimationManager.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/framework/abilities/hardware/hdr/MaskAnimationManager$AnimationCloseReason;", "", "(Ljava/lang/String;I)V", "BRIGHTEN_AREA_INVISIBLE", "HDR_BRIGHTEN_SWITCH_CLOSE", "hardwareability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class AnimationCloseReason extends Enum<AnimationCloseReason> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AnimationCloseReason[] $VALUES;
        public static final AnimationCloseReason BRIGHTEN_AREA_INVISIBLE = new AnimationCloseReason("BRIGHTEN_AREA_INVISIBLE", 0);
        public static final AnimationCloseReason HDR_BRIGHTEN_SWITCH_CLOSE = new AnimationCloseReason("HDR_BRIGHTEN_SWITCH_CLOSE", 1);

        private static final /* synthetic */ AnimationCloseReason[] $values() {
            return new AnimationCloseReason[]{BRIGHTEN_AREA_INVISIBLE, HDR_BRIGHTEN_SWITCH_CLOSE};
        }

        static {
            AnimationCloseReason[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private AnimationCloseReason(String str, int i) {
        }

        public static EnumEntries<AnimationCloseReason> getEntries() {
            return $ENTRIES;
        }

        public static AnimationCloseReason valueOf(String str) {
            return (AnimationCloseReason) Enum.valueOf(AnimationCloseReason.class, str);
        }

        public static AnimationCloseReason[] values() {
            return (AnimationCloseReason[]) $VALUES.clone();
        }
    }

    /* compiled from: MaskAnimationManager.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14151a;

        static {
            int[] iArr = new int[AnimationCloseReason.values().length];
            try {
                iArr[AnimationCloseReason.BRIGHTEN_AREA_INVISIBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnimationCloseReason.HDR_BRIGHTEN_SWITCH_CLOSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14151a = iArr;
        }
    }

    /* compiled from: MaskAnimationManager.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<ConcurrentHashMap<Integer, ConcurrentHashMap<Integer, d>>> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<Integer, ConcurrentHashMap<Integer, d>> invoke() {
            return new ConcurrentHashMap<>();
        }
    }

    public final void a(int i, int i2, AnimationCloseReason animationCloseReason) {
        d dVar;
        ConcurrentHashMap concurrentHashMap;
        Intrinsics.checkNotNullParameter(animationCloseReason, "closeReason");
        int i3 = a.f14151a[animationCloseReason.ordinal()];
        Lazy lazy = this.f14150a;
        if (i3 == 1) {
            ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) ((ConcurrentHashMap) lazy.getValue()).get(Integer.valueOf(i));
            if (!(concurrentHashMap2 == null || (dVar = (d) concurrentHashMap2.get(Integer.valueOf(i2))) == null)) {
                dVar.a();
            }
            b(i, i2);
        } else if (i3 == 2 && (concurrentHashMap = (ConcurrentHashMap) ((ConcurrentHashMap) lazy.getValue()).get(Integer.valueOf(i))) != null) {
            Collection<d> values = concurrentHashMap.values();
            Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
            for (d dVar2 : values) {
                dVar2.a();
                dVar2.e = null;
            }
            concurrentHashMap.clear();
        }
    }

    public final void b(int i, int i2) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ((ConcurrentHashMap) this.f14150a.getValue()).get(Integer.valueOf(i));
        if (concurrentHashMap != null) {
            d dVar = (d) concurrentHashMap.remove(Integer.valueOf(i2));
        }
    }
}
