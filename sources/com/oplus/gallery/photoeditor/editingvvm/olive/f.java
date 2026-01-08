package com.oplus.gallery.photoeditor.editingvvm.olive;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.cbh;
import com.oplus.aiunit.vision.gmd;
import com.oplus.aiunit.vision.gq;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mpa;
import com.oplus.aiunit.vision.vpa;
import com.oplus.aiunit.vision.wr3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.LongRange;

/* compiled from: OlivePreviewController.kt */
@SourceDebugExtension({"SMAP\nOlivePreviewController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OlivePreviewController.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OlivePreviewController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,228:1\n1#2:229\n1#2:232\n1611#3:230\n1855#3:231\n1856#3:233\n1612#3:234\n1855#3,2:235\n*S KotlinDebug\n*F\n+ 1 OlivePreviewController.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OlivePreviewController\n*L\n103#1:232\n103#1:230\n103#1:231\n103#1:233\n103#1:234\n147#1:235,2\n*E\n"})
/* loaded from: classes10.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final vpa f14883a;
    public final mpa b;
    public final gmd<Unit> c;
    public final ArrayList d = new ArrayList();
    public int e;
    public volatile long f;

    /* compiled from: OlivePreviewController.kt */
    /* loaded from: classes10.dex */
    public static final class a {
        @SerializedName("desc")

        /* renamed from: a  reason: collision with root package name */
        private final String f14884a = null;
        @SerializedName("frameInterpolationInfo")
        private final List<Long> b = null;
        @SerializedName("version")
        private final Integer c = null;

        public final List<Long> a() {
            return this.b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f14884a, aVar.f14884a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2;
            String str = this.f14884a;
            int i3 = 0;
            if (str == null) {
                i = 0;
            } else {
                i = str.hashCode();
            }
            int i4 = i * 31;
            List<Long> list = this.b;
            if (list == null) {
                i2 = 0;
            } else {
                i2 = list.hashCode();
            }
            int i5 = (i4 + i2) * 31;
            Integer num = this.c;
            if (num != null) {
                i3 = num.hashCode();
            }
            return i5 + i3;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("InterpolationInfo(desc=");
            sb.append(this.f14884a);
            sb.append(", frameInterpolationInfo=");
            sb.append(this.b);
            sb.append(", version=");
            return wr3.b(sb, this.c, ')');
        }
    }

    public f(vpa vpa, mpa mpa, gmd<Unit> gmd) {
        Intrinsics.checkNotNullParameter(vpa, "vvmBus");
        this.f14883a = vpa;
        this.b = mpa;
        this.c = gmd;
    }

    public final void a(boolean z) {
        gmd<Unit> gmd = this.c;
        if (gmd != null) {
            gmd.a(Boolean.valueOf(!z));
        }
    }

    public final long b(long j, boolean z) {
        cbh Q;
        Iterator it = this.d.iterator();
        long j2 = j;
        while (it.hasNext()) {
            LongRange longRange = (LongRange) it.next();
            if (longRange.contains(j2)) {
                j2 = longRange.getFirst() - ((long) this.e);
                if (j2 <= 0) {
                    j2 = 0;
                }
                StringBuilder a2 = gq.a("fixSeekTimeIfNeed: before=", j, "  after=");
                a2.append(j2);
                kg8.A("OlivePreviewController", a2.toString());
            }
        }
        mpa mpa = this.b;
        if (!(mpa == null || (Q = mpa.Q()) == null)) {
            Q.t0(TimeUnit.MILLISECONDS.toMicros(j2), z);
        }
        return j2;
    }
}
