package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.g5a;
import com.oplus.gallery.foundation.cache.diskcache.Block;
import com.oplus.gallery.foundation.cache.diskcache.Item;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: XqipCache.kt */
/* loaded from: classes9.dex */
public final class n7o implements r4a, kca {

    /* renamed from: a  reason: collision with root package name */
    public final Context f7481a;
    public final Lazy b = LazyKt.lazy(new a(this));

    /* compiled from: XqipCache.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<k7o> {
        final /* synthetic */ n7o this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(n7o n7o) {
            super(0);
            this.this$0 = n7o;
        }

        @Override // kotlin.jvm.functions.Function0
        public final k7o invoke() {
            Context context = this.this$0.f7481a;
            g5a.g.K.getClass();
            k7o k7o = new k7o(context, g5a.g.a.d);
            n7o n7o = this.this$0;
            k7o.q = n7o;
            k7o.t = n7o;
            return k7o;
        }
    }

    public n7o(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f7481a = context;
    }

    @Override // com.oplus.aiunit.vision.kca
    public final Bitmap a(Bitmap.Config config) {
        Intrinsics.checkNotNullParameter(config, "bitmapConfig");
        g5a.g.a aVar = g5a.g.K;
        aVar.getClass();
        g5a.g.b bVar = g5a.g.a.b;
        int i = bVar.b;
        aVar.getClass();
        int i2 = bVar.c;
        Bitmap f = w42.f(i, i2, config);
        if (f != null) {
            return f;
        }
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, config);
        createBitmap.eraseColor(0);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "also(...)");
        return createBitmap;
    }

    public final Bitmap b(abb abb, boolean z) {
        Object obj;
        Intrinsics.checkNotNullParameter(abb, "cacheKey");
        k7o e = e();
        e.getClass();
        Intrinsics.checkNotNullParameter(abb, "cacheKey");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Pair<Block, Bitmap> s = e.s(abb, z);
        if (s != null) {
            Block component1 = s.component1();
            Bitmap component2 = s.component2();
            Item item = component1.getItemList().get(Long.valueOf(abb.c));
            if (item != null) {
                ReentrantLock reentrantLock = e.l;
                l7o l7o = new l7o(component2, abb, objectRef, e, item, component1, z);
                Intrinsics.checkNotNullParameter(reentrantLock, "<this>");
                Intrinsics.checkNotNullParameter(l7o, "block");
                boolean z2 = false;
                try {
                    Result.Companion companion = Result.Companion;
                    if (reentrantLock.tryLock()) {
                        z2 = true;
                        l7o.invoke();
                    }
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r12 = Result.m102exceptionOrNullimpl(obj);
                if (r12 != null) {
                    v83.f("tryLock exception: ", r12, "LockExt", 5, null);
                }
                if (z2) {
                    reentrantLock.unlock();
                }
            }
        }
        return (Bitmap) objectRef.element;
    }

    @Override // com.oplus.aiunit.vision.r4a
    public final Bitmap c(Bitmap.Config config) {
        Intrinsics.checkNotNullParameter(config, "bitmapConfig");
        g5a.g.a aVar = g5a.g.K;
        aVar.getClass();
        g5a.g.b bVar = g5a.g.a.b;
        int i = bVar.b;
        aVar.getClass();
        int i2 = i * bVar.d;
        aVar.getClass();
        int i3 = bVar.c;
        aVar.getClass();
        int i4 = i3 * bVar.e;
        Bitmap f = w42.f(i2, i4, config);
        if (f != null) {
            return f;
        }
        Bitmap createBitmap = Bitmap.createBitmap(i2, i4, config);
        createBitmap.eraseColor(0);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "also(...)");
        return createBitmap;
    }

    @Override // com.oplus.aiunit.vision.r4a
    public final void d(Block block, Bitmap bitmap) {
        w42.g(bitmap);
    }

    public final k7o e() {
        return (k7o) this.b.getValue();
    }
}
