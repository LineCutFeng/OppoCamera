package com.oplus.aiunit.vision;

import android.view.View;
import com.google.android.material.snackbar.Snackbar;
import com.oplus.aiunit.vision.saf;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class gzk implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4869a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gzk(int i, Object obj, Object obj2) {
        this.f4869a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f4869a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Snackbar.a((Snackbar) obj2, (View.OnClickListener) obj, view);
                return;
            default:
                qaf.a((CoroutineScope) obj2, (saf.a) obj, view);
                return;
        }
    }
}
