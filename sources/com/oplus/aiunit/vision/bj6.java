package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.UiThread;
import com.oplus.aiuint.open.bestface.plugin.GroupPhotoBestFace;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.brandconfig.ProductBrand;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.widget.EditorCompareButton;
import com.oplus.gallery.photoeditor.widget.layout.ControlledRelativeLayout;
import com.oplus.gallery.pictureeditorpage.app.groupphoto.GPOptimizationOption;
import com.oplus.gallery.pictureeditorpage.app.groupphoto.GroupPhotoMenuAdapter;
import com.oplus.gallery.pictureeditorpage.app.groupphoto.ui.GroupPhotoGuideDialogBuilder;
import com.oplus.gallery.pictureeditorpage.app.groupphoto.view.GroupPhotoStateView;
import com.oplus.gallery.standard_lib.ui.SuitableSizeTextView;
import com.oplus.vfxsdk.magicediteffect.VFXTextureView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.Job;

/* compiled from: EditorGroupPhotoUIController.kt */
@SourceDebugExtension({"SMAP\nEditorGroupPhotoUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorGroupPhotoUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/groupphoto/EditorGroupPhotoUIController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1527:1\n1#2:1528\n1855#3,2:1529\n1855#3,2:1531\n29#4:1533\n81#5:1534\n*S KotlinDebug\n*F\n+ 1 EditorGroupPhotoUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/groupphoto/EditorGroupPhotoUIController\n*L\n518#1:1529,2\n578#1:1531,2\n918#1:1533\n918#1:1534\n*E\n"})
/* loaded from: classes10.dex */
public final class bj6 extends zm6 {
    public GroupPhotoStateView C;
    public View D;
    public ImageButton E;
    public SuitableSizeTextView F;
    public ImageView G;
    public View H;
    public GroupPhotoMenuAdapter O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public long S;
    public Integer T;
    public int X;
    public Function0<Unit> b0;
    public final nc9 U = new nc9(-1, -1);
    public List<GroupPhotoBestFace> V = new ArrayList();
    public boolean W = true;
    public boolean Y = true;
    public final Lazy Z = LazyKt.lazy(new i(this));
    public final Lazy a0 = LazyKt.lazy(new d(this));
    public final gbf c0 = new gbf(this, 1);
    public final Lazy d0 = LazyKt.lazy(new j(this));
    public final Lazy e0 = LazyKt.lazy(new h(this));

    /* compiled from: EditorGroupPhotoUIController.kt */
    /* loaded from: classes10.dex */
    public interface a {
        void a();

        void b();
    }

