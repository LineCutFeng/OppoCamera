package com.oplus.aiunit.vision;

import androidx.lifecycle.MutableLiveData;
import com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OneTouchShareViewModel.kt */
@SourceDebugExtension({"SMAP\nOneTouchShareViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OneTouchShareViewModel.kt\ncom/oplus/gallery/sharepage/viewmodel/OneTouchShareViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,149:1\n1#2:150\n*E\n"})
/* loaded from: classes10.dex */
public final class jce {

    /* renamed from: a  reason: collision with root package name */
    public final ShareInnerViewModel f5837a;
    public final iwh b;
    public OneTouchShareController c;
    public final Lazy d = LazyKt.lazy(a.INSTANCE);
    public final MutableLiveData<Boolean> e = new MutableLiveData<>();

    /* compiled from: OneTouchShareViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_one_touch_share", false, 6));
        }
    }

    public jce(ShareInnerViewModel shareInnerViewModel, iwh iwh) {
        Intrinsics.checkNotNullParameter(shareInnerViewModel, "mainModel");
        Intrinsics.checkNotNullParameter(iwh, "workSession");
        this.f5837a = shareInnerViewModel;
        this.b = iwh;
    }
}
