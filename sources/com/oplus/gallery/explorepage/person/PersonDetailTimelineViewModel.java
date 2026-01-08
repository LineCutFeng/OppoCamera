package com.oplus.gallery.explorepage.person;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.ax1;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.cdm;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gtj;
import com.oplus.aiunit.vision.igl;
import com.oplus.aiunit.vision.ina;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nbb;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.rkd;
import com.oplus.aiunit.vision.sla;
import com.oplus.aiunit.vision.vlc;
import com.oplus.aiunit.vision.vxe;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.timeline.viewmodel.TimeNodeViewModel;
import com.oplus.gallery.business_lib.timeline.viewmodel.e;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PersonDetailTimelineViewModel.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/explorepage/person/PersonDetailTimelineViewModel;", "Lcom/oplus/gallery/business_lib/timeline/viewmodel/TimeNodeViewModel;", "Lcom/oplus/aiunit/vision/ina;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "explorepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPersonDetailTimelineViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonDetailTimelineViewModel.kt\ncom/oplus/gallery/explorepage/person/PersonDetailTimelineViewModel\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,155:1\n13309#2,2:156\n1#3:158\n*S KotlinDebug\n*F\n+ 1 PersonDetailTimelineViewModel.kt\ncom/oplus/gallery/explorepage/person/PersonDetailTimelineViewModel\n*L\n76#1:156,2\n*E\n"})
/* loaded from: classes8.dex */
public final class PersonDetailTimelineViewModel extends TimeNodeViewModel implements ina {
    public static final /* synthetic */ int h0 = 0;
    public final /* synthetic */ igl a0 = new igl();
    public final String b0 = "PersonDetailTimeline";
    public final MutableLiveData<AlbumViewData> c0;
    public final MutableLiveData<Integer> d0;
    public final MutableLiveData e0;
    public final MutableLiveData f0;
    public final rkd g0;

    /* compiled from: PersonDetailTimelineViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<ax1, Unit> {
        final /* synthetic */ PersonDetailTimelineViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PersonDetailTimelineViewModel personDetailTimelineViewModel) {
            super(1);
            this.this$0 = personDetailTimelineViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ax1 ax1) {
            invoke(ax1);
            return Unit.INSTANCE;
        }

        public final void invoke(ax1 ax1) {
            Intrinsics.checkNotNullParameter(ax1, "it");
            PersonDetailTimelineViewModel personDetailTimelineViewModel = this.this$0;
            int i = PersonDetailTimelineViewModel.h0;
            personDetailTimelineViewModel.getDecodeSession().i(ax1.d, new vxe(ax1));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PersonDetailTimelineViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        MutableLiveData<AlbumViewData> mutableLiveData = new MutableLiveData<>();
        this.c0 = mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2 = new MutableLiveData<>();
        this.d0 = mutableLiveData2;
        this.e0 = mutableLiveData;
        this.f0 = mutableLiveData2;
        rkd rkd = new rkd();
        rkd.m(gtj.a(new Bundle(), "/Local/AllPicture"));
        this.g0 = rkd;
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel
    public final int M(String str, String str2) {
        com.oplus.gallery.business_lib.timeline.viewmodel.a aVar;
        cdm cdm;
        nbb[] nbbArr;
        qlc qlc;
        qlc B;
        fue fue;
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(str2, "path");
        e eVar = this.p;
        if (eVar == null || (aVar = eVar.e) == null || (cdm = aVar.f) == null || (nbbArr = cdm.b) == null) {
            return -1;
        }
        for (nbb nbb : nbbArr) {
            if (!(nbb == null || (qlc = nbb.b) == null || (B = vlc.B(qlc)) == null || (fue = B.b) == null)) {
                Intrinsics.checkNotNull(fue);
                if (Intrinsics.areEqual(str2, fue.toString())) {
                    return nbb.f7521a;
                }
            }
        }
        return -1;
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel
    public final fue S(int i) {
        com.oplus.gallery.business_lib.timeline.viewmodel.a aVar;
        cdm cdm;
        nbb b;
        qlc qlc;
        qlc B;
        fue fue;
        e eVar = this.p;
        if (eVar != null && (aVar = eVar.e) != null && (cdm = aVar.f) != null && (b = cdm.b(i)) != null && (qlc = b.b) != null && (B = vlc.B(qlc)) != null && (fue = B.b) != null) {
            return fue;
        }
        kg8.K(this.f13675a, bic.a("getPath item is null, pos:", i), null);
        return null;
    }

    @Override // com.oplus.aiunit.vision.ina
    public final void addStyle(StyleType styleType, StyleData styleData) {
        Intrinsics.checkNotNullParameter(styleType, "type");
        Intrinsics.checkNotNullParameter(styleData, "styleData");
        this.a0.addStyle(styleType, styleData);
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x00eb  */
    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e0() {
        /*
        // Method dump skipped, instructions count: 373
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.explorepage.person.PersonDetailTimelineViewModel.e0():void");
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.TimeNodeViewModel, com.oplus.aiunit.vision.yca
    public final String getId() {
        return this.b0;
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel
    public final sla<fue> getSelectionModel() {
        return this.g0;
    }

    @Override // com.oplus.aiunit.vision.ina
    public final StyleData getStyle(StyleType styleType) {
        Intrinsics.checkNotNullParameter(styleType, "type");
        return this.a0.getStyle(styleType);
    }
}
