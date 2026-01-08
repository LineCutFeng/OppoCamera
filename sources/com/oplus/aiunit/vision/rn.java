package com.oplus.aiunit.vision;

import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AbsLoadingTemplate.kt */
@SourceDebugExtension({"SMAP\nAbsLoadingTemplate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsLoadingTemplate.kt\ncom/oplus/gallery/framework/abilities/download/template/AbsLoadingTemplate\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,173:1\n1855#2,2:174\n1855#2:176\n1856#2:178\n1#3:177\n*S KotlinDebug\n*F\n+ 1 AbsLoadingTemplate.kt\ncom/oplus/gallery/framework/abilities/download/template/AbsLoadingTemplate\n*L\n80#1:174,2\n134#1:176\n134#1:178\n*E\n"})
/* loaded from: classes9.dex */
public abstract class rn {

    /* renamed from: a  reason: collision with root package name */
    public boolean f9541a = true;
    public final CopyOnWriteArrayList<a> b = new CopyOnWriteArrayList<>();

    /* compiled from: AbsLoadingTemplate.kt */
    /* loaded from: classes9.dex */
    public interface a {
        void c(c5i c5i);

        void onCancel();

        void onProgress(int i);

        void onStart();

        void onSuccess();
    }

    /* compiled from: AbsLoadingTemplate.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function1<a, Unit> {
        final /* synthetic */ c5i $result;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(c5i c5i) {
            super(1);
            this.$result = c5i;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
            invoke(aVar);
            return Unit.INSTANCE;
        }

        public final void invoke(a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "it");
            aVar.c(this.$result);
        }
    }

    public abstract String b();

    public abstract String c();

    public abstract c5i d();

    public final void e(c5i c5i) {
        Intrinsics.checkNotNullParameter(c5i, "result");
        g(new b(c5i));
    }

    public final <T extends a> void g(Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, TrackHelper.KEY_ACTION_NAME);
        Iterator<a> it = this.b.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (next == null) {
                next = null;
            }
            if (next != null) {
                function1.invoke(next);
            }
        }
    }

    public void a() {
    }

    public void f() {
    }
}
