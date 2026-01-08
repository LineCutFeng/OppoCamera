package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.hdh;
import com.oplus.gallery.cobox.components.PlaybackState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxPlaybackManager.kt */
/* loaded from: classes8.dex */
public final class tbh implements sbh {

    /* renamed from: a  reason: collision with root package name */
    public Function3<? super Integer, ? super PlaybackState, ? super ehm, Unit> f10280a = b.INSTANCE;
    public Function0<Unit> b = a.INSTANCE;

    /* compiled from: CoBoxPlaybackManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
        }
    }

    /* compiled from: CoBoxPlaybackManager.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function3<Integer, PlaybackState, ehm, Unit> {
        public static final b INSTANCE = new b();

        public b() {
            super(3);
        }

        public final void invoke(int i, PlaybackState playbackState, ehm ehm) {
            Intrinsics.checkNotNullParameter(playbackState, "<anonymous parameter 1>");
            Intrinsics.checkNotNullParameter(ehm, "<anonymous parameter 2>");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, PlaybackState playbackState, ehm ehm) {
            invoke(num.intValue(), playbackState, ehm);
            return Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.sbh
    public final void a(hdh.b.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "block");
        this.f10280a = aVar;
    }

    @Override // com.oplus.aiunit.vision.sbh
    public final void b(hdh.b.C0233b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "block");
        this.b = bVar;
    }
}
