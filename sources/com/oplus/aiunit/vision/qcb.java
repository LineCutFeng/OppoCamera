package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: JointHelper.kt */
/* loaded from: classes11.dex */
public final class qcb implements oom {

    /* compiled from: JointHelper.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $code;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$code = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[handleTimelineCreation] onError, code: " + this.$code;
        }
    }

    @Override // com.oplus.aiunit.vision.oom
    public final void a(mom mom) {
        e0b e0b = ocb.c;
        if (e0b != null) {
            e0b.e(mom);
        }
    }

    @Override // com.oplus.aiunit.vision.oom
    public final void onError(int i) {
        kg8.s("JointHelper", 3, null, new a(i), 4);
        e0b e0b = ocb.c;
        if (e0b != null) {
            e0b.b();
        }
    }

    @Override // com.oplus.aiunit.vision.oom
    public final void onFinish() {
        e0b e0b = ocb.c;
        if (e0b != null) {
            e0b.b();
        }
    }

    @Override // com.oplus.aiunit.vision.oom
    public final void onProgress(int i) {
        e0b e0b = ocb.c;
        if (e0b != null) {
            e0b.h = i;
        }
    }
}
