package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.eoa;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.n55;
import com.oplus.aiunit.vision.qlc;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class a2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ j this$0;

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[unregisterObservers] failed to unregister dataSession , cause dataSession is null";
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[unregisterObservers] failed to unregister taskManagerAbility , cause taskManagerAbility is null";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a2(j jVar) {
        super(0);
        this.this$0 = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Unit unit;
        this.this$0.c.J().f.removeObserver(this.this$0.s);
        this.this$0.c.S().T.removeObserver(this.this$0.t);
        j jVar = this.this$0;
        n55<qlc> n55 = jVar.l;
        Unit unit2 = null;
        if (n55 != null) {
            n55.f(jVar.n);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.x("PhotoDataLoadingViewModel", 3, a.INSTANCE);
        }
        eoa m = j.m(this.this$0);
        if (m != null) {
            m.W3(j.j(this.this$0));
            unit2 = Unit.INSTANCE;
        }
        if (unit2 == null) {
            kg8.x("PhotoDataLoadingViewModel", 3, b.INSTANCE);
        }
    }
}
