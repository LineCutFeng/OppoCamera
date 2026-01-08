package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import com.oplus.channel.client.utils.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ContentRenderer.kt */
@SourceDebugExtension({"SMAP\nContentRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentRenderer.kt\ncom/oplus/gallery/photopager/renderer/DrawableRenderer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,286:1\n1855#2,2:287\n1855#2,2:289\n*S KotlinDebug\n*F\n+ 1 ContentRenderer.kt\ncom/oplus/gallery/photopager/renderer/DrawableRenderer\n*L\n168#1:287,2\n188#1:289,2\n*E\n"})
/* loaded from: classes10.dex */
public abstract class zv5<RenderTarget, RenderContent> implements p7a<RenderTarget, RenderContent> {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f13151a = LazyKt.lazy(new b(this));
    public Function2<? super Integer, ? super Integer, Unit> b = c.INSTANCE;
    public final Rect c = new Rect();
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public Function0<String> f = a.INSTANCE;

    /* compiled from: ContentRenderer.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[?]";
        }
    }

    /* compiled from: ContentRenderer.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ zv5<RenderTarget, RenderContent> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(zv5<RenderTarget, RenderContent> zv5) {
            super(0);
            this.this$0 = zv5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.getClass().getName();
        }
    }

    /* compiled from: ContentRenderer.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function2<Integer, Integer, Unit> {
        public static final c INSTANCE = new c();

        public c() {
            super(2);
        }

        public final void invoke(int i, int i2) {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
            invoke(num.intValue(), num2.intValue());
            return Unit.INSTANCE;
        }
    }

    public final void A(Function1<? super p9e, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        synchronized (this.e) {
            Iterator it = this.e.iterator();
            while (it.hasNext()) {
                function1.invoke((p9e) it.next());
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void B(Function1<? super xae, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                function1.invoke((xae) it.next());
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public Function0<String> C() {
        return this.f;
    }

    public String D() {
        Object value = this.f13151a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-name>(...)");
        return (String) value;
    }

    public Function3<Integer, View, tx0, Unit> E() {
        return null;
    }

    public Function2<RectF, Rect, Unit> F() {
        return null;
    }

    public void H(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        function1.invoke(Boolean.TRUE);
    }

    public void I(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        function1.invoke(Boolean.TRUE);
    }

    public void J() {
        a();
    }

    public void K(Function0<String> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.f = function0;
    }

    public void L(Function2<? super Integer, ? super Integer, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.b = function2;
    }

    public void M(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        function1.invoke(Boolean.TRUE);
    }

    public void N(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        function1.invoke(Boolean.TRUE);
    }

    public final String toString() {
        return "DrawableRenderer(name='" + D() + "', hash='" + hashCode() + "')";
    }

    public final void y(p9e p9e) {
        Intrinsics.checkNotNullParameter(p9e, "listener");
        synchronized (this.e) {
            this.e.add(p9e);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void z(xae xae) {
        Intrinsics.checkNotNullParameter(xae, "listener");
        synchronized (this.d) {
            this.d.add(xae);
            Unit unit = Unit.INSTANCE;
        }
    }

    public void G(boolean z) {
    }
}
