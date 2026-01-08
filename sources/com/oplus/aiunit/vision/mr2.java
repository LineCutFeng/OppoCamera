package com.oplus.aiunit.vision;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.oplus.gallery.cshot_page.viewmodel.CShotViewModel;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CShotSelectionManager.kt */
@SourceDebugExtension({"SMAP\nCShotSelectionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CShotSelectionManager.kt\ncom/oplus/gallery/cshot_page/viewmodel/pagemanagement/CShotSelectionManager\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,224:1\n29#2:225\n81#3:226\n*S KotlinDebug\n*F\n+ 1 CShotSelectionManager.kt\ncom/oplus/gallery/cshot_page/viewmodel/pagemanagement/CShotSelectionManager\n*L\n198#1:225\n198#1:226\n*E\n"})
/* loaded from: classes8.dex */
public final class mr2 implements gbe {

    /* renamed from: a  reason: collision with root package name */
    public final CShotViewModel f7293a;
    public final CoroutineScope b;
    public final Function1<Integer, qlc> c;
    public Function2<? super Integer, ? super Boolean, Unit> e;
    public int f;
    public qla<fue> g;
    public final MutableLiveData<Integer> d = new MutableLiveData<>();
    public final lr2 h = new lr2(this);
    public final jr2 i = new jr2(this);

    /* compiled from: CShotSelectionManager.kt */
    /* loaded from: classes8.dex */
    public static final class a implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f7294a;

        public a(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f7294a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f7294a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f7294a;
        }

        public final int hashCode() {
            return this.f7294a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f7294a.invoke(obj);
        }
    }

    public mr2(CShotViewModel cShotViewModel, CoroutineScope coroutineScope, tr2 tr2) {
        Intrinsics.checkNotNullParameter(cShotViewModel, "pageViewModel");
        Intrinsics.checkNotNullParameter(coroutineScope, "viewModelScope");
        Intrinsics.checkNotNullParameter(tr2, "mediaItemGetter");
        this.f7293a = cShotViewModel;
        this.b = coroutineScope;
        this.c = tr2;
    }

    @Override // com.oplus.aiunit.vision.gbe
    public final void a(int i, int i2, boolean z) {
        int i3;
        qla<fue> qla = this.g;
        if (qla != null) {
            i3 = qla.e();
        } else {
            i3 = -1;
        }
        if (i3 == i) {
            Function2<? super Integer, ? super Boolean, Unit> function2 = this.e;
            if (function2 != null) {
                function2.invoke(Integer.valueOf(i2), Boolean.valueOf(z));
            }
            c();
        }
    }

    public final boolean b(int i) {
        Boolean bool;
        qlc invoke = this.c.invoke(Integer.valueOf(i));
        if (invoke != null) {
            qla<fue> qla = this.g;
            if (qla != null) {
                fue fue = invoke.b;
                Intrinsics.checkNotNullExpressionValue(fue, "getPath(...)");
                bool = Boolean.valueOf(qla.c(fue));
            } else {
                bool = null;
            }
            if (bool != null) {
                return bool.booleanValue();
            }
        }
        return false;
    }

    public final void c() {
        qla<fue> qla = this.g;
        if (qla != null) {
            this.d.postValue(Integer.valueOf(qla.getSelectedItemCount()));
        }
    }
}
