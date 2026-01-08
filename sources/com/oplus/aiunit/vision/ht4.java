package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.q38;
import java.io.Closeable;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ContentTransform.kt */
/* loaded from: classes8.dex */
public final class ht4 implements Closeable {
    public static final LinkedList e = new LinkedList();

    /* renamed from: a  reason: collision with root package name */
    public final q38 f5217a;
    public final q38 b;
    public final q38 c;
    public final q38 d;

    /* compiled from: ContentTransform.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        public static void a(ht4 ht4) {
            Intrinsics.checkNotNullParameter(ht4, "<this>");
            LinkedList linkedList = ht4.e;
            synchronized (linkedList) {
                if (linkedList.size() < 64) {
                    linkedList.offer(ht4);
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public ht4() {
        this(0);
    }

    public final void a() {
        q38 q38 = this.f5217a;
        q38.n0(0.0f);
        q38.t0(0.0f);
        q38.G0(0.0f);
        q38.X(1.0f);
        q38 q382 = this.b;
        q382.n0(1.0f);
        q382.t0(0.0f);
        q382.G0(0.0f);
        q382.X(1.0f);
        q38 q383 = this.c;
        q383.n0(0.0f);
        q383.t0(1.0f);
        q383.G0(0.0f);
        q383.X(1.0f);
        q38 q384 = this.d;
        q384.n0(1.0f);
        q384.t0(1.0f);
        q384.G0(0.0f);
        q384.X(1.0f);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a.a(this);
    }

    @Override // java.lang.Object
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ht4)) {
            return false;
        }
        ht4 ht4 = (ht4) obj;
        if (Intrinsics.areEqual(this.f5217a, ht4.f5217a) && Intrinsics.areEqual(this.b, ht4.b) && Intrinsics.areEqual(this.c, ht4.c) && Intrinsics.areEqual(this.d, ht4.d)) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Object
    public final int hashCode() {
        int hashCode = this.b.hashCode();
        int hashCode2 = this.c.hashCode();
        return this.d.hashCode() + ((hashCode2 + ((hashCode + (this.f5217a.hashCode() * 31)) * 31)) * 31);
    }

    @Override // java.lang.Object
    public final String toString() {
        return "ContentPose(leftTop=" + this.f5217a + ", rightTop=" + this.b + ", leftBottom=" + this.c + ", rightBottom=" + this.d + ")";
    }

    public ht4(int i) {
        LinkedList linkedList = q38.c;
        q38 d = q38.a.d(0.0f, 0.0f, 7);
        q38 d2 = q38.a.d(0.0f, 0.0f, 7);
        q38 d3 = q38.a.d(0.0f, 0.0f, 7);
        q38 d4 = q38.a.d(0.0f, 0.0f, 7);
        Intrinsics.checkNotNullParameter(d, "leftTop");
        Intrinsics.checkNotNullParameter(d2, "rightTop");
        Intrinsics.checkNotNullParameter(d3, "leftBottom");
        Intrinsics.checkNotNullParameter(d4, "rightBottom");
        this.f5217a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
    }
}
