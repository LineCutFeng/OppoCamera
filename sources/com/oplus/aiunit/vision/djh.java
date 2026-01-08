package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PopoutTransformCalculator.kt */
@SourceDebugExtension({"SMAP\nPopoutTransformCalculator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PopoutTransformCalculator.kt\ncom/oplus/gallery/collagepage/viewmodel/popout/PopoutTransformCalculator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,164:1\n1855#2,2:165\n*S KotlinDebug\n*F\n+ 1 PopoutTransformCalculator.kt\ncom/oplus/gallery/collagepage/viewmodel/popout/PopoutTransformCalculator\n*L\n47#1:165,2\n*E\n"})
/* loaded from: classes8.dex */
public final class djh {

    /* renamed from: a  reason: collision with root package name */
    public final List<ejh> f3304a = CollectionsKt.listOf(new fjh());

    /* compiled from: PopoutTransformCalculator.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        public static final a d = new a(0.0f, 0.0f, 0.0f);

        /* renamed from: a  reason: collision with root package name */
        public final float f3305a;
        public final float b;
        public final float c;

        public a(float f, float f2, float f3) {
            this.f3305a = f;
            this.b = f2;
            this.c = f3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Float.compare(this.f3305a, aVar.f3305a) == 0 && Float.compare(this.b, aVar.b) == 0 && Float.compare(this.c, aVar.c) == 0) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Float.hashCode(this.c) + ym4.a(this.b, Float.hashCode(this.f3305a) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("PopoutTransform(scale=");
            sb.append(this.f3305a);
            sb.append(", axisX=");
            sb.append(this.b);
            sb.append(", axisY=");
            return tue.b(sb, this.c, ')');
        }
    }
}
