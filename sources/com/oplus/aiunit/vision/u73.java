package com.oplus.aiunit.vision;

import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.sig;
import com.oplus.gallery.photo_page.ui.section.castingsection.b;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CastAbilityImpl.kt */
@VisibleForTesting(otherwise = 2)
/* loaded from: classes9.dex */
public final class u73 implements x5a {
    public static final a b = new a();

    /* renamed from: a  reason: collision with root package name */
    public final x5a f10685a;

    /* compiled from: CastAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a {
    }

    public u73(un1 un1) {
        this.f10685a = un1;
    }

    @Override // com.oplus.aiunit.vision.x5a
    public final void C3(Function0 function0, boolean z, boolean z2) {
        this.f10685a.C3(function0, z, z2);
    }

    @Override // com.oplus.aiunit.vision.x5a
    public final void C6(r5a r5a, Function3<? super Integer, ? super r5a, ? super String, Unit> function3) {
        Intrinsics.checkNotNullParameter(r5a, TrackHelper.KEY_ACTION_NAME);
        this.f10685a.C6(r5a, function3);
    }

    @Override // com.oplus.aiunit.vision.x5a
    public final boolean L5() {
        return this.f10685a.L5();
    }

    @Override // com.oplus.aiunit.vision.x5a
    public final void M(sig.g gVar) {
        this.f10685a.M(gVar);
    }

    @Override // com.oplus.aiunit.vision.x5a
    public final void U5(b bVar, boolean z) {
        Intrinsics.checkNotNullParameter(bVar, "listener");
        this.f10685a.U5(bVar, z);
    }

    @Override // com.oplus.aiunit.vision.x5a
    public final void Z0(sig.e eVar) {
        this.f10685a.Z0(eVar);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f10685a.close();
    }

    @Override // com.oplus.aiunit.vision.x5a
    public final void j0() {
        this.f10685a.j0();
    }

    @Override // com.oplus.aiunit.vision.x5a
    public final boolean k8(t5a t5a) {
        Intrinsics.checkNotNullParameter(t5a, "castDevice");
        return this.f10685a.k8(t5a);
    }

    @Override // com.oplus.aiunit.vision.x5a
    public final void l5(z5a z5a) {
        Intrinsics.checkNotNullParameter(z5a, "listener");
        this.f10685a.l5(z5a);
    }

    @Override // com.oplus.aiunit.vision.x5a
    public final void m1() {
        this.f10685a.m1();
    }

    @Override // com.oplus.aiunit.vision.x5a
    public final boolean m5(String str) {
        Intrinsics.checkNotNullParameter(str, "featureName");
        return this.f10685a.m5(str);
    }

    @Override // com.oplus.aiunit.vision.x5a
    public final boolean p(int i) {
        return this.f10685a.p(i);
    }

    @Override // com.oplus.aiunit.vision.x5a
    public final void q(t5a t5a) {
        Intrinsics.checkNotNullParameter(t5a, "castDevice");
        this.f10685a.q(t5a);
    }

    @Override // com.oplus.aiunit.vision.x5a
    public final void q6(sig.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "listener");
        this.f10685a.q6(fVar);
    }

    @Override // com.oplus.aiunit.vision.x5a
    public final void stopSearch() {
        this.f10685a.stopSearch();
    }

    @Override // com.oplus.aiunit.vision.x5a
    public final void v3(z5a z5a) {
        Intrinsics.checkNotNullParameter(z5a, "listener");
        this.f10685a.v3(z5a);
    }

    @Override // com.oplus.aiunit.vision.x5a
    public final void w3(sig.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "listener");
        this.f10685a.w3(fVar);
    }

    @Override // com.oplus.aiunit.vision.x5a
    public final boolean w5() {
        return this.f10685a.w5();
    }
}
