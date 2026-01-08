package com.oplus.aiunit.vision;

import android.view.Display;
import com.oplus.andes.photos.kit.search.data.QueryResultEntry;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class du0 implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3413a;
    public final /* synthetic */ Object b;

    public /* synthetic */ du0(Object obj, int i) {
        this.f3413a = i;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.f3413a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                QueryResultEntry queryResultEntry = (QueryResultEntry) obj2;
                xt0 xt0 = (xt0) obj;
                queryResultEntry.mCoverGalleryId = xt0.f12256a;
                queryResultEntry.mCoverDateTaken = xt0.d;
                queryResultEntry.mCoverMediaType = xt0.c;
                queryResultEntry.mCoverId = xt0.b;
                return;
            default:
                j34 j34 = (j34) obj2;
                Display display = (Display) obj;
                KProperty<Object>[] kPropertyArr = j34.B;
                Intrinsics.checkNotNullParameter(j34, "this$0");
                Function0<Unit> function0 = j34.n.f5730a;
                if (function0 != null) {
                    function0.invoke();
                    Unit unit = Unit.INSTANCE;
                    return;
                }
                return;
        }
    }
}
