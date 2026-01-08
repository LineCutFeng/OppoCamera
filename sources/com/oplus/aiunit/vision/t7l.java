package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.r4o;
import com.oplus.gallery.photopager.d;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StateMachine.kt */
/* loaded from: classes10.dex */
public abstract class t7l {

    /* renamed from: a  reason: collision with root package name */
    public final d f10242a;
    public final vv7 b;
    public Result<? extends vv7> c;
    public boolean d;

    public t7l(d dVar, r4o.g gVar) {
        Intrinsics.checkNotNullParameter(dVar, "photoSlot");
        Intrinsics.checkNotNullParameter(gVar, "replyFor");
        this.f10242a = dVar;
        this.b = gVar;
    }

    public abstract void a(RuntimeException runtimeException);

    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "failedAction");
        a(new RuntimeException(str));
    }

    public boolean c() {
        return false;
    }

    public final boolean d() {
        if (this.c != null) {
            return true;
        }
        return false;
    }

    public abstract void e();

    public String toString() {
        boolean z;
        Object obj;
        Throwable r3;
        if (c()) {
            return "CANCELLED";
        }
        Result<? extends vv7> result = this.c;
        boolean z2 = true;
        if (result == null || !Result.m106isSuccessimpl(result.m108unboximpl())) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "SUCCESS";
        }
        Result<? extends vv7> result2 = this.c;
        if (result2 == null || !Result.m105isFailureimpl(result2.m108unboximpl())) {
            z2 = false;
        }
        if (!z2) {
            return "NO_REPLY";
        }
        StringBuilder sb = new StringBuilder("FAILED(");
        Result<? extends vv7> result3 = this.c;
        if (result3 == null || (r3 = Result.m102exceptionOrNullimpl(result3.m108unboximpl())) == null || (obj = r3.getCause()) == null) {
            obj = "";
        }
        sb.append(obj);
        sb.append(')');
        return sb.toString();
    }
}
