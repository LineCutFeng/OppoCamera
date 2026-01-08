package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import com.oplus.aiunit.vision.q91;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EmptyLoader.kt */
/* loaded from: classes8.dex */
public final class u67 extends ts4<Drawable> {

    /* compiled from: EmptyLoader.kt */
    /* loaded from: classes8.dex */
    public static final class a implements ecb<Drawable> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.ecb
        public final Drawable e(fcb fcb) {
            Intrinsics.checkNotNullParameter(fcb, "jc");
            return null;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u67(qlc qlc, iwh iwh, CoroutineScope coroutineScope, q91.d dVar) {
        super(qlc, iwh, coroutineScope, dVar);
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(iwh, "workSession");
        Intrinsics.checkNotNullParameter(coroutineScope, "workScope");
        Intrinsics.checkNotNullParameter(dVar, "futureListener");
    }

    @Override // com.oplus.aiunit.vision.ts4
    public final ecb<Drawable> c() {
        return new a();
    }
}
