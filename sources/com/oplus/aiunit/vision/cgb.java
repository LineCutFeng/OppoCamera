package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import java.lang.reflect.Method;
import kotlin.KotlinNullPointerException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.apache.commons.io.FilenameUtils;
import retrofit2.HttpException;

/* compiled from: KotlinExtensions.kt */
/* loaded from: classes3.dex */
public final class cgb implements ax2<Object> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CancellableContinuation f2786a;

    public cgb(CancellableContinuationImpl cancellableContinuationImpl) {
        this.f2786a = cancellableContinuationImpl;
    }

    @Override // com.oplus.aiunit.vision.ax2
    public final void onFailure(xv2<Object> xv2, Throwable th) {
        Intrinsics.checkParameterIsNotNull(xv2, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkParameterIsNotNull(th, "t");
        Result.Companion companion = Result.Companion;
        this.f2786a.resumeWith(Result.m99constructorimpl(ResultKt.createFailure(th)));
    }

    @Override // com.oplus.aiunit.vision.ax2
    public final void onResponse(xv2<Object> xv2, nyi<Object> nyi) {
        Intrinsics.checkParameterIsNotNull(xv2, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkParameterIsNotNull(nyi, "response");
        boolean b = nyi.b();
        CancellableContinuation cancellableContinuation = this.f2786a;
        if (b) {
            Object obj = nyi.b;
            if (obj == null) {
                Object tag = xv2.request().tag(g9b.class);
                if (tag == null) {
                    Intrinsics.throwNpe();
                }
                Intrinsics.checkExpressionValueIsNotNull(tag, "call.request().tag(Invocation::class.java)!!");
                Method method = ((g9b) tag).f4478a;
                StringBuilder sb = new StringBuilder("Response from ");
                Intrinsics.checkExpressionValueIsNotNull(method, "method");
                Class<?> declaringClass = method.getDeclaringClass();
                Intrinsics.checkExpressionValueIsNotNull(declaringClass, "method.declaringClass");
                sb.append(declaringClass.getName());
                sb.append(FilenameUtils.EXTENSION_SEPARATOR);
                sb.append(method.getName());
                sb.append(" was null but response body type was declared as non-null");
                KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException(sb.toString());
                Result.Companion companion = Result.Companion;
                cancellableContinuation.resumeWith(Result.m99constructorimpl(ResultKt.createFailure(kotlinNullPointerException)));
                return;
            }
            cancellableContinuation.resumeWith(Result.m99constructorimpl(obj));
            return;
        }
        HttpException httpException = new HttpException(nyi);
        Result.Companion companion2 = Result.Companion;
        cancellableContinuation.resumeWith(Result.m99constructorimpl(ResultKt.createFailure(httpException)));
    }
}
