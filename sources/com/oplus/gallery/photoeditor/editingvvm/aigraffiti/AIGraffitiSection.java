package com.oplus.gallery.photoeditor.editingvvm.aigraffiti;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.UiThread;
import androidx.lifecycle.LifecycleOwnerKt;
import com.coui.appcompat.button.COUIButton;
import com.oplus.aiunit.meowai.client.AIGraffitiClient;
import com.oplus.aiunit.vision.ad;
import com.oplus.aiunit.vision.ae;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.amk;
import com.oplus.aiunit.vision.bd;
import com.oplus.aiunit.vision.be;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.cd;
import com.oplus.aiunit.vision.cre;
import com.oplus.aiunit.vision.dd;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.e89;
import com.oplus.aiunit.vision.ed;
import com.oplus.aiunit.vision.ere;
import com.oplus.aiunit.vision.f89;
import com.oplus.aiunit.vision.f9a;
import com.oplus.aiunit.vision.fd;
import com.oplus.aiunit.vision.fw4;
import com.oplus.aiunit.vision.gd;
import com.oplus.aiunit.vision.gmd;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.hd;
import com.oplus.aiunit.vision.id;
import com.oplus.aiunit.vision.j3a;
import com.oplus.aiunit.vision.jd;
import com.oplus.aiunit.vision.kd;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.md;
import com.oplus.aiunit.vision.mth;
import com.oplus.aiunit.vision.nd;
import com.oplus.aiunit.vision.od;
import com.oplus.aiunit.vision.pd;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.qd;
import com.oplus.aiunit.vision.qde;
import com.oplus.aiunit.vision.rd;
import com.oplus.aiunit.vision.s1c;
import com.oplus.aiunit.vision.sc;
import com.oplus.aiunit.vision.sd;
import com.oplus.aiunit.vision.tc;
import com.oplus.aiunit.vision.td;
import com.oplus.aiunit.vision.tji;
import com.oplus.aiunit.vision.tl4;
import com.oplus.aiunit.vision.tlk;
import com.oplus.aiunit.vision.uc;
import com.oplus.aiunit.vision.uj2;
import com.oplus.aiunit.vision.v4j;
import com.oplus.aiunit.vision.vb;
import com.oplus.aiunit.vision.vc;
import com.oplus.aiunit.vision.vpa;
import com.oplus.aiunit.vision.wc;
import com.oplus.aiunit.vision.xc;
import com.oplus.aiunit.vision.xf6;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yla;
import com.oplus.aiunit.vision.zc;
import com.oplus.aiunit.vision.zlk;
import com.oplus.aiunit.vision.zt4;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.opengl.transform.Pose;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiSection;
import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.ui.AIGraffitiGuideDialog;
import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.view.AIGraffitiInteractiveView;
import com.oplus.gallery.photoeditor.editingvvm.preview.d;
import com.oplus.gallery.photoeditor.editingvvm.preview.f;
import com.oplus.gallery.photoeditor.widget.EditorCompareButton;
import com.oplus.gallery.standard_lib.ui.SuitableSizeTextView;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.oplusos.vfxsdk.doodleengine.Paint;
import com.oplusos.vfxsdk.doodleengine.PaintView;
import com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit;
import com.oplusos.vfxsdk.doodleengine.toolkit.penviews.BallPenView;
import com.oplusos.vfxsdk.doodleengine.toolkit.penviews.EraserView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.apache.commons.io.FilenameUtils;

/* compiled from: AIGraffitiSection.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aigraffiti/AIGraffitiSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Lcom/oplus/aiunit/vision/f9a;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAIGraffitiSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIGraffitiSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/aigraffiti/AIGraffitiSection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1463:1\n1#2:1464\n262#3,2:1465\n262#3,2:1467\n262#3,2:1469\n262#3,2:1471\n262#3,2:1473\n262#3,2:1475\n29#4:1477\n29#4:1479\n81#5:1478\n81#5:1480\n*S KotlinDebug\n*F\n+ 1 AIGraffitiSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/aigraffiti/AIGraffitiSection\n*L\n1225#1:1465,2\n1296#1:1467,2\n1297#1:1469,2\n1298#1:1471,2\n1299#1:1473,2\n1305#1:1475,2\n1310#1:1477\n1058#1:1479\n1310#1:1478\n1058#1:1480\n*E\n"})
/* loaded from: classes10.dex */
public class AIGraffitiSection extends BaseEditingSection implements f9a {
    public static final doj e0 = new doj(AIGraffitiSection.class);
    public float A;
    public float B;
    public boolean C;
    public gmd<Unit> D;
    public AIGraffitiInteractiveView E;
    public ImageButton F;
    public AIGraffitiStateView G;
    public Bitmap H;
    public AIGraffitiEffectView O;
    public AIGraffitiClient P;
    public boolean Q;
    public boolean R;
    public View S;
    public ImageView T;
    public SuitableSizeTextView U;
    public COUIButton V;
    public View W;
    public String X;
    public int Y;
    public int Z;
    public final int a0;
    public final b b0;
    public final h c0;
    public final a d0;
    public boolean q;
    public PaintView r;
    public RelativeLayout s;
    public Toolkit t;
    public e u;
    public EditorCompareButton v;
    public View w;
    public float x = 1.0f;
    public float y;
    public float z;

    /* compiled from: AIGraffitiSection.kt */
    @SourceDebugExtension({"SMAP\nAIGraffitiSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIGraffitiSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/aigraffiti/AIGraffitiSection$aiGraffitiObserver$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1463:1\n262#2,2:1464\n*S KotlinDebug\n*F\n+ 1 AIGraffitiSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/aigraffiti/AIGraffitiSection$aiGraffitiObserver$1\n*L\n279#1:1464,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<be, Unit> {
        final /* synthetic */ AIGraffitiSection this$0;

        /* compiled from: AIGraffitiSection.kt */
        /* renamed from: com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiSection$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0914a extends Lambda implements Function0<String> {
            public static final C0914a INSTANCE = new C0914a();

            public C0914a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[aiGraffitiObserver] start init";
            }
        }

        /* compiled from: AIGraffitiSection.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ be $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(be beVar) {
                super(0);
                this.$it = beVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[aiGraffitiObserver] init: " + this.$it.h + " originBitmap: " + this.$it.d;
            }
        }

        /* compiled from: AIGraffitiSection.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ be $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(be beVar) {
                super(0);
                this.$it = beVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[aiGraffitiObserver] refresh paint view: " + this.$it.g;
            }
        }

        /* compiled from: AIGraffitiSection.kt */
        /* loaded from: classes10.dex */
        public static final class d extends Lambda implements Function0<String> {
            public static final d INSTANCE = new d();

            public d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[aiGraffitiObserver] operating redo";
            }
        }

        /* compiled from: AIGraffitiSection.kt */
        /* loaded from: classes10.dex */
        public static final class e extends Lambda implements Function0<String> {
            public static final e INSTANCE = new e();

            public e() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[aiGraffitiObserver] operating undo";
            }
        }

        /* compiled from: AIGraffitiSection.kt */
        /* loaded from: classes10.dex */
        public static final class f extends Lambda implements Function0<String> {
            final /* synthetic */ be $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public f(be beVar) {
                super(0);
                this.$it = beVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[aiGraffitiObserver] generate bitmap,status:" + this.$it.m + FilenameUtils.EXTENSION_SEPARATOR;
            }
        }

        /* compiled from: AIGraffitiSection.kt */
        /* loaded from: classes10.dex */
        public static final class g extends Lambda implements Function0<String> {
            public static final g INSTANCE = new g();

