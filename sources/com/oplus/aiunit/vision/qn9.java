package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.o7l;
import com.oplus.appability.impl.AppAbilityBrokerImpl;
import com.oplus.gallery.framework.abilities.hardware.HardwarePowerImpl;
import com.oplus.gallery.framework.abilities.hardware.IDisplay;
import com.oplus.gallery.framework.abilities.hardware.audio.b;
import com.oplus.gallery.framework.abilities.hardware.f;
import com.oplus.gallery.framework.abilities.hardware.g;
import com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HardwareAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class qn9 extends fl implements pba {
    public final Context b;
    public m7a c;
    public final qn9 d = this;
    public g e;
    public IDisplay f;
    public v3a g;
    public f h;

    public qn9(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void G0(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.G0(z1a, a2a);
        this.c = (m7a) ((AppAbilityBrokerImpl) z1a).c(m7a.class);
        this.e = new HardwarePowerImpl();
        m7a m7a = this.c;
        Context context = this.b;
        this.h = new f(context, m7a);
        this.g = new b(context, this.c);
        this.f = new xn9(context, this.c);
    }

    @Override // com.oplus.aiunit.vision.pba
    public final g a7() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.pba
    public final v3a getVolume() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.pba
    public final IDisplay p0() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void s(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.s(z1a, a2a);
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.close();
        }
        this.c = null;
        this.e = null;
        f fVar = this.h;
        if (fVar != null) {
            af2 h = fVar.h();
            h.getClass();
            kg8.A("BrightenSessionManager", "Close session manager now, release resources.");
            com.oplus.gallery.framework.abilities.hardware.hdr.g gVar = h.d;
            ze2 ze2 = gVar.e;
            ze2.getClass();
            kg8.A("BrightenSessionIndexFactory", "Release all the resources.");
            ze2.b.clear();
            ConcurrentHashMap<Integer, MultiBrightenAreaStateMachine> concurrentHashMap = gVar.d;
            Collection<MultiBrightenAreaStateMachine> values = concurrentHashMap.values();
            Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
            for (MultiBrightenAreaStateMachine multiBrightenAreaStateMachine : CollectionsKt.toList(values)) {
                o7l.c cVar = multiBrightenAreaStateMachine.b;
                if (cVar != null) {
                    cVar.sendMessage(cVar.obtainMessage(-1, o7l.c.r));
                }
            }
            concurrentHashMap.clear();
            h.q().clear();
        }
        this.h = null;
        this.f = null;
        v3a v3a = this.g;
        if (v3a != null) {
            v3a.close();
        }
        this.g = null;
    }

    @Override // com.oplus.aiunit.vision.pba
    public final f v5() {
        return this.h;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
