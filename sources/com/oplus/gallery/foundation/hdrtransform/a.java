package com.oplus.gallery.foundation.hdrtransform;

import com.oplus.aiunit.vision.ft9;
import com.oplus.aiunit.vision.gt9;
import com.oplus.aiunit.vision.yp1;
import com.oplus.aiunit.vision.zp1;
import com.oplus.gallery.foundation.hdrtransform.SupportMode;
import com.oplus.ocs.camera.hdrtransform.HdrTransform;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrTransformFactory.kt */
/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f13979a = LazyKt.lazy(b.INSTANCE);

    /* compiled from: HdrTransformFactory.kt */
    /* renamed from: com.oplus.gallery.foundation.hdrtransform.a$a  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public /* synthetic */ class C0769a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13980a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[HdrTransformType.values().length];
            try {
                iArr[HdrTransformType.CPU.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HdrTransformType.GPU.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f13980a = iArr;
            int[] iArr2 = new int[SupportMode.values().length];
            try {
                iArr2[SupportMode.EDIT_DIRECTLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[SupportMode.EDIT_GALLERY.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            b = iArr2;
        }
    }

    /* compiled from: HdrTransformFactory.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<SupportMode> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final SupportMode invoke() {
            Object obj;
            boolean z;
            SupportMode.a aVar = SupportMode.Companion;
            boolean z2 = HdrTransform.e;
            int i = yp1.d;
            aVar.getClass();
            Iterator<E> it = SupportMode.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((SupportMode) obj).getValue() == i) {
                    z = true;
                    continue;
                } else {
                    z = false;
                    continue;
                }
                if (z) {
                    break;
                }
            }
            SupportMode supportMode = (SupportMode) obj;
            return supportMode == null ? SupportMode.NOT_SUPPORT : supportMode;
        }
    }

    @JvmStatic
    public static final zp1 a(HdrTransformType hdrTransformType) {
        Intrinsics.checkNotNullParameter(hdrTransformType, "transformType");
        int i = C0769a.f13980a[hdrTransformType.ordinal()];
        Lazy lazy = f13979a;
        if (i == 1) {
            return new ft9((SupportMode) lazy.getValue());
        }
        if (i == 2) {
            return new gt9((SupportMode) lazy.getValue());
        }
        throw new NoWhenBranchMatchedException();
    }

    @JvmStatic
    public static final boolean b() {
        int i = C0769a.b[((SupportMode) f13979a.getValue()).ordinal()];
        if (i == 1 || i == 2) {
            return true;
        }
        return false;
    }
}
