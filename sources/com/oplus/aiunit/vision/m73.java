package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.x5a;
import com.oplus.appability.impl.AppAbilityBrokerImpl;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: CastAbilityImpl.kt */
@SourceDebugExtension({"SMAP\nCastAbilityImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CastAbilityImpl.kt\ncom/oplus/gallery/framework/abilities/cast/CastAbilityImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1#2:101\n*E\n"})
/* loaded from: classes9.dex */
public final class m73 extends fl implements q5a {
    public final m73 b = this;
    public x5a c;
    public m7a d;

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void G0(z1a z1a, a2a a2a) {
        u73 u73;
        un1 un1;
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.G0(z1a, a2a);
        kg8.e("CastAbilityImpl", "onLoad", null);
        m7a m7a = (m7a) ((AppAbilityBrokerImpl) z1a).c(m7a.class);
        this.d = m7a;
        if (m7a != null) {
            u73.b.getClass();
            Intrinsics.checkNotNullParameter(m7a, "configAbility");
            Intrinsics.checkNotNullParameter(m7a, "configAbility");
            Intrinsics.checkNotNullParameter(m7a, "configAbility");
            boolean z = false;
            try {
                Result.Companion companion = Result.Companion;
                Boolean l6 = m7a.l6("feature_is_support_cast_adaption", false);
                if (l6 != null) {
                    z = l6.booleanValue();
                }
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Throwable c = vp1.c(th);
                if (c != null) {
                    kg8.o("CastServiceDelegate", "isSupportAdaption err=", c);
                }
            }
            if (z) {
                un1 = new x73(m7a);
            } else {
                un1 = new v73();
            }
            u73 = new u73(un1);
        } else {
            u73 = null;
        }
        this.c = u73;
        Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new n83(null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.q5a
    public final x5a j6() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void s(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.s(z1a, a2a);
        kg8.e("CastAbilityImpl", "onUnload", null);
        x5a x5a = this.c;
        if (x5a != null) {
            x5a.a.a(x5a, false, true, 4);
        }
        x5a x5a2 = this.c;
        if (x5a2 != null) {
            x5a2.close();
        }
        this.c = null;
        m7a m7a = this.d;
        if (m7a != null) {
            m7a.close();
        }
        this.d = null;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
