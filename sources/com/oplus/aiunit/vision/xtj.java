package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.model.selection.NotifyState;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SelectionPreviewModel.kt */
@SourceDebugExtension({"SMAP\nSelectionPreviewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionPreviewModel.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/preview/model/SelectionPreviewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,67:1\n1603#2,9:68\n1855#2:77\n1856#2:79\n1612#2:80\n1#3:78\n*S KotlinDebug\n*F\n+ 1 SelectionPreviewModel.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/preview/model/SelectionPreviewModel\n*L\n48#1:68,9\n48#1:77\n48#1:79\n48#1:80\n48#1:78\n*E\n"})
/* loaded from: classes8.dex */
public final class xtj extends com.oplus.gallery.framework.abilities.data.model.a<qlc> implements fbe<fue> {

    /* renamed from: a  reason: collision with root package name */
    public volatile long f12265a;
    public final lsj<fue> b;
    public final Lazy c = LazyKt.lazy(new a(this));

    /* compiled from: SelectionPreviewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<List<? extends fue>> {
        final /* synthetic */ xtj this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(xtj xtj) {
            super(0);
            this.this$0 = xtj;
        }

        /* Return type fixed from 'java.util.List<com.oplus.aiunit.vision.fue>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final List<? extends fue> invoke() {
            List<? extends fue> list;
            lsj<fue> lsj = this.this$0.b;
            if (lsj != null) {
                AtomicInteger atomicInteger = lsj.h;
                Set<fue> g = lsj.g(0, lsj.f(false), true);
                if (!(g == null || (list = CollectionsKt.toList(g)) == null)) {
                    return list;
                }
            }
            return CollectionsKt.emptyList();
        }
    }

    public xtj(int i) {
        super(null, 1, null);
        CopyOnWriteArraySet<fbe<fue>> copyOnWriteArraySet;
        lsj<fue> b = uue.c.b(i);
        this.b = b;
        if (b != null && (copyOnWriteArraySet = b.d) != null) {
            copyOnWriteArraySet.add(this);
        }
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final List<fue> getAllPath() {
        return (List) this.c.getValue();
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final int getCount() {
        return ((List) this.c.getValue()).size();
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final List<qlc> getItems(int i, int i2) {
        ArrayList arrayList = new ArrayList();
        for (fue fue : ((List) this.c.getValue()).subList(i, i2 + i)) {
            qlc i3 = fwb.i(fue, false, false);
            if (i3 != null) {
                arrayList.add(i3);
            }
        }
        return arrayList;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, com.oplus.gallery.business_lib.model.selection.NotifyState] */
    @Override // com.oplus.aiunit.vision.fbe
    public final void onSelectionChange(fue fue, NotifyState notifyState) {
        fue fue2 = fue;
        Intrinsics.checkNotNullParameter(notifyState, "state");
        if (fue2 == null && notifyState == NotifyState.END) {
            this.f12265a = MediaObject.k();
            com.oplus.gallery.framework.abilities.data.model.a.notifyContentChanged$default(this, null, 1, null);
        }
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final long reload() {
        return this.f12265a;
    }
}