            public g() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[aiGraffitiObserver] readCanvasData.";
            }
        }

        /* compiled from: AIGraffitiSection.kt */
        /* loaded from: classes10.dex */
        public static final class h extends Lambda implements Function0<Unit> {
            final /* synthetic */ Ref.LongRef $startTime;
            final /* synthetic */ AIGraffitiSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public h(Ref.LongRef longRef, AIGraffitiSection aIGraffitiSection) {
                super(0);
                this.$startTime = longRef;
                this.this$0 = aIGraffitiSection;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.$startTime.element = System.currentTimeMillis();
                AIGraffitiSection aIGraffitiSection = this.this$0;
                doj doj = AIGraffitiSection.e0;
                aIGraffitiSection.J0(false);
                aIGraffitiSection.D0();
                AIGraffitiStateView aIGraffitiStateView = aIGraffitiSection.G;
                if (aIGraffitiStateView != null) {
                    aIGraffitiStateView.g();
                    kg8.c("AIGraffitiStateView", 3, td.INSTANCE);
                    aIGraffitiStateView.getTvActionNext().setVisibility(0);
                    aIGraffitiStateView.getTvActionNext().setText(R$string.common_cancel);
                    aIGraffitiStateView.getTvTitle().getLayoutParams().width = 0;
                    aIGraffitiStateView.n(true);
                    aIGraffitiStateView.getTvTitle().resetButtonState();
                    aIGraffitiStateView.getTvTitle().setVisibility(0);
                    aIGraffitiStateView.i(0, 2000);
                }
                SuitableSizeTextView suitableSizeTextView = this.this$0.U;
                if (suitableSizeTextView != null) {
                    suitableSizeTextView.setVisibility(4);
                }
                ImageView imageView = this.this$0.T;
                if (imageView != null) {
                    imageView.setVisibility(4);
                }
            }
        }

        /* compiled from: AIGraffitiSection.kt */
        /* loaded from: classes10.dex */
        public static final class i extends Lambda implements Function0<String> {
            public static final i INSTANCE = new i();

            public i() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[aiGraffitiObserver] render end";
            }
        }

        /* compiled from: AIGraffitiSection.kt */
        /* loaded from: classes10.dex */
        public static final class j extends Lambda implements Function0<String> {
            final /* synthetic */ be $it;
            final /* synthetic */ AIGraffitiSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public j(AIGraffitiSection aIGraffitiSection, be beVar) {
                super(0);
                this.this$0 = aIGraffitiSection;
                this.$it = beVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[aiGraffitiObserver] render curImgScale ");
                sb.append(this.this$0.x);
                sb.append(", curImgTx ");
                sb.append(this.this$0.y);
                sb.append(", curImgTy ");
                sb.append(this.this$0.z);
                sb.append(", it.paintViewScale?.matrixArray ");
                ere ere = this.$it.h;
                sb.append(ere != null ? ere.f3816a : null);
                return sb.toString();
            }
        }

        /* compiled from: AIGraffitiSection.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class k {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f14733a;

            static {
                int[] iArr = new int[AIGraffitiBeanId.values().length];
                try {
                    iArr[AIGraffitiBeanId.INIT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AIGraffitiBeanId.REFRESH_PAINT_VIEW.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AIGraffitiBeanId.OPERATING_REDO.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[AIGraffitiBeanId.OPERATING_UNDO.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[AIGraffitiBeanId.GENERATE_BITMAP.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[AIGraffitiBeanId.RENDER_END.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[AIGraffitiBeanId.START_INIT.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                f14733a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(AIGraffitiSection aIGraffitiSection) {
            super(1);
            this.this$0 = aIGraffitiSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(be beVar) {
            invoke(beVar);
            return Unit.INSTANCE;
        }

        public final void invoke(be beVar) {
            Toolkit toolkit;
            Toolkit toolkit2;
            Resources resources;
            Float f2;
            Float f3;
            Float f4;
            Float f5;
            Float f6;
            Float f7;
            Toolkit toolkit3;
            Intrinsics.checkNotNullParameter(beVar, "it");
            Ref.LongRef longRef = new Ref.LongRef();
            int i2 = k.f14733a[beVar.f2326a.ordinal()];
            float f8 = 1.0f;
            float f9 = 0.0f;
            EraserView eraserView = null;
            float[] fArr = null;
            float[] fArr2 = null;
            int i3 = beVar.p;
            int i4 = beVar.o;
            switch (i2) {
                case 1:
                    kg8.c("AIGraffitiSection", 3, new b(beVar));
                    AIGraffitiSection aIGraffitiSection = this.this$0;
                    doj doj = AIGraffitiSection.e0;
                    aIGraffitiSection.G0();
                    AIGraffitiSection aIGraffitiSection2 = this.this$0;
                    ViewGroup viewGroup = aIGraffitiSection2.e;
                    RelativeLayout relativeLayout = viewGroup != null ? (RelativeLayout) viewGroup.findViewById(R$id.toolbar_layout) : null;
                    aIGraffitiSection2.s = relativeLayout;
                    if (!aIGraffitiSection2.q) {
                        ViewGroup.LayoutParams layoutParams = relativeLayout != null ? relativeLayout.getLayoutParams() : null;
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                        Resources resources2 = aIGraffitiSection2.g;
                        layoutParams2.bottomMargin = resources2 != null ? resources2.getDimensionPixelSize(R$dimen.base_editor_menu_item_graffiti_toolkit_bottom) : 0;
                    }
                    ViewGroup viewGroup2 = aIGraffitiSection2.e;
                    aIGraffitiSection2.t = viewGroup2 != null ? (Toolkit) viewGroup2.findViewById(R$id.ai_graffiti_toolkit) : null;
                    aIGraffitiSection2.B0();
                    ala<EditingFragment, EditingVM> ala = aIGraffitiSection2.c;
                    Context context = ala.Y().getContext();
                    if (!(context == null || (resources = context.getResources()) == null)) {
                        int intValue = Integer.valueOf(resources.getColor(R$color.picture3d_editor_title_bar_background, null)).intValue();
                        Toolkit toolkit4 = aIGraffitiSection2.t;
                        if (toolkit4 != null) {
                            toolkit4.setBackground(intValue);
                        }
                        ((RelativeLayout) ala.e().findViewById(R$id.title_bar_container)).setBackgroundColor(intValue);
                    }
                    Toolkit toolkit5 = aIGraffitiSection2.t;
                    Context context2 = toolkit5 != null ? toolkit5.getContext() : null;
                    BallPenView ballPenView = context2 != null ? new BallPenView(context2, null) : null;
                    if (!(ballPenView == null || (toolkit2 = aIGraffitiSection2.t) == null)) {
                        toolkit2.addPenView(ballPenView, false);
                    }
                    if (context2 != null) {
                        eraserView = new EraserView(context2, null);
                    }
                    if (!(eraserView == null || (toolkit = aIGraffitiSection2.t) == null)) {
                        toolkit.addPenView(eraserView, true);
                    }
                    View view = this.this$0.d;
                    if (view != null) {
                        view.setClickable(true);
                        return;
                    }
                    return;
                case 2:
                    kg8.c("AIGraffitiSection", 3, new c(beVar));
                    PaintView paintView = this.this$0.r;
                    if (paintView != null) {
                        paintView.onPause();
                    }
                    PaintView paintView2 = this.this$0.r;
                    if (paintView2 != null) {
                        paintView2.onResume();
                        return;
                    }
                    return;
                case 3:
                    kg8.c("AIGraffitiSection", 3, d.INSTANCE);
                    PaintView paintView3 = this.this$0.r;
                    if (paintView3 != null) {
                        paintView3.redo();
                        return;
                    }
                    return;
                case 4:
                    kg8.c("AIGraffitiSection", 3, e.INSTANCE);
                    PaintView paintView4 = this.this$0.r;
                    if (paintView4 != null) {
                        paintView4.undo();
                        return;
                    }
                    return;
                case 5:
                    kg8.c("AIGraffitiSection", 3, new f(beVar));
                    AIGraffitiStatus aIGraffitiStatus = beVar.m;
                    if (aIGraffitiStatus == AIGraffitiStatus.STATUS_START) {
                        PaintView paintView5 = this.this$0.r;
                        if (paintView5 != null) {
                            paintView5.readCanvasData();
                        }
                        kg8.c("AIGraffitiSection", 3, g.INSTANCE);
                        fw4.d(new h(longRef, this.this$0));
                        return;
                    } else if (aIGraffitiStatus == AIGraffitiStatus.STATUS_SUCCESS) {
                        AIGraffitiEffectView aIGraffitiEffectView = this.this$0.O;
                        if (aIGraffitiEffectView != null) {
                            aIGraffitiEffectView.F();
                        }
                        this.this$0.F0();
                        SuitableSizeTextView suitableSizeTextView = this.this$0.U;
                        if (suitableSizeTextView != null) {
                            suitableSizeTextView.setVisibility(0);
                        }
                        ImageView imageView = this.this$0.T;
                        if (imageView != null) {
                            imageView.setVisibility(0);
                        }
                        ImageButton imageButton = this.this$0.F;
                        if (imageButton != null) {
                            imageButton.bringToFront();
                        }
                        ImageButton imageButton2 = this.this$0.F;
                        if (imageButton2 != null) {
                            imageButton2.setVisibility(0);
                        }
                        View view2 = this.this$0.w;
                        if (view2 != null) {
                            view2.setVisibility(0);
                        }
                        EditorCompareButton editorCompareButton = this.this$0.v;
                        if (editorCompareButton != null) {
                            editorCompareButton.setVisible(true);
                        }
                        ae.a(3, Integer.valueOf(i4), Integer.valueOf(i3), 0L);
                        AIGraffitiSection.x0(this.this$0, Integer.valueOf(i4));
                        return;
                    } else if (aIGraffitiStatus == AIGraffitiStatus.STATUS_IDLE) {
                        AIGraffitiSection aIGraffitiSection3 = this.this$0;
                        doj doj2 = AIGraffitiSection.e0;
                        SuitableSizeTextView suitableSizeTextView2 = aIGraffitiSection3.U;
                        if (suitableSizeTextView2 != null) {
                            suitableSizeTextView2.setVisibility(4);
                        }
                        ImageView imageView2 = aIGraffitiSection3.T;
                        if (imageView2 != null) {
                            imageView2.setVisibility(4);
                        }
                        AIGraffitiStateView aIGraffitiStateView = aIGraffitiSection3.G;
                        if (aIGraffitiStateView != null) {
                            aIGraffitiStateView.d();
                        }
                        this.this$0.J0(true);
                        View view3 = this.this$0.w;
                        if (view3 != null) {
                            view3.setVisibility(8);
                        }
                        PaintView paintView6 = this.this$0.r;
                        if (paintView6 != null) {
                            paintView6.readCanvasData();
                        }
                        EditorCompareButton editorCompareButton2 = this.this$0.v;
                        if (editorCompareButton2 != null) {
                            editorCompareButton2.setVisible(false);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                case 6:
                    kg8.H("AIGraffitiSection", 3, i.INSTANCE);
                    AIGraffitiSection aIGraffitiSection4 = this.this$0;
                    ere ere = beVar.h;
                    if (!(ere == null || (f4 = ere.b) == null)) {
                        f8 = f4.floatValue();
                    }
                    aIGraffitiSection4.x = f8;
                    AIGraffitiSection aIGraffitiSection5 = this.this$0;
                    ere ere2 = beVar.h;
                    aIGraffitiSection5.y = (ere2 == null || (f3 = ere2.c) == null) ? 0.0f : f3.floatValue();
                    AIGraffitiSection aIGraffitiSection6 = this.this$0;
                    ere ere3 = beVar.h;
                    if (!(ere3 == null || (f2 = ere3.d) == null)) {
                        f9 = f2.floatValue();
                    }
                    aIGraffitiSection6.z = f9;
                    kg8.P("AIGraffitiSection", null, new j(this.this$0, beVar), 2);
                    PaintView paintView7 = this.this$0.r;
                    if (paintView7 != null) {
                        ere ere4 = beVar.h;
                        if (ere4 != null) {
                            fArr2 = ere4.f3816a;
                        }
                        paintView7.updateCanvas(fArr2);
                    }
                    this.this$0.C = false;
                    return;
                case 7:
                    kg8.H("AIGraffitiSection", 3, C0914a.INSTANCE);
                    if (beVar.d != null) {
                        AIGraffitiSection.z0(this.this$0);
                        AIGraffitiSection aIGraffitiSection7 = this.this$0;
                        Context context3 = aIGraffitiSection7.c.Y().getContext();
                        PaintView paintView8 = context3 != null ? new PaintView(context3) : null;
                        aIGraffitiSection7.r = paintView8;
                        if (!(paintView8 == null || (toolkit3 = aIGraffitiSection7.t) == null)) {
                            toolkit3.setPaintView(paintView8);
                        }
                        Bitmap bitmap = beVar.d;
                        aIGraffitiSection7.H = bitmap;
                        int width = bitmap != null ? bitmap.getWidth() : 0;
                        Bitmap bitmap2 = aIGraffitiSection7.H;
                        int height = bitmap2 != null ? bitmap2.getHeight() : 0;
                        if (width == 0 || height == 0) {
                            kg8.s("AIGraffitiSection", 3, null, zc.INSTANCE, 4);
                            return;
                        }
                        aIGraffitiSection7.G0();
                        ere ere5 = beVar.h;
                        if (!(ere5 == null || (f7 = ere5.b) == null)) {
                            f8 = f7.floatValue();
                        }
                        aIGraffitiSection7.x = f8;
                        ere ere6 = beVar.h;
                        aIGraffitiSection7.y = (ere6 == null || (f6 = ere6.c) == null) ? 0.0f : f6.floatValue();
                        ere ere7 = beVar.h;
                        if (!(ere7 == null || (f5 = ere7.d) == null)) {
                            f9 = f5.floatValue();
                        }
                        aIGraffitiSection7.z = f9;
                        PaintView paintView9 = aIGraffitiSection7.r;
                        if (paintView9 != null) {
                            Bitmap bitmap3 = aIGraffitiSection7.H;
                            if ((bitmap3 != null ? bitmap3.getColorSpace() : null) == ColorSpace.get(ColorSpace.Named.DISPLAY_P3)) {
                                paintView9.onCreate(width, height, true);
                            } else {
                                paintView9.onCreate(width, height, false);
                            }
                            paintView9.enableVibration();
                            ere ere8 = beVar.h;
                            if (ere8 != null) {
                                fArr = ere8.f3816a;
                            }
                            paintView9.initCanvas(fArr);
                            paintView9.onStart();
                            paintView9.setUnlimitedScale(true);
                            paintView9.addListener(aIGraffitiSection7.u);
                            paintView9.setZoomListener(aIGraffitiSection7.u);
                            han.e(aIGraffitiSection7.j, "PreviewVM/EnableRenderTexture", Boolean.TRUE);
                            paintView9.setBackground(aIGraffitiSection7.H);
                            paintView9.getCanvasBitmap();
                            aIGraffitiSection7.f0(paintView9, aIGraffitiSection7.v);
                            return;
                        }
                        return;
                    }
                    return;
                default:
                    if (beVar.m == AIGraffitiStatus.STATUS_FAIL) {
                        AIGraffitiSection.x0(this.this$0, Integer.valueOf(i4));
                        ae.a(2, Integer.valueOf(i4), Integer.valueOf(i3), 0L);
                        return;
                    }
                    return;
            }
        }
    }

    /* compiled from: AIGraffitiSection.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<com.oplus.gallery.photoeditor.editingvvm.preview.d, Unit> {
        final /* synthetic */ AIGraffitiSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(AIGraffitiSection aIGraffitiSection) {
            super(1);
            this.this$0 = aIGraffitiSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.oplus.gallery.photoeditor.editingvvm.preview.d dVar) {
            invoke(dVar);
            return Unit.INSTANCE;
        }

        public final void invoke(com.oplus.gallery.photoeditor.editingvvm.preview.d dVar) {
            Intrinsics.checkNotNullParameter(dVar, "it");
            if (Intrinsics.areEqual(dVar, d.b.f14999a)) {
                AIGraffitiSection aIGraffitiSection = this.this$0;
                doj doj = AIGraffitiSection.e0;
                aIGraffitiSection.getClass();
                kg8.P("AIGraffitiSection", null, id.INSTANCE, 2);
                if (aIGraffitiSection.r != null) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(aIGraffitiSection), Dispatchers.getMain(), null, new jd(aIGraffitiSection, null), 2, null);
                }
            } else if (Intrinsics.areEqual(dVar, d.c.f15000a)) {
                AIGraffitiSection aIGraffitiSection2 = this.this$0;
                doj doj2 = AIGraffitiSection.e0;
                aIGraffitiSection2.getClass();
                Job unused2 = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(aIGraffitiSection2), Dispatchers.getMain(), null, new kd(aIGraffitiSection2, null), 2, null);
            } else if (Intrinsics.areEqual(dVar, d.a.f14998a)) {
                AIGraffitiSection aIGraffitiSection3 = this.this$0;
                doj doj3 = AIGraffitiSection.e0;
                aIGraffitiSection3.getClass();
                Job unused3 = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(aIGraffitiSection3), Dispatchers.getMain(), null, new hd(aIGraffitiSection3, null), 2, null);
            }
        }
    }

    /* compiled from: AIGraffitiSection.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ AIGraffitiSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(AIGraffitiSection aIGraffitiSection) {
            super(0);
            this.this$0 = aIGraffitiSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            AIGraffitiStateView aIGraffitiStateView = this.this$0.G;
            if (aIGraffitiStateView != null) {
                aIGraffitiStateView.d();
            }
        }
    }

    /* compiled from: AIGraffitiSection.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "paintViewAdaptListener is !=null";
        }
    }

    /* compiled from: AIGraffitiSection.kt */
    /* loaded from: classes10.dex */
    public static final class e extends cre {
        public final /* synthetic */ AIGraffitiSection b;

        /* compiled from: AIGraffitiSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onAddedNode]";
            }
        }

        /* compiled from: AIGraffitiSection.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiSection$initListener$2$onAddedNode$2", f = "AIGraffitiSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ AIGraffitiSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(AIGraffitiSection aIGraffitiSection, Continuation<? super b> continuation) {
                super(2, continuation);
                this.this$0 = aIGraffitiSection;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Bitmap bitmap;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    AIGraffitiSection.A0(this.this$0);
                    AIGraffitiSection aIGraffitiSection = this.this$0;
                    gmd<Unit> gmd = aIGraffitiSection.D;
                    if (gmd != null) {
                        Object[] objArr = new Object[1];
                        AIGraffitiBeanId aIGraffitiBeanId = AIGraffitiBeanId.UPDATE_DOODLE_CANVAS_BITMAP;
                        PaintView paintView = aIGraffitiSection.r;
                        if (paintView != null) {
                            bitmap = paintView.getCanvasBitmap();
                        } else {
                            bitmap = null;
                        }
                        objArr[0] = new be(aIGraffitiBeanId, false, null, null, false, bitmap, false, null, 0, 64510);
                        gmd.a(objArr);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: AIGraffitiSection.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onGenerateImage]";
            }
        }

        /* compiled from: AIGraffitiSection.kt */
        /* loaded from: classes10.dex */
        public static final class d extends Lambda implements Function0<String> {
            public static final d INSTANCE = new d();

            public d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onRedone]";
            }
        }

        /* compiled from: AIGraffitiSection.kt */
        /* renamed from: com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiSection$e$e  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0915e extends Lambda implements Function0<String> {
            public static final C0915e INSTANCE = new C0915e();

            public C0915e() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onUndid]";
            }
        }

        /* compiled from: AIGraffitiSection.kt */
        /* loaded from: classes10.dex */
        public static final class f extends Lambda implements Function0<String> {
            public static final f INSTANCE = new f();

            public f() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onZoomEnd]";
            }
        }

        /* compiled from: AIGraffitiSection.kt */
        /* loaded from: classes10.dex */
        public static final class g extends Lambda implements Function0<String> {
            public static final g INSTANCE = new g();

            public g() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onZoomStart]";
            }
        }

        /* compiled from: AIGraffitiSection.kt */
        /* loaded from: classes10.dex */
        public static final class h extends Lambda implements Function0<String> {
            public static final h INSTANCE = new h();

            public h() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onZooming]";
            }
        }

        public e(AIGraffitiSection aIGraffitiSection) {
            this.b = aIGraffitiSection;
        }

        @Override // com.oplus.aiunit.vision.cre, com.oplusos.vfxsdk.doodleengine.PaintView.d
        public final void b() {
            kg8.H("PaintViewAdaptListener", 3, d.INSTANCE);
            AIGraffitiSection.A0(this.b);
        }

        @Override // com.oplus.aiunit.vision.cre, com.oplusos.vfxsdk.doodleengine.PaintView.g
        public final void c() {
            super.c();
            kg8.c("PaintViewAdaptListener", 3, f.INSTANCE);
            doj doj = AIGraffitiSection.e0;
            AIGraffitiSection aIGraffitiSection = this.b;
            aIGraffitiSection.getClass();
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(aIGraffitiSection), Dispatchers.getMain(), null, new nd(aIGraffitiSection, null), 2, null);
        }

        @Override // com.oplus.aiunit.vision.cre, com.oplusos.vfxsdk.doodleengine.PaintView.g
        public final void d(float f2, float f3, float f4, int i) {
            super.d(f2, f3, f4, i);
            AIGraffitiSection aIGraffitiSection = this.b;
            if (!aIGraffitiSection.R) {
                aIGraffitiSection.A = f2;
                aIGraffitiSection.B = f3;
                aIGraffitiSection.R = true;
            }
            kg8.c("PaintViewAdaptListener", 3, h.INSTANCE);
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(aIGraffitiSection), Dispatchers.getMain(), null, new pd(aIGraffitiSection, true, f2, f3, f4, null), 2, null);
        }

        @Override // com.oplus.aiunit.vision.cre, com.oplusos.vfxsdk.doodleengine.PaintView.d
        public final void g() {
            kg8.H("PaintViewAdaptListener", 3, C0915e.INSTANCE);
            AIGraffitiSection.A0(this.b);
        }

        @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
        public final void l() {
            kg8.c("PaintViewAdaptListener", 3, a.INSTANCE);
            AIGraffitiSection aIGraffitiSection = this.b;
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(aIGraffitiSection), Dispatchers.getMain(), null, new b(aIGraffitiSection, null), 2, null);
        }

        @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
        public final void m() {
            kg8.c("PaintViewAdaptListener", 3, c.INSTANCE);
            doj doj = AIGraffitiSection.e0;
            AIGraffitiSection aIGraffitiSection = this.b;
            aIGraffitiSection.getClass();
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(aIGraffitiSection), Dispatchers.getMain(), null, new md(aIGraffitiSection, null), 2, null);
        }

        @Override // com.oplus.aiunit.vision.cre, com.oplusos.vfxsdk.doodleengine.PaintView.g
        public final void o() {
            super.o();
            kg8.c("PaintViewAdaptListener", 3, g.INSTANCE);
            doj doj = AIGraffitiSection.e0;
            AIGraffitiSection aIGraffitiSection = this.b;
            aIGraffitiSection.getClass();
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(aIGraffitiSection), Dispatchers.getMain(), null, new od(aIGraffitiSection, null), 2, null);
        }
    }

    /* compiled from: AIGraffitiSection.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function1<com.oplus.gallery.photoeditor.editingvvm.preview.f, Unit> {
        final /* synthetic */ AIGraffitiSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(AIGraffitiSection aIGraffitiSection) {
            super(1);
            this.this$0 = aIGraffitiSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.oplus.gallery.photoeditor.editingvvm.preview.f fVar) {
            invoke(fVar);
            return Unit.INSTANCE;
        }

        public final void invoke(com.oplus.gallery.photoeditor.editingvvm.preview.f fVar) {
            Intrinsics.checkNotNullParameter(fVar, "it");
            if (fVar instanceof f.a) {
                AIGraffitiSection aIGraffitiSection = this.this$0;
                if (aIGraffitiSection.C) {
                    AIGraffitiSection.z0(aIGraffitiSection);
                }
            }
        }
    }

    /* compiled from: AIGraffitiSection.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[showIntroductionDialog] onDismiss, Error";
        }
    }

    /* compiled from: AIGraffitiSection.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateInteractiveViewPosition] mInteractiveView is null";
        }
    }

    /* compiled from: AIGraffitiSection.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateWatermarkViewPosition] error, can't find layoutParams";
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        Paint.Type type = Paint.Type.BALLPEN;
        arrayList.add(new Paint(type, Paint.Stroke.TYPE3.ordinal(), 0.0f, 0.0f, 0.0f, 1.0f));
        Toolkit.a aVar = Toolkit.Companion;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        aVar.getClass();
        Toolkit.a.e(context, arrayList, type);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AIGraffitiSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        int i2;
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
        String i3 = bq4.i("ai_graffiti_used_time", null);
        this.X = i3 == null ? "0,10" : i3;
        if (bq4.e("is_region_cn", false, 6)) {
            i2 = com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_graffiti_refuse_error;
        } else {
            i2 = com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_unified_show_refuse_copywriting_oversea;
        }
        this.a0 = i2;
        this.b0 = new b(this);
        this.c0 = new h(this);
        this.d0 = new a(this);
    }

    public static final void A0(AIGraffitiSection aIGraffitiSection) {
        aIGraffitiSection.getClass();
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new sd(aIGraffitiSection, null), 2, null);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Throwable, kotlin.coroutines.Continuation] */
    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: int : 0x0038: IGET  (r5v1 int A[REMOVE]) = (r12v0 com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiSection) com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiSection.Y int), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char), (wrap: int : 0x0042: IGET  (r5v3 int A[REMOVE]) = (r12v0 com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiSection) com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiSection.Z int)] */
    public static final void x0(AIGraffitiSection aIGraffitiSection, Integer num) {
        boolean z;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        ImageButton imageButton = aIGraffitiSection.F;
        boolean z2 = false;
        if (imageButton != null) {
            imageButton.setVisibility(0);
            imageButton.setVisibility(0);
            imageButton.bringToFront();
        }
        aIGraffitiSection.Y++;
        Context context = aIGraffitiSection.h;
        th = 0;
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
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
                    StringBuilder sb = new StringBuilder();
                    sb.append(aIGraffitiSection.Y);
                    sb.append(FileHighlighter.PARAMS_DIVIDER);
                    sb.append(aIGraffitiSection.Z);
                    yla.A4(sb.toString());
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
        kg8.c("AIGraffitiSection", 3, new tc(num));
        if (num != null && num.intValue() == 0) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new rd(aIGraffitiSection, th), 2, null);
            aIGraffitiSection.F0();
            return;
        }
        if ((num != null && num.intValue() == 4) || (num != null && num.intValue() == 5)) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if ((num != null && num.intValue() == 2) || (num != null && num.intValue() == 6)) {
                z2 = true;
            }
            if (z2) {
                han.e(aIGraffitiSection.j, "NotificationVM/NotificationAction", vb.a(new ad(aIGraffitiSection)));
            } else if (num != null && num.intValue() == 3) {
                han.e(aIGraffitiSection.j, "NotificationVM/NotificationAction", new e89(aIGraffitiSection.a0, new ed(aIGraffitiSection)));
            } else if (num != null && num.intValue() == 8) {
                kim.c(com.oplus.gallery.photoeditor.R$string.picture_editor_aihd_optimization_busy);
                aIGraffitiSection.F0();
                aIGraffitiSection.C0();
            } else if (num != null && num.intValue() == 7) {
                kim.c(com.oplus.gallery.photoeditor.R$string.picture_editor_aihd_optimization_timeout);
                aIGraffitiSection.F0();
                aIGraffitiSection.C0();
            } else if (num != null && num.intValue() == 12) {
                han.e(aIGraffitiSection.j, "NotificationVM/NotificationAction", new e89(com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_image_graffiti_error_more_than_one_title, new gd(aIGraffitiSection)));
            } else if (num != null && num.intValue() == 13) {
                han.e(aIGraffitiSection.j, "NotificationVM/NotificationAction", new e89(com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_graffiti_null_paint_error, new bd(aIGraffitiSection)));
            } else if (num != null && num.intValue() == 14) {
                han.e(aIGraffitiSection.j, "NotificationVM/NotificationAction", new e89(com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_graffiti_paint_space_error, new fd(aIGraffitiSection)));
            } else if (num != null && num.intValue() == 15) {
                han.e(aIGraffitiSection.j, "NotificationVM/NotificationAction", new e89(com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_graffiti_paint_people_error, new dd(aIGraffitiSection)));
            } else {
                aIGraffitiSection.H0();
                kg8.s("AIGraffitiSection", 3, th, new uc(num), 4);
            }
        } else if (NetworkMonitor.d) {
            aIGraffitiSection.H0();
        } else {
            han.e(aIGraffitiSection.j, "NotificationVM/NotificationAction", vb.a(new ad(aIGraffitiSection)));
        }
    }

    public static final void y0(AIGraffitiSection aIGraffitiSection) {
        aIGraffitiSection.getClass();
        han.e(aIGraffitiSection.j, "NotificationVM/NotificationAction", new f89(com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_image_graffiti_enhance_offline_title, com.oplus.gallery.photoeditor.R$string.picture3d_editor_aihd_disable_policy, new cd(aIGraffitiSection)));
    }

    public static final void z0(AIGraffitiSection aIGraffitiSection) {
        Matrix matrix;
        j3a<Pose> j3a;
        Pose a2;
        mth E0 = aIGraffitiSection.E0();
        if (E0 == null || (j3a = E0.d) == null || (a2 = j3a.a()) == null) {
            matrix = null;
        } else {
            matrix = a2.affine();
        }
        gmd<Unit> gmd = aIGraffitiSection.D;
        if (gmd != null) {
            gmd.a(new be(AIGraffitiBeanId.RENDER_END, false, null, new ere(false, false, matrix, 63), false, null, false, null, 0, 65406));
        }
    }

    public final void B0() {
        View findViewById = this.c.e().findViewById(R$id.right_masking);
        if (findViewById != null) {
            findViewById.setVisibility(0);
            findViewById.bringToFront();
            s0(new tji(this, 6));
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (kw6.t(bVar)) {
            return R$layout.picture3d_editor_ai_graffiti_toolbar_landscape;
        }
        return R$layout.picture3d_editor_ai_graffiti_toolbar;
    }

    public final void C0() {
        AIGraffitiEffectView aIGraffitiEffectView = this.O;
        if (aIGraffitiEffectView != null) {
            aIGraffitiEffectView.k();
        }
        View view = this.w;
        if (view != null) {
            view.setVisibility(8);
        }
        PaintView paintView = this.r;
        if (paintView != null) {
            paintView.onStart();
            f0(paintView, this.v);
        }
        J0(true);
        SuitableSizeTextView suitableSizeTextView = this.U;
        if (suitableSizeTextView != null) {
            suitableSizeTextView.setVisibility(4);
        }
        ImageView imageView = this.T;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
        gmd<Unit> gmd = this.D;
        if (gmd != null) {
            gmd.a(new be(AIGraffitiBeanId.START_INIT, false, null, null, false, null, false, AIGraffitiStatus.STATUS_IDLE, 0, 61438));
        }
    }

    public final void D0() {
        int i2;
        RectF rectF;
        ala<EditingFragment, EditingVM> ala = this.c;
        Context context = ala.Y().getContext();
        if (context != null) {
            Resources resources = null;
            if (this.G == null) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(context.getResources().getDimensionPixelSize(R$dimen.picture3d_progress_capsule_width), -2);
                layoutParams.addRule(14);
                AIGraffitiStateView aIGraffitiStateView = new AIGraffitiStateView(context, null);
                this.G = aIGraffitiStateView;
                aIGraffitiStateView.setVisibility(4);
                aIGraffitiStateView.setLayoutParams(layoutParams);
                aIGraffitiStateView.setActionNextClickListener(new tlk(this, 2));
                f0(aIGraffitiStateView, null);
            }
            Context context2 = ala.Y().getContext();
            if (context2 != null) {
                resources = context2.getResources();
            }
            if (resources != null) {
                boolean t = kw6.t(ala.Y().k());
                AIGraffitiStateView aIGraffitiStateView2 = this.G;
                Intrinsics.checkNotNull(aIGraffitiStateView2);
                ViewGroup.LayoutParams layoutParams2 = aIGraffitiStateView2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams2;
                int i3 = 0;
                if (t) {
                    Rect rect = new Rect();
                    ((RelativeLayout) ala.e().findViewById(R$id.title_bar_container)).getGlobalVisibleRect(rect);
                    int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.picture3d_eliminate_state_layout_margin_bottom);
                    AIGraffitiStateView aIGraffitiStateView3 = this.G;
                    Intrinsics.checkNotNull(aIGraffitiStateView3);
                    i2 = rect.top - (aIGraffitiStateView3.getLayoutHeight() + dimensionPixelSize);
                    layoutParams3.removeRule(14);
                    mth E0 = E0();
                    if (!(E0 == null || (rectF = E0.i) == null)) {
                        i3 = (int) rectF.centerX();
                    }
                    layoutParams3.leftMargin = i3 - (layoutParams3.width / 2);
                    layoutParams3.addRule(9);
                } else {
                    Rect rect2 = new Rect();
                    Toolkit toolkit = this.t;
                    if (toolkit != null) {
                        toolkit.getGlobalVisibleRect(rect2);
                    }
                    i2 = rect2.top;
                    layoutParams3.leftMargin = 0;
                    layoutParams3.addRule(14);
                    layoutParams3.removeRule(9);
                }
                layoutParams3.topMargin = i2;
                AIGraffitiStateView aIGraffitiStateView4 = this.G;
                if (aIGraffitiStateView4 != null) {
                    aIGraffitiStateView4.setLayoutParams(layoutParams3);
                }
                AIGraffitiStateView aIGraffitiStateView5 = this.G;
                if (aIGraffitiStateView5 != null) {
                    aIGraffitiStateView5.bringToFront();
                }
            }
        }
    }

    public final mth E0() {
        return (mth) han.b(this.j, "PreviewVM/PreviewAnimationProperties");
    }

    public final void F0() {
        fw4.d(new c(this));
    }

    public final void G0() {
        if (this.u != null) {
            kg8.c("AIGraffitiSection", 3, d.INSTANCE);
            return;
        }
        han.l(this.j, "PreviewVM/PreviewAnimationState", this.b0);
        this.u = new e(this);
    }

    public final void H0() {
        if (!this.Q) {
            int i2 = com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_image_graffiti_error_offline_title;
            f fVar = new f(this);
            han.e(this.j, "NotificationVM/NotificationAction", new v4j(i2, R$string.common_quit, fVar));
        }
    }

    public final void I0() {
        Resources resources;
        String str = null;
        Context context = this.h;
        if (context != null) {
            resources = context.getResources();
        } else {
            resources = null;
        }
        if (resources != null) {
            str = resources.getString(com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_function_use_frequently_tips);
        }
        han.e(this.j, "NotificationVM/NotificationAction", new xf6(null, str, null, null, null, false, Integer.valueOf(R$string.common_ok), null, null, null, new g(this), 8059));
    }

    @UiThread
    public final void J0(boolean z) {
        int i2;
        int i3;
        int i4;
        ImageButton imageButton = this.F;
        int i5 = 0;
        if (imageButton != null) {
            if (z) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            imageButton.setVisibility(i4);
        }
        Toolkit toolkit = this.t;
        if (toolkit != null) {
            if (z) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            toolkit.setVisibility(i3);
        }
        COUIButton cOUIButton = this.V;
        if (cOUIButton != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            cOUIButton.setVisibility(i2);
        }
        View view = this.W;
        if (view != null) {
            if (!z) {
                i5 = 8;
            }
            view.setVisibility(i5);
        }
    }

    @Override // com.oplus.aiunit.vision.f9a
    public final void K() {
        B0();
    }

    public final void K0() {
        Context context = this.c.Y().getContext();
        if (context != null) {
            AIGraffitiGuideDialog aIGraffitiGuideDialog = new AIGraffitiGuideDialog(context, this.X);
            aIGraffitiGuideDialog.setOnDismissListener(new DialogInterface.OnDismissListener(context) { // from class: com.oplus.aiunit.vision.rc

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ Context f9362a;

                {
                    this.f9362a = r1;
                }

                /* JADX INFO: finally extract failed */
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    GalleryApplication galleryApplication;
                    AutoCloseable autoCloseable;
                    Unit unit;
                    doj doj = AIGraffitiSection.e0;
                    Context context2 = this.f9362a;
                    Intrinsics.checkNotNullParameter(context2, "$context");
                    Context applicationContext = context2.getApplicationContext();
                    if (applicationContext instanceof GalleryApplication) {
                        galleryApplication = (GalleryApplication) applicationContext;
                    } else {
                        galleryApplication = null;
                    }
                    if (galleryApplication != null) {
                        autoCloseable = galleryApplication.a(yla.class);
                    } else {
                        autoCloseable = null;
                    }
                    yla yla = (yla) autoCloseable;
                    if (yla != null) {
                        try {
                            yla.I0();
                            Unit unit2 = Unit.INSTANCE;
                            AutoCloseableKt.closeFinally(yla, null);
                            unit = Unit.INSTANCE;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                AutoCloseableKt.closeFinally(yla, th);
                                throw th2;
                            }
                        }
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        kg8.s("AIGraffitiSection", 3, null, AIGraffitiSection.i.INSTANCE, 4);
                    }
                }
            });
            aIGraffitiGuideDialog.show();
        }
    }

    public final void L0(boolean z) {
        int i2;
        int i3;
        int i4;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        AIGraffitiInteractiveView aIGraffitiInteractiveView = this.E;
        if (aIGraffitiInteractiveView == null) {
            kg8.c("AIGraffitiSection", 3, j.INSTANCE);
            return;
        }
        ViewGroup.LayoutParams layoutParams5 = aIGraffitiInteractiveView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams5;
        layoutParams6.addRule(21);
        ViewGroup.LayoutParams layoutParams7 = null;
        Resources resources = this.g;
        int i17 = 0;
        if (z) {
            if (resources != null) {
                i9 = resources.getDimensionPixelSize(R$dimen.base_editor_menu_item_graffiti_interactive_margin_end);
            } else {
                i9 = 0;
            }
            layoutParams6.setMarginEnd(i9);
            if (resources != null) {
                i10 = resources.getDimensionPixelSize(R$dimen.picture3d_group_photo_interactive_tips_margin_top_landscape);
            } else {
                i10 = 0;
            }
            layoutParams6.topMargin = i10;
            layoutParams6.bottomMargin = 0;
            COUIButton cOUIButton = this.V;
            if (cOUIButton != null) {
                layoutParams3 = cOUIButton.getLayoutParams();
            } else {
                layoutParams3 = null;
            }
            if (layoutParams3 != null) {
                if (resources != null) {
                    i16 = resources.getDimensionPixelSize(R$dimen.base_editor_menu_item_graffiti_button_width_land);
                } else {
                    i16 = 0;
                }
                layoutParams3.width = i16;
            }
            COUIButton cOUIButton2 = this.V;
            if (cOUIButton2 != null) {
                layoutParams4 = cOUIButton2.getLayoutParams();
            } else {
                layoutParams4 = null;
            }
            if (layoutParams4 != null) {
                if (resources != null) {
                    i15 = resources.getDimensionPixelSize(R$dimen.base_editor_menu_item_graffiti_button_height_land);
                } else {
                    i15 = 0;
                }
                layoutParams4.height = i15;
            }
            COUIButton cOUIButton3 = this.V;
            if (cOUIButton3 != null) {
                cOUIButton3.setTextSize(14.0f);
            }
            if (resources != null) {
                i11 = resources.getDimensionPixelSize(R$dimen.picture_set_wallpaper_select_padding);
            } else {
                i11 = 0;
            }
            if (resources != null) {
                i12 = resources.getDimensionPixelSize(R$dimen.picture3d_details_table_row_right_margin_top);
            } else {
                i12 = 0;
            }
            if (resources != null) {
                i13 = resources.getDimensionPixelSize(R$dimen.picture_set_wallpaper_select_padding);
            } else {
                i13 = 0;
            }
            if (resources != null) {
                i14 = resources.getDimensionPixelSize(R$dimen.picture3d_details_table_row_right_margin_top);
            } else {
                i14 = 0;
            }
            COUIButton cOUIButton4 = this.V;
            if (cOUIButton4 != null) {
                cOUIButton4.setPadding(i11, i12, i13, i14);
            }
            View view = this.W;
            if (view != null) {
                layoutParams7 = view.getLayoutParams();
            }
            if (layoutParams7 != null) {
                if (resources != null) {
                    i17 = resources.getDimensionPixelSize(R$dimen.base_editor_menu_item_graffiti_button_height_land);
                }
                layoutParams7.height = i17;
            }
        } else {
            if (resources != null) {
                i2 = resources.getDimensionPixelSize(R$dimen.picture3d_gl_action_bar_bottom_divider_margin_left);
            } else {
                i2 = 0;
            }
            layoutParams6.setMarginEnd(i2);
            if (resources != null) {
                i3 = resources.getDimensionPixelSize(R$dimen.picture3d_gl_action_bar_bottom_divider_margin_left);
            } else {
                i3 = 0;
            }
            layoutParams6.topMargin = i3;
            if (!this.f.W() || resources == null) {
                i4 = 0;
            } else {
                i4 = resources.getDimensionPixelSize(R$dimen.base_editor_menu_item_graffiti_button_height_land);
            }
            layoutParams6.bottomMargin = i4;
            COUIButton cOUIButton5 = this.V;
            if (cOUIButton5 != null) {
                layoutParams = cOUIButton5.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams != null) {
                if (resources != null) {
                    i8 = resources.getDimensionPixelSize(R$dimen.base_editor_menu_item_graffiti_button_width);
                } else {
                    i8 = 0;
                }
                layoutParams.width = i8;
            }
            COUIButton cOUIButton6 = this.V;
            if (cOUIButton6 != null) {
                layoutParams2 = cOUIButton6.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if (layoutParams2 != null) {
                if (resources != null) {
                    i7 = resources.getDimensionPixelSize(R$dimen.base_editor_menu_item_graffiti_button_height);
                } else {
                    i7 = 0;
                }
                layoutParams2.height = i7;
            }
            COUIButton cOUIButton7 = this.V;
            if (cOUIButton7 != null) {
                cOUIButton7.setTextSize(16.0f);
            }
            if (resources != null) {
                i5 = resources.getDimensionPixelSize(R$dimen.picture_set_wallpaper_select_padding);
            } else {
                i5 = 0;
            }
            if (resources != null) {
                i6 = resources.getDimensionPixelSize(R$dimen.picture_set_wallpaper_select_padding);
            } else {
                i6 = 0;
            }
            COUIButton cOUIButton8 = this.V;
            if (cOUIButton8 != null) {
                cOUIButton8.setPadding(i5, 0, i6, 0);
            }
            View view2 = this.W;
            if (view2 != null) {
                layoutParams7 = view2.getLayoutParams();
            }
            if (layoutParams7 != null) {
                if (resources != null) {
                    i17 = resources.getDimensionPixelSize(R$dimen.base_editor_menu_item_graffiti_view_height);
                }
                layoutParams7.height = i17;
            }
        }
        aIGraffitiInteractiveView.setLayoutParams(layoutParams6);
    }

    public final void M0(boolean z) {
        RelativeLayout.LayoutParams layoutParams;
        View view = this.S;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
            } else {
                layoutParams = null;
            }
            if (layoutParams == null) {
                kg8.s("AIGraffitiSection", 3, null, k.INSTANCE, 4);
                return;
            }
            ala<EditingFragment, EditingVM> ala = this.c;
            View e2 = ala.e();
            int i2 = R$id.title_bar_container;
            RelativeLayout relativeLayout = (RelativeLayout) e2.findViewById(i2);
            BaseActivity baseActivity = this.f;
            if (z) {
                layoutParams.addRule(2, i2);
                layoutParams.bottomMargin = 0;
                layoutParams.removeRule(14);
                int width = view.getWidth();
                View findViewById = ala.e().findViewById(R$id.default_preview_area);
                layoutParams.leftMargin = ((findViewById.getRight() + findViewById.getLeft()) / 2) - (width / 2);
                layoutParams.addRule(9);
                layoutParams.height = baseActivity.getResources().getDimensionPixelSize(R$dimen.picture3d_editor_group_photo_hint_height_landscape);
            } else {
                layoutParams.addRule(2, i2);
                layoutParams.leftMargin = 0;
                layoutParams.addRule(14);
                layoutParams.removeRule(9);
                layoutParams.bottomMargin = -relativeLayout.getPaddingTop();
                layoutParams.height = baseActivity.getResources().getDimensionPixelSize(R$dimen.picture3d_editor_group_photo_hint_height);
            }
            view.setLayoutParams(layoutParams);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i2, pd6 pd6) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i2, pd6);
        boolean t = kw6.t(pd6.f8441a);
        s0(new Runnable(t) { // from class: com.oplus.aiunit.vision.qc
            public final /* synthetic */ boolean b;

            {
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                RelativeLayout.LayoutParams layoutParams;
                doj doj = AIGraffitiSection.e0;
                AIGraffitiSection aIGraffitiSection = AIGraffitiSection.this;
                Intrinsics.checkNotNullParameter(aIGraffitiSection, "this$0");
                boolean z3 = this.b;
                aIGraffitiSection.L0(z3);
                aIGraffitiSection.M0(z3);
                boolean z4 = aIGraffitiSection.q;
                EditorCompareButton editorCompareButton = aIGraffitiSection.v;
                if (editorCompareButton != null) {
                    ViewGroup.LayoutParams layoutParams2 = editorCompareButton.getLayoutParams();
                    if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                        layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
                    } else {
                        layoutParams = null;
                    }
                    if (layoutParams != null && z4) {
                        layoutParams.removeRule(8);
                        layoutParams.removeRule(3);
                        layoutParams.addRule(2, R$id.editor_ai_watermark_root_view);
                        layoutParams.topMargin = 0;
                        ala<EditingFragment, EditingVM> ala = aIGraffitiSection.c;
                        layoutParams.setMarginEnd(ala.e().getResources().getDimensionPixelSize(R$dimen.picture3d_ai_repair_compare_button_margin_end_portrait));
                        layoutParams.bottomMargin = ala.e().getResources().getDimensionPixelSize(R$dimen.picture3d_editor_toolbar_container_margin_end);
                        editorCompareButton.setLayoutParams(layoutParams);
                    }
                }
                aIGraffitiSection.D0();
            }
        });
        vpa vpa = this.j;
        be beVar = (be) han.b(vpa, "AIGraffitiVM/UiState");
        int i3 = 0;
        if (beVar != null) {
            z = beVar.i;
        } else {
            z = false;
        }
        if (!z) {
            gmd<Unit> gmd = this.D;
            if (gmd != null) {
                gmd.a(new be(AIGraffitiBeanId.CHANGE_UI_CONFIG, false, null, null, true, null, false, null, 0, 65278));
                return;
            }
            return;
        }
        if (!pd6.b) {
            Toolkit toolkit = this.t;
            if (toolkit != null) {
                toolkit.popupWindowDismiss();
            }
            Toolkit toolkit2 = this.t;
            if (toolkit2 != null) {
                toolkit2.setToolkitOrientation(kw6.i(pd6.f8441a));
            }
            this.C = true;
        }
        be beVar2 = (be) han.b(vpa, "AIGraffitiVM/UiState");
        if (beVar2 != null) {
            z2 = beVar2.g;
        } else {
            z2 = false;
        }
        ViewGroup.LayoutParams layoutParams = null;
        if (z2) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain(), null, new qd(this, null), 2, null);
        }
        AIGraffitiInteractiveView aIGraffitiInteractiveView = this.E;
        if (aIGraffitiInteractiveView != null) {
            aIGraffitiInteractiveView.setTipsButtonEnable(true);
        }
        RelativeLayout relativeLayout = this.s;
        if (relativeLayout != null) {
            layoutParams = relativeLayout.getLayoutParams();
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.addRule(21);
        if (t) {
            Toolkit toolkit3 = this.t;
            if (toolkit3 != null) {
                toolkit3.setGravity(5);
            }
            layoutParams2.bottomMargin = 0;
        } else {
            Toolkit toolkit4 = this.t;
            if (toolkit4 != null) {
                toolkit4.setGravity(80);
            }
            Resources resources = this.g;
            if (resources != null) {
                i3 = resources.getDimensionPixelSize(R$dimen.base_editor_menu_item_graffiti_toolkit_bottom);
            }
            layoutParams2.bottomMargin = i3;
        }
        RelativeLayout relativeLayout2 = this.s;
        if (relativeLayout2 != null) {
            relativeLayout2.setLayoutParams(layoutParams2);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int j0() {
        return R$dimen.picture3d_sticker_container_bar_height;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int k0() {
        return R$id.toolbar_container;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int l0() {
        return R$dimen.picture3d_editor_ai_graffiti_toolbar_width_landscape;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        AIGraffitiInteractiveView aIGraffitiInteractiveView;
        View view;
        COUIButton cOUIButton;
        ImageButton imageButton;
        View view2;
        Matrix matrix;
        SuitableSizeTextView suitableSizeTextView;
        ImageView imageView;
        String str;
        j3a<Pose> j3a;
        Pose a2;
        int i2;
        int i3;
        String str2;
        Resources resources;
        super.onCreate();
        if (bq4.d("is_first_use_ai_graffiti", true, false)) {
            K0();
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new sc(this, null), 2, null);
        vpa vpa = this.j;
        this.D = han.h(vpa, "AIGraffitiVM/UiState", this.d0);
        han.l(vpa, "PreviewVM/PreviewRenderState", this.c0);
        ala<EditingFragment, EditingVM> ala = this.c;
        EditorCompareButton editorCompareButton = (EditorCompareButton) ala.e().findViewById(R$id.compare_button);
        if (editorCompareButton != null) {
            editorCompareButton.setCompareButtonTouchEventListener(new xc(this));
            editorCompareButton.setVisible(true);
        } else {
            editorCompareButton = null;
        }
        this.v = editorCompareButton;
        Context context = this.h;
        if (context != null) {
            aIGraffitiInteractiveView = new AIGraffitiInteractiveView(context, null, 0, 14);
        } else {
            aIGraffitiInteractiveView = null;
        }
        this.E = aIGraffitiInteractiveView;
        this.q = kw6.t(ala.Y().k());
        if (aIGraffitiInteractiveView != null) {
            view = aIGraffitiInteractiveView.getAiGraffitiGenerateButtonView();
        } else {
            view = null;
        }
        this.W = view;
        if (aIGraffitiInteractiveView == null || (cOUIButton = aIGraffitiInteractiveView.getAiGraffitiGenerateButton()) == null) {
            cOUIButton = null;
        } else {
            List list = StringsKt__StringsKt.split$default(this.X, new String[]{","}, false, 0, 6, (Object) null);
            if (list.size() == 2) {
                i2 = Integer.parseInt((String) list.get(0));
            } else {
                i2 = 0;
            }
            this.Y = i2;
            if (list.size() == 2) {
                i3 = Integer.parseInt((String) list.get(1));
            } else {
                i3 = 10;
            }
            this.Z = i3;
            int i4 = i3 - this.Y;
            if (i4 < 0) {
                i4 = 0;
            }
            Context context2 = cOUIButton.getContext();
            if (context2 == null || (resources = context2.getResources()) == null) {
                str2 = null;
            } else {
                str2 = resources.getString(R$string.common_generate, Integer.valueOf(i4), Integer.valueOf(this.Z));
            }
            cOUIButton.setText(str2, TextView.BufferType.NORMAL);
            cOUIButton.setEnabled(false);
        }
        this.V = cOUIButton;
        if (aIGraffitiInteractiveView != null) {
            imageButton = aIGraffitiInteractiveView.getAiGraffitiTipsButton();
        } else {
            imageButton = null;
        }
        this.F = imageButton;
        if (aIGraffitiInteractiveView != null) {
            view2 = aIGraffitiInteractiveView.getAiGraffitiAdjustmentBar();
        } else {
            view2 = null;
        }
        this.w = view2;
        if (aIGraffitiInteractiveView != null) {
            f0(aIGraffitiInteractiveView, null);
        }
        if (aIGraffitiInteractiveView != null) {
            aIGraffitiInteractiveView.setOnTipsClickListener(new uj2(this, 2));
        }
        if (aIGraffitiInteractiveView != null) {
            aIGraffitiInteractiveView.setOnAdjustmentBarClickListener(new zlk(this, 4));
        }
        if (aIGraffitiInteractiveView != null) {
            aIGraffitiInteractiveView.setOnGenerateButtonClickListener(new amk(this, 4));
        }
        L0(this.q);
        mth E0 = E0();
        if (E0 == null || (j3a = E0.d) == null || (a2 = j3a.a()) == null) {
            matrix = null;
        } else {
            matrix = a2.affine();
        }
        gmd<Unit> gmd = this.D;
        if (gmd != null) {
            gmd.a(new be(AIGraffitiBeanId.INIT, false, null, new ere(false, false, matrix, 63), false, null, false, null, 0, 65406));
        }
        LayoutInflater n0 = n0();
        int i5 = R$layout.picture3d_editor_group_photo_hint_view;
        View e2 = ala.e();
        Intrinsics.checkNotNull(e2, "null cannot be cast to non-null type android.view.ViewGroup");
        View inflate = n0.inflate(i5, (ViewGroup) e2, false);
        this.S = inflate;
        if (inflate != null) {
            f0(inflate, this.v);
        }
        View view3 = this.S;
        if (view3 == null || (suitableSizeTextView = (SuitableSizeTextView) view3.findViewById(R$id.editor_group_photo_hint_tv)) == null) {
            suitableSizeTextView = null;
        } else {
            suitableSizeTextView.setVisibility(4);
            Resources resources2 = this.g;
            if (resources2 != null) {
                str = resources2.getString(com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_generic_ai_generation_hint_realme_graffiti);
            } else {
                str = null;
            }
            suitableSizeTextView.setText(Html.fromHtml(str, 0));
        }
        this.U = suitableSizeTextView;
        View view4 = this.S;
        if (view4 == null || (imageView = (ImageView) view4.findViewById(R$id.editor_group_photo_hint_iv)) == null) {
            imageView = null;
        } else {
            imageView.setVisibility(4);
        }
        this.T = imageView;
        M0(this.q);
        if (this.O == null) {
            Context context3 = ala.Y().getContext();
            if (context3 == null) {
                kg8.s("AIGraffitiSection", 3, null, wc.INSTANCE, 4);
            } else {
                AIGraffitiEffectView aIGraffitiEffectView = new AIGraffitiEffectView(context3, null);
                f0(aIGraffitiEffectView, this.r);
                kg8.e("AIGraffitiEffectView", "[init] init this view", null);
                aIGraffitiEffectView.A();
                aIGraffitiEffectView.setRepairProgressListener(new tl4());
                aIGraffitiEffectView.setDisplayRectGetter(new vc(this));
                mth E02 = E0();
                if (E02 != null) {
                    aIGraffitiEffectView.p(E02.b(), E02.a());
                }
                this.O = aIGraffitiEffectView;
                ViewGroup viewGroup = this.e;
                if (viewGroup != null) {
                    viewGroup.bringToFront();
                }
            }
        }
        ae.a(5, 0, 0, 0L);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        int i2;
        int i3;
        super.onDestroy();
        PaintView paintView = this.r;
        vpa vpa = this.j;
        if (paintView != null) {
            vpa.h("PreviewVM/PreviewAnimationState", this.b0);
            u0(paintView);
            paintView.removeListener(this.u);
            paintView.removeZoomListener();
            paintView.onDestroy();
        }
        AIGraffitiEffectView aIGraffitiEffectView = this.O;
        if (aIGraffitiEffectView != null) {
            aIGraffitiEffectView.postDelayed(new s1c(2, aIGraffitiEffectView, this), 200);
        }
        View view = this.E;
        if (view != null) {
            u0(view);
        }
        ala<EditingFragment, EditingVM> ala = this.c;
        ((RelativeLayout) ala.e().findViewById(R$id.title_bar_container)).setBackgroundColor(17170445);
        View findViewById = ala.e().findViewById(R$id.right_masking);
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
        Toolkit toolkit = this.t;
        if (toolkit != null) {
            int paddingLeft = toolkit.getPaddingLeft();
            Toolkit toolkit2 = this.t;
            int i4 = 0;
            if (toolkit2 != null) {
                i2 = toolkit2.getPaddingTop();
            } else {
                i2 = 0;
            }
            Toolkit toolkit3 = this.t;
            if (toolkit3 != null) {
                i3 = toolkit3.getPaddingRight();
            } else {
                i3 = 0;
            }
            Toolkit toolkit4 = this.t;
            if (toolkit4 != null) {
                i4 = toolkit4.getPaddingBottom();
            }
            toolkit.setPadding(paddingLeft, i2, i3, i4);
        }
        han.q(vpa, "AIGraffitiVM/UiState", this.D, this.d0);
        vpa.h("PreviewVM/PreviewRenderState", this.c0);
        SuitableSizeTextView suitableSizeTextView = this.U;
        if (suitableSizeTextView != null) {
            suitableSizeTextView.setVisibility(4);
        }
        ImageView imageView = this.T;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
        AIGraffitiStateView aIGraffitiStateView = this.G;
        if (aIGraffitiStateView != null) {
            aIGraffitiStateView.d();
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onPause() {
        super.onPause();
        PaintView paintView = this.r;
        if (paintView != null) {
            paintView.onPause();
        }
        gmd<Unit> gmd = this.D;
        if (gmd != null) {
            gmd.a(new be(AIGraffitiBeanId.REFRESH_DATA, false, null, null, false, null, false, null, 0, 65470));
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onResume() {
        super.onResume();
        PaintView paintView = this.r;
        if (paintView != null) {
            paintView.onResume();
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onStart() {
        super.onStart();
        PaintView paintView = this.r;
        if (paintView != null) {
            paintView.onStart();
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onStop() {
        super.onStop();
        PaintView paintView = this.r;
        if (paintView != null) {
            paintView.onStop();
        }
    }

    /* compiled from: AIGraffitiSection.kt */
    /* loaded from: classes10.dex */
    public static final class f implements NotificationAction.e {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ AIGraffitiSection f14734a;

        public f(AIGraffitiSection aIGraffitiSection) {
            this.f14734a = aIGraffitiSection;
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void a() {
            doj doj = AIGraffitiSection.e0;
            AIGraffitiSection aIGraffitiSection = this.f14734a;
            aIGraffitiSection.F0();
            aIGraffitiSection.C0();
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void d(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            doj doj = AIGraffitiSection.e0;
            han.e(this.f14734a.j, "AIGraffitiVM/Generate", new Object[0]);
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void b() {
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void c() {
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void onDismiss() {
        }
    }

    /* compiled from: AIGraffitiSection.kt */
    /* loaded from: classes10.dex */
    public static final class g implements NotificationAction.e {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ AIGraffitiSection f14735a;

        public g(AIGraffitiSection aIGraffitiSection) {
            this.f14735a = aIGraffitiSection;
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void d(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            doj doj = AIGraffitiSection.e0;
            AIGraffitiSection aIGraffitiSection = this.f14735a;
            aIGraffitiSection.getClass();
            han.e(aIGraffitiSection.j, "OperatingVM/Action", new qde(R$id.action_finish_strategy));
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void a() {
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void b() {
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void c() {
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void onDismiss() {
        }
    }
}