    /* compiled from: EditorGroupPhotoUIController.kt */
    /* loaded from: classes10.dex */
    public final class b implements BaseRecyclerAdapter.a<sl6> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void H(View view, int i, sl6 sl6) {
            Integer num;
            if (view != null) {
                num = Integer.valueOf(view.getId());
            } else {
                num = null;
            }
            int i2 = R$id.picture_editor_group_photo_bright_eyes;
            boolean z = true;
            bj6 bj6 = bj6.this;
            if (num != null && num.intValue() == i2) {
                bj6.U0(false);
                ni6 K0 = bj6.K0();
                if (K0 != null) {
                    fj6 fj6 = new fj6(bj6);
                    re9 X = K0.X();
                    if (X != null) {
                        X.f0();
                        nc9 nc9 = X.G;
                        nc9 nc92 = new nc9(nc9);
                        nc92.b = 0;
                        yyl yyl = X.O;
                        if (yyl == null || !re9.p0(yyl)) {
                            z = false;
                        }
                        if (!z || re9.o0(nc9, nc92)) {
                            Bitmap bitmap = (Bitmap) X.S.get(re9.g0(nc92));
                            if (bitmap != null) {
                                kg8.c("GroupPhotoSheet", 5, new ce9(nc92));
                                X.s0(bitmap, nc92);
                                fj6.invoke((fj6) Boolean.FALSE);
                                return;
                            }
                            Uri h0 = X.h0();
                            if (h0 == null) {
                                kg8.H("GroupPhotoSheet", 3, fe9.INSTANCE);
                                fj6.invoke((fj6) Boolean.FALSE);
                            } else if (nc92.c()) {
                                fw4.g(null, new de9(X, h0, nc92, fj6), 3);
                            } else {
                                fw4.g(null, new ee9(X, nc92, fj6), 3);
                            }
                        } else {
                            kg8.c("GroupPhotoSheet", 5, be9.INSTANCE);
                            fj6.invoke((fj6) Boolean.FALSE);
                        }
                    }
                }
            } else {
                int i3 = R$id.picture_editor_group_photo_subtract;
                if (num == null || num.intValue() != i3) {
                    int i4 = R$id.picture_editor_group_photo_ultra_definition;
                    if (num == null || num.intValue() != i4) {
                        z = false;
                    }
                }
                if (z) {
                    bj6.U0(false);
                    ni6 K02 = bj6.K0();
                    if (K02 != null) {
                        gj6 gj6 = new gj6(bj6);
                        re9 X2 = K02.X();
                        if (X2 != null) {
                            nc9 nc93 = new nc9(X2.G);
                            nc93.f7534a = 0;
                            Bitmap bitmap2 = (Bitmap) X2.S.get(re9.g0(nc93));
                            if (bitmap2 != null) {
                                kg8.c("GroupPhotoSheet", 5, new ge9(nc93));
                                X2.s0(bitmap2, nc93);
                                gj6.invoke((gj6) Boolean.FALSE);
                            } else if (!nc93.a()) {
                                kg8.H("GroupPhotoSheet", 3, he9.INSTANCE);
                                gj6.invoke((gj6) Boolean.FALSE);
                            } else {
                                fw4.g(null, new ie9(X2, gj6, nc93), 3);
                            }
                        }
                    }
                }
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        /* JADX WARNING: Removed duplicated region for block: B:22:0x008a  */
        /* JADX WARNING: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void J(android.view.View r9, int r10, com.oplus.aiunit.vision.sl6 r11) {
            /*
                r8 = this;
                com.oplus.aiunit.vision.sl6 r11 = (com.oplus.aiunit.vision.sl6) r11
                r10 = 0
                if (r9 == 0) goto L_0x000e
                int r11 = r9.getId()
                java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
                goto L_0x000f
            L_0x000e:
                r11 = r10
            L_0x000f:
                int r0 = com.oplus.gallery.photoeditor.R$id.picture_editor_group_photo_bright_eyes
                r1 = 0
                com.oplus.aiunit.vision.bj6 r8 = com.oplus.aiunit.vision.bj6.this
                if (r11 != 0) goto L_0x0017
                goto L_0x006e
            L_0x0017:
                int r2 = r11.intValue()
                if (r2 != r0) goto L_0x006e
                com.oplus.aiunit.vision.cj6 r9 = new com.oplus.aiunit.vision.cj6
                r9.<init>(r8)
                com.oplus.aiunit.vision.dj6 r10 = new com.oplus.aiunit.vision.dj6
                r10.<init>(r8)
                com.oplus.aiunit.vision.oc9 r11 = new com.oplus.aiunit.vision.oc9
                android.content.Context r8 = r8.c
                java.lang.String r0 = "mContext"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)
                r11.<init>(r8)
                com.oplus.aiunit.vision.jj6 r8 = new com.oplus.aiunit.vision.jj6
                r8.<init>(r9, r11, r10)
                java.lang.String r9 = "listener"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r9)
                r11.f = r8
                com.oplus.aiunit.vision.ofi$a r8 = new com.oplus.aiunit.vision.ofi$a
                r8.<init>()
                java.lang.String r9 = "alertChainBuilder"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r9)
                com.oplus.aiunit.vision.wn0 r9 = new com.oplus.aiunit.vision.wn0
                r9.<init>(r8)
                com.oplus.aiunit.vision.bid r8 = new com.oplus.aiunit.vision.bid
                android.content.Context r3 = r11.d
                int r4 = com.oplus.gallery.photoeditor.R$string.picture_editor_group_photo_connect_net_tips
                r5 = 0
                r6 = 0
                r7 = 12
                r2 = r8
                r2.<init>(r3, r4, r5, r6, r7)
                r9.a(r8)
                r11.c = r9
                com.oplus.aiunit.vision.oc9$a r8 = r11.e
                r9.c(r8)
                r11.b = r1
                com.oplus.aiunit.vision.vn0<android.os.Bundle> r8 = r11.f10100a
                r9.b(r8)
                goto L_0x0095
            L_0x006e:
                int r0 = com.oplus.gallery.photoeditor.R$id.picture_editor_group_photo_subtract
                if (r11 != 0) goto L_0x0073
                goto L_0x007a
            L_0x0073:
                int r2 = r11.intValue()
                if (r2 != r0) goto L_0x007a
                goto L_0x0085
            L_0x007a:
                int r0 = com.oplus.gallery.photoeditor.R$id.picture_editor_group_photo_ultra_definition
                if (r11 != 0) goto L_0x007f
                goto L_0x0087
            L_0x007f:
                int r11 = r11.intValue()
                if (r11 != r0) goto L_0x0087
            L_0x0085:
                r11 = 1
                goto L_0x0088
            L_0x0087:
                r11 = r1
            L_0x0088:
                if (r11 == 0) goto L_0x0095
                r8.Q = r1
                com.oplus.aiunit.vision.ej6 r11 = new com.oplus.aiunit.vision.ej6
                r11.<init>(r9, r8)
                r8 = 3
                com.oplus.aiunit.vision.fw4.g(r10, r11, r8)
            L_0x0095:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bj6.b.J(android.view.View, int, java.lang.Object):void");
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, sl6 sl6) {
            boolean z;
            Unit unit;
            r86 r86;
            Long l;
            sl6 sl62 = sl6;
            if (sl62 == null || sl62.isSelectable()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                kim.e(R$string.picture_editor_group_photo_only_supports_prefix_shot);
            }
            bj6 bj6 = bj6.this;
            if (bj6.Y) {
                bj6.Y = false;
                ni6 K0 = bj6.K0();
                if (K0 == null || (r86 = K0.b) == null || (l = r86.l0) == null) {
                    unit = null;
                } else {
                    long longValue = l.longValue();
                    kg8 kg8 = kg8.f6299a;
                    bj6.S = System.currentTimeMillis() - longValue;
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    kg8.G(3, "EditorGroupPhotoUIController", "<onItemClick> startEditorTime is null!");
                }
            }
        }
    }

    /* compiled from: EditorGroupPhotoUIController.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f2386a;

        static {
            int[] iArr = new int[GPOptimizationOption.values().length];
            try {
                iArr[GPOptimizationOption.OPTION_RESOLUTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GPOptimizationOption.OPTION_EXPRESSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f2386a = iArr;
        }
    }

    /* compiled from: EditorGroupPhotoUIController.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<a> {
        final /* synthetic */ bj6 this$0;

        /* compiled from: EditorGroupPhotoUIController.kt */
        /* loaded from: classes10.dex */
        public static final class a implements VFXTextureView.a {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ bj6 f2387a;

            public a(bj6 bj6) {
                this.f2387a = bj6;
            }

            @Override // com.oplus.vfxsdk.magicediteffect.VFXTextureView.a
            public final void a() {
                Function0<Unit> function0 = this.f2387a.b0;
                if (function0 != null) {
                    function0.invoke();
                }
            }

            @Override // com.oplus.vfxsdk.magicediteffect.VFXTextureView.a
            public final void b() {
                VFXTextureView vFXTextureView = this.f2387a.J0().b;
                if (vFXTextureView != null) {
                    vFXTextureView.w();
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(bj6 bj6) {
            super(0);
            this.this$0 = bj6;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }
    }

    /* compiled from: EditorGroupPhotoUIController.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[autoShowIntroductionDialogIfFirstUsing] isFirstUsingIntroduce is false, skip auto show introduce dialog.";
        }
    }

    /* compiled from: EditorGroupPhotoUIController.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[cancelOptimize] isOptimizing";
        }
    }

    /* compiled from: EditorGroupPhotoUIController.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[cancelOptimize] user clicked cancel before, update state to unoptimized.";
        }
    }

    /* compiled from: EditorGroupPhotoUIController.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<a> {
        final /* synthetic */ bj6 this$0;

        /* compiled from: EditorGroupPhotoUIController.kt */
        /* loaded from: classes10.dex */
        public static final class a implements s3j {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ bj6 f2388a;

            /* compiled from: EditorGroupPhotoUIController.kt */
            /* renamed from: com.oplus.aiunit.vision.bj6$h$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0113a extends Lambda implements Function0<String> {
                public static final C0113a INSTANCE = new C0113a();

                public C0113a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "<expressionResultCallback> onCompleted.";
                }
            }

            /* compiled from: EditorGroupPhotoUIController.kt */
            /* loaded from: classes10.dex */
            public static final class b extends Lambda implements Function0<String> {
                public static final b INSTANCE = new b();

                public b() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "<expressionResultCallback> expCancel clicked when onCompleted, anim cancel.";
                }
            }

            /* compiled from: EditorGroupPhotoUIController.kt */
            /* loaded from: classes10.dex */
            public static final class c extends Lambda implements Function0<Unit> {
                final /* synthetic */ Bitmap $optimizedBitmap;
                final /* synthetic */ bj6 this$0;

                /* compiled from: EditorGroupPhotoUIController.kt */
                /* renamed from: com.oplus.aiunit.vision.bj6$h$a$c$a  reason: collision with other inner class name */
                /* loaded from: classes10.dex */
                public static final class C0114a extends Lambda implements Function0<Unit> {
                    final /* synthetic */ Bitmap $optimizedBitmap;
                    final /* synthetic */ bj6 this$0;

                    /* compiled from: EditorGroupPhotoUIController.kt */
                    /* renamed from: com.oplus.aiunit.vision.bj6$h$a$c$a$a  reason: collision with other inner class name */
                    /* loaded from: classes10.dex */
                    public static final class C0115a extends Lambda implements Function0<Unit> {
                        final /* synthetic */ Bitmap $optimizedBitmap;
                        final /* synthetic */ bj6 this$0;

                        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                        public C0115a(bj6 bj6, Bitmap bitmap) {
                            super(0);
                            this.this$0 = bj6;
                            this.$optimizedBitmap = bitmap;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final void invoke() {
                            nc9 nc9 = new nc9(-1, -1);
                            nc9.d(this.this$0.U);
                            nc9.b = 1;
                            ni6 K0 = this.this$0.K0();
                            if (K0 != null) {
                                Bitmap bitmap = this.$optimizedBitmap;
                                Intrinsics.checkNotNullParameter(nc9, "optState");
                                re9 X = K0.X();
                                if (X != null) {
                                    X.s0(bitmap, nc9);
                                }
                            }
                        }
                    }

                    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                    public C0114a(bj6 bj6, Bitmap bitmap) {
                        super(0);
                        this.this$0 = bj6;
                        this.$optimizedBitmap = bitmap;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final void invoke() {
                        this.this$0.I0();
                        bj6 bj6 = this.this$0;
                        bj6.R = false;
                        if (!bj6.P) {
                            fw4.g(null, new C0115a(bj6, this.$optimizedBitmap), 3);
                        }
                    }
                }

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public c(bj6 bj6, Bitmap bitmap) {
                    super(0);
                    this.this$0 = bj6;
                    this.$optimizedBitmap = bitmap;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    fw4.d(new C0114a(this.this$0, this.$optimizedBitmap));
                }
            }

            /* compiled from: EditorGroupPhotoUIController.kt */
            /* loaded from: classes10.dex */
            public static final class d extends Lambda implements Function0<String> {
                final /* synthetic */ Integer $errorCode;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public d(Integer num) {
                    super(0);
                    this.$errorCode = num;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "<expression-onLoadFailed> load failed! errorCode=" + this.$errorCode;
                }
            }

            /* compiled from: EditorGroupPhotoUIController.kt */
            @SourceDebugExtension({"SMAP\nEditorGroupPhotoUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorGroupPhotoUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/groupphoto/EditorGroupPhotoUIController$expressionResultCallback$2$1$onLoadFailed$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1527:1\n1#2:1528\n*E\n"})
            /* loaded from: classes10.dex */
            public static final class e extends Lambda implements Function0<Unit> {
                final /* synthetic */ Integer $errorCode;
                final /* synthetic */ bj6 this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public e(bj6 bj6, Integer num) {
                    super(0);
                    this.this$0 = bj6;
                    this.$errorCode = num;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    Unit unit;
                    bj6 bj6 = this.this$0;
                    bj6.R = false;
                    Integer num = this.$errorCode;
                    if (num != null) {
                        int intValue = num.intValue();
                        bj6.T = Integer.valueOf(intValue);
                        ni6 K0 = bj6.K0();
                        if (K0 != null && K0.B) {
                            kg8.c("EditorGroupPhotoUIController", 5, pj6.INSTANCE);
                        } else if (bj6.P || bj6.R) {
                            kg8.H("EditorGroupPhotoUIController", 3, qj6.INSTANCE);
                        } else if (intValue == 0) {
                            kim.e(com.oplus.gallery.pictureeditorpage.R$string.picture_editor_group_photo_expression_no_result_toast_v3);
                        } else if (intValue == 1) {
                            kim.g(R$string.picture_editor_group_photo_expression_generation_failed);
                        } else if (intValue != 2) {
                            if (intValue == 3) {
                                kim.g(com.oplus.gallery.basebiz.R$string.common_network_disconnected);
                            } else if (intValue == 4) {
                                kim.g(R$string.picture_editor_group_photo_expression_no_close_result_toast);
                            }
                        } else if (bq4.e("is_region_cn", false, 6)) {
                            kim.e(R$string.picture_editor_group_photo_expression_identify_fail_toast);
                        } else {
                            kim.e(R$string.picture3d_editor_text_unified_show_refuse_copywriting_oversea);
                        }
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        kim.g(R$string.picture_editor_group_photo_expression_generation_failed);
                    }
                    this.this$0.I0();
                    bj6 bj62 = this.this$0;
                    bj62.W0(bj62.U);
                }
            }

            /* compiled from: EditorGroupPhotoUIController.kt */
            /* loaded from: classes10.dex */
            public static final class f extends Lambda implements Function0<Unit> {
                final /* synthetic */ bj6 this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public f(bj6 bj6) {
                    super(0);
                    this.this$0 = bj6;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    bj6 bj6 = this.this$0;
                    if (!bj6.R) {
                        bj6.A0(bj6, GPOptimizationOption.OPTION_EXPRESSION);
                    }
                    this.this$0.R = true;
                }
            }

            public a(bj6 bj6) {
                this.f2388a = bj6;
            }

            @Override // com.oplus.aiunit.vision.s3j
            public final void a(uu8 uu8) {
                Intrinsics.checkNotNullParameter(uu8, "expressionResult");
                bj6 bj6 = this.f2388a;
                ni6 K0 = bj6.K0();
                List<GroupPhotoBestFace> list = uu8.f10985a;
                if (K0 != null) {
                    Intrinsics.checkNotNullParameter(uu8, "expressionResult");
                    K0.G = list.size();
                    K0.F = uu8.d;
                    K0.D = uu8.b;
                    K0.E = uu8.c;
                }
                bj6.V = list;
                bj6.B0(bj6, uu8);
            }

            @Override // com.oplus.aiunit.vision.s3j
            public final void b(Integer num) {
                kg8.c("EditorGroupPhotoUIController", 3, new d(num));
                bj6 bj6 = this.f2388a;
                fw4.d(new e(bj6, num));
                bj6.H0();
            }

            @Override // com.oplus.aiunit.vision.s3j
            public final void c(cwi cwi, boolean z) {
                Intrinsics.checkNotNullParameter(cwi, "resolutionResult");
                bj6.C0(this.f2388a, cwi, z);
            }

            @Override // com.oplus.aiunit.vision.s3j
            public final void d() {
                bj6 bj6 = this.f2388a;
                if (!bj6.R) {
                    bj6.E0(bj6);
                    bj6.V0();
                    VFXTextureView vFXTextureView = bj6.J0().b;
                    if (vFXTextureView != null) {
                        vFXTextureView.D();
                    }
                }
                fw4.d(new f(bj6));
            }

            @Override // com.oplus.aiunit.vision.s3j
            public final void onCanceled() {
                bj6 bj6 = this.f2388a;
                bj6.H0();
                Function0<Unit> function0 = bj6.b0;
                if (function0 != null) {
                    function0.invoke();
                }
                bj6.R = false;
            }

            @Override // com.oplus.aiunit.vision.s3j
            public final void onCompleted(Bitmap bitmap) {
                kg8.c("EditorGroupPhotoUIController", 3, C0113a.INSTANCE);
                bj6 bj6 = this.f2388a;
                if (bj6.P) {
                    kg8.H("EditorGroupPhotoUIController", 3, b.INSTANCE);
                    return;
                }
                c cVar = new c(bj6, bitmap);
                bj6.b0 = cVar;
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = bj6.V.iterator();
                while (true) {
                    Rect rect = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    GroupPhotoBestFace groupPhotoBestFace = (GroupPhotoBestFace) it.next();
                    if (groupPhotoBestFace.getError() == 0) {
                        Rect rect2 = groupPhotoBestFace.getRect();
                        if (rect2 != null) {
                            Intrinsics.checkNotNull(rect2);
                            rect = bj6.R0(rect2);
                        }
                        if (rect != null) {
                            arrayList.add(Float.valueOf((float) rect.left));
                        }
                        if (rect != null) {
                            arrayList.add(Float.valueOf((float) rect.top));
                        }
                        if (rect != null) {
                            arrayList.add(Float.valueOf((float) rect.right));
                        }
                        if (rect != null) {
                            arrayList.add(Float.valueOf((float) rect.bottom));
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    bj6.H0();
                    cVar.invoke();
                    kg8.s("EditorGroupPhotoUIController", 3, null, ck6.INSTANCE, 4);
                    return;
                }
                ya9 J0 = bj6.J0();
                float[] floatArray = CollectionsKt.toFloatArray(arrayList);
                J0.getClass();
                Intrinsics.checkNotNullParameter(floatArray, "facePosition");
                VFXTextureView vFXTextureView = J0.b;
                if (vFXTextureView != null) {
                    vFXTextureView.v(floatArray);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(bj6 bj6) {
            super(0);
            this.this$0 = bj6;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }
    }

    /* compiled from: EditorGroupPhotoUIController.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<ya9> {
        final /* synthetic */ bj6 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(bj6 bj6) {
            super(0);
            this.this$0 = bj6;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ya9 invoke() {
            Context context = this.this$0.c;
            Intrinsics.checkNotNullExpressionValue(context, "access$getMContext$p$s-844546640(...)");
            return new ya9(context);
        }
    }

    /* compiled from: EditorGroupPhotoUIController.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<a> {
        final /* synthetic */ bj6 this$0;

        /* compiled from: EditorGroupPhotoUIController.kt */
        /* loaded from: classes10.dex */
        public static final class a implements s3j {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ bj6 f2389a;

            /* compiled from: EditorGroupPhotoUIController.kt */
            /* renamed from: com.oplus.aiunit.vision.bj6$j$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0116a extends Lambda implements Function0<Unit> {
                final /* synthetic */ bj6 this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0116a(bj6 bj6) {
                    super(0);
                    this.this$0 = bj6;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    bj6 bj6 = this.this$0;
                    bj6.R = false;
                    bj6.I0();
                    this.this$0.H0();
                    Function0<Unit> function0 = this.this$0.b0;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            }

            /* compiled from: EditorGroupPhotoUIController.kt */
            /* loaded from: classes10.dex */
            public static final class b extends Lambda implements Function0<String> {
                public static final b INSTANCE = new b();

                public b() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "<groupPhotoStatusCallback> onCompleted.";
                }
            }

            /* compiled from: EditorGroupPhotoUIController.kt */
            /* loaded from: classes10.dex */
            public static final class c extends Lambda implements Function0<Unit> {
                final /* synthetic */ Bitmap $optimizedBitmap;
                final /* synthetic */ bj6 this$0;

                /* compiled from: EditorGroupPhotoUIController.kt */
                /* renamed from: com.oplus.aiunit.vision.bj6$j$a$c$a  reason: collision with other inner class name */
                /* loaded from: classes10.dex */
                public static final class C0117a extends Lambda implements Function0<Unit> {
                    final /* synthetic */ Bitmap $optimizedBitmap;
                    final /* synthetic */ bj6 this$0;

                    /* compiled from: EditorGroupPhotoUIController.kt */
                    /* renamed from: com.oplus.aiunit.vision.bj6$j$a$c$a$a  reason: collision with other inner class name */
                    /* loaded from: classes10.dex */
                    public static final class C0118a extends Lambda implements Function0<Unit> {
                        final /* synthetic */ Bitmap $optimizedBitmap;
                        final /* synthetic */ bj6 this$0;

                        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                        public C0118a(bj6 bj6, Bitmap bitmap) {
                            super(0);
                            this.this$0 = bj6;
                            this.$optimizedBitmap = bitmap;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final void invoke() {
                            nc9 nc9 = new nc9(-1, -1);
                            nc9.d(this.this$0.U);
                            nc9.f7534a = 1;
                            ni6 K0 = this.this$0.K0();
                            if (K0 != null) {
                                Bitmap bitmap = this.$optimizedBitmap;
                                Intrinsics.checkNotNullParameter(nc9, "optState");
                                re9 X = K0.X();
                                if (X != null) {
                                    X.s0(bitmap, nc9);
                                }
                            }
                        }
                    }

                    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                    public C0117a(bj6 bj6, Bitmap bitmap) {
                        super(0);
                        this.this$0 = bj6;
                        this.$optimizedBitmap = bitmap;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final void invoke() {
                        this.this$0.I0();
                        bj6 bj6 = this.this$0;
                        bj6.R = false;
                        if (!bj6.Q) {
                            fw4.g(null, new C0118a(bj6, this.$optimizedBitmap), 3);
                        } else {
                            bj6.W0(bj6.U);
                        }
                    }
                }

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public c(bj6 bj6, Bitmap bitmap) {
                    super(0);
                    this.this$0 = bj6;
                    this.$optimizedBitmap = bitmap;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    fw4.d(new C0117a(this.this$0, this.$optimizedBitmap));
                }
            }

            /* compiled from: EditorGroupPhotoUIController.kt */
            /* loaded from: classes10.dex */
            public static final class d extends Lambda implements Function0<Unit> {
                final /* synthetic */ bj6 this$0;

                /* compiled from: EditorGroupPhotoUIController.kt */
                /* renamed from: com.oplus.aiunit.vision.bj6$j$a$d$a  reason: collision with other inner class name */
                /* loaded from: classes10.dex */
                public static final class C0119a extends Lambda implements Function0<String> {
                    public static final C0119a INSTANCE = new C0119a();

                    public C0119a() {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "<groupPhotoStatusCallback> onLoadFailed.";
                    }
                }

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public d(bj6 bj6) {
                    super(0);
                    this.this$0 = bj6;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    kg8.H("EditorGroupPhotoUIController", 3, C0119a.INSTANCE);
                    kim.g(R$string.picture_editor_group_photo_optimization_failed_toast);
                    this.this$0.I0();
                    bj6 bj6 = this.this$0;
                    bj6.W0(bj6.U);
                }
            }

            /* compiled from: EditorGroupPhotoUIController.kt */
            /* loaded from: classes10.dex */
            public static final class e extends Lambda implements Function0<Unit> {
                final /* synthetic */ bj6 this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public e(bj6 bj6) {
                    super(0);
                    this.this$0 = bj6;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    bj6 bj6 = this.this$0;
                    bj6.R = true;
                    bj6.A0(bj6, GPOptimizationOption.OPTION_RESOLUTION);
                }
            }

            public a(bj6 bj6) {
                this.f2389a = bj6;
            }

            @Override // com.oplus.aiunit.vision.s3j
            public final void a(uu8 uu8) {
                Intrinsics.checkNotNullParameter(uu8, "expressionResult");
                bj6.B0(this.f2389a, uu8);
            }

            @Override // com.oplus.aiunit.vision.s3j
            public final void b(Integer num) {
                bj6 bj6 = this.f2389a;
                bj6.H0();
                bj6.R = false;
                fw4.d(new d(bj6));
            }

            @Override // com.oplus.aiunit.vision.s3j
            public final void c(cwi cwi, boolean z) {
                Intrinsics.checkNotNullParameter(cwi, "resolutionResult");
                bj6.C0(this.f2389a, cwi, z);
            }

            @Override // com.oplus.aiunit.vision.s3j
            public final void d() {
                bj6 bj6 = this.f2389a;
                fw4.d(new e(bj6));
                bj6.E0(bj6);
                bj6.V0();
                VFXTextureView vFXTextureView = bj6.J0().b;
                if (vFXTextureView != null) {
                    vFXTextureView.D();
                }
            }

            @Override // com.oplus.aiunit.vision.s3j
            public final void onCanceled() {
                fw4.d(new C0116a(this.f2389a));
            }

            @Override // com.oplus.aiunit.vision.s3j
            public final void onCompleted(Bitmap bitmap) {
                List<Rect> list;
                kg8.c("EditorGroupPhotoUIController", 3, b.INSTANCE);
                if (bitmap != null) {
                    bj6 bj6 = this.f2389a;
                    bj6.getClass();
                    long currentTimeMillis = System.currentTimeMillis();
                    Bitmap C = w52.C(bitmap, bj6.X, false);
                    Bitmap F = w52.F(C, C.getWidth() / 4, C.getHeight() / 4);
                    kg8.c("EditorGroupPhotoUIController", 3, new bk6(currentTimeMillis));
                    ya9 J0 = bj6.J0();
                    Intrinsics.checkNotNull(F);
                    J0.getClass();
                    Intrinsics.checkNotNullParameter(F, "bitmap");
                    VFXTextureView vFXTextureView = J0.b;
                    if (vFXTextureView != null) {
                        vFXTextureView.setCleanFaceBitmap(F);
                    }
                    c cVar = new c(bj6, bitmap);
                    bj6.b0 = cVar;
                    ArrayList arrayList = new ArrayList();
                    ni6 K0 = bj6.K0();
                    if (K0 != null) {
                        re9 X = K0.X();
                        if (X != null) {
                            list = X.Y;
                        } else {
                            list = null;
                        }
                        if (list != null) {
                            for (Rect rect : list) {
                                Rect R0 = bj6.R0(rect);
                                arrayList.add(Float.valueOf((float) R0.left));
                                arrayList.add(Float.valueOf((float) R0.top));
                                arrayList.add(Float.valueOf((float) R0.right));
                                arrayList.add(Float.valueOf((float) R0.bottom));
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        kg8.s("EditorGroupPhotoUIController", 3, null, dk6.INSTANCE, 4);
                        bj6.H0();
                        cVar.invoke();
                        return;
                    }
                    ya9 J02 = bj6.J0();
                    float[] floatArray = CollectionsKt.toFloatArray(arrayList);
                    J02.getClass();
                    Intrinsics.checkNotNullParameter(floatArray, "facePosition");
                    VFXTextureView vFXTextureView2 = J02.b;
                    if (vFXTextureView2 != null) {
                        vFXTextureView2.x(floatArray);
                    }
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(bj6 bj6) {
            super(0);
            this.this$0 = bj6;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }
    }

    /* compiled from: EditorGroupPhotoUIController.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ RectF $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(RectF rectF) {
            super(0);
            this.$it = rectF;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateImageRect rect:" + this.$it;
        }
    }

    /* compiled from: EditorGroupPhotoUIController.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<Unit> {
        final /* synthetic */ nc9 $optState;
        final /* synthetic */ bj6 this$0;

        /* compiled from: EditorGroupPhotoUIController.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ nc9 $optState;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(nc9 nc9) {
                super(0);
                this.$optState = nc9;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[updateUIAttributes] Group Photo Editor is isExiting. skip updateUI, optState=" + this.$optState;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(bj6 bj6, nc9 nc9) {
            super(0);
            this.this$0 = bj6;
            this.$optState = nc9;
        }

        /* JADX WARNING: Removed duplicated region for block: B:23:0x0044  */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x004d  */
        /* JADX WARNING: Removed duplicated region for block: B:32:0x005a  */
        /* JADX WARNING: Removed duplicated region for block: B:43:0x0074  */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke() {
            /*
            // Method dump skipped, instructions count: 280
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bj6.l.invoke():void");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bj6(q8h q8h, ViewGroup viewGroup, zd6 zd6) {
        super(q8h, viewGroup, zd6);
        Intrinsics.checkNotNullParameter(q8h, "context");
        this.b = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$id.editor_group_photo_layout), Integer.valueOf(R$id.editor_group_photo_tool_lv), Integer.valueOf(R$id.editor_group_photo_hint_tv)});
    }

    public static final void A0(bj6 bj6, GPOptimizationOption gPOptimizationOption) {
        bj6.U0(false);
        GroupPhotoMenuAdapter groupPhotoMenuAdapter = bj6.O;
        if (groupPhotoMenuAdapter != null) {
            groupPhotoMenuAdapter.W(false);
        }
        bj6.S0(gPOptimizationOption);
        ni6 K0 = bj6.K0();
        if (K0 != null && K0.w) {
            K0.w = false;
        }
        bj6.l.setVisible(false);
        bj6.x0(false);
    }

    public static final void B0(bj6 bj6, uu8 uu8) {
        boolean z;
        ni6 K0 = bj6.K0();
        if (K0 == null || !K0.B) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            kg8.c("EditorGroupPhotoUIController", 5, kj6.INSTANCE);
            return;
        }
        kg8.c("EditorGroupPhotoUIController", 5, new lj6(false));
        nc9 nc9 = new nc9(-1, -1);
        nc9.b = 1;
        nc9.f7534a = 0;
        ni6 K02 = bj6.K0();
        if (K02 != null) {
            Intrinsics.checkNotNullParameter(uu8, "faceData");
            Intrinsics.checkNotNullParameter(nc9, "optState");
            re9 X = K02.X();
            if (X != null) {
                X.e0(uu8, nc9);
            }
        }
    }

    public static final void C0(bj6 bj6, cwi cwi, boolean z) {
        boolean z2;
        ni6 K0 = bj6.K0();
        if (K0 == null || !K0.B) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            kg8.c("EditorGroupPhotoUIController", 5, mj6.INSTANCE);
            return;
        }
        kg8.c("EditorGroupPhotoUIController", 5, new nj6(z));
        nc9 nc9 = new nc9(-1, -1);
        nc9.f7534a = 1;
        nc9.b = z ? 1 : 0;
        ni6 K02 = bj6.K0();
        if (K02 != null) {
            Intrinsics.checkNotNullParameter(cwi, "faceData");
            Intrinsics.checkNotNullParameter(nc9, "optState");
            re9 X = K02.X();
            if (X != null) {
                X.e0(cwi, nc9);
            }
        }
    }

    public static final void D0(bj6 bj6, boolean z) {
        bj6.getClass();
        if (!z) {
            fw4.d(new ak6(bj6, z));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0092  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void E0(com.oplus.aiunit.vision.bj6 r9) {
        /*
            boolean r0 = r9.W
            if (r0 == 0) goto L_0x0097
            com.oplus.aiunit.vision.ni6 r0 = r9.K0()
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L_0x0033
            com.oplus.aiunit.vision.re9 r0 = r0.X()
            if (r0 == 0) goto L_0x0025
            com.oplus.aiunit.vision.ic9 r0 = r0.k0()
            if (r0 == 0) goto L_0x0025
            com.oplus.aiunit.vision.qlc r0 = r0.b
            if (r0 == 0) goto L_0x0025
            int r0 = r0.K()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L_0x0026
        L_0x0025:
            r0 = r1
        L_0x0026:
            if (r0 == 0) goto L_0x0033
            int r0 = r0.intValue()
            r3 = 360(0x168, float:5.04E-43)
            int r0 = java.lang.Math.floorMod(r0, r3)
            goto L_0x0034
        L_0x0033:
            r0 = r2
        L_0x0034:
            r9.X = r0
            android.util.Size r3 = new android.util.Size
            r4 = 1
            r3.<init>(r4, r4)
            com.oplus.aiunit.vision.ni6 r5 = r9.K0()
            if (r5 == 0) goto L_0x0070
            com.oplus.aiunit.vision.re9 r5 = r5.X()
            if (r5 == 0) goto L_0x006c
            android.graphics.Bitmap r5 = r5.m0()
            if (r5 == 0) goto L_0x006c
            int r6 = r5.getWidth()
            int r7 = r5.getHeight()
            r8 = 90
            if (r8 == r0) goto L_0x005e
            r8 = 270(0x10e, float:3.78E-43)
            if (r8 != r0) goto L_0x0066
        L_0x005e:
            int r6 = r5.getHeight()
            int r7 = r5.getWidth()
        L_0x0066:
            android.util.Size r0 = new android.util.Size
            r0.<init>(r6, r7)
            goto L_0x006d
        L_0x006c:
            r0 = r1
        L_0x006d:
            if (r0 == 0) goto L_0x0070
            r3 = r0
        L_0x0070:
            com.oplus.aiunit.vision.ya9 r0 = r9.J0()
            int r5 = r3.getWidth()
            int r3 = r3.getHeight()
            r0.getClass()
            if (r5 <= r4) goto L_0x0083
            if (r3 > r4) goto L_0x008e
        L_0x0083:
            com.oplus.aiunit.vision.xa9 r4 = new com.oplus.aiunit.vision.xa9
            r4.<init>(r5, r3)
            r6 = 2
            java.lang.String r7 = "GroupPhotoAnimationManager"
            com.oplus.aiunit.vision.kg8.P(r7, r1, r4, r6)
        L_0x008e:
            com.oplus.vfxsdk.magicediteffect.VFXTextureView r0 = r0.b
            if (r0 == 0) goto L_0x0095
            r0.p(r5, r3)
        L_0x0095:
            r9.W = r2
        L_0x0097:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bj6.E0(com.oplus.aiunit.vision.bj6):void");
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void D(boolean z) {
        if (z) {
            V0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8 */
    public final void F0() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        boolean z = false;
        if (bq4.d("first_using_group_photo_introduce", true, false)) {
            ni6 K0 = K0();
            if (K0 != null) {
                z = K0.z;
            }
            Context context = this.c;
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            new GroupPhotoGuideDialogBuilder(context, z).show();
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            Context applicationContext = context.getApplicationContext();
            Throwable th = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                autoCloseable = galleryApplication.a(yla.class);
            } else {
                autoCloseable = th;
            }
            try {
                yla yla = (yla) autoCloseable;
                if (yla != null) {
                    yla.J1();
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                    AutoCloseableKt.closeFinally(autoCloseable, th2);
                }
            }
        } else {
            kg8.H("EditorGroupPhotoUIController", 3, e.INSTANCE);
        }
    }

    @UiThread
    public final void G0() {
        int i2;
        GroupPhotoStateView groupPhotoStateView;
        re9 X;
        lba i0;
        re9 X2;
        Stack<Runnable> stack;
        H0();
        ni6 K0 = K0();
        if (!(K0 == null || (stack = K0.y) == null)) {
            stack.clear();
        }
        ni6 K02 = K0();
        if (K02 != null) {
            K02.h.g.removeCallbacks(K02.O);
        }
        if (this.R) {
            kg8.c("EditorGroupPhotoUIController", 5, f.INSTANCE);
            ni6 K03 = K0();
            GPOptimizationOption gPOptimizationOption = null;
            if (!(K03 == null || (X2 = K03.X()) == null)) {
                og8 og8 = X2.a0;
                if (og8 != null) {
                    og8.f8034a = true;
                }
                s3j s3j = X2.s;
                if (s3j != null) {
                    s3j.onCanceled();
                }
                Job job = X2.W;
                if (job != null) {
                    kg8.c("GroupPhotoSheet", 5, ae9.INSTANCE);
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    lba i02 = X2.i0();
                    if (i02 != null) {
                        i02.r0();
                    }
                    X2.W = null;
                }
            }
            ni6 K04 = K0();
            boolean z = false;
            if (!(K04 == null || (X = K04.X()) == null || (i0 = X.i0()) == null)) {
                i0.E2(false);
            }
            GroupPhotoStateView groupPhotoStateView2 = this.C;
            if (groupPhotoStateView2 != null) {
                gPOptimizationOption = groupPhotoStateView2.getTipOption$pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease();
            }
            if (gPOptimizationOption == null) {
                i2 = -1;
            } else {
                i2 = c.f2386a[gPOptimizationOption.ordinal()];
            }
            if (i2 == 1) {
                this.Q = true;
            } else if (i2 == 2) {
                this.P = true;
            }
            this.R = false;
            GroupPhotoStateView groupPhotoStateView3 = this.C;
            if (groupPhotoStateView3 != null && groupPhotoStateView3.getVisibility() == 0) {
                z = true;
            }
            if (z && (groupPhotoStateView = this.C) != null) {
                groupPhotoStateView.a();
            }
            this.f.postDelayed(new cz2(this, 8), 50);
        } else {
            ni6 K05 = K0();
            if (K05 != null) {
                Stack<Runnable> stack2 = K05.x;
                stack2.clear();
                stack2.push(new fnj(this, 5));
            }
        }
        GroupPhotoStateView groupPhotoStateView4 = this.C;
        if (groupPhotoStateView4 != null) {
            groupPhotoStateView4.a();
        }
        ni6 K06 = K0();
        if (K06 != null && !K06.w) {
            K06.w = true;
        }
    }

    public final void H0() {
        ya9 J0 = J0();
        J0.getClass();
        kg8.i("GroupPhotoAnimationManager", va9.INSTANCE, 2);
        VFXTextureView vFXTextureView = J0.b;
        if (vFXTextureView != null) {
            vFXTextureView.k();
        }
    }

    @UiThread
    public final void I0() {
        boolean z;
        GroupPhotoStateView groupPhotoStateView;
        U0(true);
        GroupPhotoStateView groupPhotoStateView2 = this.C;
        if (groupPhotoStateView2 == null || groupPhotoStateView2.getVisibility() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z && (groupPhotoStateView = this.C) != null) {
            groupPhotoStateView.a();
        }
        ni6 K0 = K0();
        if (K0 != null && !K0.w) {
            K0.w = true;
        }
    }

    public final ya9 J0() {
        return (ya9) this.Z.getValue();
    }

    public final ni6 K0() {
        zd6 zd6 = this.p;
        if (zd6 instanceof ni6) {
            return (ni6) zd6;
        }
        return null;
    }

    public final void L0() {
        EditorCompareButton editorCompareButton;
        q8h q8h = this.d;
        if (!kw6.t(q8h.k()) && !q8h.o1() && (editorCompareButton = this.l) != null) {
            int i2 = R$dimen.picture3d_compare_layout_height;
            Resources resources = this.q;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, resources.getDimensionPixelSize(i2));
            layoutParams.addRule(21);
            layoutParams.addRule(2, this.h.getId());
            layoutParams.setMarginEnd(resources.getDimensionPixelSize(R$dimen.picture3d_group_photo_compare_button_margin_end));
            layoutParams.bottomMargin = resources.getDimensionPixelSize(R$dimen.picture3d_group_photo_compare_button_margin_bottom);
            editorCompareButton.setLayoutParams(layoutParams);
        }
    }

    public final void M0() {
        boolean t = kw6.t(this.d.k());
        View view = this.H;
        if (view != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(2, this.h.getId());
            Resources resources = this.q;
            if (t) {
                layoutParams.addRule(9);
                int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.picture3d_editor_group_photo_hint_width_margin_landscape) + this.i.getWidth();
                if (view.getWidth() <= dimensionPixelSize) {
                    dimensionPixelSize = view.getWidth();
                }
                layoutParams.width = dimensionPixelSize;
                Rect rect = new Rect();
                this.i.getGlobalVisibleRect(rect);
                layoutParams.leftMargin = rect.centerX() - (dimensionPixelSize / 2);
                layoutParams.height = resources.getDimensionPixelSize(R$dimen.picture3d_editor_group_photo_hint_height_landscape);
            } else {
                layoutParams.addRule(14);
                layoutParams.bottomMargin = -this.h.getPaddingTop();
                layoutParams.height = resources.getDimensionPixelSize(R$dimen.picture3d_editor_group_photo_hint_height);
            }
            view.setLayoutParams(layoutParams);
        }
    }

    public final void N0() {
        boolean t = kw6.t(this.d.k());
        GroupPhotoStateView groupPhotoStateView = this.C;
        if (groupPhotoStateView != null) {
            int i2 = R$dimen.picture3d_progress_capsule_width;
            Resources resources = this.q;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(resources.getDimensionPixelSize(i2), -2);
            if (t) {
                layoutParams.addRule(9);
                layoutParams.addRule(2, this.h.getId());
                this.k.getGlobalVisibleRect(new Rect());
                layoutParams.bottomMargin = resources.getDimensionPixelSize(R$dimen.picture3d_editor_capsule_state_margin_bottom_landscape);
                int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.picture3d_group_photo_state_layout_width);
                Rect rect = new Rect();
                this.i.getGlobalVisibleRect(rect);
                layoutParams.leftMargin = rect.centerX() - (dimensionPixelSize / 2);
            } else {
                layoutParams.addRule(14);
                layoutParams.addRule(2, this.h.getId());
                layoutParams.bottomMargin = resources.getDimensionPixelSize(com.oplus.gallery.foundation.ui.R$dimen.common_progress_capsule_state_layout_margin_bottom);
            }
            groupPhotoStateView.setLayoutParams(layoutParams);
        }
    }

    public final void O0() {
        boolean t = kw6.t(this.d.k());
        View view = this.D;
        if (view != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            Resources resources = this.q;
            if (t) {
                layoutParams.addRule(0, this.g.getId());
                layoutParams.rightMargin = resources.getDimensionPixelSize(R$dimen.picture3d_group_photo_interactive_tips_margin_right);
                layoutParams.topMargin = resources.getDimensionPixelSize(R$dimen.picture3d_group_photo_interactive_tips_margin_top_landscape);
            } else {
                layoutParams.addRule(21);
                layoutParams.setMarginEnd(resources.getDimensionPixelSize(R$dimen.picture3d_group_photo_interactive_tips_margin_end));
                layoutParams.topMargin = resources.getDimensionPixelSize(R$dimen.picture3d_group_photo_interactive_tips_margin_top);
            }
            view.setLayoutParams(layoutParams);
        }
    }

    public final void P0() {
        AppUiResponder.b k2 = this.d.k();
        if (!k2.i.f14056a.booleanValue()) {
            boolean t = kw6.t(k2);
            RelativeLayout relativeLayout = this.i;
            if (relativeLayout != null) {
                ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                Resources resources = this.q;
                if (t) {
                    marginLayoutParams.topMargin = resources.getDimensionPixelSize(R$dimen.picture3d_group_photo_preview_area_margin_top_landscape);
                    marginLayoutParams.bottomMargin = resources.getDimensionPixelSize(R$dimen.picture3d_group_photo_preview_area_margin_bottom_landscape);
                } else {
                    marginLayoutParams.topMargin = resources.getDimensionPixelSize(R$dimen.picture3d_group_photo_preview_area_margin_top);
                    marginLayoutParams.bottomMargin = resources.getDimensionPixelSize(R$dimen.picture3d_group_photo_preview_area_margin_bottom);
                }
                relativeLayout.setLayoutParams(marginLayoutParams);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int Q() {
        return R$string.picture_editor_group_photo_title;
    }

    public final void Q0() {
        ControlledRelativeLayout controlledRelativeLayout;
        if (!kw6.t(this.d.k()) && (controlledRelativeLayout = this.g) != null) {
            ViewGroup.LayoutParams layoutParams = controlledRelativeLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = this.q.getDimensionPixelSize(R$dimen.picture3d_editor_group_photo_lv_margin_bottom);
            controlledRelativeLayout.setLayoutParams(marginLayoutParams);
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int R() {
        return R$dimen.picture3d_group_photo_container_bar_height;
    }

    public final Rect R0(Rect rect) {
        Bitmap bitmap;
        Rect rect2 = new Rect(rect);
        ni6 K0 = K0();
        if (K0 != null) {
            re9 X = K0.X();
            if (X == null || (bitmap = X.m0()) == null) {
                kg8.H("EditorGroupPhotoState", 3, pi6.INSTANCE);
                bitmap = null;
            }
            if (bitmap != null) {
                int width = rect2.width();
                int height = rect2.height();
                int i2 = this.X;
                if (i2 == 90) {
                    rect2.top = rect2.left;
                    int height2 = bitmap.getHeight() - rect2.bottom;
                    rect2.left = height2;
                    rect2.right = height2 + height;
                    rect2.bottom = rect2.top + width;
                } else if (i2 == 180) {
                    rect2.left = bitmap.getWidth() - rect2.right;
                    int height3 = bitmap.getHeight() - rect2.bottom;
                    rect2.top = height3;
                    rect2.right = rect2.left + width;
                    rect2.bottom = height3 + height;
                } else if (i2 == 270) {
                    rect2.left = rect2.top;
                    int width2 = bitmap.getWidth() - rect2.right;
                    rect2.top = width2;
                    rect2.right = rect2.left + height;
                    rect2.bottom = width2 + width;
                }
            }
        }
        return rect2;
    }

    public final void S0(GPOptimizationOption gPOptimizationOption) {
        boolean z;
        GroupPhotoStateView groupPhotoStateView;
        if (this.C == null) {
            int i2 = R$dimen.picture3d_group_photo_state_layout_width;
            Resources resources = this.q;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(resources.getDimensionPixelSize(i2), resources.getDimensionPixelSize(R$dimen.picture3d_group_photo_state_layout_height));
            Context context = this.c;
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            GroupPhotoStateView groupPhotoStateView2 = new GroupPhotoStateView(context, null);
            this.C = groupPhotoStateView2;
            groupPhotoStateView2.setVisibility(4);
            this.f.addView(this.C, layoutParams);
            GroupPhotoStateView groupPhotoStateView3 = this.C;
            if (groupPhotoStateView3 != null) {
                groupPhotoStateView3.setActionNextClickListener(this.c0);
                Unit unit = Unit.INSTANCE;
            }
        }
        ni6 K0 = K0();
        boolean z2 = true;
        if (K0 == null || !K0.B) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            GroupPhotoStateView groupPhotoStateView4 = this.C;
            if (groupPhotoStateView4 == null || groupPhotoStateView4.getVisibility() != 4) {
                z2 = false;
            }
            if (z2 && (groupPhotoStateView = this.C) != null) {
                groupPhotoStateView.b(gPOptimizationOption);
                N0();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int T() {
        return R$dimen.picture3d_group_photo_container_bar_width;
    }

    @UiThread
    public final void T0(GPOptimizationOption gPOptimizationOption, Function1<? super Boolean, Unit> function1) {
        ni6 K0;
        Intrinsics.checkNotNullParameter(gPOptimizationOption, "optType");
        Intrinsics.checkNotNullParameter(function1, "canOperateOptimization");
        int i2 = c.f2386a[gPOptimizationOption.ordinal()];
        if (i2 == 1) {
            ni6 K02 = K0();
            if (K02 != null) {
                K02.W(new ij6(function1, this));
                Unit unit = Unit.INSTANCE;
            }
        } else if (i2 == 2 && (K0 = K0()) != null) {
            K0.W(new hj6(function1, this));
            Unit unit2 = Unit.INSTANCE;
        }
        F0();
    }

    @Override // com.oplus.aiunit.vision.zm6, com.oplus.aiunit.vision.pe6
    public final int U(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (kw6.t(bVar)) {
            return R$layout.picture3d_editor_group_photo_toolbar_landscape;
        }
        return R$layout.picture3d_editor_group_photo_toolbar;
    }

    @UiThread
    public final void U0(boolean z) {
        EditorLinearListView editorLinearListView = this.o;
        if (editorLinearListView != null) {
            editorLinearListView.setEnabled(z);
        }
        GroupPhotoMenuAdapter groupPhotoMenuAdapter = this.O;
        if (groupPhotoMenuAdapter != null) {
            groupPhotoMenuAdapter.W(z);
        }
        ImageButton imageButton = this.E;
        if (imageButton != null) {
            imageButton.setEnabled(z);
        }
    }

    public final void V0() {
        boolean z;
        zd6 zd6 = this.p;
        RectF u = zd6.b.O.u();
        Intrinsics.checkNotNull(u);
        if (Float.isNaN(u.left) || Float.isNaN(u.top) || Float.isNaN(u.width()) || Float.isNaN(u.height())) {
            z = false;
        } else {
            z = true;
        }
        Unit unit = null;
        if (!z) {
            u = null;
        }
        if (u != null) {
            kg8.c("EditorGroupPhotoUIController", 5, new k(u));
            ya9 J0 = J0();
            int roundToInt = MathKt.roundToInt(u.left);
            int roundToInt2 = MathKt.roundToInt(u.top);
            int roundToInt3 = MathKt.roundToInt(u.width());
            int roundToInt4 = MathKt.roundToInt(u.height());
            VFXTextureView vFXTextureView = J0.b;
            if (vFXTextureView != null) {
                vFXTextureView.l(roundToInt, roundToInt2, roundToInt3, roundToInt4);
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            kg8.G(3, "EditorGroupPhotoUIController", "updateImageRect invalid:" + zd6.b.O.u());
        }
    }

    public final void W0(nc9 nc9) {
        Intrinsics.checkNotNullParameter(nc9, "optState");
        fw4.c(new l(this, nc9));
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i2, pd6 pd6) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i2, pd6);
        g0(new w8b(this, 5));
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void e0() {
        View view;
        ImageButton imageButton;
        View view2;
        SuitableSizeTextView suitableSizeTextView;
        ImageView imageView;
        Runnable runnable;
        Unit unit;
        String str;
        ViewParent viewParent;
        ViewParent viewParent2;
        Q0();
        P0();
        Context context = this.c;
        LayoutInflater from = LayoutInflater.from(context);
        ViewGroup viewGroup = this.f;
        if (from != null) {
            view = from.inflate(R$layout.picture3d_editor_group_photo_interactive_view, viewGroup, false);
        } else {
            view = null;
        }
        this.D = view;
        O0();
        if (viewGroup != null) {
            View view3 = this.D;
            if (view3 != null) {
                viewParent2 = view3.getParent();
            } else {
                viewParent2 = null;
            }
            if (viewParent2 == null) {
                viewGroup.addView(this.D);
            }
        }
        View view4 = this.D;
        if (view4 == null || (imageButton = (ImageButton) view4.findViewById(R$id.tips_btn)) == null) {
            imageButton = null;
        } else {
            imageButton.setOnClickListener(new mwl(this, 2));
        }
        this.E = imageButton;
        ld6.c(this.D, true, AIProtocol.PROTOCOL_VERSION_AIGC_EXP, EventType.SCENE_MODE_LEARNING, vx0.c, null);
        ImageButton imageButton2 = this.E;
        if (imageButton2 != null) {
            imageButton2.setEnabled(false);
        }
        LayoutInflater from2 = LayoutInflater.from(context);
        if (from2 != null) {
            view2 = from2.inflate(R$layout.picture3d_editor_group_photo_hint_view, viewGroup, false);
        } else {
            view2 = null;
        }
        this.H = view2;
        if (viewGroup != null) {
            if (view2 != null) {
                viewParent = view2.getParent();
            } else {
                viewParent = null;
            }
            if (viewParent == null) {
                viewGroup.addView(this.H);
            }
        }
        View view5 = this.H;
        if (view5 == null || (suitableSizeTextView = (SuitableSizeTextView) view5.findViewById(R$id.editor_group_photo_hint_tv)) == null) {
            suitableSizeTextView = null;
        } else {
            suitableSizeTextView.setVisibility(4);
        }
        this.F = suitableSizeTextView;
        View view6 = this.H;
        if (view6 == null || (imageView = (ImageView) view6.findViewById(R$id.editor_group_photo_hint_iv)) == null) {
            imageView = null;
        } else {
            imageView.setVisibility(4);
        }
        this.G = imageView;
        String i2 = bq4.i("product_brand", null);
        boolean areEqual = Intrinsics.areEqual(i2, ProductBrand.ONEPLUS_BRAND.getBrand());
        Resources resources = this.q;
        if (areEqual) {
            SuitableSizeTextView suitableSizeTextView2 = this.F;
            if (suitableSizeTextView2 != null) {
                if (bq4.e("is_region_cn", false, 6)) {
                    str = resources.getString(R$string.picture3d_editor_text_generic_ai_generation_hint_oneplus);
                } else {
                    str = resources.getString(R$string.picture3d_editor_text_generic_ai_generation_hint_oneplus_new);
                }
                suitableSizeTextView2.setText(Html.fromHtml(str, 0));
            }
            ImageView imageView2 = this.G;
            if (imageView2 != null) {
                imageView2.setImageResource(R$drawable.ic_generic_ai_generation);
            }
        } else if (Intrinsics.areEqual(i2, ProductBrand.REALME_BRAND.getBrand())) {
            SuitableSizeTextView suitableSizeTextView3 = this.F;
            if (suitableSizeTextView3 != null) {
                suitableSizeTextView3.setText(Html.fromHtml(resources.getString(R$string.picture3d_editor_text_generic_ai_generation_hint_realme_next), 0));
            }
            ImageView imageView3 = this.G;
            if (imageView3 != null) {
                imageView3.setImageResource(R$drawable.ic_generic_realme_ai_generation);
            }
        } else {
            SuitableSizeTextView suitableSizeTextView4 = this.F;
            if (suitableSizeTextView4 != null) {
                suitableSizeTextView4.setText(Html.fromHtml(resources.getString(R$string.picture3d_editor_text_generic_ai_generation_hint_oppo), 0));
            }
            ImageView imageView4 = this.G;
            if (imageView4 != null) {
                imageView4.setImageResource(R$drawable.ic_generic_ai_generation);
            }
        }
        ni6 K0 = K0();
        if (K0 != null) {
            K0.W(new xj6(this));
        }
        ni6 K02 = K0();
        if (K02 != null) {
            kg8.c("EditorGroupPhotoUIController", 3, new rj6(K02));
            String str2 = K02.P;
            boolean areEqual2 = Intrinsics.areEqual(str2, "faceResolution");
            Stack<Runnable> stack = K02.x;
            if (areEqual2) {
                kg8.c("EditorGroupPhotoUIController", 3, sj6.INSTANCE);
                runnable = stack.push(new h40(this, 2));
            } else if (Intrinsics.areEqual(str2, "closeEyesRepair")) {
                kg8.c("EditorGroupPhotoUIController", 3, tj6.INSTANCE);
                runnable = stack.push(new q31(this, 6));
            } else if (K02.z) {
                kg8.c("EditorGroupPhotoUIController", 3, uj6.INSTANCE);
                runnable = stack.push(new vz4(2, this, K02));
            } else {
                kg8.H("EditorGroupPhotoUIController", 3, vj6.INSTANCE);
                runnable = stack.push(new dnj(this, 6));
            }
        } else {
            runnable = null;
        }
        if (runnable == null) {
            kg8.H("EditorGroupPhotoUIController", 3, wj6.INSTANCE);
        }
        ni6 K03 = K0();
        if (K03 != null) {
            s3j s3j = (s3j) this.d0.getValue();
            re9 X = K03.X();
            if (X != null) {
                X.r = s3j;
            }
        }
        ni6 K04 = K0();
        if (K04 != null) {
            s3j s3j2 = (s3j) this.e0.getValue();
            re9 X2 = K04.X();
            if (X2 != null) {
                X2.s = s3j2;
            }
        }
        ya9 J0 = J0();
        Intrinsics.checkNotNullExpressionValue(viewGroup, "mRootView");
        J0.getClass();
        Intrinsics.checkNotNullParameter(viewGroup, "rootView");
        VFXTextureView vFXTextureView = new VFXTextureView(J0.f12467a);
        J0.b = vFXTextureView;
        viewGroup.addView(vFXTextureView, new ViewGroup.LayoutParams(-1, -1));
        VFXTextureView vFXTextureView2 = J0.b;
        if (vFXTextureView2 != null) {
            vFXTextureView2.z();
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.P("GroupPhotoAnimationManager", null, wa9.INSTANCE, 2);
        }
        ya9 J02 = J0();
        VFXTextureView.a aVar = (VFXTextureView.a) this.a0.getValue();
        J02.getClass();
        Intrinsics.checkNotNullParameter(aVar, "listener");
        VFXTextureView vFXTextureView3 = J02.b;
        if (vFXTextureView3 != null) {
            vFXTextureView3.setAnimationStatusListener(aVar);
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void x0(boolean z) {
        boolean z2;
        Boolean c0;
        ni6 K0 = K0();
        if (K0 == null || (c0 = K0.c0()) == null) {
            z2 = false;
        } else {
            z2 = c0.booleanValue();
        }
        if (z2) {
            this.k.setSaveButtonVisible(false);
        } else {
            super.x0(z);
        }
    }

    @Override // com.oplus.aiunit.vision.zm6
    public final EditorLinearListView z0() {
        EditorLinearListView editorLinearListView = this.o;
        Intrinsics.checkNotNullExpressionValue(editorLinearListView, "mListView");
        return editorLinearListView;
    }
}
