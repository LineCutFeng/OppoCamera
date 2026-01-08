package com.oplus.gallery.business_lib.ui.fragment;

import android.view.View;
import android.view.ViewTreeObserver;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.z18;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.ui.fragment.BaseListFragment;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* compiled from: BaseListFragment.kt */
/* loaded from: classes8.dex */
public final class a implements z18 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseListFragment<MediaObject, uln> f13707a;

    public a(BaseListFragment<MediaObject, uln> baseListFragment) {
        this.f13707a = baseListFragment;
    }

    @Override // com.oplus.aiunit.vision.z18
    public final void a(View view) {
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(view, "itemView");
        KProperty<Object>[] kPropertyArr = BaseListFragment.B0;
        BaseListFragment<MediaObject, uln> baseListFragment = this.f13707a;
        if (baseListFragment.e) {
            baseListFragment.e = false;
            BaseListFragment.c cVar = (BaseListFragment.c) baseListFragment.z0.getValue();
            cVar.getClass();
            Intrinsics.checkNotNullParameter(view, "view");
            cVar.b = view;
            if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
                viewTreeObserver.addOnDrawListener(cVar);
            }
        }
    }
}
