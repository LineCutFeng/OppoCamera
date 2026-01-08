package com.oplus.aiunit.vision;

import java.io.PrintWriter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* compiled from: EmptySlidingWindow.kt */
/* loaded from: classes8.dex */
public final class c77 extends com.oplus.gallery.business_lib.timeline.viewmodel.a {

    /* compiled from: EmptySlidingWindow.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<com.oplus.gallery.framework.abilities.data.model.a<qlc>> {
        public static final a INSTANCE = new a();

        /* compiled from: EmptySlidingWindow.kt */
        /* renamed from: com.oplus.aiunit.vision.c77$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0125a extends com.oplus.gallery.framework.abilities.data.model.a<qlc> {
            public C0125a() {
                super(null, 1, null);
            }
        }

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final com.oplus.gallery.framework.abilities.data.model.a<qlc> invoke() {
            return new C0125a();
        }
    }

    public c77() {
        super(new x8j(null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, false, false, false, 0, 0, 1048575), a.INSTANCE, false);
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final void L(IntRange intRange, IntRange intRange2, IntRange intRange3) {
        Intrinsics.checkNotNullParameter(intRange, "itemRange");
        Intrinsics.checkNotNullParameter(intRange2, "blockRange");
        Intrinsics.checkNotNullParameter(intRange3, "nodeRange");
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final void k(PrintWriter printWriter) {
        Intrinsics.checkNotNullParameter(printWriter, "writer");
    }
}
