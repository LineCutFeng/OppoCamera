package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.seekbar.COUISectionSeekBar;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.coui.appcompat.segmentbutton.COUISegmentButtonLayout;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.common.ui.SuitableSizeG2TextView;
import com.oplus.gallery.videoeditorpage.widget.ResolutionTitleLayout;
import com.oplus.gallery.videoeditorpage.widget.SectionSeekBarTextLayout;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SelectResolutionDialog.kt */
/* loaded from: classes11.dex */
public final class brj {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2486a;
    public final ResolutionTitleLayout b;
    public COUISegmentButtonLayout.OnSelectedSegmentChangeListener c;
    public COUISeekBar.OnSeekBarChangeListener d;
    public COUISeekBar.OnSeekBarChangeListener e;
    public AlertDialog f;
    public COUIAlertDialogBuilder g;
    public final Lazy h = LazyKt.lazy(new c(this));
    public final Lazy i = LazyKt.lazy(new k(this));
    public final Lazy j = LazyKt.lazy(new h(this));
    public final Lazy k = LazyKt.lazy(new i(this));
    public final Lazy l = LazyKt.lazy(new j(this));
    public final Lazy m = LazyKt.lazy(new b(this));
    public final Lazy n = LazyKt.lazy(new d(this));
    public final Lazy o = LazyKt.lazy(new e(this));
    public final Lazy p = LazyKt.lazy(new f(this));
    public final Lazy q = LazyKt.lazy(new g(this));
    public long r;

    /* compiled from: SelectResolutionDialog.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[init]";
        }
    }

    /* compiled from: SelectResolutionDialog.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<SuitableSizeG2TextView> {
        final /* synthetic */ brj this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(brj brj) {
            super(0);
            this.this$0 = brj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final SuitableSizeG2TextView invoke() {
            return (SuitableSizeG2TextView) this.this$0.a().findViewById(R$id.save_resolution_tips);
        }
    }

