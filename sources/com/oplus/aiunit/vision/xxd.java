package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveDecoderExt.kt */
@SourceDebugExtension({"SMAP\nOliveDecoderExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveDecoderExt.kt\ncom/oplus/gallery/cobox/codec/livephoto/OliveDecoderExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n66#1,4:75\n70#1:80\n1#2:79\n*S KotlinDebug\n*F\n+ 1 OliveDecoderExt.kt\ncom/oplus/gallery/cobox/codec/livephoto/OliveDecoderExtKt\n*L\n41#1:75,4\n41#1:80\n*E\n"})
/* loaded from: classes8.dex */
public final class xxd {

    /* compiled from: OliveDecoderExt.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ i0d $microVideo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(i0d i0d) {
            super(0);
            this.$microVideo = i0d;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            i0d i0d = this.$microVideo;
            long j = i0d.b;
            long j2 = i0d.c;
            StringBuilder a2 = gq.a("[isLivePhoto], illegal microVideo offset:", j, " or length:");
            a2.append(j2);
            return a2.toString();
        }
    }

    /* compiled from: OliveDecoderExt.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Uri $uri;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Uri uri) {
            super(0);
            this.$uri = uri;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Uri uri = this.$uri;
            return "[isLivePhoto], Failed to create AndroidOliveDecode for URI: " + uri + ". File may not exist or be corrupted";
        }
    }

    public static final boolean a(Context context, Uri uri) {
        Object obj;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(gv0.d(context, uri));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        boolean z2 = false;
        if (r1 == null) {
            Intrinsics.checkNotNullExpressionValue(obj, "getOrElse(...)");
            gv0 gv0 = (gv0) obj;
            try {
                Object r12 = Result.m99constructorimpl(gv0.b());
                Throwable r4 = Result.m102exceptionOrNullimpl(r12);
                if (r4 != null) {
                    cj.c("OliveDecodeExt", r4, wxd.INSTANCE);
                }
                Long l = null;
                if (Result.m105isFailureimpl(r12)) {
                    r12 = null;
                }
                npd npd = (npd) r12;
                if (npd == null) {
                    gv0.i();
                    return false;
                }
                i0d i0d = npd.h;
                if (i0d == null) {
                    gv0.i();
                    return false;
                }
                if (i0d.b >= 0 && i0d.c > 0) {
                    Long valueOf = Long.valueOf(h7n.a(context, uri));
                    if (valueOf.longValue() != -1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        l = valueOf;
                    }
                    if (l != null) {
                        if (i0d.b + i0d.c <= l.longValue()) {
                            z2 = true;
                        }
                        gv0.i();
                        return z2;
                    }
                    gv0.i();
                    return false;
                }
                cj.g("OliveDecodeExt", null, new a(i0d));
                gv0.i();
                return false;
            }
        } else {
            cj.c("OliveDecodeExt", r1, new b(uri));
            return false;
        }
    }
}
