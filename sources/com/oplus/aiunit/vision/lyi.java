package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: ResourcingJobContext.kt */
/* loaded from: classes9.dex */
public final class lyi implements fcb {

    /* renamed from: a  reason: collision with root package name */
    public final k5a f6972a;

    /* compiled from: ResourcingJobContext.kt */
    /* loaded from: classes9.dex */
    public static final class a implements gga {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function0<Unit> f6973a;

        public a(Function0<Unit> function0) {
            this.f6973a = function0;
        }

        @Override // com.oplus.aiunit.vision.gga
        public final void onCancel() {
            this.f6973a.invoke();
        }
    }

    public lyi(k5a k5a) {
        this.f6972a = k5a;
    }

    @Override // com.oplus.aiunit.vision.fcb
    public final void a(Function0<Unit> function0) {
        Unit unit;
        k5a k5a = this.f6972a;
        if (k5a != null) {
            if (function0 == null) {
                k5a.c(null);
            } else {
                k5a.c(new a(function0));
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.e("ResourcingJobContext", "Cancelable is null when setCancelListener", null);
        }
    }

    @Override // com.oplus.aiunit.vision.fcb
    public final boolean isCancelled() {
        k5a k5a = this.f6972a;
        if (k5a == null || !k5a.isCancelled()) {
            return false;
        }
        return true;
    }
}
