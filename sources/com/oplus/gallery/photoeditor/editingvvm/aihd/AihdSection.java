package com.oplus.gallery.photoeditor.editingvvm.aihd;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import androidx.annotation.UiThread;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.cb0;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.eb0;
import com.oplus.aiunit.vision.fok;
import com.oplus.aiunit.vision.fw4;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.jm2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.lm2;
import com.oplus.aiunit.vision.mth;
import com.oplus.aiunit.vision.nd6;
import com.oplus.aiunit.vision.pa0;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.qa0;
import com.oplus.aiunit.vision.ra0;
import com.oplus.aiunit.vision.ta0;
import com.oplus.aiunit.vision.ua0;
import com.oplus.aiunit.vision.ub0;
import com.oplus.aiunit.vision.vpa;
import com.oplus.aiunit.vision.vx0;
import com.oplus.aiunit.vision.wa0;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.aihd.AihdSection;
import com.oplus.gallery.photoeditor.editingvvm.aihd.animation.AihdEffectView;
import com.oplus.gallery.photoeditor.editingvvm.aihd.ui.AihdGuideDialogBuilder;
import com.oplus.gallery.photoeditor.editingvvm.aihd.ui.AihdStateView;
import com.oplus.gallery.photoeditor.widget.EditorCompareButton;
import com.oplus.gallery.photoeditor.widget.layout.AIWatermarkView;
import com.support.appcompat.R$style;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.FilenameUtils;

/* compiled from: AihdSection.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aihd/AihdSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAihdSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AihdSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/aihd/AihdSection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,644:1\n1#2:645\n29#3:646\n81#4:647\n*S KotlinDebug\n*F\n+ 1 AihdSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/aihd/AihdSection\n*L\n552#1:646\n552#1:647\n*E\n"})
/* loaded from: classes10.dex */
public final class AihdSection extends BaseEditingSection {
    public static final doj B = new doj(AihdSection.class);
    public boolean q;
    public AihdEffectView s;
    public AihdStateView v;
    public View w;
    public AIWatermarkView x;
    public ImageButton y;
    public EditorCompareButton z;
    public final d r = new d(this);
    public final b t = new b(this);
    public final jm2 u = new jm2(this, 2);
    public final Lazy A = LazyKt.lazy(f.INSTANCE);

    /* compiled from: AihdSection.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14740a;

        static {
            int[] iArr = new int[AihdStatus.values().length];
            try {
                iArr[AihdStatus.STATUS_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AihdStatus.STATUS_DOING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AihdStatus.STATUS_FAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f14740a = iArr;
        }
    }

    /* compiled from: AihdSection.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<eb0, Unit> {
        final /* synthetic */ AihdSection this$0;

