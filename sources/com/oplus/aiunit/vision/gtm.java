package com.oplus.aiunit.vision;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.collection.ArrayMap;
import com.oplus.aiunit.vision.qs;
import com.oplus.aiunit.vision.wp4;
import com.oplus.aiunit.vision.y11;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.foundation.opengl.transform.Pose;
import com.oplus.gallery.foundation.ui.R$dimen;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$integer;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingType;
import com.oplus.gallery.photoeditor.editingvvm.operating.RecordFindType;
import com.oplus.gallery.photoeditor.editingvvm.operating.SubPageState;
import com.oplus.gallery.photoeditor.editingvvm.preview.c;
import com.oplus.gallery.photoeditor.editingvvm.transform.RotateOrientation;
import com.oplus.gallery.photoeditor.editingvvm.transform.TransformBeanId;
import com.oplus.tbluniformeditor.plugins.adjustment.data.Const;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: TransformVM.kt */
@SourceDebugExtension({"SMAP\nTransformVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/transform/TransformVM\n+ 2 ArrayMap.kt\nandroidx/collection/ArrayMapKt\n+ 3 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 7 Matrix.kt\nandroidx/core/graphics/MatrixKt\n*L\n1#1,1119:1\n22#2:1120\n45#3,4:1121\n46#3,3:1133\n46#3,3:1136\n766#4:1125\n857#4,2:1126\n1855#4,2:1129\n1#5:1128\n1#5:1132\n1#5:1140\n563#6:1131\n32#7:1139\n*S KotlinDebug\n*F\n+ 1 TransformVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/transform/TransformVM\n*L\n136#1:1120\n393#1:1121,4\n849#1:1133,3\n911#1:1136,3\n535#1:1125\n535#1:1126,2\n535#1:1129,2\n816#1:1132\n914#1:1140\n816#1:1131\n914#1:1139\n*E\n"})
/* loaded from: classes10.dex */
public final class gtm extends s96 {
    public k8i<Boolean> A;
    public final Lazy E;
    public k8i<ftm> g;
    public ftm k;
    public k8i<Boolean> w;
    public k8i<Boolean> x;
    public k8i<ry4> y;
    public final Lazy f = LazyKt.lazy(h.INSTANCE);
    public final Lazy h = LazyKt.lazy(new u(this));
    public final ArrayMap<Integer, gqm> i = new ArrayMap<>();
    public List<? extends sl6> j = CollectionsKt.emptyList();
    public final int l = R$id.picture3d_editor_id_calibration_auto;
    public final int m = R$id.picture3d_editor_id_calibration;
    public final int n = R$id.picture3d_editor_id_calibration_vertical;
    public final int o = R$id.picture3d_editor_id_calibration_horizontal;
    public final Lazy p = LazyKt.lazy(new g(this));
    public final v q = new v(this);
    public final e r = new e(this);
    public final p s = new p(this);
    public final d t = new d(this);
    public final l u = new l(this);
    public final q v = new q(this);
    public final f z = new f(this);
    public final k B = new k(this);
    public final b C = new b(this);
    public final j D = new j(this);
    public final Lazy F = LazyKt.lazy(new m(this));
    public final Lazy G = LazyKt.lazy(new o(this));
    public final Lazy H = LazyKt.lazy(new n(this));
    public final Lazy O = LazyKt.lazy(new r(this));
    public final Lazy P = LazyKt.lazy(new t(this));
    public final Lazy Q = LazyKt.lazy(new s(this));

