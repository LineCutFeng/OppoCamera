package com.oplus.aiunit.vision;

import android.content.pm.ResolveInfo;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import com.oplus.aiunit.vision.n2l;
import com.oplus.gallery.basebiz.permission.IntegratePermissionManager;
import com.oplus.gallery.basebiz.widget.a;
import com.oplus.gallery.photoeditor.editingvvm.blur.BlurView;
import com.oplus.gallery.sharepage.R$id;
import com.oplus.gallery.sharepage.widget.HorizontalScrollItemAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class n4b implements n2l.a, a.AbstractC0644a, BlurView.a, AsyncLayoutInflater.OnInflateFinishedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f7431a;

    public /* synthetic */ n4b(Object obj) {
        this.f7431a = obj;
    }

    @Override // com.oplus.aiunit.vision.n2l.a
    public final void b() {
        p4b.b((IntegratePermissionManager) this.f7431a);
    }

    @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
    public final void onInflateFinished(View view, int i, ViewGroup viewGroup) {
        HorizontalScrollItemAdapter.HorizontalScrollItemHolder horizontalScrollItemHolder = (HorizontalScrollItemAdapter.HorizontalScrollItemHolder) this.f7431a;
        Intrinsics.checkNotNullParameter(horizontalScrollItemHolder, "$viewHolder");
        Intrinsics.checkNotNullParameter(view, "view");
        horizontalScrollItemHolder.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        ImageView imageView = (ImageView) view.findViewById(R$id.resolver_item_icon);
        horizontalScrollItemHolder.c = imageView;
        horizontalScrollItemHolder.E(imageView);
        horizontalScrollItemHolder.d = (TextView) view.findViewById(R$id.resolver_item_label);
        horizontalScrollItemHolder.e = (TextView) view.findViewById(R$id.resolver_item_name);
        horizontalScrollItemHolder.f15499a.addView(view);
        horizontalScrollItemHolder.g = true;
        ResolveInfo resolveInfo = horizontalScrollItemHolder.f;
        if (resolveInfo != null) {
            horizontalScrollItemHolder.D(resolveInfo);
        }
    }
}
