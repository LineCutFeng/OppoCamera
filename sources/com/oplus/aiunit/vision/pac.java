package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.aiunit.vision.pri;
import com.oplus.aiunit.vision.tii;
import com.oplus.aiunit.vision.wtl;
import com.oplus.aiunit.vision.xtl;
import java.time.Duration;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;

/* compiled from: MaskTechnology.kt */
@SourceDebugExtension({"SMAP\nMaskTechnology.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaskTechnology.kt\ncom/oplus/gallery/cobox/technologies/MaskTechnology\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,119:1\n1#2:120\n*E\n"})
/* loaded from: classes8.dex */
public final class pac extends wtl<oac> {
    public oac e;
    public final bac f;

    /* compiled from: MaskTechnology.kt */
    /* loaded from: classes8.dex */
    public final class a implements oac, wtl.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ wtl.a f8406a;
        public final /* synthetic */ pac b;

        public a(pac pac, xtl.c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "delegateScope");
            this.b = pac;
            this.f8406a = cVar;
            bac bac = pac.f;
        }

        @Override // com.oplus.aiunit.vision.oac
        public final void a(int i) {
            bac bac = this.b.f;
            bac.getClass();
            bac.x.setValue(bac, bac.A[3], Integer.valueOf(i));
        }

        @Override // com.oplus.aiunit.vision.oac
        public final void b(int i) {
            bac bac = this.b.f;
            bac.getClass();
            bac.w.setValue(bac, bac.A[2], Integer.valueOf(i));
        }

        @Override // com.oplus.aiunit.vision.oac
        public final void clear() {
            bac bac = this.b.f;
            bac.getClass();
            KProperty<?>[] kPropertyArr = bac.A;
            KProperty<?> kProperty = kPropertyArr[0];
            LinkedList linkedList = tii.d;
            ((tii) bac.u.getValue(bac, kProperty)).e3(tii.b.a());
            bac.q().e3(tii.b.a());
            bac.w.setValue(bac, kPropertyArr[2], 0);
            bac.x.setValue(bac, kPropertyArr[3], 0);
            bac.y.setValue(bac, kPropertyArr[4], null);
        }

        @Override // com.oplus.aiunit.vision.oac
        public final tii getBound() {
            return this.b.f.q();
        }

        @Override // com.oplus.aiunit.vision.oac
        public final void m(vyl vyl) {
            bac bac = this.b.f;
            bac.getClass();
            bac.y.setValue(bac, bac.A[4], vyl);
        }

        @Override // com.oplus.aiunit.vision.wtl.a
        public final pri.i r(Duration duration) {
            Intrinsics.checkNotNullParameter(duration, RequestParamConstant.PARAM_KEY_TIME_OUT);
            return this.f8406a.r(duration);
        }

        @Override // com.oplus.aiunit.vision.wtl.a
        public final pri.i y(asi asi) {
            Intrinsics.checkNotNullParameter(asi, TypedValues.AttributesType.S_TARGET);
            return this.f8406a.y(asi);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pac(xj9 xj9) {
        super(xj9);
        Intrinsics.checkNotNullParameter(xj9, "gxRuntime");
        this.f = new bac(xj9);
    }

    @Override // com.oplus.aiunit.vision.wtl
    public final List<pri> a() {
        return CollectionsKt.listOf(this.f);
    }

    @Override // com.oplus.aiunit.vision.wtl
    public final wtl.a c(xtl.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "delegateScope");
        a aVar = new a(this, cVar);
        new MutablePropertyReference0Impl(this) { // from class: com.oplus.aiunit.vision.qac
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                oac oac = ((pac) this.receiver).e;
                if (oac != null) {
                    return oac;
                }
                Intrinsics.throwUninitializedPropertyAccessException("maskRenderingScope");
                return null;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((pac) this.receiver).e = (oac) obj;
            }
        }.set(aVar);
        return aVar;
    }
}