    /* compiled from: TransformVM.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f4738a;

        static {
            int[] iArr = new int[RotateOrientation.values().length];
            try {
                iArr[RotateOrientation.ROTATE_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RotateOrientation.ROTATE_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f4738a = iArr;
        }
    }

    /* compiled from: TransformVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends irk<Boolean, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gtm f4739a;

        public b(gtm gtm) {
            this.f4739a = gtm;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Boolean bool) {
            boolean booleanValue = bool.booleanValue();
            gtm gtm = this.f4739a;
            if (booleanValue) {
                gtm.getClass();
                kg8.b("TransformVM", 5, "registerActionTopics");
                xpa xpa = gtm.c;
                if (xpa != null) {
                    xpa.o("OperatingAction/Restore", gtm.u);
                    xpa.o("OperatingAction/Confirm", gtm.r);
                    xpa.o("OperatingAction/Cancel", gtm.t);
                }
            } else {
                gtm.getClass();
                kg8.b("TransformVM", 5, "unregisterActionTopics");
                xpa xpa2 = gtm.c;
                if (xpa2 != null) {
                    xpa2.b("OperatingAction/Restore", gtm.u);
                    xpa2.b("OperatingAction/Confirm", gtm.r);
                    xpa2.b("OperatingAction/Cancel", gtm.t);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: TransformVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<x3a> {
        final /* synthetic */ EditingVM $editingVM;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(EditingVM editingVM) {
            super(0);
            this.$editingVM = editingVM;
        }

