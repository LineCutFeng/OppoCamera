package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.zva;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.foundation.tracing.constant.AIEditGalleryError;
import com.oplus.gallery.framework.abilities.config.SensitiveFuncBanItem;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.ImageQualityEnhanceStatus;
import com.oplus.gallery.photoeditor.editingvvm.operating.ActionResultCode;
import com.oplus.gallery.photoeditor.editingvvm.operating.ActionType;
import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingType;
import com.oplus.gallery.photoeditor.editingvvm.operating.SubPageState;
import com.oplus.gallery.photoeditor.track.EditExceptionType;
import com.oplus.tbluniformeditor.plugins.imagequalityenhance.Constant;
import java.util.List;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ImageQualityEnhanceVM.kt */
@SourceDebugExtension({"SMAP\nImageQualityEnhanceVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageQualityEnhanceVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/ImageQualityEnhanceVM\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1060:1\n1#2:1061\n29#3:1062\n81#4:1063\n*S KotlinDebug\n*F\n+ 1 ImageQualityEnhanceVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/ImageQualityEnhanceVM\n*L\n529#1:1062\n529#1:1063\n*E\n"})
/* loaded from: classes10.dex */
public final class fwa extends s96 {
    public final d i;
    public eva p;
    public k8i<ImageQualityEnhanceStatus> q;
    public gmd<Unit> r;
    public gmd<Unit> s;
    public k8i<Bitmap> t;
    public gmd<Unit> u;
    public cwa v;
    public final boolean w;
    public k8i<Boolean> x;
    public qlc y;
    public boolean f = true;
    public final f g = new f(this);
    public final c h = new c(this);
    public final e j = new e(this);
    public final i k = new i(this);
    public final hva l = new hva(new j(this));
    public final h m = new h(this);
    public final k n = new k(this);
    public final a o = new a(this);

    /* compiled from: ImageQualityEnhanceVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends irk<Boolean, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ fwa f4307a;

        public a(fwa fwa) {
            this.f4307a = fwa;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Boolean bool) {
            boolean booleanValue = bool.booleanValue();
            fwa fwa = this.f4307a;
            if (booleanValue) {
                fwa.getClass();
                kg8.b("ImageQualityEnhanceVM", 5, "registerActionTopics");
                xpa xpa = fwa.c;
                if (xpa != null) {
                    xpa.o("OperatingAction/Confirm", fwa.j);
                    xpa.o("OperatingAction/Cancel", fwa.i);
                }
            } else {
                fwa.getClass();
                kg8.b("ImageQualityEnhanceVM", 5, "unregisterActionTopics");
                xpa xpa2 = fwa.c;
                if (xpa2 != null) {
                    xpa2.b("OperatingAction/Confirm", fwa.j);
                    xpa2.b("OperatingAction/Cancel", fwa.i);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ImageQualityEnhanceVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
        }
    }

    /* compiled from: ImageQualityEnhanceVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends irk<Boolean, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ fwa f4308a;

        public c(fwa fwa) {
            this.f4308a = fwa;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Boolean bool) {
            boolean booleanValue = bool.booleanValue();
            kg8.c("ImageQualityEnhanceVM", 3, new gwa(booleanValue));
            fwa fwa = this.f4308a;
            if (booleanValue) {
                xpa xpa = fwa.c;
                if (xpa != null) {
                    han.e(xpa, "OperatingVM/Action", new qde(R$id.editor_id_text_action_cancel));
                }
            } else {
                fwa.o(false);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ImageQualityEnhanceVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ fwa f4309a;
        public final /* synthetic */ EditingVM b;

