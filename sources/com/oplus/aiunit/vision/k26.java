package com.oplus.aiunit.vision;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class k26 implements View.OnLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x6k f6133a;
    public final /* synthetic */ RecyclerView.ViewHolder b;

    public /* synthetic */ k26(x6k x6k, RecyclerView.ViewHolder viewHolder) {
        this.f6133a = x6k;
        this.b = viewHolder;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        x6k x6k = this.f6133a;
        Intrinsics.checkNotNullParameter(x6k, "$this_apply");
        RecyclerView.ViewHolder viewHolder = this.b;
        Intrinsics.checkNotNullParameter(viewHolder, "$holder");
        bv5 bv5 = x6k.f;
        if (bv5 == null) {
            return true;
        }
        bv5.i0(viewHolder);
        return true;
    }
}
