package com.oplus.gallery.albumsetpage.map;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.lifecycle.LifecycleKt;
import com.oplus.aiunit.vision.b7c;
import com.oplus.aiunit.vision.fw4;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.v7c;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.albumsetpage.map.DynamicMapCover;
import com.oplus.gallery.framework.abilities.map.LatLng;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: DynamicMapCover.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.map.DynamicMapCover$configMapViewContainer$1", f = "DynamicMapCover.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ DynamicMapCover this$0;

    /* compiled from: DynamicMapCover.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ DynamicMapCover this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(DynamicMapCover dynamicMapCover) {
            super(0);
            this.this$0 = dynamicMapCover;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            boolean z = DynamicMapCover.p;
            this.this$0.c();
            StringBuilder sb = new StringBuilder("agreed: ");
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            sb.append(v7c.a.a(context));
            sb.append(", location granted: ");
            sb.append(this.this$0.b());
            return sb.toString();
        }
    }

    /* compiled from: DynamicMapCover.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ DynamicMapCover.b $bitmapRequest;
        final /* synthetic */ Bitmap $defaultCover;
        final /* synthetic */ DynamicMapCover this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(DynamicMapCover dynamicMapCover, DynamicMapCover.b bVar, Bitmap bitmap) {
            super(0);
            this.this$0 = dynamicMapCover;
            this.$bitmapRequest = bVar;
            this.$defaultCover = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            DynamicMapCover dynamicMapCover = this.this$0;
            DynamicMapCover.b bVar = this.$bitmapRequest;
            Bitmap bitmap = this.$defaultCover;
            boolean z = DynamicMapCover.p;
            dynamicMapCover.getClass();
            LatLng latLng = bVar.f13354a;
            Iterator it = dynamicMapCover.m.iterator();
            while (it.hasNext()) {
                ((DynamicMapCover.a) it.next()).a(latLng == null ? new LatLng(Double.NaN, Double.NaN) : latLng, bitmap);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(DynamicMapCover dynamicMapCover, Continuation<? super c> continuation) {
        super(2, continuation);
        this.this$0 = dynamicMapCover;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new c(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            DynamicMapCover.b bVar = new DynamicMapCover.b();
            kg8.c("DynamicMapCover", 3, new a(this.this$0));
            b7c.f2238a.getClass();
            fw4.b(LifecycleKt.getCoroutineScope(this.this$0.f13353a), new b(this.this$0, bVar, b7c.a()));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
