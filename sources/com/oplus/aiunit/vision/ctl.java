package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.addon.osense.LongBgTaskQuotaManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class ctl implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2986a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ctl(Object obj, int i) {
        this.f2986a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f2986a;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                ktl ktl = (ktl) obj3;
                CoroutineScope coroutineScope = (CoroutineScope) obj;
                Continuation continuation = (Continuation) obj2;
                ktl.getClass();
                Object obj4 = LongBgTaskQuotaManager.f13303a;
                Context context = ktl.c;
                LongBgTaskQuotaManager.a(context, "TaskDispatcher.postCshotScanTask");
                qi8.b("MediaDbSync.postCShotScanTask", new Function0() { // from class: com.oplus.aiunit.vision.etl
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Object obj5;
                        ir2 ir2 = ktl.this.f;
                        ir2.getClass();
                        long currentTimeMillis = System.currentTimeMillis();
                        try {
                            Result.Companion companion = Result.Companion;
                            ir2.e();
                            ir2.d();
                            ir2.c();
                            StringBuilder sb = new StringBuilder("scan, all cost time: ");
                            kg8 kg8 = kg8.f6299a;
                            sb.append(System.currentTimeMillis() - currentTimeMillis);
                            kg8.e("CShotScanner", sb.toString(), null);
                            obj5 = Result.m99constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            obj5 = Result.m99constructorimpl(ResultKt.createFailure(th));
                        }
                        Throwable r7 = Result.m102exceptionOrNullimpl(obj5);
                        if (r7 != null) {
                            kg8.o("CShotScanner", "scan error: ", r7);
                        }
                        return null;
                    }
                });
                LongBgTaskQuotaManager.d(context, "TaskDispatcher.postCshotScanTask");
                return null;
            default:
                CoroutineScope coroutineScope2 = (CoroutineScope) obj;
                Continuation continuation2 = (Continuation) obj2;
                Object obj5 = r86.r0;
                tpi.b(((r86) obj3).c.getApplicationContext(), null, false, "EditablePhotoPage");
                return null;
        }
    }
}