    /* compiled from: SelectResolutionDialog.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<View> {
        final /* synthetic */ brj this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(brj brj) {
            super(0);
            this.this$0 = brj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return LayoutInflater.from(this.this$0.f2486a).inflate(R$layout.videoeditor_save_resolution_type_layout, (ViewGroup) null);
        }
    }

    /* compiled from: SelectResolutionDialog.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function0<SuitableSizeG2TextView> {
        final /* synthetic */ brj this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(brj brj) {
            super(0);
            this.this$0 = brj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final SuitableSizeG2TextView invoke() {
            return (SuitableSizeG2TextView) this.this$0.a().findViewById(R$id.save_fps_description);
        }
    }

    /* compiled from: SelectResolutionDialog.kt */
    /* loaded from: classes11.dex */
    public static final class e extends Lambda implements Function0<COUISectionSeekBar> {
        final /* synthetic */ brj this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(brj brj) {
            super(0);
            this.this$0 = brj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final COUISectionSeekBar invoke() {
            return (COUISectionSeekBar) this.this$0.a().findViewById(R$id.save_fps_seek_bar);
        }
    }

    /* compiled from: SelectResolutionDialog.kt */
    /* loaded from: classes11.dex */
    public static final class f extends Lambda implements Function0<SectionSeekBarTextLayout> {
        final /* synthetic */ brj this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(brj brj) {
            super(0);
            this.this$0 = brj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final SectionSeekBarTextLayout invoke() {
            return (SectionSeekBarTextLayout) this.this$0.a().findViewById(R$id.save_fps_text_bar);
        }
    }

    /* compiled from: SelectResolutionDialog.kt */
    /* loaded from: classes11.dex */
    public static final class g extends Lambda implements Function0<Integer> {
        final /* synthetic */ brj this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(brj brj) {
            super(0);
            this.this$0 = brj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.f2486a.getResources().getDimensionPixelOffset(R$dimen.videoeditor_save_resolution_type_dialog_offsetY_standard));
        }
    }

    /* compiled from: SelectResolutionDialog.kt */
    /* loaded from: classes11.dex */
    public static final class h extends Lambda implements Function0<SuitableSizeG2TextView> {
        final /* synthetic */ brj this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(brj brj) {
            super(0);
            this.this$0 = brj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final SuitableSizeG2TextView invoke() {
            return (SuitableSizeG2TextView) this.this$0.a().findViewById(R$id.save_resolution_description);
        }
    }

    /* compiled from: SelectResolutionDialog.kt */
    /* loaded from: classes11.dex */
    public static final class i extends Lambda implements Function0<COUISectionSeekBar> {
        final /* synthetic */ brj this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(brj brj) {
            super(0);
            this.this$0 = brj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final COUISectionSeekBar invoke() {
            return (COUISectionSeekBar) this.this$0.a().findViewById(R$id.save_resolution_seek_bar);
        }
    }

    /* compiled from: SelectResolutionDialog.kt */
    /* loaded from: classes11.dex */
    public static final class j extends Lambda implements Function0<SectionSeekBarTextLayout> {
        final /* synthetic */ brj this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(brj brj) {
            super(0);
            this.this$0 = brj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final SectionSeekBarTextLayout invoke() {
            return (SectionSeekBarTextLayout) this.this$0.a().findViewById(R$id.save_resolution_text_bar);
        }
    }

    /* compiled from: SelectResolutionDialog.kt */
    /* loaded from: classes11.dex */
    public static final class k extends Lambda implements Function0<COUISegmentButtonLayout> {
        final /* synthetic */ brj this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(brj brj) {
            super(0);
            this.this$0 = brj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final COUISegmentButtonLayout invoke() {
            return (COUISegmentButtonLayout) this.this$0.a().findViewById(R$id.save_type_segment_button);
        }
    }

    /* compiled from: SelectResolutionDialog.kt */
    /* loaded from: classes11.dex */
    public static final class l extends Lambda implements Function0<String> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateDialogLayout] start";
        }
    }

    public brj(Context context, ResolutionTitleLayout resolutionTitleLayout) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(resolutionTitleLayout, "resolutionTitleLayout");
        this.f2486a = context;
        this.b = resolutionTitleLayout;
        kg8.c("SelectResolutionDialog", 3, a.INSTANCE);
        d().setSegmentButtons(new String[]{context.getResources().getString(R$string.videoeditor_text_video_album), context.getResources().getString(R$string.videoeditor_text_olive)});
        d().setSegmentButtonDrawDelegate(new frj(this));
        d().setOnSelectedSegmentChangeListener(new wnk(this, 3));
        c().setEnableAdaptiveVibrator(true);
        c().setOnSeekBarChangeListener(new erj(this));
        b().setEnableAdaptiveVibrator(true);
        b().setOnSeekBarChangeListener(new drj(this));
    }

    public final View a() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final COUISectionSeekBar b() {
        Object value = this.o.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (COUISectionSeekBar) value;
    }

    public final COUISectionSeekBar c() {
        Object value = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (COUISectionSeekBar) value;
    }

    public final COUISegmentButtonLayout d() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (COUISegmentButtonLayout) value;
    }

    public final void e(String str) {
        Intrinsics.checkNotNullParameter(str, "text");
        Object value = this.m.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((SuitableSizeG2TextView) value).setText(str);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0042, code lost:
        if (com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm.a.a(r5) == com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm.TABLET_LANDSCAPE) goto L_0x0046;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f() {
        /*
            r7 = this;
            com.oplus.aiunit.vision.brj$l r0 = com.oplus.aiunit.vision.brj.l.INSTANCE
            java.lang.String r1 = "SelectResolutionDialog"
            r2 = 3
            com.oplus.aiunit.vision.kg8.c(r1, r2, r0)
            androidx.appcompat.app.AlertDialog r0 = r7.f
            if (r0 == 0) goto L_0x009d
            android.view.Window r0 = r0.getWindow()
            if (r0 == 0) goto L_0x009d
            android.view.WindowManager$LayoutParams r1 = r0.getAttributes()
            android.content.Context r3 = r7.f2486a
            boolean r4 = r3 instanceof com.oplus.gallery.basebiz.uikit.activity.BaseActivity
            r5 = 0
            if (r4 == 0) goto L_0x0020
            com.oplus.gallery.basebiz.uikit.activity.BaseActivity r3 = (com.oplus.gallery.basebiz.uikit.activity.BaseActivity) r3
            goto L_0x0021
        L_0x0020:
            r3 = r5
        L_0x0021:
            if (r3 == 0) goto L_0x0027
            com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$b r5 = r3.k()
        L_0x0027:
            if (r5 != 0) goto L_0x002a
            goto L_0x0045
        L_0x002a:
            com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$c<java.lang.Integer> r3 = r5.e
            T r3 = r3.f14056a
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r4 = 1
            if (r3 == r4) goto L_0x0045
            com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm$a r3 = com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm.Companion
            r3.getClass()
            com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm r3 = com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm.a.a(r5)
            com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm r5 = com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm.TABLET_LANDSCAPE
            if (r3 != r5) goto L_0x0045
            goto L_0x0046
        L_0x0045:
            r4 = 0
        L_0x0046:
            r3 = 48
            if (r4 == 0) goto L_0x0066
            kotlin.Pair r4 = new kotlin.Pair
            r5 = -2
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            android.content.Context r6 = r0.getContext()
            boolean r6 = com.oplus.gallery.foundation.util.systemcore.ResourceUtils.e(r6)
            if (r6 == 0) goto L_0x005c
            goto L_0x005d
        L_0x005c:
            r2 = 5
        L_0x005d:
            r2 = r2 | r3
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r4.<init>(r5, r2)
            goto L_0x0074
        L_0x0066:
            kotlin.Pair r4 = new kotlin.Pair
            r2 = -1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r4.<init>(r2, r3)
        L_0x0074:
            java.lang.Object r2 = r4.component1()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Object r3 = r4.component2()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r1.width = r2
            r1.gravity = r3
            kotlin.Lazy r7 = r7.q
            java.lang.Object r7 = r7.getValue()
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            r1.y = r7
            r0.setAttributes(r1)
        L_0x009d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.brj.f():void");
    }
}
