package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.oplus.aiunit.vision.kj8;
import com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AsyncUiLoader.kt */
/* loaded from: classes9.dex */
public final class qa1 implements kj8.d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LifecycleOwner f8884a;
    public final /* synthetic */ ViewStub b;
    public final /* synthetic */ Function1<View, Unit> c;

    /* compiled from: AsyncUiLoader.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onInflateFinished:lifecycle is not created";
        }
    }

    public qa1(ViewStub viewStub, LifecycleOwner lifecycleOwner, PhotoFunctionalSection.g gVar) {
        this.f8884a = lifecycleOwner;
        this.b = viewStub;
        this.c = gVar;
    }

    @Override // com.oplus.aiunit.vision.kj8.d
    public final void onInflateFinished(View view, int i, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.f8884a.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
            qi8.d("asyncInflate:" + view.getClass());
            if (viewGroup != null) {
                ViewStub viewStub = this.b;
                int indexOfChild = viewGroup.indexOfChild(viewStub);
                viewGroup.removeViewInLayout(viewStub);
                ViewGroup.LayoutParams layoutParams = viewStub.getLayoutParams();
                kg8.c("AsyncUiLoader", 3, ra1.INSTANCE);
                if (layoutParams != null) {
                    viewGroup.addView(view, indexOfChild, layoutParams);
                } else {
                    viewGroup.addView(view, indexOfChild);
                }
            }
            this.c.invoke(view);
            qi8.g();
            return;
        }
        kg8.P("AsyncUiLoader", null, a.INSTANCE, 2);
    }
}
