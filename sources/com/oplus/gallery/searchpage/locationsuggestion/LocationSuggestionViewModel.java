package com.oplus.gallery.searchpage.locationsuggestion;

import android.app.Application;
import android.database.Cursor;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.dyb;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.j35;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kyb;
import com.oplus.aiunit.vision.o55;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.y45;
import com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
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
import kotlinx.coroutines.Job;

/* compiled from: LocationSuggestionViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/searchpage/locationsuggestion/LocationSuggestionViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "searchpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nLocationSuggestionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationSuggestionViewModel.kt\ncom/oplus/gallery/searchpage/locationsuggestion/LocationSuggestionViewModel\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,140:1\n11065#2:141\n11400#2,3:142\n*S KotlinDebug\n*F\n+ 1 LocationSuggestionViewModel.kt\ncom/oplus/gallery/searchpage/locationsuggestion/LocationSuggestionViewModel\n*L\n129#1:141\n129#1:142,3\n*E\n"})
/* loaded from: classes10.dex */
public final class LocationSuggestionViewModel extends BaseViewModel {
    public final ArrayList b;
    public final MutableLiveData<List<kyb>> c;

    /* renamed from: a  reason: collision with root package name */
    public final MutableLiveData<Boolean> f15377a = new MutableLiveData<>(Boolean.FALSE);
    public final Lazy d = LazyKt.lazy(a.INSTANCE);
    public final LinkedHashSet e = new LinkedHashSet();
    public final ArrayList f = new ArrayList();
    public final o55 g = new o55(this, 1);

    /* compiled from: LocationSuggestionViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<dyb> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final dyb invoke() {
            com.oplus.gallery.framework.abilities.data.model.a d = y45.d(new Bundle(), "/Location/LocationAlbumSet");
            Intrinsics.checkNotNull(d, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.data.model.LocationAlbumSetModel");
            return (dyb) d;
        }
    }

    /* compiled from: LocationSuggestionViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.searchpage.locationsuggestion.LocationSuggestionViewModel$reloadData$1", f = "LocationSuggestionViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nLocationSuggestionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationSuggestionViewModel.kt\ncom/oplus/gallery/searchpage/locationsuggestion/LocationSuggestionViewModel$reloadData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,140:1\n1549#2:141\n1620#2,3:142\n*S KotlinDebug\n*F\n+ 1 LocationSuggestionViewModel.kt\ncom/oplus/gallery/searchpage/locationsuggestion/LocationSuggestionViewModel$reloadData$1\n*L\n113#1:141\n113#1:142,3\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $updateCountriesAndProvinces;
        int label;
        final /* synthetic */ LocationSuggestionViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(LocationSuggestionViewModel locationSuggestionViewModel, boolean z, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = locationSuggestionViewModel;
            this.$updateCountriesAndProvinces = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, this.$updateCountriesAndProvinces, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.C().reload();
                int count = this.this$0.C().getCount();
                StringBuilder a2 = be8.a("reloadData. count=", count, ", model=");
                a2.append(this.this$0.C());
                Unit unit = null;
                kg8.e("LocationSuggestionViewModel", a2.toString(), null);
                int min = Math.min(20, count);
                boolean z = false;
                if (min <= 0) {
                    this.this$0.f15377a.postValue(Boxing.boxBoolean(false));
                    return Unit.INSTANCE;
                }
                this.this$0.b.clear();
                LocationSuggestionViewModel locationSuggestionViewModel = this.this$0;
                ArrayList arrayList = locationSuggestionViewModel.b;
                List<wmc> items = locationSuggestionViewModel.C().getItems(0, min);
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
                for (wmc wmc : items) {
                    String E = wmc.E();
                    Intrinsics.checkNotNullExpressionValue(E, "getName(...)");
                    String fue = wmc.b.toString();
                    Intrinsics.checkNotNullExpressionValue(fue, "toString(...)");
                    arrayList2.add(new kyb(E, fue));
                }
                arrayList.addAll(arrayList2);
                LocationSuggestionViewModel locationSuggestionViewModel2 = this.this$0;
                locationSuggestionViewModel2.c.postValue(locationSuggestionViewModel2.b);
                if (this.$updateCountriesAndProvinces) {
                    this.this$0.e.clear();
                    dyb C = this.this$0.C();
                    LinkedHashSet linkedHashSet = this.this$0.e;
                    C.getClass();
                    Intrinsics.checkNotNullParameter(linkedHashSet, "countries");
                    Intrinsics.checkNotNullParameter(linkedHashSet, "provinces");
                    ebi.a aVar = new ebi.a();
                    aVar.f6623a = 0;
                    aVar.b = 13;
                    aVar.f = new String[]{"distinct country,province"};
                    aVar.h = null;
                    aVar.m = new e93();
                    ebi ebi = new ebi(aVar);
                    try {
                        Result.Companion companion = Result.Companion;
                        Cursor cursor = (Cursor) j35.b.c(ebi);
                        if (cursor != null) {
                            Intrinsics.checkNotNull(cursor);
                            if (cursor.getCount() > 0) {
                                z = true;
                            }
                            if (!z) {
                                cursor = null;
                            }
                            if (cursor != null) {
                                C.f(cursor, linkedHashSet, linkedHashSet);
                                cursor.close();
                                unit = Unit.INSTANCE;
                            }
                        }
                        obj2 = Result.m99constructorimpl(unit);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable r8 = Result.m102exceptionOrNullimpl(obj2);
                    if (r8 != null) {
                        kg8.o("LocationAlbumSetModel", "findAllCountryAndProvince", r8);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public LocationSuggestionViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.c = new MutableLiveData<>(arrayList);
    }

    public final dyb C() {
        return (dyb) this.d.getValue();
    }

    public final void D(boolean z) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, getReloadTask(Dispatchers.INSTANCE), null, new b(this, z, null), 2, null);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onStart() {
        super.onStart();
        C().registerContentChangedListener(this.g);
        D(true);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onStop() {
        super.onStop();
        C().unregisterContentChangedListener(this.g);
    }
}
