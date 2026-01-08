package com.oplus.gallery.cobox.hdr;

import com.oplus.aiunit.vision.yp1;
import com.oplus.gallery.cobox.hdr.SupportMode;
import com.oplus.ocs.camera.hdrtransform.HdrTransform;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxHdrTransformFactory.kt */
/* loaded from: classes8.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f13776a = LazyKt.lazy(b.INSTANCE);

    /* compiled from: CoBoxHdrTransformFactory.kt */
    /* renamed from: com.oplus.gallery.cobox.hdr.a$a  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public /* synthetic */ class C0715a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13777a;

        static {
            int[] iArr = new int[HdrTransformType.values().length];
            try {
                iArr[HdrTransformType.GPU.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f13777a = iArr;
            int[] iArr2 = new int[SupportMode.values().length];
            try {
                iArr2[SupportMode.COBOX_PlLATFORM.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[SupportMode.COBOX_BUILTIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: CoBoxHdrTransformFactory.kt */
    /* loaded from: classes8.dex */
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
}
