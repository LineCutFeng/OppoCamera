package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreviewAnimControllerImpl.kt */
/* loaded from: classes11.dex */
public final class xsh implements jla {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ rsh f12253a;

    /* compiled from: PreviewAnimControllerImpl.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $position;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j) {
            super(0);
            this.$position = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onSeekingTimelinePosition] position=" + this.$position;
        }
    }

    public xsh(rsh rsh) {
        this.f12253a = rsh;
    }

    @Override // com.oplus.aiunit.vision.jla
    public final void a(long j) {
        kg8.c("PreviewAnimControllerImpl", 3, new a(j));
        this.f12253a.f = true;
    }
}