        /* compiled from: AihdSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ eb0 $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(eb0 eb0) {
                super(0);
                this.$it = eb0;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[aihdObserver] status:" + this.$it.b + FilenameUtils.EXTENSION_SEPARATOR;
            }
        }

        /* compiled from: AihdSection.kt */
        /* renamed from: com.oplus.gallery.photoeditor.editingvvm.aihd.AihdSection$b$b  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0916b extends Lambda implements Function0<Unit> {
            final /* synthetic */ Ref.LongRef $startTime;
            final /* synthetic */ AihdSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0916b(Ref.LongRef longRef, AihdSection aihdSection) {
                super(0);
                this.$startTime = longRef;
                this.this$0 = aihdSection;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.$startTime.element = System.currentTimeMillis();
                AihdSection aihdSection = this.this$0;
                ImageButton imageButton = aihdSection.y;
                if (imageButton != null) {
                    imageButton.setEnabled(false);
                }
                aihdSection.z0();
                AihdSection aihdSection2 = this.this$0;
                Bitmap bitmap = (Bitmap) han.b(aihdSection2.j, "AihdVM/EffectBitmap");
                Unit unit = null;
                if (bitmap != null) {
                    AihdEffectView aihdEffectView = aihdSection2.s;
                    if (aihdEffectView != null) {
                        aihdEffectView.setImageBitmap(bitmap);
                    }
                    AihdEffectView aihdEffectView2 = aihdSection2.s;
                    if (aihdEffectView2 != null) {
                        kg8.e("AihdEffectView", "[startRecognizeAnimation]", null);
                        aihdEffectView2.K();
                        aihdEffectView2.D();
                        unit = Unit.INSTANCE;
                    }
                }
                if (unit == null) {
                    kg8.H("AihdSection", 3, ua0.INSTANCE);
                }
                AIWatermarkView aIWatermarkView = this.this$0.x;
                if (aIWatermarkView != null) {
                    aIWatermarkView.setVisibility(4);
                }
                ImageButton imageButton2 = this.this$0.y;
                if (imageButton2 != null) {
                    imageButton2.setEnabled(false);
                }
                ImageButton imageButton3 = this.this$0.y;
                if (imageButton3 != null) {
                    imageButton3.bringToFront();
                }
            }
        }

        /* compiled from: AihdSection.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[aihdObserver] STATUS_FAIL.";
            }
        }

        /* compiled from: AihdSection.kt */
        /* loaded from: classes10.dex */
        public static final class d extends Lambda implements Function0<Unit> {
            final /* synthetic */ eb0 $it;
            final /* synthetic */ AihdSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(AihdSection aihdSection, eb0 eb0) {
                super(0);
                this.this$0 = aihdSection;
                this.$it = eb0;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                AihdSection aihdSection = this.this$0;
                Integer num = this.$it.c;
                doj doj = AihdSection.B;
                aihdSection.x0(num);
                AihdEffectView aihdEffectView = this.this$0.s;
                if (aihdEffectView != null) {
                    aihdEffectView.k();
                }
            }
        }

        /* compiled from: AihdSection.kt */
        /* loaded from: classes10.dex */
        public static final class e extends Lambda implements Function0<String> {
            public static final e INSTANCE = new e();

            public e() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[aihdObserver] STATUS_UPDATE_PROCESS.";
            }
        }

        /* compiled from: AihdSection.kt */
        /* loaded from: classes10.dex */
        public static final class f extends Lambda implements Function0<Unit> {
            final /* synthetic */ eb0 $it;
            final /* synthetic */ AihdSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public f(AihdSection aihdSection, eb0 eb0) {
                super(0);
                this.this$0 = aihdSection;
                this.$it = eb0;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                AihdStateView aihdStateView = this.this$0.v;
                if (aihdStateView != null) {
                    aihdStateView.m(this.$it.f);
                }
            }
        }

        /* compiled from: AihdSection.kt */
        /* loaded from: classes10.dex */
        public static final class g extends Lambda implements Function0<Unit> {
            final /* synthetic */ eb0 $it;
            final /* synthetic */ AihdSection this$0;

            /* compiled from: AihdSection.kt */
            /* loaded from: classes10.dex */
            public static final class a extends Lambda implements Function0<String> {
                public static final a INSTANCE = new a();

                public a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[aihdObserver] STATUS_SUCCESS.";
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public g(AihdSection aihdSection, eb0 eb0) {
                super(0);
                this.this$0 = aihdSection;
                this.$it = eb0;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                kg8.c("AihdSection", 3, a.INSTANCE);
                AihdStateView aihdStateView = this.this$0.v;
                if (aihdStateView != null) {
                    aihdStateView.m(100);
                }
                AihdEffectView aihdEffectView = this.this$0.s;
                if (aihdEffectView != null) {
                    aihdEffectView.F();
                }
                AIWatermarkView aIWatermarkView = this.this$0.x;
                if (aIWatermarkView != null) {
                    aIWatermarkView.setVisibility(0);
                }
                ImageButton imageButton = this.this$0.y;
                if (imageButton != null) {
                    imageButton.bringToFront();
                }
                ImageButton imageButton2 = this.this$0.y;
                if (imageButton2 != null) {
                    imageButton2.setEnabled(true);
                }
                cb0.a(3, 0, 0, 0L, this.$it.g);
            }
        }

        /* compiled from: AihdSection.kt */
        /* loaded from: classes10.dex */
        public static final class h extends Lambda implements Function0<Unit> {
            final /* synthetic */ AihdSection this$0;

            /* compiled from: AihdSection.kt */
            /* loaded from: classes10.dex */
            public static final class a extends Lambda implements Function0<String> {
                public static final a INSTANCE = new a();

                public a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[aihdObserver] STATUS_CANCEL.";
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public h(AihdSection aihdSection) {
                super(0);
                this.this$0 = aihdSection;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                kg8.c("AihdSection", 3, a.INSTANCE);
                AihdEffectView aihdEffectView = this.this$0.s;
                if (aihdEffectView != null) {
                    aihdEffectView.k();
                }
            }
        }

        /* compiled from: AihdSection.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class i {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f14741a;

            static {
                int[] iArr = new int[AihdStatus.values().length];
                try {
                    iArr[AihdStatus.STATUS_START.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AihdStatus.STATUS_FAIL.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AihdStatus.STATUS_UPDATE_PROCESS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[AihdStatus.STATUS_SUCCESS.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[AihdStatus.STATUS_CANCEL.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f14741a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(AihdSection aihdSection) {
            super(1);
            this.this$0 = aihdSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(eb0 eb0) {
            invoke(eb0);
            return Unit.INSTANCE;
        }

        public final void invoke(eb0 eb0) {
            Intrinsics.checkNotNullParameter(eb0, "it");
            Ref.LongRef longRef = new Ref.LongRef();
            int i2 = i.f14741a[eb0.b.ordinal()];
            if (i2 == 1) {
                kg8.c("AihdSection", 3, new a(eb0));
                fw4.d(new C0916b(longRef, this.this$0));
            } else if (i2 == 2) {
                kg8.c("AihdSection", 3, c.INSTANCE);
                fw4.d(new d(this.this$0, eb0));
                cb0.a(2, eb0.c, eb0.d, 0L, eb0.g);
            } else if (i2 == 3) {
                kg8.c("AihdSection", 3, e.INSTANCE);
                fw4.d(new f(this.this$0, eb0));
            } else if (i2 == 4) {
                fw4.d(new g(this.this$0, eb0));
            } else if (i2 == 5) {
                fw4.d(new h(this.this$0));
            }
        }
    }

    /* compiled from: AihdSection.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ AihdStatus $status;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(AihdStatus aihdStatus) {
            super(0);
            this.$status = aihdStatus;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[cancelClickListener] AihdStatus=" + this.$status;
        }
    }

    /* compiled from: AihdSection.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<Bitmap, Unit> {
        final /* synthetic */ AihdSection this$0;

        /* compiled from: AihdSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[effectObserver] update Animation bitmap.";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(AihdSection aihdSection) {
            super(1);
            this.this$0 = aihdSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
            invoke(bitmap);
            return Unit.INSTANCE;
        }

        public final void invoke(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "it");
            kg8.c("AihdSection", 3, a.INSTANCE);
            AihdEffectView aihdEffectView = this.this$0.s;
            if (aihdEffectView != null) {
                aihdEffectView.p(bitmap.getWidth(), bitmap.getHeight());
            }
            AihdEffectView aihdEffectView2 = this.this$0.s;
            if (aihdEffectView2 != null) {
                aihdEffectView2.setImageBitmap(bitmap);
            }
        }
    }

    /* compiled from: AihdSection.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<Unit> {
        final /* synthetic */ AihdSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(AihdSection aihdSection) {
            super(0);
            this.this$0 = aihdSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            AihdStateView aihdStateView = this.this$0.v;
            if (aihdStateView != null) {
                aihdStateView.d();
            }
        }
    }

    /* compiled from: AihdSection.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<Boolean> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_ai_face_hd", false, 6));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AihdSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
    }

    public final void A0(ra0 ra0) {
        Context requireContext = this.c.Y().requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        AihdGuideDialogBuilder aihdGuideDialogBuilder = new AihdGuideDialogBuilder(requireContext, R$style.Theme_COUI_Dark_Yellow, com.support.dialog.R$style.COUIAlertDialog_BottomWarning);
        aihdGuideDialogBuilder.setOnDismissListener(new DialogInterface.OnDismissListener(ra0) { // from class: com.oplus.aiunit.vision.oa0
            public final /* synthetic */ Function0 b;

            {
                this.b = r2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r4v8, types: [com.oplus.gallery.framework.app.GalleryApplication] */
            /* JADX WARN: Type inference failed for: r4v13 */
            /* JADX WARNING: Removed duplicated region for block: B:26:0x004d  */
            /* JADX WARNING: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
            @Override // android.content.DialogInterface.OnDismissListener
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void onDismiss(android.content.DialogInterface r4) {
                /*
                    r3 = this;
                    com.oplus.aiunit.vision.doj r4 = com.oplus.gallery.photoeditor.editingvvm.aihd.AihdSection.B
                    com.oplus.gallery.photoeditor.editingvvm.aihd.AihdSection r4 = com.oplus.gallery.photoeditor.editingvvm.aihd.AihdSection.this
                    java.lang.String r0 = "this$0"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                    com.oplus.aiunit.vision.ala<com.oplus.gallery.photoeditor.EditingFragment, com.oplus.gallery.photoeditor.editingvvm.EditingVM> r4 = r4.c
                    com.oplus.gallery.photoeditor.EditingFragment r4 = r4.Y()
                    android.content.Context r4 = r4.getContext()
                    r0 = 0
                    if (r4 == 0) goto L_0x004a
                    android.content.Context r4 = r4.getApplicationContext()
                    boolean r1 = r4 instanceof com.oplus.gallery.framework.app.GalleryApplication
                    if (r1 == 0) goto L_0x0021
                    com.oplus.gallery.framework.app.GalleryApplication r4 = (com.oplus.gallery.framework.app.GalleryApplication) r4
                    goto L_0x0022
                L_0x0021:
                    r4 = r0
                L_0x0022:
                    if (r4 == 0) goto L_0x002b
                    java.lang.Class<com.oplus.aiunit.vision.yla> r1 = com.oplus.aiunit.vision.yla.class
                    java.lang.AutoCloseable r4 = r4.a(r1)
                    goto L_0x002c
                L_0x002b:
                    r4 = r0
                L_0x002c:
                    com.oplus.aiunit.vision.yla r4 = (com.oplus.aiunit.vision.yla) r4
                    if (r4 == 0) goto L_0x004a
                    r4.b2()     // Catch: all -> 0x0043
                    kotlin.jvm.functions.Function0 r3 = r3.b
                    if (r3 == 0) goto L_0x003e
                    java.lang.Object r3 = r3.invoke()     // Catch: all -> 0x0043
                    kotlin.Unit r3 = (kotlin.Unit) r3     // Catch: all -> 0x0043
                    goto L_0x003f
                L_0x003e:
                    r3 = r0
                L_0x003f:
                    kotlin.jdk7.AutoCloseableKt.closeFinally(r4, r0)
                    goto L_0x004b
                L_0x0043:
                    r3 = move-exception
                    throw r3     // Catch: all -> 0x0045
                L_0x0045:
                    r0 = move-exception
                    kotlin.jdk7.AutoCloseableKt.closeFinally(r4, r3)
                    throw r0
                L_0x004a:
                    r3 = r0
                L_0x004b:
                    if (r3 != 0) goto L_0x0056
                    com.oplus.aiunit.vision.va0 r3 = com.oplus.aiunit.vision.va0.INSTANCE
                    r4 = 4
                    java.lang.String r1 = "EnhanceBusiness"
                    r2 = 3
                    com.oplus.aiunit.vision.kg8.s(r1, r2, r0, r3, r4)
                L_0x0056:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.oa0.onDismiss(android.content.DialogInterface):void");
            }
        });
        aihdGuideDialogBuilder.show();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0012, code lost:
        if (r0 != false) goto L_0x0014;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void B0(int r5) {
        /*
            r4 = this;
            com.oplus.gallery.photoeditor.editingvvm.aihd.ui.AihdStateView r0 = r4.v
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0014
            if (r0 == 0) goto L_0x0011
            int r0 = r0.getVisibility()
            r3 = 4
            if (r0 != r3) goto L_0x0011
            r0 = r1
            goto L_0x0012
        L_0x0011:
            r0 = r2
        L_0x0012:
            if (r0 == 0) goto L_0x0017
        L_0x0014:
            r4.z0()
        L_0x0017:
            com.oplus.gallery.photoeditor.editingvvm.aihd.ui.AihdStateView r4 = r4.v
            if (r4 == 0) goto L_0x005a
            r4.g()
            r4.j()
            com.coui.appcompat.button.COUILoadingButton r0 = r4.getTvTitle()
            if (r5 == r1) goto L_0x0034
            r1 = 2
            if (r5 == r1) goto L_0x002f
            java.lang.String r5 = r4.getCommonError()
            goto L_0x0038
        L_0x002f:
            java.lang.String r5 = r4.getNoNetWork()
            goto L_0x0038
        L_0x0034:
            java.lang.String r5 = r4.getTimeout()
        L_0x0038:
            r0.setText(r5)
            android.widget.TextView r5 = r4.getTvActionNext()
            android.content.res.Resources r0 = r4.getResources()
            int r1 = com.oplus.gallery.photoeditor.R$string.picture3d_photo_editor_aihd_retur
            java.lang.String r0 = r0.getString(r1)
            r5.setText(r0)
            android.widget.TextView r5 = r4.getTvActionNext()
            r5.setVisibility(r2)
            com.coui.appcompat.button.COUILoadingButton r4 = r4.getTvTitle()
            r4.setVisibility(r2)
        L_0x005a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.aihd.AihdSection.B0(int):void");
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        return R$layout.picture3d_editor_aihd_toolbar;
    }

    public final void C0(boolean z) {
        RelativeLayout.LayoutParams layoutParams;
        EditorCompareButton editorCompareButton = this.z;
        if (editorCompareButton != null) {
            ViewGroup.LayoutParams layoutParams2 = editorCompareButton.getLayoutParams();
            if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
            } else {
                layoutParams = null;
            }
            if (layoutParams != null && z) {
                layoutParams.removeRule(8);
                layoutParams.removeRule(3);
                layoutParams.addRule(2, R$id.editor_ai_watermark_root_view);
                layoutParams.topMargin = 0;
                ala<EditingFragment, EditingVM> ala = this.c;
                layoutParams.setMarginEnd(ala.e().getResources().getDimensionPixelSize(R$dimen.picture3d_ai_repair_compare_button_margin_end_portrait));
                layoutParams.bottomMargin = ala.e().getResources().getDimensionPixelSize(R$dimen.picture3d_editor_toolbar_container_margin_end);
                editorCompareButton.setLayoutParams(layoutParams);
            }
        }
    }

    public final void D0(boolean z) {
        int i;
        int i2;
        View view = this.w;
        if (view == null) {
            kg8.e("AihdSection", "[updateInteractiveViewPosition] mInteractiveView is null", null);
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.addRule(21);
        int i3 = 0;
        Resources resources = this.g;
        if (z) {
            if (resources != null) {
                i2 = resources.getDimensionPixelSize(R$dimen.picture3d_group_photo_interactive_tips_margin_right);
            } else {
                i2 = 0;
            }
            layoutParams2.rightMargin = i2;
            if (resources != null) {
                i3 = resources.getDimensionPixelSize(R$dimen.picture3d_group_photo_interactive_tips_margin_top_landscape);
            }
            layoutParams2.topMargin = i3;
        } else {
            if (resources != null) {
                i = resources.getDimensionPixelSize(R$dimen.picture3d_group_photo_interactive_tips_margin_end);
            } else {
                i = 0;
            }
            layoutParams2.setMarginEnd(i);
            if (resources != null) {
                i3 = resources.getDimensionPixelSize(R$dimen.picture3d_group_photo_interactive_tips_margin_top);
            }
            layoutParams2.topMargin = i3;
        }
        view.setLayoutParams(layoutParams2);
    }

    public final void E0() {
        RelativeLayout.LayoutParams layoutParams;
        boolean z;
        AIWatermarkView aIWatermarkView = this.x;
        if (aIWatermarkView != null) {
            ViewGroup.LayoutParams layoutParams2 = aIWatermarkView.getLayoutParams();
            if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
            } else {
                layoutParams = null;
            }
            if (layoutParams == null) {
                kg8.o("AIRepairSection", "[updateWatermarkViewPosition] error, can't find layoutParams", null);
                return;
            }
            int i = R$id.title_bar_container;
            layoutParams.addRule(2, i);
            layoutParams.addRule(14);
            ala<EditingFragment, EditingVM> ala = this.c;
            AppUiResponder.b k = ala.Y().k();
            boolean t = kw6.t(k);
            if (k.g.f14056a == AppUiResponder.ScreenMode.LARGE) {
                z = true;
            } else {
                z = false;
            }
            BaseActivity baseActivity = this.f;
            if (t || z) {
                layoutParams.height = baseActivity.getResources().getDimensionPixelSize(R$dimen.picture3d_editor_group_photo_hint_height_landscape);
                layoutParams.bottomMargin = 0;
            } else {
                layoutParams.height = baseActivity.getResources().getDimensionPixelSize(R$dimen.picture3d_editor_group_photo_hint_height);
                layoutParams.bottomMargin = -((RelativeLayout) ala.e().findViewById(i)).getPaddingTop();
            }
            aIWatermarkView.setLayoutParams(layoutParams);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i, pd6 pd6) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i, pd6);
        boolean t = kw6.t(pd6.f8441a);
        if (t != this.q) {
            this.q = t;
            s0(new Runnable(t) { // from class: com.oplus.aiunit.vision.na0
                public final /* synthetic */ boolean b;

                {
                    this.b = r2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    doj doj = AihdSection.B;
                    AihdSection aihdSection = AihdSection.this;
                    Intrinsics.checkNotNullParameter(aihdSection, "this$0");
                    aihdSection.D0(this.b);
                    aihdSection.E0();
                    aihdSection.C0(aihdSection.q);
                }
            });
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int j0() {
        return R$dimen.picture3d_aihd_container_bar_height;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int k0() {
        return R$id.toolbar_container;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int l0() {
        return R$dimen.picture3d_editor_aihd_toolbar_width_landscape;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        super.onCreate();
        ala<EditingFragment, EditingVM> ala = this.c;
        this.q = kw6.t(ala.Y().k());
        ViewGroup viewGroup = (RelativeLayout) ala.e().findViewById(R$id.photo_editor_ui_framework);
        View view = this.w;
        if (view != null) {
            viewGroup.removeView(view);
        }
        this.w = n0().inflate(R$layout.picture3d_editor_aihd_interactive_view, viewGroup, false);
        Resources resources = this.g;
        if (resources != null) {
            int i = R$dimen.picture3d_group_photo_interactive_icon_dimen;
            ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(resources.getDimensionPixelSize(i), resources.getDimensionPixelSize(i));
            View view2 = this.w;
            if (view2 != null) {
                view2.setLayoutParams(layoutParams);
                f0(view2, null);
                ImageButton imageButton = (ImageButton) view2.findViewById(R$id.tips_btn);
                if (imageButton != null) {
                    Intrinsics.checkNotNull(imageButton);
                    imageButton.setOnClickListener(new lm2(this, 4));
                } else {
                    imageButton = null;
                }
                this.y = imageButton;
            }
        }
        nd6.d(this.w, true, AIProtocol.PROTOCOL_VERSION_AIGC_EXP, EventType.SCENE_MODE_LEARNING, vx0.c, null);
        ImageButton imageButton2 = this.y;
        if (imageButton2 != null) {
            imageButton2.setEnabled(false);
        }
        D0(this.q);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        Context context = ala.e().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        AIWatermarkView aIWatermarkView = new AIWatermarkView(context, null);
        f0(aIWatermarkView, null);
        aIWatermarkView.setVisibility(8);
        aIWatermarkView.setLayoutParams(layoutParams2);
        this.x = aIWatermarkView;
        E0();
        this.z = (EditorCompareButton) ala.e().findViewById(R$id.compare_button);
        C0(this.q);
        vpa vpa = this.j;
        han.l(vpa, "AihdVM/UiBean", this.t);
        han.l(vpa, "AihdVM/EffectBitmap", this.r);
        if (this.s == null) {
            Context context2 = ala.Y().getContext();
            if (context2 == null) {
                kg8.o("AIRepairSection", "[ensureEffectView] can't create effect's view because context from fragment is null", null);
            } else {
                AihdEffectView aihdEffectView = new AihdEffectView(context2, null);
                f0(aihdEffectView, null);
                kg8.e("AihdEffectView", "[init] init this view", null);
                aihdEffectView.A();
                aihdEffectView.setRepairProgressListener(new fok(aihdEffectView));
                aihdEffectView.setDisplayRectGetter(new pa0(this));
                mth mth = (mth) han.b(vpa, "PreviewVM/PreviewAnimationProperties");
                if (mth != null) {
                    RectF rectF = mth.h;
                    aihdEffectView.p((int) rectF.width(), (int) rectF.height());
                }
                this.s = aihdEffectView;
                ViewGroup viewGroup2 = this.e;
                if (viewGroup2 != null) {
                    viewGroup2.bringToFront();
                }
            }
        }
        han.e(vpa, "AihdVM/VmBean", new ub0(AihdVmAction.RESET));
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        vpa vpa = this.j;
        vpa.h("AihdVM/UiBean", this.t);
        vpa.h("AihdVM/EffectBitmap", this.r);
        AihdEffectView aihdEffectView = this.s;
        if (aihdEffectView != null) {
            aihdEffectView.setRepairProgressListener(null);
            aihdEffectView.e();
            aihdEffectView.setDisplayRectGetter(null);
            u0(aihdEffectView);
        }
        AIWatermarkView aIWatermarkView = this.x;
        if (aIWatermarkView != null) {
            aIWatermarkView.setVisibility(4);
        }
        AihdStateView aihdStateView = this.v;
        if (aihdStateView != null) {
            aihdStateView.d();
        }
        View view = this.w;
        if (view != null) {
            view.setVisibility(4);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onStart() {
        boolean z;
        super.onStart();
        AihdStatus aihdStatus = (AihdStatus) han.b(this.j, "AihdVM/Status");
        kg8.c("AihdSection", 3, new ta0(aihdStatus));
        if (aihdStatus == AihdStatus.STATUS_IDLE) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ra0 ra0 = new ra0(this);
            if (bq4.d("first_using_aihd_introduce", true, false)) {
                A0(ra0);
            } else {
                ra0.invoke();
            }
        }
    }

    @UiThread
    public final void x0(Integer num) {
        boolean z;
        ImageButton imageButton = this.y;
        boolean z2 = true;
        if (imageButton != null) {
            imageButton.setEnabled(true);
            imageButton.setVisibility(0);
            imageButton.bringToFront();
        }
        if (num != null && num.intValue() == 0) {
            y0();
            return;
        }
        if ((num != null && num.intValue() == 1) || (num != null && num.intValue() == 3)) {
            z = true;
        } else {
            z = false;
        }
        if (!z && (num == null || num.intValue() != 4)) {
            z2 = false;
        }
        if (z2) {
            B0(0);
        } else if (num != null && num.intValue() == 5) {
            B0(2);
        } else if (num != null && num.intValue() == 2) {
            kim.c(R$string.picture3d_photo_editor_aihd_optimize_failed);
            y0();
        } else if (num != null && num.intValue() == 7) {
            kim.c(R$string.picture_editor_aihd_optimization_busy);
            y0();
        } else if (num != null && num.intValue() == 6) {
            kim.c(R$string.picture_editor_aihd_optimization_timeout);
            y0();
        } else if (num != null && num.intValue() == 8) {
            kim.c(R$string.picture3d_photo_editor_repair_toast_no_face);
            y0();
        } else {
            B0(0);
        }
    }

    public final void y0() {
        fw4.d(new e(this));
    }

    public final void z0() {
        Resources resources = this.g;
        if (resources != null) {
            if (this.v == null) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(resources.getDimensionPixelSize(R$dimen.picture3d_progress_capsule_width), -2);
                layoutParams.addRule(14);
                layoutParams.addRule(2, R$id.title_bar_container);
                layoutParams.bottomMargin = resources.getDimensionPixelSize(R$dimen.picture3d_aihd_capsule_state_layout_margin_bottom);
                Context context = this.h;
                if (context != null) {
                    this.v = new AihdStateView(context, null);
                }
                AihdStateView aihdStateView = this.v;
                if (aihdStateView != null) {
                    aihdStateView.setVisibility(4);
                    aihdStateView.setLayoutParams(layoutParams);
                    f0(aihdStateView, null);
                    aihdStateView.setActionNextClickListener(this.u);
                    aihdStateView.setOnProgressFinishListener(new qa0(this));
                }
            }
            AihdStateView aihdStateView2 = this.v;
            if (aihdStateView2 != null) {
                aihdStateView2.bringToFront();
            }
        }
        AihdStateView aihdStateView3 = this.v;
        if (aihdStateView3 != null) {
            aihdStateView3.g();
            boolean booleanValue = ((Boolean) this.A.getValue()).booleanValue();
            kg8.c("AihdStateView", 3, wa0.INSTANCE);
            aihdStateView3.getTvActionNext().setVisibility(0);
            aihdStateView3.getTvActionNext().setText(R$string.picture3d_photo_editor_aihd_dialog_cancel);
            aihdStateView3.getTvTitle().getLayoutParams().width = 0;
            aihdStateView3.n(true);
            aihdStateView3.getTvTitle().resetButtonState();
            aihdStateView3.getTvTitle().setVisibility(0);
            if (booleanValue) {
                aihdStateView3.i(0, 3000);
            } else {
                aihdStateView3.i(0, 7000);
            }
        }
    }
}
