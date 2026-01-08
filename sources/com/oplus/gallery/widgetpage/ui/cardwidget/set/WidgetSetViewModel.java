package com.oplus.gallery.widgetpage.ui.cardwidget.set;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.format.DateUtils;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.b3o;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.sfd;
import com.oplus.aiunit.vision.uam;
import com.oplus.aiunit.vision.v1o;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.z2o;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: WidgetSetViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/widgetpage/ui/cardwidget/set/WidgetSetViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "widgetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class WidgetSetViewModel extends BaseViewModel {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f15927a = LazyKt.lazy(a.INSTANCE);
    public final sfd b = new sfd(this, 1);
    public final MutableLiveData<List<String>> c;
    public final MutableLiveData d;

    /* compiled from: WidgetSetViewModel.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<z2o> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final z2o invoke() {
            com.oplus.gallery.framework.abilities.data.model.a d = y45.d(new Bundle(), "/Local/WidgetSet");
            Intrinsics.checkNotNull(d, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.data.model.WidgetSetModel");
            return (z2o) d;
        }
    }

    /* compiled from: WidgetSetViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.widgetpage.ui.cardwidget.set.WidgetSetViewModel$onContentChangedListener$1$1", f = "WidgetSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nWidgetSetViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WidgetSetViewModel.kt\ncom/oplus/gallery/widgetpage/ui/cardwidget/set/WidgetSetViewModel$onContentChangedListener$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,149:1\n1549#2:150\n1620#2,3:151\n*S KotlinDebug\n*F\n+ 1 WidgetSetViewModel.kt\ncom/oplus/gallery/widgetpage/ui/cardwidget/set/WidgetSetViewModel$onContentChangedListener$1$1\n*L\n47#1:150\n47#1:151,3\n*E\n"})
    /* loaded from: classes11.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ com.oplus.gallery.framework.abilities.data.model.a<?> $model;
        int label;
        final /* synthetic */ WidgetSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(com.oplus.gallery.framework.abilities.data.model.a<?> aVar, WidgetSetViewModel widgetSetViewModel, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$model = aVar;
            this.this$0 = widgetSetViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$model, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                com.oplus.gallery.framework.abilities.data.model.a<?> aVar = this.$model;
                WidgetSetViewModel widgetSetViewModel = this.this$0;
                aVar.reload();
                List<?> items = aVar.getItems(0, aVar.getCount());
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
                for (Object obj2 : items) {
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.local.set.WidgetAlbum");
                    arrayList.add(((v1o) obj2).A);
                }
                widgetSetViewModel.c.postValue(arrayList);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetSetViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        MutableLiveData<List<String>> mutableLiveData = new MutableLiveData<>();
        this.c = mutableLiveData;
        this.d = mutableLiveData;
    }

    public final z2o C() {
        return (z2o) this.f15927a.getValue();
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final String getTag() {
        return "WidgetSetViewModel";
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onResume() {
        super.onResume();
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Long valueOf = Long.valueOf(r8j.e(context, null, "last_generate_recommended_list_time", 0));
        long longValue = valueOf.longValue();
        uam.k kVar = uam.f10726a;
        if (!(!DateUtils.isToday(longValue))) {
            valueOf = null;
        }
        if (valueOf != null) {
            valueOf.longValue();
            r8j.k(context, null, "last_generate_recommended_list_time", System.currentTimeMillis());
            if (BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new b3o(this, null), 2, null) != null) {
                return;
            }
        }
        kg8.e("WidgetSetViewModel", "generateRecommendedDisplayListIfNeeded last_generate_recommended_list_time TimeUtils.isToday so return ", null);
    }
}
