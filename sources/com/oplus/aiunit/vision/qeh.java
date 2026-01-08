package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.provider.Settings;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.pmsticker.PmStickerBeanUiId;
import com.oplus.gallery.photoeditor.editingvvm.pmsticker.PmStickerMissionChecker;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PmStickerVM.kt */
/* loaded from: classes10.dex */
public final class qeh extends s96 {
    public boolean h;
    public boolean i;
    public boolean j;
    public mbe k;
    public boolean m;
    public k8i<peh> o;
    public final Lazy f = LazyKt.lazy(new d(this));
    public final Lazy g = LazyKt.lazy(new a(this));
    public int l = -1;
    public final c n = new c(this);
    public final g p = new g(this);
    public final b q = new b(this);
    public final f r = new f(this);
    public final e s = new e(this);
    public final h t = new h(this);

    /* compiled from: PmStickerVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<j42> {
        final /* synthetic */ qeh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(qeh qeh) {
            super(0);
            this.this$0 = qeh;
        }

        @Override // kotlin.jvm.functions.Function0
        public final j42 invoke() {
            return new j42(this.this$0.d.getApplicationContext());
        }
    }

    /* compiled from: PmStickerVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ qeh f8950a;

        public b(qeh qeh) {
            this.f8950a = qeh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            boolean z;
            Bitmap bitmap;
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            qeh qeh = this.f8950a;
            mbe mbe = qeh.k;
            if (mbe != null) {
                z = Intrinsics.areEqual(mbe.b(), Boolean.FALSE);
            } else {
                z = false;
            }
            if (z) {
                kg8.c("PmStickerVM", 3, veh.INSTANCE);
                ie72.a(false, true);
            } else {
                mbe mbe2 = qeh.k;
                if (mbe2 != null) {
                    bitmap = mbe2.c();
                } else {
                    bitmap = null;
                }
                qeh.f9810a.B(new lf8(1, bitmap, qeh, ie72));
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PmStickerVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends n67<j42> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ qeh f8951a;

        public c(qeh qeh) {
            this.f8951a = qeh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final j42 b() {
            return (j42) this.f8951a.g.getValue();
        }
    }

    /* compiled from: PmStickerVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Integer> {
        final /* synthetic */ qeh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(qeh qeh) {
            super(0);
            this.this$0 = qeh;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.d.getResources().getDimensionPixelSize(R$dimen.picture3d_pm_sticker_menu_item_size));
        }
    }

    /* compiled from: PmStickerVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends irk<List<? extends heh>, heh> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ qeh f8952a;

        public e(qeh qeh) {
            this.f8952a = qeh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final heh b(List<? extends heh> list) {
            List<? extends heh> list2 = list;
            Intrinsics.checkNotNullParameter(list2, BusinessConstants.PARAM_ARG);
            qeh qeh = this.f8952a;
            if (!qeh.m) {
                qeh.m = true;
                heh heh = (heh) CollectionsKt.firstOrNull((List<? extends Object>) list2);
                if (heh != null) {
                    qeh.l = 0;
                    return heh;
                }
            }
            return null;
        }
    }

    /* compiled from: PmStickerVM.kt */
    /* loaded from: classes10.dex */
    public static final class f extends irk<mbe, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ qeh f8953a;

        public f(qeh qeh) {
            this.f8953a = qeh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(mbe mbe) {
            mbe mbe2 = mbe;
            Intrinsics.checkNotNullParameter(mbe2, BusinessConstants.PARAM_ARG);
            kg8.e("PmStickerVM", "[setStickerSaveListenerRep] set sticker save listener", null);
            this.f8953a.k = mbe2;
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PmStickerVM.kt */
    /* loaded from: classes10.dex */
    public static final class g extends irk<peh, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ qeh f8954a;

        /* compiled from: PmStickerVM.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f8955a;

            static {
                int[] iArr = new int[PmStickerBeanUiId.values().length];
                try {
                    iArr[PmStickerBeanUiId.INIT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f8955a = iArr;
            }
        }

        public g(qeh qeh) {
            this.f8954a = qeh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(peh peh) {
            peh peh2 = peh;
            Intrinsics.checkNotNullParameter(peh2, BusinessConstants.PARAM_ARG);
            if (a.f8955a[peh2.f8472a.ordinal()] == 1) {
                qeh qeh = this.f8954a;
                qeh.getClass();
                Context context = null;
                Job unused = BuildersKt__Builders_commonKt.launch$default(qeh, null, null, new seh(qeh, null), 3, null);
                PmStickerMissionChecker.a aVar = PmStickerMissionChecker.f14969a;
                teh teh = new teh(qeh);
                Intrinsics.checkNotNullParameter(teh, "listener");
                PmStickerMissionChecker.b = teh;
                Context context2 = zt4.f13129a;
                if (context2 != null) {
                    context = context2;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                Uri uri = PmStickerMissionChecker.Mission.GAME.getUri();
                PmStickerMissionChecker.a aVar2 = PmStickerMissionChecker.f14969a;
                if (uri != null) {
                    et4.a(context, uri, false, aVar2);
                }
                Uri uri2 = PmStickerMissionChecker.Mission.CHARGE.getUri();
                if (uri2 != null) {
                    et4.a(context, uri2, false, aVar2);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PmStickerVM.kt */
    /* loaded from: classes10.dex */
    public static final class h extends irk<Integer, Integer> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ qeh f8956a;

        public h(qeh qeh) {
            this.f8956a = qeh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Integer b(Integer num) {
            int intValue = num.intValue();
            qeh qeh = this.f8956a;
            if (intValue >= 0) {
                qeh.l = intValue;
            }
            return Integer.valueOf(qeh.l);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qeh(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
    }

    public static final Object o(qeh qeh, Continuation continuation) {
        boolean z;
        qeh.getClass();
        PmStickerMissionChecker.a aVar = PmStickerMissionChecker.f14969a;
        PmStickerMissionChecker.Mission mission = PmStickerMissionChecker.Mission.GAME;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        boolean z2 = false;
        if (Settings.Global.getInt(context.getContentResolver(), mission.getSettingName(), 0) != 0) {
            z = true;
        } else {
            z = false;
        }
        qeh.h = z;
        PmStickerMissionChecker.Mission mission2 = PmStickerMissionChecker.Mission.CHARGE;
        Context context2 = zt4.f13129a;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = null;
        }
        if (Settings.Global.getInt(context2.getContentResolver(), mission2.getSettingName(), 0) != 0) {
            z2 = true;
        }
        qeh.i = z2;
        Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new reh(qeh, null), continuation);
        if (withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return withContext;
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        super.onCreate();
        xpa xpa = this.c;
        if (xpa != null) {
            this.o = xpa.k("PmStickerVM/PmStickerUiState", this.p);
            xpa.o("PmStickerVM/CreateBitmapIconPack", this.n);
            xpa.o("StickerVM/SetPmStickerSaveListener", this.r);
            xpa.o("StickerVM/FirstAddSticker", this.s);
            xpa.o("StickerVM/UpdateCurrentPos", this.t);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        xpa xpa = this.c;
        if (xpa != null) {
            han.n(xpa, "PmStickerVM/PmStickerUiState", this.p, this.o);
            xpa.b("PmStickerVM/CreateBitmapIconPack", this.n);
            xpa.b("StickerVM/SetPmStickerSaveListener", this.r);
            xpa.b("StickerVM/FirstAddSticker", this.s);
            xpa.b("StickerVM/UpdateCurrentPos", this.t);
        }
        ((j42) this.g.getValue()).d();
        Context context = null;
        PmStickerMissionChecker.b = null;
        Context context2 = zt4.f13129a;
        if (context2 != null) {
            context = context2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        et4.b(context, PmStickerMissionChecker.f14969a);
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onPause() {
        super.onPause();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.b("OperatingAction/Confirm", this.q);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onResume() {
        super.onResume();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.o("OperatingAction/Confirm", this.q);
        }
    }
}
