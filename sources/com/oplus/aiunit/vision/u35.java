package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.database.trigger.DataOperationProcessorType;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DataDiffOperationManager.kt */
/* loaded from: classes9.dex */
public final class u35 {

    /* renamed from: a  reason: collision with root package name */
    public static final ConcurrentHashMap<DataOperationProcessorType, ksd> f10630a = new ConcurrentHashMap<>();

    /* compiled from: DataDiffOperationManager.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f10631a;

        static {
            int[] iArr = new int[DataOperationProcessorType.values().length];
            try {
                iArr[DataOperationProcessorType.ALBUM_MEDIA_DIFF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f10631a = iArr;
        }
    }

    /* compiled from: DataDiffOperationManager.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function1<DataOperationProcessorType, ksd> {
        public static final b INSTANCE = new b();

        public b() {
            super(1);
        }

        public final ksd invoke(DataOperationProcessorType dataOperationProcessorType) {
            Intrinsics.checkNotNullParameter(dataOperationProcessorType, "it");
            return new bf0();
        }
    }

    /* compiled from: DataDiffOperationManager.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function1<DataOperationProcessorType, ksd> {
        final /* synthetic */ DataOperationProcessorType $processorType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(DataOperationProcessorType dataOperationProcessorType) {
            super(1);
            this.$processorType = dataOperationProcessorType;
        }

        public final ksd invoke(DataOperationProcessorType dataOperationProcessorType) {
            Intrinsics.checkNotNullParameter(dataOperationProcessorType, "it");
            ConcurrentHashMap<DataOperationProcessorType, ksd> concurrentHashMap = u35.f10630a;
            return new ksd(this.$processorType.getTag());
        }
    }

    public static ksd a(DataOperationProcessorType dataOperationProcessorType) {
        ksd ksd;
        int i = a.f10631a[dataOperationProcessorType.ordinal()];
        ConcurrentHashMap<DataOperationProcessorType, ksd> concurrentHashMap = f10630a;
        if (i == 1) {
            ksd = concurrentHashMap.computeIfAbsent(dataOperationProcessorType, new s35(b.INSTANCE, 0));
        } else {
            ksd = concurrentHashMap.computeIfAbsent(dataOperationProcessorType, new t35(new c(dataOperationProcessorType), 0));
        }
        Intrinsics.checkNotNull(ksd);
        return ksd;
    }

    public static void b(DataOperationProcessorType dataOperationProcessorType, c8a c8a, boolean z) {
        Intrinsics.checkNotNullParameter(dataOperationProcessorType, "processorType");
        Intrinsics.checkNotNullParameter(c8a, "observer");
        ((d8a) a(dataOperationProcessorType).k.getValue()).c(c8a, z);
    }

    public static void c(DataOperationProcessorType dataOperationProcessorType, c8a c8a, boolean z) {
        Intrinsics.checkNotNullParameter(dataOperationProcessorType, "processorType");
        Intrinsics.checkNotNullParameter(c8a, "observer");
        ((d8a) a(dataOperationProcessorType).k.getValue()).b(c8a, z);
    }
}
