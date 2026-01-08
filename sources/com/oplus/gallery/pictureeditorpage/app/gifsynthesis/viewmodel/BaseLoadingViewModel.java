package com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel;

import android.app.Application;
import com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseLoadingViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/gifsynthesis/viewmodel/BaseLoadingViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", com.baidu.mapauto.auth.net.a.b, "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public class BaseLoadingViewModel extends BaseViewModel {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f15279a = LazyKt.lazy(new b(this));

    /* compiled from: BaseLoadingViewModel.kt */
    /* loaded from: classes10.dex */
    public final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Lazy f15280a = LazyKt.lazy(b.INSTANCE);
        public final Lazy b = LazyKt.lazy(a.INSTANCE);
    }

    /* compiled from: BaseLoadingViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<a> {
        final /* synthetic */ BaseLoadingViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(BaseLoadingViewModel baseLoadingViewModel) {
            super(0);
            this.this$0 = baseLoadingViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLoadingViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
    }

    public final a C() {
        return (a) this.f15279a.getValue();
    }
}
