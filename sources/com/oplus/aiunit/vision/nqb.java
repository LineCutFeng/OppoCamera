package com.oplus.aiunit.vision;

import com.oplus.cutoutEffect.VFXTextureView;
import com.oplus.gallery.photo_page.ui.section.liftandshift.EffectState;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LnSEffectImpl.kt */
/* loaded from: classes9.dex */
public final class nqb implements VFXTextureView.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ rqb f7719a;

    /* compiled from: LnSEffectImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onInitFinish]";
        }
    }

    public nqb(rqb rqb) {
        this.f7719a = rqb;
    }

    @Override // com.oplus.cutoutEffect.VFXTextureView.a
    public final void a() {
        kg8.i("LnSEffectImpl_Domestic", a.INSTANCE, 2);
        rqb rqb = this.f7719a;
        ReentrantLock reentrantLock = rqb.s;
        reentrantLock.lock();
        try {
            rqb.p = EffectState.INIT_FINISHED;
            rqb.t.signalAll();
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }
}
