package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SelectionPanelSaveStrategyWrapper.kt */
/* loaded from: classes8.dex */
public final class ntj {

    /* renamed from: a  reason: collision with root package name */
    public mtj f7768a;

    /* compiled from: SelectionPanelSaveStrategyWrapper.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Activity f7769a;
        public final Lifecycle b;
        public final Bundle c;
        public final Resources d;
        public final SelectInputData e;
        public final sue f;
        public final List<fue> g;

        public /* synthetic */ a(FragmentActivity fragmentActivity, Lifecycle lifecycle, Bundle bundle, Resources resources, SelectInputData selectInputData, sue sue) {
            this(fragmentActivity, lifecycle, bundle, resources, selectInputData, sue, null);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f7769a, aVar.f7769a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d) && Intrinsics.areEqual(this.e, aVar.e) && Intrinsics.areEqual(this.f, aVar.f) && Intrinsics.areEqual(this.g, aVar.g)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2;
            int hashCode = (this.b.hashCode() + (this.f7769a.hashCode() * 31)) * 31;
            int i3 = 0;
            Bundle bundle = this.c;
            if (bundle == null) {
                i = 0;
            } else {
                i = bundle.hashCode();
            }
            int hashCode2 = (this.e.hashCode() + ((this.d.hashCode() + ((hashCode + i) * 31)) * 31)) * 31;
            sue sue = this.f;
            if (sue == null) {
                i2 = 0;
            } else {
                i2 = sue.hashCode();
            }
            int i4 = (hashCode2 + i2) * 31;
            List<fue> list = this.g;
            if (list != null) {
                i3 = list.hashCode();
            }
            return i4 + i3;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("DealSaveParamsEntry(activity=");
            sb.append(this.f7769a);
            sb.append(", lifecycle=");
            sb.append(this.b);
            sb.append(", arguments=");
            sb.append(this.c);
            sb.append(", resource=");
            sb.append(this.d);
            sb.append(", selectInputData=");
            sb.append(this.e);
            sb.append(", selectionModel=");
            sb.append(this.f);
            sb.append(", selectData=");
            return irl.a(sb, this.g, ')');
        }

        public a(FragmentActivity fragmentActivity, Lifecycle lifecycle, Bundle bundle, Resources resources, SelectInputData selectInputData, sue sue, List list) {
            Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            Intrinsics.checkNotNullParameter(resources, "resource");
            Intrinsics.checkNotNullParameter(selectInputData, "selectInputData");
            this.f7769a = fragmentActivity;
            this.b = lifecycle;
            this.c = bundle;
            this.d = resources;
            this.e = selectInputData;
            this.f = sue;
            this.g = list;
        }
    }

    public final void a(SelectInputData selectInputData) {
        mtj mtj;
        Intrinsics.checkNotNullParameter(selectInputData, "selectInputData");
        String fromWhere = selectInputData.getFromWhere();
        if (Intrinsics.areEqual(fromWhere, "from_gif_synthesis")) {
            mtj = new q49();
        } else if (Intrinsics.areEqual(fromWhere, "from_create_alum")) {
            mtj = new ux4();
        } else {
            mtj = new om4();
        }
        this.f7768a = mtj;
    }

    public final void b(a aVar, Function0<Unit> function0, Function1<? super Bundle, Unit> function1) {
        mtj mtj;
        mtj mtj2;
        Intrinsics.checkNotNullParameter(aVar, TrackHelper.KEY_ENTRY);
        Intrinsics.checkNotNullParameter(function0, "returnSave");
        Intrinsics.checkNotNullParameter(function1, "callBackBundle");
        if (aVar.f != null) {
            mtj mtj3 = this.f7768a;
            if (mtj3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("saveStrategy");
                mtj2 = null;
            } else {
                mtj2 = mtj3;
            }
            mtj2.b(aVar.f7769a, aVar.b, aVar.c, aVar.d, aVar.e, aVar.f, function0, function1);
        } else if (aVar.g != null) {
            mtj mtj4 = this.f7768a;
            if (mtj4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("saveStrategy");
                mtj = null;
            } else {
                mtj = mtj4;
            }
            mtj.c(aVar.f7769a, aVar.b, aVar.c, aVar.d, aVar.e, aVar.g, function0, function1);
        }
    }
}
