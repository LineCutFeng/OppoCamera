package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.uw3;
import com.oplus.gallery.cobox.components.PlaybackOrder;
import com.oplus.gallery.cobox.components.PlaybackState;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ConfigEventPort.kt */
/* loaded from: classes8.dex */
public final class v24 implements och {

    /* renamed from: a  reason: collision with root package name */
    public Function2<? super PlaybackOrder, ? super PlaybackOrder, Unit> f11073a = a.INSTANCE;
    public Function2<? super PlaybackState, ? super PlaybackState, Unit> b = b.INSTANCE;

    /* compiled from: ConfigEventPort.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function2<PlaybackOrder, PlaybackOrder, Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(2);
        }

        public final void invoke(PlaybackOrder playbackOrder, PlaybackOrder playbackOrder2) {
            Intrinsics.checkNotNullParameter(playbackOrder, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(playbackOrder2, "<anonymous parameter 1>");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(PlaybackOrder playbackOrder, PlaybackOrder playbackOrder2) {
            invoke(playbackOrder, playbackOrder2);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ConfigEventPort.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function2<PlaybackState, PlaybackState, Unit> {
        public static final b INSTANCE = new b();

        public b() {
            super(2);
        }

        public final void invoke(PlaybackState playbackState, PlaybackState playbackState2) {
            Intrinsics.checkNotNullParameter(playbackState, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(playbackState2, "<anonymous parameter 1>");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(PlaybackState playbackState, PlaybackState playbackState2) {
            invoke(playbackState, playbackState2);
            return Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.och
    public final void a(uw3.d.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.b = bVar;
    }

    @Override // com.oplus.aiunit.vision.och
    public final void b(uw3.d.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.f11073a = aVar;
    }

    public final void c(uw3.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "scope");
        dVar.invoke((uw3.d) this);
    }
}
