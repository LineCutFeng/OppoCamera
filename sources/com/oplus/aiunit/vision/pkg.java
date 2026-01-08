package com.oplus.aiunit.vision;

import androidx.lifecycle.MutableLiveData;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel$waitSeamlessTransitionFinish$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: PhotoPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class pkg extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoPageManagementViewModel this$0;

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ PhotoPageManagementViewModel this$0;

        /* compiled from: PhotoPageManagementViewModel.kt */
        /* renamed from: com.oplus.aiunit.vision.pkg$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0389a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0389a(boolean z) {
                super(0);
                this.$it = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "updateSeamlessTransitionIfNeeded:onSeamlessTransitionFinish,isTimeOut = " + this.$it;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoPageManagementViewModel photoPageManagementViewModel) {
            super(1);
            this.this$0 = photoPageManagementViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            kg8.c("PhotoPageManagementViewModel", 3, new C0389a(z));
            MutableLiveData<Boolean> mutableLiveData = this.this$0.u;
            Boolean bool = Boolean.TRUE;
            bd2.f(mutableLiveData, bool);
            PhotoPageManagementViewModel.I(this.this$0.Q, bool);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pkg(PhotoPageManagementViewModel photoPageManagementViewModel) {
        super(0);
        this.this$0 = photoPageManagementViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        PhotoPageManagementViewModel photoPageManagementViewModel = this.this$0;
        a aVar = new a(photoPageManagementViewModel);
        photoPageManagementViewModel.getClass();
        Job unused = BuildersKt__Builders_commonKt.launch$default(photoPageManagementViewModel, null, null, new PhotoPageManagementViewModel$waitSeamlessTransitionFinish$1(photoPageManagementViewModel, aVar, null), 3, null);
    }
}
