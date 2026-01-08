package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.ga1;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GifForOliveThumbnailLoader.kt */
/* loaded from: classes10.dex */
public final class n19 extends b19<Bitmap> {
    public final ga1.e h;
    public final int g = 14;
    public final cy2 i = new cy2();

    /* compiled from: GifForOliveThumbnailLoader.kt */
    /* loaded from: classes10.dex */
    public static final class a implements ecb<Bitmap> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ n19 f7407a;

        public a(n19 n19) {
            this.f7407a = n19;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.ecb
        public final Bitmap e(fcb fcb) {
            Object obj;
            Intrinsics.checkNotNullParameter(fcb, "jc");
            n19 n19 = this.f7407a;
            Bitmap bitmap = null;
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl((Bitmap) BuildersKt__BuildersKt.runBlocking$default(null, new l19(n19, null), 1, null));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj);
            if (r1 != null) {
                kg8.q("GifForOliveThumbnailLoader", r1, new m19(n19));
            }
            if (!Result.m105isFailureimpl(obj)) {
                bitmap = obj;
            }
            return bitmap;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n19(ga1.e eVar, iwh iwh, CoroutineScope coroutineScope, ga1.c cVar) {
        super(eVar.f4492a, iwh, coroutineScope, cVar);
        Intrinsics.checkNotNullParameter(eVar, "oliveParserParam");
        Intrinsics.checkNotNullParameter(iwh, "workSession");
        Intrinsics.checkNotNullParameter(coroutineScope, "workScope");
        Intrinsics.checkNotNullParameter(cVar, "futureListener");
        this.h = eVar;
    }

    @Override // com.oplus.aiunit.vision.b19
    public final ecb<Bitmap> a() {
        return new a(this);
    }

    @Override // com.oplus.aiunit.vision.b19
    public final void b() {
        this.i.a();
    }
}