        public d(fwa fwa, EditingVM editingVM) {
            this.f4309a = fwa;
            this.b = editingVM;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            kg8.c("ImageQualityEnhanceVM", 3, hwa.INSTANCE);
            fwa fwa = this.f4309a;
            dwa.b(fwa.v, false);
            fwa.o(false);
            ie72.a(false, true);
            if (fwa.w) {
                kg8.c("ImageQualityEnhanceVM", 3, new iwa(fwa.l.c));
                gmd<Unit> gmd = fwa.u;
                if (gmd != null) {
                    gmd.a(SubPageState.CANCEL_EXIT, new jwa());
                }
            }
            this.b.b.z();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ImageQualityEnhanceVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ fwa f4310a;

        public e(fwa fwa) {
            this.f4310a = fwa;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            gmd<Unit> gmd;
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            fwa fwa = this.f4310a;
            dwa.b(fwa.v, true);
            ie72.a(true, true);
            if (fwa.w && (gmd = fwa.u) != null) {
                gmd.a(SubPageState.CONFIRM_EXIT, new nwa());
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ImageQualityEnhanceVM.kt */
    /* loaded from: classes10.dex */
    public static final class f extends irk<Boolean, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ fwa f4311a;

        public f(fwa fwa) {
            this.f4311a = fwa;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Boolean bool) {
            qlc qlc;
            boolean booleanValue = bool.booleanValue();
            fwa fwa = this.f4311a;
            fwa.f = booleanValue;
            kg8.i("ImageQualityEnhanceVM", qwa.INSTANCE, 2);
            if (!fwa.e) {
                xpa xpa = fwa.c;
                if (xpa != null) {
                    qlc = (qlc) han.b(xpa, "InputArgumentsVM/MediaItem");
                } else {
                    qlc = null;
                }
                fwa.y = qlc;
                kwa kwa = new kwa(fwa);
                boolean z = false;
                if (bq4.f("image_quality_enhance_detect_state", 0) == 12) {
                    z = true;
                }
                if (z) {
                    kwa.invoke((kwa) Boolean.FALSE, (Boolean) ImageQualityEnhanceStatus.ENHANCE_OFFLINE);
                    qlc qlc2 = fwa.y;
                    if (qlc2 != null) {
                        cwa cwa = fwa.v;
                        Intrinsics.checkNotNullParameter(qlc2, "mediaItem");
                        AIEditGalleryError aIEditGalleryError = AIEditGalleryError.ERROR_ALGORITHM_OFFLINE;
                        if (cwa != null) {
                            sh6.a(EditExceptionType.PHOTO_EXCEPTION.ordinal(), aIEditGalleryError.getCode(), aIEditGalleryError.getMsg(), cwa.f3019a, qlc2);
                        }
                    }
                    kg8.i("ImageQualityEnhanceVM", lwa.INSTANCE, 2);
                } else if (bq4.g("image_quality_enhance_banned_time", 0) > System.currentTimeMillis()) {
                    kwa.invoke((kwa) Boolean.FALSE, (Boolean) ImageQualityEnhanceStatus.CONTENT_REFUSE_PUNISH);
                    qlc qlc3 = fwa.y;
                    if (qlc3 != null) {
                        cwa cwa2 = fwa.v;
                        Intrinsics.checkNotNullParameter(qlc3, "mediaItem");
                        AIEditGalleryError aIEditGalleryError2 = AIEditGalleryError.ERROR_FUNCTION_BANNED;
                        if (cwa2 != null) {
                            sh6.a(EditExceptionType.PHOTO_EXCEPTION.ordinal(), aIEditGalleryError2.getCode(), aIEditGalleryError2.getMsg(), cwa2.f3019a, qlc3);
                        }
                    }
                    kg8.i("ImageQualityEnhanceVM", mwa.INSTANCE, 2);
                } else {
                    kwa.invoke((kwa) Boolean.TRUE, (Boolean) null);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ImageQualityEnhanceVM.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $imageEdited;
        final /* synthetic */ List<yde> $recordList;
        final /* synthetic */ int $stackIndex;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.yde> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z, int i, List<? extends yde> list) {
            super(0);
            this.$imageEdited = z;
            this.$stackIndex = i;
            this.$recordList = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "imageEdited, imageEdited=" + this.$imageEdited + ", stackIndex=" + this.$stackIndex + ", recordList=" + this.$recordList;
        }
    }

    /* compiled from: ImageQualityEnhanceVM.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function1<d4a, Unit> {
        final /* synthetic */ fwa this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(fwa fwa) {
            super(1);
            this.this$0 = fwa;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(d4a d4a) {
            invoke(d4a);
            return Unit.INSTANCE;
        }

        public final void invoke(d4a d4a) {
            Intrinsics.checkNotNullParameter(d4a, "it");
            kg8.e("ImageQualityEnhanceVM", "[onEffectUsageChanged] effectUsage is " + d4a, null);
            hva hva = this.this$0.l;
            hva.getClass();
            boolean areEqual = Intrinsics.areEqual(d4a != null ? d4a.c() : null, AvEffect.u.f14122a);
            gva gva = hva.b;
            if (areEqual) {
                d4a d4a2 = hva.c;
                if (d4a2 != null) {
                    d4a2.h(Constant.IMAGE_QUALITY_ENHANCE_KEY_RESPONSE_RESULT, gva);
                }
                hva.c = d4a;
                d4a.e(Constant.IMAGE_QUALITY_ENHANCE_KEY_RESPONSE_RESULT, gva);
                return;
            }
            d4a d4a3 = hva.c;
            if (d4a3 != null) {
                d4a3.h(Constant.IMAGE_QUALITY_ENHANCE_KEY_RESPONSE_RESULT, gva);
            }
            hva.c = null;
        }
    }

    /* compiled from: ImageQualityEnhanceVM.kt */
    /* loaded from: classes10.dex */
    public static final class i extends n67<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ fwa f4312a;

        public i(fwa fwa) {
            this.f4312a = fwa;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final Unit b() {
            fwa fwa = this.f4312a;
            eva eva = fwa.p;
            if (eva != null) {
                kg8.e("ImageQualityEnhanceVM", "pushStack. ONLY_RECORD", null);
                s96.g(fwa, eva, OperatingType.ONLY_RECORD, false, null, 12);
                fwa.p = null;
            }
            fwa.r(ImageQualityEnhanceStatus.ENHANCE_RECORD_OPT_SUCCESS);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ImageQualityEnhanceVM.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class j extends FunctionReferenceImpl implements Function1<iva, Unit> {
        public j(Object obj) {
            super(1, obj, fwa.class, "handleResult", "handleResult(Lcom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/ImageQualityEnhanceResult;)V", 0);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(iva iva) {
            invoke(iva);
            return Unit.INSTANCE;
        }

        public final void invoke(iva iva) {
            fwa fwa = (fwa) this.receiver;
            cwa cwa = fwa.v;
            if (cwa != null) {
                cwa.e++;
                cwa.c = System.currentTimeMillis() - 0;
            }
            fw4.a(fwa, new uwa(iva, fwa));
        }
    }

    /* compiled from: ImageQualityEnhanceVM.kt */
    /* loaded from: classes10.dex */
    public static final class k extends irk<ss, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ fwa f4313a;

        public k(fwa fwa) {
            this.f4313a = fwa;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ss ssVar) {
            int i;
            boolean z;
            ss ssVar2 = ssVar;
            Intrinsics.checkNotNullParameter(ssVar2, BusinessConstants.PARAM_ARG);
            fwa fwa = this.f4313a;
            ImageQualityEnhanceStatus p = fwa.p();
            if (p == null) {
                i = -1;
            } else {
                i = zva.a.f13152a[p.ordinal()];
            }
            if (i == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                xyi xyi = new xyi(R$string.picture3d_editor_text_image_quality_enhance_dialog_title_revert_image, R$string.picture3d_editor_text_image_quality_enhance_dialog_hint_revert_image, new zwa(new bxa(fwa, ssVar2), new cxa(ssVar2)));
                xpa xpa = fwa.c;
                if (xpa != null) {
                    han.e(xpa, "NotificationVM/NotificationAction", xyi);
                }
            } else {
                fwa.r(ImageQualityEnhanceStatus.ENHANCE_RESTORE);
                ActionType actionType = ActionType.RESTORE;
                ActionResultCode actionResultCode = ActionResultCode.CONTINUE;
                Intrinsics.checkNotNullParameter(actionType, "type");
                Intrinsics.checkNotNullParameter(actionResultCode, "result");
                ssVar2.onResult();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fwa(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        boolean z = true;
        this.i = new d(this, editingVM);
        e9a h2 = h();
        this.w = (h2 == null || h2.u() != 2) ? false : z;
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.fpa
    public final void G() {
        kg8.e("ImageQualityEnhanceVM", "onUnbind.", null);
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.fpa
    public final void b() {
        kg8.e("ImageQualityEnhanceVM", "onBind.", null);
    }

    public final void o(boolean z) {
        xpa xpa;
        kg8.e("ImageQualityEnhanceVM", "cancel.", null);
        ImageQualityEnhanceStatus p = p();
        ImageQualityEnhanceStatus imageQualityEnhanceStatus = ImageQualityEnhanceStatus.ENHANCE_RECORD_OPT_SUCCESS;
        if (p != imageQualityEnhanceStatus) {
            eva eva = this.p;
            if (eva != null) {
                a(eva, z);
            }
            r(ImageQualityEnhanceStatus.ENHANCE_CANCEL_START);
        }
        if (p() == imageQualityEnhanceStatus && this.w && (xpa = this.c) != null) {
            yde yde = (yde) han.d(xpa, "OperatingVM/UndoStackAndEffect", b.INSTANCE, Boolean.valueOf(z));
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        super.onCreate();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.o("ImageQualityEnhanceVM/EnhanceExecute", this.g);
            xpa.o("ImageQualityEnhanceVM/EnhanceInterrupt", this.h);
            xpa.o("ImageQualityEnhanceVM/PushStack", this.k);
            xpa.o("ImageQualityEnhanceVM/RestoreIntercept", this.n);
            xpa.o("ImageQualityEnhanceVM/ActionTopics", this.o);
            han.l(xpa, "OperatingVM/EffectUsage", this.m);
            this.q = xpa.j(ImageQualityEnhanceStatus.IDLE, "ImageQualityEnhanceVM/EnhanceStatus");
            this.r = han.k(xpa, "PreviewVM/IsTouchable");
            this.s = han.k(xpa, "PreviewVM/IsScrollable");
            this.t = xpa.j(null, "ImageQualityEnhanceVM/EnhanceEffectBitmap");
            this.x = xpa.j(null, "ImageQualityEnhanceVM/IsImageDeterioration");
            if (this.w) {
                kg8.c("ImageQualityEnhanceVM", 3, axa.INSTANCE);
                this.u = han.k(xpa, "OperatingVM/SubPageState");
            }
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.b("ImageQualityEnhanceVM/EnhanceExecute", this.g);
            xpa.b("ImageQualityEnhanceVM/EnhanceInterrupt", this.h);
            xpa.b("ImageQualityEnhanceVM/PushStack", this.k);
            xpa.b("ImageQualityEnhanceVM/RestoreIntercept", this.n);
            xpa.b("ImageQualityEnhanceVM/ActionTopics", this.o);
            xpa.h("OperatingVM/EffectUsage", this.m);
            han.p(xpa, "ImageQualityEnhanceVM/EnhanceStatus", this.q);
            han.s(xpa, "PreviewVM/IsTouchable", this.r);
            han.s(xpa, "PreviewVM/IsScrollable", this.s);
            han.p(xpa, "ImageQualityEnhanceVM/EnhanceEffectBitmap", this.t);
            han.p(xpa, "ImageQualityEnhanceVM/IsImageDeterioration", this.x);
            if (this.w) {
                kg8.c("ImageQualityEnhanceVM", 3, fxa.INSTANCE);
                han.s(xpa, "OperatingVM/SubPageState", this.u);
            }
        }
        hva hva = this.l;
        d4a d4a = hva.c;
        if (d4a != null) {
            d4a.h(Constant.IMAGE_QUALITY_ENHANCE_KEY_RESPONSE_RESULT, hva.b);
        }
        hva.c = null;
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onPause() {
        super.onPause();
        kg8.e("ImageQualityEnhanceVM", "onPause.", null);
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onResume() {
        super.onResume();
        kg8.e("ImageQualityEnhanceVM", "onResume.", null);
        fw4.g(null, new gxa(this), 3);
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onStop() {
        super.onStop();
        kg8.e("ImageQualityEnhanceVM", "onStop.", null);
    }

    public final ImageQualityEnhanceStatus p() {
        ImageQualityEnhanceStatus imageQualityEnhanceStatus;
        xpa xpa = this.c;
        if (xpa == null || (imageQualityEnhanceStatus = (ImageQualityEnhanceStatus) han.b(xpa, "ImageQualityEnhanceVM/EnhanceStatus")) == null) {
            return ImageQualityEnhanceStatus.UNKNOWN_ERROR;
        }
        return imageQualityEnhanceStatus;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0025, code lost:
        if ((!r3.isEmpty()) == true) goto L_0x0029;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean q(int r4) {
        /*
            r3 = this;
            com.oplus.aiunit.vision.x18 r0 = new com.oplus.aiunit.vision.x18
            com.oplus.gallery.photoeditor.editingvvm.operating.RecordFindType r1 = com.oplus.gallery.photoeditor.editingvvm.operating.RecordFindType.FIND_LAST
            r2 = 4
            r0.<init>(r4, r1, r2)
            com.oplus.aiunit.vision.xpa r3 = r3.c
            if (r3 == 0) goto L_0x0019
            java.lang.String r1 = "OperatingVM/FindSpecificRecords"
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.Object r3 = com.oplus.aiunit.vision.han.d(r3, r1, r0)
            java.util.List r3 = (java.util.List) r3
            goto L_0x001a
        L_0x0019:
            r3 = 0
        L_0x001a:
            if (r3 == 0) goto L_0x0028
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r1 = 1
            r0 = r0 ^ r1
            if (r0 != r1) goto L_0x0028
            goto L_0x0029
        L_0x0028:
            r1 = 0
        L_0x0029:
            com.oplus.aiunit.vision.fwa$g r0 = new com.oplus.aiunit.vision.fwa$g
            r0.<init>(r1, r4, r3)
            java.lang.String r3 = "ImageQualityEnhanceVM"
            r4 = 5
            com.oplus.aiunit.vision.kg8.c(r3, r4, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fwa.q(int):boolean");
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Throwable, kotlin.coroutines.Continuation] */
    public final void r(ImageQualityEnhanceStatus imageQualityEnhanceStatus) {
        boolean z;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        eva eva;
        boolean a2 = zva.a(imageQualityEnhanceStatus);
        th = 0;
        kg8.e("ImageQualityEnhanceVM", "onStatusChange. status=" + imageQualityEnhanceStatus + "， isEnhancing=" + a2, th);
        boolean z2 = false;
        if (zva.b(imageQualityEnhanceStatus) && (eva = this.p) != null) {
            s96.l(this, eva, false, 4);
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, tfj.i(Dispatchers.INSTANCE), null, new hxa(this, !a2, th), 2, null);
        Intrinsics.checkNotNullParameter(imageQualityEnhanceStatus, "<this>");
        if (imageQualityEnhanceStatus != ImageQualityEnhanceStatus.IDLE && !zva.a(imageQualityEnhanceStatus)) {
            z = true;
        } else {
            z = false;
        }
        gmd<Unit> gmd = this.r;
        if (gmd != null) {
            gmd.a(Boolean.valueOf(z));
        }
        gmd<Unit> gmd2 = this.s;
        if (gmd2 != null) {
            gmd2.a(Boolean.valueOf(z));
        }
        ImageQualityEnhanceStatus imageQualityEnhanceStatus2 = ImageQualityEnhanceStatus.CONTENT_REFUSE;
        Application application = this.d;
        if (imageQualityEnhanceStatus == imageQualityEnhanceStatus2) {
            Context applicationContext = application.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(yla.class);
            } else {
                autoCloseable = th;
            }
            yla yla = (yla) autoCloseable;
            if (yla != null) {
                try {
                    yla.s7(SensitiveFuncBanItem.IMAGE_QUALITY_ENHANCE);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                        AutoCloseableKt.closeFinally(yla, th);
                    }
                }
            }
        }
        if (p() == ImageQualityEnhanceStatus.ENHANCE_CANCEL_START) {
            Intrinsics.checkNotNullParameter(imageQualityEnhanceStatus, "<this>");
            if (zva.a.f13152a[imageQualityEnhanceStatus.ordinal()] == 1) {
                z2 = true;
            }
            if (!z2 && imageQualityEnhanceStatus != ImageQualityEnhanceStatus.ENHANCE_CANCEL_END) {
                kg8.o("ImageQualityEnhanceVM", "notifyStatusChange. hasCancelled. ignore " + imageQualityEnhanceStatus, th);
                return;
            }
        }
        ImageQualityEnhanceStatus imageQualityEnhanceStatus3 = ImageQualityEnhanceStatus.REACH_DAY_LIMIT;
        xpa xpa = this.c;
        if (imageQualityEnhanceStatus == imageQualityEnhanceStatus3) {
            xf6 xf6 = new xf6(null, application.getResources().getString(R$string.picture3d_editor_text_function_use_frequently_tips), null, null, null, false, Integer.valueOf(com.oplus.gallery.basebiz.R$string.common_ok), null, null, null, new dxa(this), 8059);
            if (xpa != null) {
                han.e(xpa, "NotificationVM/NotificationAction", xf6);
            }
        } else if (imageQualityEnhanceStatus == ImageQualityEnhanceStatus.ENHANCE_OFFLINE) {
            xf6 xf62 = new xf6(null, null, null, Integer.valueOf(R$string.picture3d_editor_text_image_quality_enhance_offline_title), Integer.valueOf(R$string.picture3d_editor_text_image_quality_enhance_offline_desc), false, Integer.valueOf(com.oplus.gallery.basebiz.R$string.common_ok), null, null, null, new exa(), 8015);
            if (xpa != null) {
                han.e(xpa, "NotificationVM/NotificationAction", xf62);
            }
        } else {
            k8i<ImageQualityEnhanceStatus> k8i = this.q;
            if (k8i != null) {
                k8i.a(imageQualityEnhanceStatus);
            }
        }
    }
}
