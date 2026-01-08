package com.oplus.gallery.photopagerindicator;

import android.view.View;
import android.view.ViewGroup;
import com.oplus.gallery.photopagerindicator.a.AbstractC0978a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerIndicatorAdapter.kt */
/* loaded from: classes10.dex */
public abstract class a<T extends AbstractC0978a> {

    /* renamed from: a  reason: collision with root package name */
    public Function1<? super Integer, Unit> f15237a = b.INSTANCE;

    /* compiled from: PhotoPagerIndicatorAdapter.kt */
    /* renamed from: com.oplus.gallery.photopagerindicator.a$a  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static abstract class AbstractC0978a {

        /* renamed from: a  reason: collision with root package name */
        public final View f15238a;
        public int b = -1;

        public AbstractC0978a(View view) {
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.f15238a = view;
        }
    }

    /* compiled from: PhotoPagerIndicatorAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<Integer, Unit> {
        public static final b INSTANCE = new b();

        public b() {
            super(1);
        }

        public final void invoke(int i) {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }
    }

    public abstract int a();

    public abstract void b(T t, int i);

    public abstract AbstractC0978a c(ViewGroup viewGroup);
}
