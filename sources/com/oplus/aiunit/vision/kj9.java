package com.oplus.aiunit.vision;

import androidx.hardware.SyncFenceCompat;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GxFrameDesc.kt */
/* loaded from: classes8.dex */
public final class kj9 implements si9 {
    public static final LinkedList d = new LinkedList();

    /* renamed from: a  reason: collision with root package name */
    public long f6348a;
    public SyncFenceCompat b;
    public boolean c;

    /* compiled from: GxFrameDesc.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        public static kj9 a() {
            kj9 kj9;
            LinkedList linkedList = kj9.d;
            synchronized (linkedList) {
                kj9 = (kj9) linkedList.poll();
                if (kj9 == null) {
                    kj9 = new kj9(0);
                } else {
                    Intrinsics.checkNotNull(kj9);
                }
                kj9.c = false;
                kj9.f6348a = 0;
                kj9.b = null;
            }
            return kj9;
        }
    }

    public kj9() {
        this(0);
    }

    @Override // com.oplus.aiunit.vision.si9
    public final long a() {
        return this.f6348a;
    }

    @Override // com.oplus.aiunit.vision.si9
    public final void b(long j) {
        this.f6348a = j;
    }

    @Override // com.oplus.aiunit.vision.si9
    public final SyncFenceCompat c() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.si9
    public final void recycle() {
        Intrinsics.checkNotNullParameter(this, "frameDesc");
        LinkedList linkedList = d;
        synchronized (linkedList) {
            if (!this.c) {
                this.c = true;
                if (linkedList.size() < 2) {
                    linkedList.offer(this);
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public kj9(int i) {
        this.f6348a = 0;
        this.b = null;
    }
}
