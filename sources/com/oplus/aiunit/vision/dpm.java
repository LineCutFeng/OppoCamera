package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.abilities.transform.TransformMode;
import com.oplus.gallery.framework.abilities.transform.TransformType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransformAbilityImpl.kt */
/* loaded from: classes6.dex */
public final class dpm extends fl implements toa {

    /* compiled from: TransformAbilityImpl.kt */
    /* loaded from: classes6.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f3375a;

        static {
            int[] iArr = new int[TransformType.values().length];
            try {
                iArr[TransformType.HDR_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TransformType.HEIF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TransformType.OLIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TransformType.VIDEO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f3375a = iArr;
        }
    }

    @Override // com.oplus.aiunit.vision.toa
    public final uoa T3(TransformType transformType, Context context, t5o t5o, TransformMode transformMode) {
        Intrinsics.checkNotNullParameter(transformType, "type");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(t5o, "workerSession");
        Intrinsics.checkNotNullParameter(transformMode, "transformMode");
        int i = a.f3375a[transformType.ordinal()];
        if (i == 1) {
            return new du9(context, t5o, transformMode);
        }
        if (i == 2) {
            return new ex9(context, t5o, transformMode);
        }
        if (i == 3) {
            return new os9(context, U0(), t5o, transformMode);
        }
        if (i == 4) {
            return new rjn(context, U0(), t5o, transformMode);
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this;
    }
}
