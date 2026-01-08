package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.transition.InvokeFrom;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IPictureTrack.kt */
/* loaded from: classes8.dex */
public final class l9h implements sia {

    /* renamed from: a  reason: collision with root package name */
    public final PhotoViewModel f6670a;
    public final Function1<Integer, qlc> b;

    public l9h(PhotoViewModel photoViewModel, d3g d3g) {
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        Intrinsics.checkNotNullParameter(d3g, "mediaItemGetter");
        this.f6670a = photoViewModel;
        this.b = d3g;
    }

    @Override // com.oplus.aiunit.vision.sia
    public final qlc a() {
        return this.b.invoke(Integer.valueOf(e7j.g(this.f6670a.H())));
    }

    @Override // com.oplus.aiunit.vision.sia
    public final String e() {
        String a2;
        PhotoViewModel photoViewModel = this.f6670a;
        PhotoInputArgumentsViewModel.h value = photoViewModel.J().h.getValue();
        if (value != null && (a2 = value.a()) != null) {
            return a2;
        }
        String string = photoViewModel.getContext().getString(R$string.common_back);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.oplus.aiunit.vision.sia
    public final String f() {
        if (Intrinsics.areEqual(this.f6670a.J().l.getValue(), Boolean.TRUE)) {
            return "SelfSplit";
        }
        return "Normal";
    }

    @Override // com.oplus.aiunit.vision.sia
    public final String g() {
        InvokeFrom value = this.f6670a.J().e.getValue();
        if (value != null) {
            return value.b;
        }
        return null;
    }
}
