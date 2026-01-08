package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import com.oplus.aiunit.vision.r9g;
import com.oplus.gallery.standard_lib.codec.videoframe.DecoderType;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MeicamRetrieverCapturing.kt */
/* loaded from: classes9.dex */
public final class oqc implements o5a {

    /* renamed from: a  reason: collision with root package name */
    public final Handler f8168a;
    public final qrc b;

    public oqc(Context context, Uri uri, Handler handler, DecoderType decoderType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(decoderType, "decoderType");
        this.f8168a = handler;
        qrc qrc = new qrc(decoderType);
        qrc.setDataSource(context, uri);
        this.b = qrc;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.b.close();
    }

    @Override // com.oplus.aiunit.vision.o5a
    public final void m8(long j, r9g.a aVar) {
        Object obj;
        Bitmap bitmap;
        Object obj2;
        Intrinsics.checkNotNullParameter(aVar, "onCaptured");
        try {
            Result.Companion companion = Result.Companion;
            dsa c = this.b.c(-1, j);
            if (c != null) {
                bitmap = c.f;
            } else {
                bitmap = null;
            }
            Handler handler = this.f8168a;
            if (handler != null) {
                obj2 = Boolean.valueOf(handler.post(new Runnable(bitmap, aVar) { // from class: com.oplus.aiunit.vision.nqc

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ Function1 f7720a;
                    public final /* synthetic */ Bitmap b;

                    {
                        this.f7720a = r2;
                        this.b = r1;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        Function1 function1 = this.f7720a;
                        Intrinsics.checkNotNullParameter(function1, "$onCaptured");
                        function1.invoke(this.b);
                    }
                }));
            } else {
                aVar.invoke((r9g.a) bitmap);
                obj2 = Unit.INSTANCE;
            }
            obj = Result.m99constructorimpl(obj2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            kg8.o("MeicamRetrieverCapturing", "[capture], decode frame bitmap at time error", r2);
        }
    }
}
