package com.oplus.aiunit.vision;

import com.oplus.media.OplusHeifConverter;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.InputStream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: HeifConverterWrapper.kt */
/* loaded from: classes6.dex */
public final class ww9 {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f11880a = LazyKt.lazy(new a(this));

    /* compiled from: HeifConverterWrapper.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<OplusHeifConverter> {
        final /* synthetic */ ww9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ww9 ww9) {
            super(0);
            this.this$0 = ww9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final OplusHeifConverter invoke() {
            Object obj;
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl(new OplusHeifConverter());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                q8j.f("HeifConverterWrapper", "init heifConverter, e:", r0);
            }
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            return (OplusHeifConverter) obj;
        }
    }

    public final void a() {
        Object obj;
        Boolean bool;
        try {
            Result.Companion companion = Result.Companion;
            OplusHeifConverter f = f();
            if (f != null) {
                bool = Boolean.valueOf(f.createDecoder());
            } else {
                bool = null;
            }
            obj = Result.m99constructorimpl(bool);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            q8j.f("HeifConverterWrapper", "createDecoder, e:", r2);
        }
    }

    public final zw9 b(InputStream inputStream, int i, boolean z) {
        Object obj;
        zw9 zw9;
        OplusHeifConverter.HeifDecodedFrame decode;
        zw9 zw92 = null;
        try {
            Result.Companion companion = Result.Companion;
            OplusHeifConverter f = f();
            if (f == null || (decode = f.decode(inputStream, i, z)) == null) {
                zw9 = null;
            } else {
                Intrinsics.checkNotNull(decode);
                zw9 = new zw9(decode);
            }
            obj = Result.m99constructorimpl(zw9);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            q8j.f("HeifConverterWrapper", "decode,InputStream e:", r3);
        }
        if (!Result.m105isFailureimpl(obj)) {
            zw92 = obj;
        }
        return zw92;
    }

    public final void c() {
        Object obj;
        Boolean bool;
        try {
            Result.Companion companion = Result.Companion;
            OplusHeifConverter f = f();
            if (f != null) {
                bool = Boolean.valueOf(f.destroyDecoder());
            } else {
                bool = null;
            }
            obj = Result.m99constructorimpl(bool);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            q8j.f("HeifConverterWrapper", "destroyDecoder, e:", r2);
        }
    }

    public final int d(FileDescriptor fileDescriptor) {
        Integer num;
        int i;
        try {
            Result.Companion companion = Result.Companion;
            OplusHeifConverter f = f();
            if (f != null) {
                i = f.getFormat(fileDescriptor);
            } else {
                i = 0;
            }
            num = Result.m99constructorimpl(Integer.valueOf(i));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            num = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(num);
        if (r4 != null) {
            q8j.f("HeifConverterWrapper", "getFormat,FileDescriptor e:", r4);
        }
        if (Result.m105isFailureimpl(num)) {
            num = 0;
        }
        return ((Number) num).intValue();
    }

    public final int e(FileInputStream fileInputStream) {
        Integer num;
        int i;
        try {
            Result.Companion companion = Result.Companion;
            OplusHeifConverter f = f();
            if (f != null) {
                i = f.getFormat(fileInputStream);
            } else {
                i = 0;
            }
            num = Result.m99constructorimpl(Integer.valueOf(i));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            num = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(num);
        if (r4 != null) {
            q8j.f("HeifConverterWrapper", "getFormat,InputStream e:", r4);
        }
        if (Result.m105isFailureimpl(num)) {
            num = 0;
        }
        return ((Number) num).intValue();
    }

    public final OplusHeifConverter f() {
        return (OplusHeifConverter) this.f11880a.getValue();
    }
}
