package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.InputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: UriDecodeSourceImpl.kt */
/* loaded from: classes8.dex */
public final class e7n implements t85 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f3572a;
    public final Uri b;

    /* compiled from: UriDecodeSourceImpl.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getInputStream] failed";
        }
    }

    /* compiled from: UriDecodeSourceImpl.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getSourceSize] failed";
        }
    }

    public e7n(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.f3572a = context;
        this.b = uri;
    }

    @Override // com.oplus.aiunit.vision.t85
    public final InputStream a() {
        try {
            Result.Companion companion = Result.Companion;
            return this.f3572a.getContentResolver().openInputStream(this.b);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            if (vp1.c(th) != null) {
                kg8.s("UriDecodeSourceImpl", 3, null, a.INSTANCE, 4);
            }
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.t85
    public final long b() {
        Object obj;
        ParcelFileDescriptor openFileDescriptor;
        try {
            Result.Companion companion = Result.Companion;
            openFileDescriptor = this.f3572a.getContentResolver().openFileDescriptor(this.b, "r");
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (openFileDescriptor != null) {
            long statSize = openFileDescriptor.getStatSize();
            CloseableKt.closeFinally(openFileDescriptor, null);
            return statSize;
        }
        obj = Result.m99constructorimpl(null);
        if (Result.m102exceptionOrNullimpl(obj) == null) {
            return 0;
        }
        kg8.s("UriDecodeSourceImpl", 3, null, b.INSTANCE, 4);
        return 0;
    }
}
