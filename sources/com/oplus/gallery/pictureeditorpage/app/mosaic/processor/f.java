package com.oplus.gallery.pictureeditorpage.app.mosaic.processor;

import com.oplus.gallery.foundation.util.cpu.CPUPerformanceManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MosaicProcessorStrategy.kt */
/* loaded from: classes10.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f15307a = LazyKt.lazy(a.INSTANCE);
    public int b;
    public int c;
    public int d;
    public int e;

    /* compiled from: MosaicProcessorStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        public static final a INSTANCE = new a();

        /* compiled from: MosaicProcessorStrategy.kt */
        /* renamed from: com.oplus.gallery.pictureeditorpage.app.mosaic.processor.f$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public /* synthetic */ class C0988a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f15308a;

            static {
                int[] iArr = new int[CPUPerformanceManager.CPUPerformanceLevel.values().length];
                try {
                    iArr[CPUPerformanceManager.CPUPerformanceLevel.NORMAL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[CPUPerformanceManager.CPUPerformanceLevel.MEDIUM.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[CPUPerformanceManager.CPUPerformanceLevel.ADVANCED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f15308a = iArr;
            }
        }

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int i;
            int i2 = C0988a.f15308a[((CPUPerformanceManager.CPUPerformanceLevel) CPUPerformanceManager.c.getValue()).ordinal()];
            if (i2 == 1) {
                i = 3328;
            } else if (i2 == 2) {
                i = 4992;
            } else if (i2 == 3) {
                i = 6656;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            return Integer.valueOf(i);
        }
    }
}