        @Override // kotlin.jvm.functions.Function0
        public final x3a invoke() {
            int i = x3a.f11951a;
            EditingVM editingVM = this.$editingVM;
            Intrinsics.checkNotNullParameter(editingVM, "editingVM");
            return new gf1(editingVM);
        }
    }

    /* compiled from: TransformVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gtm f4740a;

        public d(gtm gtm) {
            this.f4740a = gtm;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            gtm gtm = this.f4740a;
            gtm.getClass();
            kg8.c("TransformVM", 3, mtm.INSTANCE);
            gtm.e = true;
            k8i<Boolean> k8i = gtm.w;
            if (k8i != null) {
                k8i.a(Boolean.FALSE);
            }
            gtm.x(new ntm(gtm, ie72), true);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: TransformVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gtm f4741a;

        public e(gtm gtm) {
            this.f4741a = gtm;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            Boolean bool;
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            gtm gtm = this.f4741a;
            htm htm = new htm(gtm, ie72);
            xpa xpa = gtm.c;
            if (xpa != null) {
                bool = (Boolean) han.b(xpa, "TransformVM/RememberedTransformEffect");
            } else {
                bool = null;
            }
            if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
                htm.invoke();
            } else if (xpa != null) {
                han.m(xpa, "TransformVM/RememberedTransformEffect", true, new ium(htm));
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: TransformVM.kt */
    /* loaded from: classes10.dex */
    public static final class f extends irk<ry4, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gtm f4742a;

        public f(gtm gtm) {
            this.f4742a = gtm;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ry4 ry4) {
            ry4 ry42 = ry4;
            Intrinsics.checkNotNullParameter(ry42, "cropAction");
            kg8.c("TransformVM", 3, new itm(ry42));
            k8i<ry4> k8i = this.f4742a.y;
            if (k8i != null) {
                k8i.a(ry42);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: TransformVM.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<Boolean> {
        final /* synthetic */ gtm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(gtm gtm) {
            super(0);
            this.this$0 = gtm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            e9a h = this.this$0.h();
            boolean z = true;
            if (!(h != null && h.e() == R$id.strategy_specific_transform) || !bq4.e("feature_is_support_200m_edit", false, 6)) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: TransformVM.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<Boolean> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_save_olive", false, 4));
        }
    }

    /* compiled from: TransformVM.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyRestore] click";
        }
    }

    /* compiled from: TransformVM.kt */
    /* loaded from: classes10.dex */
    public static final class j implements kui<Rect> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gtm f4743a;

        public j(gtm gtm) {
            this.f4743a = gtm;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.kui
        public final Rect a(Object[] objArr) {
            Boolean bool;
            Rect rect;
            Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
            if (objArr.length < 2) {
                kg8.l("TransformVM", 3, "[previewAreaRep] error, args less than 2", null);
                return null;
            }
            Object obj = objArr[0];
            if (obj instanceof Boolean) {
                bool = (Boolean) obj;
            } else {
                bool = null;
            }
            if (bool == null) {
                return null;
            }
            boolean booleanValue = bool.booleanValue();
            Object obj2 = objArr[1];
            if (obj2 instanceof Rect) {
                rect = (Rect) obj2;
            } else {
                rect = null;
            }
            if (rect == null) {
                return null;
            }
            int dimensionPixelOffset = this.f4743a.d.getResources().getDimensionPixelOffset(R$dimen.common_touchable_offset);
            int i = wp4.d.f;
            if (booleanValue) {
                return new Rect(rect.left, rect.top, rect.right, rect.bottom - dimensionPixelOffset);
            }
            return new Rect(rect.left + i, rect.top, rect.right - i, rect.bottom);
        }
    }

    /* compiled from: TransformVM.kt */
    /* loaded from: classes10.dex */
    public static final class k extends irk<Boolean, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gtm f4744a;

        public k(gtm gtm) {
            this.f4744a = gtm;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Boolean bool) {
            boolean booleanValue = bool.booleanValue();
            k8i<Boolean> k8i = this.f4744a.A;
            if (k8i != null) {
                k8i.a(Boolean.valueOf(booleanValue));
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: TransformVM.kt */
    /* loaded from: classes10.dex */
    public static final class l implements kui<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gtm f4745a;

        public l(gtm gtm) {
            this.f4745a = gtm;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.kui
        public final Unit a(Object[] objArr) {
            Integer num;
            Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
            if (objArr.length > 1) {
                int i = 0;
                Object obj = objArr[0];
                dee dee = null;
                if (obj instanceof Integer) {
                    num = (Integer) obj;
                } else {
                    num = null;
                }
                if (num != null) {
                    i = num.intValue();
                }
                Object obj2 = objArr[1];
                if (obj2 instanceof dee) {
                    dee = (dee) obj2;
                }
                if (dee != null) {
                    gtm gtm = this.f4745a;
                    if (i == 0) {
                        gtm.w(dee);
                    } else {
                        bum bum = new bum(dee, gtm);
                        cum cum = new cum(dee);
                        gtm.getClass();
                        xyi xyi = new xyi(R$string.picture3d_editor_text_image_quality_enhance_dialog_title_revert_image, R$string.picture3d_editor_text_image_quality_enhance_dialog_hint_revert_image, new utm(bum, cum));
                        xpa xpa = gtm.c;
                        if (xpa != null) {
                            han.e(xpa, "NotificationVM/NotificationAction", xyi);
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: TransformVM.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<Integer> {
        final /* synthetic */ gtm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(gtm gtm) {
            super(0);
            this.this$0 = gtm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.d.getResources().getInteger(R$integer.picture3d_rotate_clip_rotate_default_value));
        }
    }

    /* compiled from: TransformVM.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function0<Integer> {
        final /* synthetic */ gtm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(gtm gtm) {
            super(0);
            this.this$0 = gtm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.d.getResources().getInteger(R$integer.picture3d_rotate_clip_rotate_end_value));
        }
    }

    /* compiled from: TransformVM.kt */
    /* loaded from: classes10.dex */
    public static final class o extends Lambda implements Function0<Integer> {
        final /* synthetic */ gtm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(gtm gtm) {
            super(0);
            this.this$0 = gtm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.d.getResources().getInteger(R$integer.picture3d_rotate_clip_rotate_start_value));
        }
    }

    /* compiled from: TransformVM.kt */
    /* loaded from: classes10.dex */
    public static final class q implements kui {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gtm f4747a;

        /* compiled from: TransformVM.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f4748a;

            static {
                int[] iArr = new int[SubPageState.values().length];
                try {
                    iArr[SubPageState.ENTER.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SubPageState.CANCEL_EXIT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[SubPageState.CONFIRM_EXIT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f4748a = iArr;
            }
        }

        public q(gtm gtm) {
            this.f4747a = gtm;
        }

        @Override // com.oplus.aiunit.vision.kui
        public final Object a(Object[] objArr) {
            SubPageState subPageState;
            dee dee;
            mth mth;
            ftm ftm;
            Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
            Object obj = objArr[0];
            RectF rectF = null;
            if (obj instanceof SubPageState) {
                subPageState = (SubPageState) obj;
            } else {
                subPageState = null;
            }
            if (subPageState != null) {
                Object obj2 = objArr[1];
                if (obj2 instanceof dee) {
                    dee = (dee) obj2;
                } else {
                    dee = null;
                }
                int i = a.f4748a[subPageState.ordinal()];
                gtm gtm = this.f4747a;
                if (i != 1) {
                    if (i == 2) {
                        gum gum = new gum(gtm);
                        xpa xpa = gtm.c;
                        if (xpa != null) {
                            han.m(xpa, "PreviewVM/PreviewAnimationState", false, new ytm(gtm, gum, true));
                        }
                    } else if (i == 3) {
                        xpa xpa2 = gtm.c;
                        if (xpa2 != null) {
                            mth = (mth) han.b(xpa2, "PreviewVM/PreviewAnimationProperties");
                        } else {
                            mth = null;
                        }
                        if (mth != null) {
                            rectF = mth.h;
                        }
                        kg8.c("TransformVM", 3, new hum(rectF, mth));
                        xpa xpa3 = gtm.c;
                        if (xpa3 == null || (ftm = (ftm) han.b(xpa3, "TransformVM/UiState")) == null) {
                            ftm = new ftm(null, null, null, 0, false, null, 0, false, 0, false, false, false, 65535);
                        }
                        ftm.d(TransformBeanId.UPDATE_CLIP_RECT);
                        k8i<ftm> k8i = gtm.g;
                        if (k8i != null) {
                            k8i.a(ftm);
                        }
                    }
                } else if (gtm.p(gtm)) {
                    gtm.o(gtm, new fum(dee));
                } else if (dee != null) {
                    dee.onResult(false);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: TransformVM.kt */
    /* loaded from: classes10.dex */
    public static final class r extends Lambda implements Function0<Integer> {
        final /* synthetic */ gtm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(gtm gtm) {
            super(0);
            this.this$0 = gtm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.d.getResources().getInteger(R$integer.picture3d_rotate_clip_tilt_default_value));
        }
    }

    /* compiled from: TransformVM.kt */
    /* loaded from: classes10.dex */
    public static final class s extends Lambda implements Function0<Integer> {
        final /* synthetic */ gtm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(gtm gtm) {
            super(0);
            this.this$0 = gtm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.d.getResources().getInteger(R$integer.picture3d_rotate_clip_tilt_end_value));
        }
    }

    /* compiled from: TransformVM.kt */
    /* loaded from: classes10.dex */
    public static final class t extends Lambda implements Function0<Integer> {
        final /* synthetic */ gtm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(gtm gtm) {
            super(0);
            this.this$0 = gtm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.d.getResources().getInteger(R$integer.picture3d_rotate_clip_tilt_start_value));
        }
    }

    /* compiled from: TransformVM.kt */
    @SourceDebugExtension({"SMAP\nTransformVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/transform/TransformVM$transformRemember$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1119:1\n1#2:1120\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class u extends Lambda implements Function0<yqm> {
        final /* synthetic */ gtm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(gtm gtm) {
            super(0);
            this.this$0 = gtm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final yqm invoke() {
            xpa xpa = this.this$0.c;
            if (xpa != null) {
                return new yqm(xpa);
            }
            return null;
        }
    }

    /* compiled from: TransformVM.kt */
    /* loaded from: classes10.dex */
    public static final class v extends irk<ftm, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gtm f4749a;

        /* compiled from: TransformVM.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f4750a;

            static {
                int[] iArr = new int[TransformBeanId.values().length];
                try {
                    iArr[TransformBeanId.RECOVER_UI.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[TransformBeanId.ROTATE_ORIENTATION.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[TransformBeanId.MIRROR_ORIENTATION.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[TransformBeanId.RATIO_ENTRY.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[TransformBeanId.OPEN_AUTO_CORRECTION.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f4750a = iArr;
            }
        }

        public v(gtm gtm) {
            this.f4749a = gtm;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX WARNING: Removed duplicated region for block: B:120:0x0404  */
        /* JADX WARNING: Removed duplicated region for block: B:123:0x0409  */
        /* JADX WARNING: Removed duplicated region for block: B:131:0x042d  */
        /* JADX WARNING: Removed duplicated region for block: B:134:0x043f  */
        /* JADX WARNING: Removed duplicated region for block: B:137:0x0451  */
        /* JADX WARNING: Removed duplicated region for block: B:141:0x046d  */
        /* JADX WARNING: Removed duplicated region for block: B:149:0x0485  */
        /* JADX WARNING: Removed duplicated region for block: B:153:0x0498  */
        /* JADX WARNING: Removed duplicated region for block: B:161:0x04b0  */
        /* JADX WARNING: Removed duplicated region for block: B:165:0x04c3  */
        /* JADX WARNING: Removed duplicated region for block: B:173:0x04db  */
        /* JADX WARNING: Removed duplicated region for block: B:177:0x04ee  */
        /* JADX WARNING: Removed duplicated region for block: B:185:0x0505  */
        /* JADX WARNING: Removed duplicated region for block: B:188:0x051b  */
        /* JADX WARNING: Removed duplicated region for block: B:191:0x05af  */
        /* JADX WARNING: Removed duplicated region for block: B:196:0x05c1  */
        /* JADX WARNING: Removed duplicated region for block: B:201:0x05d6  */
        /* JADX WARNING: Removed duplicated region for block: B:210:0x0480 A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:214:0x04ab A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:218:0x04d6 A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:222:0x0501 A[EDGE_INSN: B:222:0x0501->B:183:0x0501 ?: BREAK  , SYNTHETIC] */
        @Override // com.oplus.aiunit.vision.irk
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final kotlin.Unit b(com.oplus.aiunit.vision.ftm r54) {
            /*
            // Method dump skipped, instructions count: 1500
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gtm.v.b(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gtm(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        this.E = LazyKt.lazy(new c(editingVM));
    }

    public static final void o(gtm gtm, Function0 function0) {
        mth mth;
        ftm ftm;
        Size size;
        boolean z;
        int i2;
        boolean z2;
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        int i6;
        List list;
        boolean z5;
        mth mth2;
        boolean v2 = gtm.v();
        xpa xpa = gtm.c;
        if (v2) {
            if (xpa != null) {
                mth2 = (mth) han.b(xpa, "PreviewVM/PreviewAnimationProperties");
            } else {
                mth2 = null;
            }
            if (mth2 != null) {
                Pose pose = new Pose();
                pose.apply(mth2.c.a());
                Matrix affine = pose.affine();
                Intrinsics.checkNotNullExpressionValue(affine, "affine(...)");
                float[] fArr = new float[9];
                affine.getValues(fArr);
                s96.g(gtm, new xpm(new RectF(mth2.h), new RectF(mth2.g.a()), fArr), null, false, null, 10);
                function0.invoke();
                return;
            }
            return;
        }
        if (xpa != null) {
            mth = (mth) han.b(xpa, "PreviewVM/PreviewAnimationProperties");
        } else {
            mth = null;
        }
        if (mth != null) {
            gtm.x(ztm.INSTANCE, false);
            if (xpa == null || (ftm = (ftm) han.b(xpa, "TransformVM/UiState")) == null) {
                ftm = new ftm(null, null, null, 0, false, null, 0, false, 0, false, false, false, 65535);
            }
            if (xpa != null) {
                size = (Size) han.b(xpa, "PreviewVM/SurfaceSize");
            } else {
                size = null;
            }
            com.oplus.gallery.foundation.opengl.transform.Matrix matrix = new com.oplus.gallery.foundation.opengl.transform.Matrix();
            matrix.set(mth.c.a());
            com.oplus.gallery.foundation.opengl.transform.Matrix matrix2 = new com.oplus.gallery.foundation.opengl.transform.Matrix();
            j3a<Pose> j3a = mth.d;
            j3a.a().getTiltTransform().getTransform().invert(matrix2);
            com.oplus.gallery.foundation.opengl.transform.Matrix matrix3 = new com.oplus.gallery.foundation.opengl.transform.Matrix();
            matrix3.set(mth.f7328a.a());
            matrix3.preConcat(matrix2);
            RectF rectF = mth.h;
            float width = rectF.width();
            float height = rectF.height();
            RectF rectF2 = mth.j;
            float j2 = oya.j(width, height, rectF2.width(), rectF2.height(), 2);
            com.oplus.gallery.foundation.opengl.transform.Matrix obtain = com.oplus.gallery.foundation.opengl.transform.Matrix.obtain();
            obtain.set(matrix3);
            obtain.scale(j2, j2, j2);
            Intrinsics.checkNotNull(obtain);
            RectF rectF3 = new RectF(mth.g.a());
            RectF rectF4 = new RectF(rectF);
            gqm gqm = ftm.c.get(Integer.valueOf(gtm.m));
            gqm gqm2 = ftm.c.get(Integer.valueOf(gtm.o));
            gqm gqm3 = ftm.c.get(Integer.valueOf(gtm.n));
            gqm gqm4 = ftm.c.get(Integer.valueOf(gtm.l));
            if (gqm != null) {
                z = gqm.f;
            } else {
                z = true;
            }
            if (gqm != null) {
                i2 = gqm.e;
            } else {
                i2 = 0;
            }
            if (gqm2 != null) {
                z2 = gqm2.f;
            } else {
                z2 = true;
            }
            if (gqm2 != null) {
                i3 = gqm2.e;
            } else {
                i3 = 0;
            }
            if (gqm3 != null) {
                z3 = gqm3.f;
            } else {
                z3 = true;
            }
            if (gqm3 != null) {
                i4 = gqm3.e;
            } else {
                i4 = 0;
            }
            if (gqm4 != null) {
                z4 = gqm4.f;
            } else {
                z4 = false;
            }
            List b2 = f3b.b(rectF3);
            List b3 = f3b.b(rectF4);
            if (size != null) {
                i5 = size.getWidth();
            } else {
                i5 = 0;
            }
            if (size != null) {
                i6 = size.getHeight();
            } else {
                i6 = 0;
            }
            tqm tqm = new tqm(matrix, b2, b3, i5, i6, ftm.f, i2, z, ftm.e.isHorizontalMirror(), ftm.i, i3, z2, i4, z3, z4, j3a.a().getCompositeRotate(), obtain);
            x18 x18 = new x18(1, RecordFindType.FIND_LAST, ltm.INSTANCE);
            if (xpa != null) {
                list = (List) han.d(xpa, "OperatingVM/FindSpecificRecords", x18);
            } else {
                list = null;
            }
            if (list == null || !(!list.isEmpty())) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (z5) {
                kg8.c("TransformVM", 3, uqm.INSTANCE);
                tqm.A = false;
            }
            gtm.d(tqm, OperatingType.RECORD_AND_EFFECT, null, new jtm(function0));
            if (xpa != null) {
                han.m(xpa, "PreviewVM/CurrentTexture", false, new ktm(gtm));
            }
        }
    }

    public static final boolean p(gtm gtm) {
        mth mth;
        ftm ftm;
        boolean z;
        boolean z2;
        Boolean bool;
        xpa xpa = gtm.c;
        if (xpa != null) {
            mth = (mth) han.b(xpa, "PreviewVM/PreviewAnimationProperties");
        } else {
            mth = null;
        }
        if (mth == null) {
            return false;
        }
        xpa xpa2 = gtm.c;
        if (xpa2 == null || (ftm = (ftm) han.b(xpa2, "TransformVM/UiState")) == null) {
            ftm = new ftm(null, null, null, 0, false, null, 0, false, 0, false, false, false, 65535);
        }
        if (mth.b.c() || !Intrinsics.areEqual(ftm, gtm.k) || mth.g.c()) {
            z = true;
        } else {
            z = false;
        }
        if (xpa2 == null || (bool = (Boolean) han.b(xpa2, "OperatingVM/ModifyState")) == null) {
            z2 = false;
        } else {
            z2 = bool.booleanValue();
        }
        if (z2 || z) {
            return true;
        }
        return false;
    }

    public static final void q(gtm gtm) {
        boolean z;
        qlc qlc;
        if (((Boolean) gtm.f.getValue()).booleanValue()) {
            xpa xpa = gtm.c;
            if (xpa == null || (qlc = (qlc) han.b(xpa, "InputArgumentsVM/MediaItem")) == null || vlc.r(qlc)) {
                z = false;
            } else {
                z = true;
            }
            if (!z && xpa != null) {
                Unit unit = (Unit) han.d(xpa, "TransformVM/OriginTransformRecord", Boolean.TRUE);
            }
        }
    }

    public static final void r(gtm gtm, boolean z) {
        xpa xpa = gtm.c;
        if (xpa != null) {
            han.e(xpa, "Preview/AnimationCommand", c.f.f14989a);
        }
        if (!z && xpa != null) {
            han.e(xpa, "Preview/AnimationCommand", c.e.f14988a);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        k8i<Boolean> k8i;
        super.onCreate();
        xpa xpa = this.c;
        if (xpa != null) {
            this.g = xpa.k("TransformVM/UiState", this.q);
            this.y = xpa.k("TransformVM/Crop", this.z);
            this.w = xpa.j(null, "TransformVM/ExitAction");
            this.x = xpa.j(null, "TransformVM/RememberedTransformEffect");
            this.A = xpa.k("TransformVM/ClickRatioSelector", this.B);
            xpa.o("TransformVM/ActionTopics", this.C);
            xpa.o("OperatingVM/SubPageState", this.v);
            xpa.o("PreviewVM/ChangePreviewSize", this.D);
            han.e(xpa, "OperatingVM/SetInterceptor", new qs.a(R$id.editor_id_text_action_save, this.s));
        }
        if (v()) {
            k8i<Boolean> k8i2 = this.x;
            if (k8i2 != null) {
                k8i2.a(Boolean.FALSE);
            }
        } else {
            yqm yqm = (yqm) this.h.getValue();
            if (!(yqm == null || (k8i = this.x) == null)) {
                k8i.a(Boolean.valueOf(yqm.b));
            }
            xtm xtm = new xtm(this);
            boolean z = false;
            if (xpa != null) {
                han.m(xpa, "PreviewVM/PreviewAnimationState", false, new ytm(this, xtm, false));
            }
            gv t2 = t();
            if (t2 != null) {
                if (t2.p()) {
                    t2.d().put("meicam_licence_file_path", y11.e.a());
                    t2.d().put(com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants.GLOBAL_KEY_EXECUTE_COMMAND, Const.CMD_ADJUSTMENT_NORMAL);
                    t2.d().put(Const.KEY_ADJUSTMENT_VIGNETTE, Float.valueOf(0.0f));
                    z = true;
                }
                if (z) {
                    s96.g(this, t2, OperatingType.ONLY_EFFECT, false, null, 12);
                }
            }
        }
        ((x3a) this.E.getValue()).onCreate();
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        xpa xpa = this.c;
        if (xpa != null) {
            han.n(xpa, "TransformVM/UiState", this.q, this.g);
            han.n(xpa, "TransformVM/Crop", this.z, this.y);
            han.n(xpa, "TransformVM/ClickRatioSelector", this.B, this.A);
            xpa.b("TransformVM/ActionTopics", this.C);
            xpa.b("OperatingVM/SubPageState", this.v);
            xpa.b("PreviewVM/ChangePreviewSize", this.D);
            han.p(xpa, "TransformVM/ExitAction", this.w);
            han.p(xpa, "TransformVM/RememberedTransformEffect", this.x);
            han.e(xpa, "OperatingVM/SetInterceptor", new qs.b(R$id.editor_id_text_action_save, this.s));
        }
        ((x3a) this.E.getValue()).onDestroy();
    }

    public final gv t() {
        yde yde;
        gv gvVar;
        xpa xpa = this.c;
        if (xpa != null) {
            AvEffect.c.f14096a.getClass();
            yde = (yde) han.d(xpa, "OperatingVM/FindRecordUntilNonParametric", AvEffect.c.b);
        } else {
            yde = null;
        }
        if (yde instanceof gv) {
            gvVar = (gv) yde;
        } else {
            gvVar = null;
        }
        if (gvVar != null) {
            return gv.o(gvVar, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, false, null, false, -1, 15);
        }
        return null;
    }

    public final int u() {
        return ((Number) this.O.getValue()).intValue();
    }

    public final boolean v() {
        return ((Boolean) this.p.getValue()).booleanValue();
    }

    public final void w(dee dee) {
        kg8.c("TransformVM", 3, i.INSTANCE);
        ftm ftm = new ftm(null, null, null, 0, false, null, 0, false, 0, false, false, false, 65535);
        ftm.d(TransformBeanId.RECOVER_CLICKED);
        ArrayMap<Integer, gqm> arrayMap = this.i;
        Iterator<Map.Entry<Integer, gqm>> it = arrayMap.entrySet().iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<Integer, gqm> next = it.next();
            Integer key = next.getKey();
            gqm value = next.getValue();
            if (key == null || key.intValue() != this.l) {
                z = false;
            }
            value.f = !z;
            if (!z) {
                value.e = value.f4708a;
            }
        }
        Intrinsics.checkNotNullParameter(arrayMap, "<set-?>");
        ftm.c = arrayMap;
        List<? extends sl6> list = this.j;
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        ftm.d = list;
        if (v()) {
            ftm.b = R$id.picture3d_editor_id_calibration;
        }
        k8i<ftm> k8i = this.g;
        if (k8i != null) {
            k8i.a(ftm);
        }
        if (dee != null) {
            dee.onResult(true);
        }
    }

    public final void x(Function1 function1, boolean z) {
        if (v()) {
            function1.invoke(Boolean.FALSE);
            return;
        }
        yqm yqm = (yqm) this.h.getValue();
        if (yqm != null) {
            aum aum = new aum(function1);
            Intrinsics.checkNotNullParameter(aum, "onRestored");
            kg8.b("TransformRemember", 5, "[restoreTransformEffect] render:" + z);
            tqm a2 = yqm.a();
            if (a2 == null) {
                aum.invoke((aum) Boolean.FALSE);
            } else {
                han.d(yqm.f12676a, "OperatingVM/RecordStep", new zde(a2, OperatingType.ONLY_EFFECT, z));
                yqm.b(new xqm(aum));
            }
        }
        gv t2 = t();
        if (t2 != null && t2.p()) {
            s96.g(this, t2, OperatingType.ONLY_EFFECT, z, null, 8);
        }
    }

    public final void y(gqm gqm, sl6 sl6) {
        float a2 = gqm.a();
        sl6.setLoadProgress(a2);
        sl6.setOldLoadProgress(a2);
        if (sl6.getViewId() == this.l) {
            sl6.setDisableStyle(!gqm.f);
        } else if (!gqm.f) {
            sl6.setDisableStyle(true);
            sl6.setCenterText("");
        }
    }

    /* compiled from: TransformVM.kt */
    /* loaded from: classes10.dex */
    public static final class p implements ps {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gtm f4746a;

        public p(gtm gtm) {
            this.f4746a = gtm;
        }

        @Override // com.oplus.aiunit.vision.hca
        public final Unit a(zfi zfi) {
            Intrinsics.checkNotNullParameter(zfi, "it");
            Job unused = BuildersKt__Builders_commonKt.launch$default(this.f4746a, tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new eum(this.f4746a, zfi, null), 2, null);
            return Unit.INSTANCE;
        }

        @Override // com.oplus.aiunit.vision.hca
        public final void destroy() {
        }
    }
}
