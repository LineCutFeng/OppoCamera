package com.oplus.aiunit.vision;

import com.google.common.base.Supplier;
import com.google.common.util.concurrent.Callables;
import com.oplus.gallery.basebiz.widget.FloatingTipsView;
import com.oplus.gallery.explorepage.memories.MemoriesAlbumSetFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class xw2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12296a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xw2(int i, Object obj, Object obj2) {
        this.f12296a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f12296a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Callables.lambda$threadRenaming$3((Supplier) obj2, (Runnable) obj);
                return;
            case 1:
                gya gya = (gya) obj2;
                vyl vyl = (vyl) obj;
                Intrinsics.checkNotNullParameter(gya, "this$0");
                Intrinsics.checkNotNullParameter(vyl, "$it");
                gya.b.getResources().h(vyl);
                return;
            default:
                MemoriesAlbumSetFragment.d.a((MemoriesAlbumSetFragment) obj2, (FloatingTipsView) obj);
                return;
        }
    }
}
