package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EliminateStack.kt */
@SourceDebugExtension({"SMAP\nEliminateStack.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EliminateStack.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/cache/EliminateStack\n*L\n1#1,198:1\n189#1,4:199\n189#1,4:203\n189#1,4:207\n*S KotlinDebug\n*F\n+ 1 EliminateStack.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/cache/EliminateStack\n*L\n163#1:199,4\n170#1:203,4\n177#1:207,4\n*E\n"})
/* loaded from: classes10.dex */
public final class u37 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f10632a;
    public final boolean b;
    public final boolean c;
    public final Lazy d = LazyKt.lazy(new a(this));
    public final Lazy e = LazyKt.lazy(new c(this));
    public final Lazy f = LazyKt.lazy(new b(this));

    /* compiled from: EliminateStack.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<rv2<qre, qre>> {
        final /* synthetic */ u37 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(u37 u37) {
            super(0);
            this.this$0 = u37;
        }

        @Override // kotlin.jvm.functions.Function0
        public final rv2<qre, qre> invoke() {
            u37 u37 = this.this$0;
            if (!u37.b) {
                return null;
            }
            rre rre = new rre(u37.f10632a);
            Intrinsics.checkNotNullParameter(rre, "<this>");
            return new rv2<>(rre);
        }
    }

    /* compiled from: EliminateStack.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<rv2<xte, xte>> {
        final /* synthetic */ u37 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(u37 u37) {
            super(0);
            this.this$0 = u37;
        }

        @Override // kotlin.jvm.functions.Function0
        public final rv2<xte, xte> invoke() {
            u37 u37 = this.this$0;
            if (!u37.c) {
                return null;
            }
            bue bue = new bue(u37.f10632a);
            Intrinsics.checkNotNullParameter(bue, "<this>");
            return new rv2<>(bue);
        }
    }

    /* compiled from: EliminateStack.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<rv2<Bitmap, g4j>> {
        final /* synthetic */ u37 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(u37 u37) {
            super(0);
            this.this$0 = u37;
        }

        @Override // kotlin.jvm.functions.Function0
        public final rv2<Bitmap, g4j> invoke() {
            Context context = this.this$0.f10632a;
            pzl pzl = new pzl(context, this.this$0.hashCode() + "//eliminate", false);
            Intrinsics.checkNotNullParameter(pzl, "<this>");
            return new rv2<>(pzl);
        }
    }

    public u37(Context context, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f10632a = context;
        this.b = z;
        this.c = z2;
    }

    public final void a(int i, qre qre, xte xte) {
        rv2<xte, xte> d;
        rv2<qre, qre> c2;
        if (!(qre == null || (c2 = c()) == null)) {
            qre qre2 = (qre) c2.g(i, qre);
        }
        if (xte != null && (d = d()) != null) {
            xte xte2 = (xte) d.g(i, xte);
        }
    }

    public final int b() {
        return e().f();
    }

    public final rv2<qre, qre> c() {
        return (rv2) this.d.getValue();
    }

    public final rv2<xte, xte> d() {
        return (rv2) this.f.getValue();
    }

    public final rv2<Bitmap, g4j> e() {
        return (rv2) this.e.getValue();
    }

    public final xte f() {
        rv2<xte, xte> d = d();
        if (d != null) {
            return d.peek();
        }
        return null;
    }

    public final Bitmap g() {
        g4j peek = e().peek();
        if (peek != null) {
            return peek.c;
        }
        return null;
    }

    public final void h(Bitmap bitmap, qre qre, xte xte) {
        Intrinsics.checkNotNullParameter(bitmap, "completeBitmap");
        e().push(bitmap);
        rv2<qre, qre> c2 = c();
        if (c2 != null) {
            c2.push(qre);
        }
        rv2<xte, xte> d = d();
        if (d != null) {
            d.push(xte);
        }
        e().b = null;
    }
}
