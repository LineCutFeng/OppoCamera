package com.oplus.aiunit.vision;

import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.appability.impl.AppAbilityBrokerImpl;
import com.oplus.gallery.photoeditor.widget.layout.TransformCapsuleStateView;
import com.oplus.supertext.ostatic.SuperTextStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class p01 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8292a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ p01(int i, Object obj, Object obj2) {
        this.f8292a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f8292a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                AppAbilityBrokerImpl.AbilityRecord abilityRecord = (AppAbilityBrokerImpl.AbilityRecord) obj2;
                AppAbilityBrokerImpl appAbilityBrokerImpl = (AppAbilityBrokerImpl) obj;
                Intrinsics.checkNotNullParameter(abilityRecord, "$abilityRecord");
                Intrinsics.checkNotNullParameter(appAbilityBrokerImpl, "this$0");
                abilityRecord.k = null;
                appAbilityBrokerImpl.e(abilityRecord);
                appAbilityBrokerImpl.g(abilityRecord);
                return;
            case 1:
                TransformCapsuleStateView.b((TransformCapsuleStateView) obj2, (COUISpringAnimation) obj);
                return;
            default:
                xud xud = (xud) obj2;
                SuperTextStatic.a aVar = (SuperTextStatic.a) obj;
                Intrinsics.checkNotNullParameter(aVar, "$callback");
                if (xud != null) {
                    aVar.a(xud);
                    return;
                } else {
                    aVar.onError(2000);
                    return;
                }
        }
    }
}
