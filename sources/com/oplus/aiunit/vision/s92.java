package com.oplus.aiunit.vision;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.framework.abilities.editing.editor.EditorRequestResult;
import com.oplus.gallery.photoeditor.R$array;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.border.BorderUiBeanId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BorderVM.kt */
/* loaded from: classes10.dex */
public final class s92 extends s96 {
    public static final int o = R$id.picture3d_editor_id_border_movie_caption;
    public k8i<r92> f;
    public final h92 g;
    public ie7 h;
    public int i = -1;
    public final a j = new a(this);
    public final b k = new b(this);
    public final e l = new e(this);
    public final c m = new c(this);
    public final d n = new d(this);

    /* compiled from: BorderVM.kt */
    @SourceDebugExtension({"SMAP\nBorderVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BorderVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/border/BorderVM$borderUiBeanReq$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,282:1\n1#2:283\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends irk<r92, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ s92 f9805a;

        /* compiled from: BorderVM.kt */
        /* renamed from: com.oplus.aiunit.vision.s92$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public /* synthetic */ class C0450a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f9806a;

            static {
                int[] iArr = new int[BorderUiBeanId.values().length];
                try {
                    iArr[BorderUiBeanId.INIT_DATA.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[BorderUiBeanId.SWITCH_CAPTION.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[BorderUiBeanId.CONFIRM.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f9806a = iArr;
            }
        }

        public a(s92 s92) {
            this.f9805a = s92;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(r92 r92) {
            r92 r922;
            r92 r923 = r92;
            Intrinsics.checkNotNullParameter(r923, BusinessConstants.PARAM_ARG);
            int i = C0450a.f9806a[r923.f9335a.ordinal()];
            s92 s92 = this.f9805a;
            if (i == 1) {
                xpa xpa = s92.c;
                if (xpa == null || (r922 = (r92) han.b(xpa, "BorderVM/UiBean")) == null) {
                    r922 = new r92(null, null, 31);
                }
                BorderUiBeanId borderUiBeanId = BorderUiBeanId.INIT_DATA;
                Intrinsics.checkNotNullParameter(borderUiBeanId, "<set-?>");
                r922.f9335a = borderUiBeanId;
                int i2 = R$array.picture3d_editor_array_border_id_array;
                Application application = s92.d;
                int[] b = ResourceUtils.b(i2, application);
                int[] b2 = ResourceUtils.b(R$array.picture3d_editor_array_border_text_array, application);
                Intrinsics.checkNotNull(b);
                List<Integer> list = ArraysKt.toList(b);
                Intrinsics.checkNotNull(b2);
                ArrayList<sl6> r = kw6.r(list, ArraysKt.toList(b2));
                Iterator<sl6> it = r.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    sl6 next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    if (next.getViewId() == s92.o && !bq4.e("feature_is_support_border_caption", false, 6)) {
                        it.remove();
                    }
                }
                r922.b = r;
                r922.c = kw6.o(application, R$array.picture3d_editor_array_border_caption_id_array, R$array.picture3d_editor_array_border_caption_icon_array, R$array.picture3d_editor_array_border_caption_text_array);
                k8i<r92> k8i = s92.f;
                if (k8i != null) {
                    k8i.a(r922);
                }
            } else if (i == 2) {
                s92.o(s92);
            } else if (i != 3) {
                kg8.i("BorderVM", new t92(r923), 2);
            } else {
                Bitmap bitmap = r923.e;
                if (bitmap != null) {
                    s92.getClass();
                    s92.f9810a.B(new vz4(1, bitmap, s92));
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: BorderVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ s92 f9807a;

        public b(s92 s92) {
            this.f9807a = s92;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            r92 r92;
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            s92 s92 = this.f9807a;
            xpa xpa = s92.c;
            if (xpa == null || (r92 = (r92) han.b(xpa, "BorderVM/UiBean")) == null) {
                r92 = new r92(null, null, 31);
            }
            BorderUiBeanId borderUiBeanId = BorderUiBeanId.CONFIRM;
            Intrinsics.checkNotNullParameter(borderUiBeanId, "<set-?>");
            r92.f9335a = borderUiBeanId;
            k8i<r92> k8i = s92.f;
            if (k8i != null) {
                k8i.a(r92);
            }
            s92.h = ie72;
            return Unit.INSTANCE;
        }
    }

    /* compiled from: BorderVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<d4a, Unit> {
        final /* synthetic */ s92 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(s92 s92) {
            super(1);
            this.this$0 = s92;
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
            this.this$0.i = d4a.b();
        }
    }

    /* compiled from: BorderVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<mp6, Unit> {
        final /* synthetic */ s92 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(s92 s92) {
            super(1);
            this.this$0 = s92;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(mp6 mp6) {
            invoke(mp6);
            return Unit.INSTANCE;
        }

        public final void invoke(mp6 mp6) {
            Intrinsics.checkNotNullParameter(mp6, "it");
            s92 s92 = this.this$0;
            if (s92.i == mp6.f7270a && mp6.b == EditorRequestResult.RESULT_SUCCESS) {
                s92.o(s92);
            }
        }
    }

    /* compiled from: BorderVM.kt */
    /* loaded from: classes10.dex */
    public static final class e implements kui<Rect> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ s92 f9808a;

        public e(s92 s92) {
            this.f9808a = s92;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.kui
        public final Rect a(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
            if (objArr.length < 2) {
                return null;
            }
            Object obj = objArr[0];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
            boolean booleanValue = ((Boolean) obj).booleanValue();
            Object obj2 = objArr[1];
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.graphics.Rect");
            Rect rect = (Rect) obj2;
            if (booleanValue) {
                rect.bottom -= this.f9808a.d.getResources().getDimensionPixelOffset(R$dimen.picture3d_editor_border_bottom_offset_landscape);
            }
            return rect;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s92(EditingVM editingVM) {
        super(editingVM);
        ioa ioa;
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        xpa xpa = this.c;
        if (xpa != null && (ioa = (ioa) han.b(xpa, "PreviewVM/CurrentTexture")) != null) {
            h92 h92 = new h92(this.d, ioa.getWidth(), ioa.getHeight());
            this.g = h92;
            s96.g(this, new k92((int) h92.e), null, false, null, 14);
        }
    }

    public static final void o(s92 s92) {
        r92 r92;
        h92 h92 = s92.g;
        if (h92 != null) {
            xpa xpa = s92.c;
            if (xpa == null || (r92 = (r92) han.b(xpa, "BorderVM/UiBean")) == null) {
                r92 = new r92(null, null, 31);
            }
            BorderUiBeanId borderUiBeanId = BorderUiBeanId.SWITCH_CAPTION;
            Intrinsics.checkNotNullParameter(borderUiBeanId, "<set-?>");
            r92.f9335a = borderUiBeanId;
            r92.d = h92;
            k8i<r92> k8i = s92.f;
            if (k8i != null) {
                k8i.a(r92);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        k8i<r92> k8i;
        super.onCreate();
        xpa xpa = this.c;
        if (xpa != null) {
            k8i = xpa.k("BorderVM/UiBean", this.j);
        } else {
            k8i = null;
        }
        this.f = k8i;
        if (xpa != null) {
            han.l(xpa, "OperatingVM/EffectUsage", this.m);
            han.l(xpa, "Pipeline/EditorResultState", this.n);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        xpa xpa = this.c;
        if (xpa != null) {
            han.n(xpa, "BorderVM/UiBean", this.j, this.f);
            xpa.h("OperatingVM/EffectUsage", this.m);
            xpa.h("Pipeline/EditorResultState", this.n);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onPause() {
        super.onPause();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.b("OperatingAction/Confirm", this.k);
            xpa.b("PreviewVM/ChangePreviewSize", this.l);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onResume() {
        super.onResume();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.o("OperatingAction/Confirm", this.k);
            xpa.o("PreviewVM/ChangePreviewSize", this.l);
        }
    }
}
