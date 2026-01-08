package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.hk6;
import com.oplus.aiunit.vision.vn6;
import com.oplus.aiunit.vision.vrf;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.pictureeditorpage.app.groupphoto.view.GroupPhotoStateView;
import com.oplus.gallery.standard_lib.ui.SuitableSizeTextView;
import com.oplus.vfxsdk.magicediteffect.VFXTextureView;
import com.support.dialog.R$style;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Stack;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditorGroupPhotoState.kt */
@SourceDebugExtension({"SMAP\nEditorGroupPhotoState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorGroupPhotoState.kt\ncom/oplus/gallery/pictureeditorpage/app/groupphoto/EditorGroupPhotoState\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,874:1\n29#2:875\n81#3:876\n1#4:877\n*S KotlinDebug\n*F\n+ 1 EditorGroupPhotoState.kt\ncom/oplus/gallery/pictureeditorpage/app/groupphoto/EditorGroupPhotoState\n*L\n615#1:875\n615#1:876\n*E\n"})
/* loaded from: classes10.dex */
public final class ni6 extends ym6 {
    public boolean B;
    public long D;
    public long E;
    public int F;
    public int G;
    public Float H;
    public String P;
    public c u;
    public final boolean z;
    public final boolean v = true;
    public boolean w = true;
    public final Stack<Runnable> x = new Stack<>();
    public final Stack<Runnable> y = new Stack<>();
    public boolean A = true;
    public int C = 2;
    public final g31 O = new g31(this, 8);

    /* compiled from: EditorGroupPhotoState.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.groupphoto.EditorGroupPhotoState$checkPhotoOptimizedStateAndInvoke$1", f = "EditorGroupPhotoState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<nc9, Boolean, Unit> $stateCallback;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ ni6 this$0;

        /* compiled from: EditorGroupPhotoState.kt */
        /* renamed from: com.oplus.aiunit.vision.ni6$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0354a extends Lambda implements Function0<String> {
            public static final C0354a INSTANCE = new C0354a();

            public C0354a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "<checkPhotoOptimizedStateAndInvoke> deviceInfo is null! no need show AI Best Face!";
            }
        }

        /* compiled from: EditorGroupPhotoState.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ ni6 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(ni6 ni6) {
                super(0);
                this.this$0 = ni6;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "<checkPhotoOptimizedState> isImageSupportExpression=" + this.this$0.A;
            }
        }

        /* compiled from: EditorGroupPhotoState.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[checkPhotoOptimizedStateAndInvoke] groupPhotoSheet is null. callbacks will not be called.";
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function2<? super com.oplus.aiunit.vision.nc9, ? super java.lang.Boolean, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ni6 ni6, Function2<? super nc9, ? super Boolean, Unit> function2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = ni6;
            this.$stateCallback = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.this$0, this.$stateCallback, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0037, code lost:
            if (r8 != null) goto L_0x0044;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r7.label
                if (r0 != 0) goto L_0x009c
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Object r8 = r7.L$0
                kotlinx.coroutines.CoroutineScope r8 = (kotlinx.coroutines.CoroutineScope) r8
                com.oplus.aiunit.vision.ni6 r8 = r7.this$0
                com.oplus.aiunit.vision.re9 r8 = r8.X()
                java.lang.String r0 = "GroupPhotoSheet"
                r1 = 3
                r2 = 0
                java.lang.String r3 = "EditorGroupPhotoState"
                r4 = 0
                if (r8 == 0) goto L_0x0039
                com.oplus.aiunit.vision.zd6 r5 = r8.e
                com.oplus.aiunit.vision.r86 r5 = r5.b
                android.net.Uri r5 = r5.t
                if (r5 != 0) goto L_0x002b
                java.lang.String r8 = "<getDeviceInfo> mAdapter.dataSourceUri is null, return state_non (-1)."
                com.oplus.aiunit.vision.kg8.l(r0, r1, r8, r2)
                goto L_0x0036
            L_0x002b:
                com.oplus.aiunit.vision.lba r8 = r8.i0()
                if (r8 == 0) goto L_0x0036
                com.oplus.aiunit.vision.fb9 r8 = r8.Q7(r5)
                goto L_0x0037
            L_0x0036:
                r8 = r2
            L_0x0037:
                if (r8 != 0) goto L_0x0044
            L_0x0039:
                com.oplus.aiunit.vision.ni6 r8 = r7.this$0
                r8.A = r4
                com.oplus.aiunit.vision.ni6$a$a r8 = com.oplus.aiunit.vision.ni6.a.C0354a.INSTANCE
                com.oplus.aiunit.vision.kg8.H(r3, r1, r8)
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
            L_0x0044:
                com.oplus.aiunit.vision.ni6 r8 = r7.this$0
                com.oplus.aiunit.vision.re9 r8 = r8.X()
                if (r8 == 0) goto L_0x0087
                com.oplus.aiunit.vision.zd6 r5 = r8.e
                com.oplus.aiunit.vision.r86 r5 = r5.b
                android.net.Uri r5 = r5.t
                r6 = -1
                if (r5 != 0) goto L_0x0060
                java.lang.String r8 = "<getGroupPhotoOptimizedState> mAdapter.dataSourceUri is null, return state_non (-1)."
                com.oplus.aiunit.vision.kg8.l(r0, r1, r8, r2)
                com.oplus.aiunit.vision.nc9 r8 = new com.oplus.aiunit.vision.nc9
                r8.<init>(r6, r6)
                goto L_0x0071
            L_0x0060:
                com.oplus.aiunit.vision.lba r8 = r8.i0()
                if (r8 == 0) goto L_0x006c
                com.oplus.aiunit.vision.nc9 r8 = r8.f3(r5)
                if (r8 != 0) goto L_0x0071
            L_0x006c:
                com.oplus.aiunit.vision.nc9 r8 = new com.oplus.aiunit.vision.nc9
                r8.<init>(r6, r6)
            L_0x0071:
                com.oplus.aiunit.vision.ni6$a$b r0 = new com.oplus.aiunit.vision.ni6$a$b
                com.oplus.aiunit.vision.ni6 r2 = r7.this$0
                r0.<init>(r2)
                com.oplus.aiunit.vision.kg8.c(r3, r1, r0)
                kotlin.jvm.functions.Function2<com.oplus.aiunit.vision.nc9, java.lang.Boolean, kotlin.Unit> r7 = r7.$stateCallback
                java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
                r7.invoke(r8, r0)
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            L_0x0087:
                com.oplus.aiunit.vision.ni6 r7 = r7.this$0
                com.oplus.aiunit.vision.ni6$a$c r8 = com.oplus.aiunit.vision.ni6.a.c.INSTANCE
                com.oplus.aiunit.vision.kg8.H(r3, r1, r8)
                r7.getClass()
                com.oplus.aiunit.vision.oi6 r8 = new com.oplus.aiunit.vision.oi6
                r8.<init>(r7)
                com.oplus.aiunit.vision.fw4.d(r8)
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            L_0x009c:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ni6.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: EditorGroupPhotoState.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<clickDone> force close!";
        }
    }

    /* compiled from: EditorGroupPhotoState.kt */
    /* loaded from: classes10.dex */
    public static final class c implements vn6.c {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ni6 f7609a;

        /* compiled from: EditorGroupPhotoState.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "<onPhotoLoadFailed> need exit loading state!";
            }
        }

        /* compiled from: EditorGroupPhotoState.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "<onTextureCacheSaveFailed> need exit loading state!";
            }
        }

        public c(ni6 ni6) {
            this.f7609a = ni6;
        }

        @Override // com.oplus.aiunit.vision.vn6.c
        public final void a() {
            kg8.H("EditorGroupPhotoState", 3, b.INSTANCE);
            ni6 ni6 = this.f7609a;
            ni6.getClass();
            fw4.d(new oi6(ni6));
        }

        @Override // com.oplus.aiunit.vision.vn6.c
        public final void b() {
            kg8.H("EditorGroupPhotoState", 3, a.INSTANCE);
            ni6 ni6 = this.f7609a;
            ni6.getClass();
            fw4.d(new oi6(ni6));
        }
    }

    /* compiled from: EditorGroupPhotoState.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<launchExpressionOptimize> current network is invalidated!";
        }
    }

    /* compiled from: EditorGroupPhotoState.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function1<Boolean, Unit> $canOperateOptimization;
        final /* synthetic */ re9 $it;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(re9 re9, Function1<? super Boolean, Unit> function1) {
            super(0);
            this.$it = re9;
            this.$canOperateOptimization = function1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.$it.q0(this.$canOperateOptimization);
        }
    }

    /* compiled from: EditorGroupPhotoState.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function1<Boolean, Unit> $canOperateOptimization;
        final /* synthetic */ re9 $it;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(re9 re9, Function1<? super Boolean, Unit> function1) {
            super(0);
            this.$it = re9;
            this.$canOperateOptimization = function1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.$it.q0(this.$canOperateOptimization);
        }
    }

    /* compiled from: EditorGroupPhotoState.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onDisplayRectUpdated] failed to get rectTopBottom, previewArea will disappear!!! ";
        }
    }

    /* compiled from: EditorGroupPhotoState.kt */
    /* loaded from: classes10.dex */
    public static final class h implements zd6.b {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ni6 f7610a;

        /* compiled from: EditorGroupPhotoState.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $isSucceed;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(0);
                this.$isSucceed = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "<clickDone> onSaved isSucceed: " + this.$isSucceed;
            }
        }

        public h(ni6 ni6) {
            this.f7610a = ni6;
        }

        @Override // com.oplus.aiunit.vision.zd6.b
        public final void a(int i) {
            ViewGroup viewGroup;
            mq.b("<clickDone> onSaveFileTip reason: ", i, "EditorGroupPhotoState", 3);
            ni6 ni6 = this.f7610a;
            ni6.d0(true, true);
            ni6.j.a(500);
            ni6.b.E.p = false;
            ni6.P(true);
            ni6.O(true);
            if (i != 0 && (viewGroup = ni6.f) != null) {
                viewGroup.post(new xi6(ni6, i));
            }
        }

        @Override // com.oplus.aiunit.vision.zd6.b
        public final void b(Uri uri, fue fue, fue fue2, Bitmap bitmap) {
            ViewGroup viewGroup;
            kg8.b("EditorGroupPhotoState", 3, "<clickDone> onSaveFileComplete..");
            ni6 ni6 = this.f7610a;
            ni6.j.a(500);
            ni6.j.f9614a = new z3b(ni6);
            r86 r86 = ni6.b;
            if (r86 != null && uri != null && (viewGroup = ni6.f) != null) {
                viewGroup.post(new wi6(r86, uri, fue, fue2, bitmap, ni6));
            }
        }

        @Override // com.oplus.aiunit.vision.zd6.b
        public final void c(boolean z) {
            kg8.c("EditorGroupPhotoState", 3, new a(z));
        }

        @Override // com.oplus.aiunit.vision.zd6.b
        public final void onPrepared() {
            RectF rectF;
            kg8.b("EditorGroupPhotoState", 3, "<clickDone> onPrepared..");
            ni6 ni6 = this.f7610a;
            ni6.b.E.p = true;
            ni6.P(false);
            ni6.O(false);
            cy8 cy8 = ni6.c.A;
            if (cy8 != null) {
                rectF = cy8.t();
            } else {
                rectF = null;
            }
            jkd jkd = new jkd(ni6.e, rectF, 0);
            ni6.j = jkd;
            jkd.e(0);
        }
    }

    /* compiled from: EditorGroupPhotoState.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[stop] editor activity stop.. cancel all optimization task if needed.";
        }
    }

    /* compiled from: EditorGroupPhotoState.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ HashMap<String, String> $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(HashMap<String, String> hashMap) {
            super(0);
            this.$this_apply = hashMap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[trackGroupPhotoSaveOrCancelAction] trackData=" + this.$this_apply;
        }
    }

    /* compiled from: EditorGroupPhotoState.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<trackGroupPhotoV2> current device not support expression opt, no need track!";
        }
    }

    public ni6(q8h q8h, RelativeLayout relativeLayout, PhotoEditorView photoEditorView) {
        super("GroupPhoto", q8h, relativeLayout, photoEditorView);
        this.z = true;
        long currentTimeMillis = System.currentTimeMillis();
        this.z = bq4.d("feature_is_support_expression_opt", false, false);
        kg8.c("EditorGroupPhotoState", 5, new ki6(this, currentTimeMillis));
    }

    @Override // com.oplus.aiunit.vision.ym6, com.oplus.aiunit.vision.zd6
    public final boolean B() {
        bj6 Y = Y();
        if (Y == null || !Y.R) {
            n(null);
            return true;
        }
        Y.G0();
        return true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void C() {
        if (!this.v) {
            kg8.b("EditorGroupPhotoState", 5, "<onCompareTouchDown> current state is not modify!");
            return;
        }
        super.C();
        e0(3);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final RectF D(RectF rectF) {
        Pair pair;
        RectF rectF2 = new RectF(rectF);
        vrf.b bVar = vrf.l;
        Context context = this.e;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        bVar.getClass();
        if (vrf.b.c(context)) {
            rectF2.bottom -= (float) context.getResources().getDimensionPixelOffset(R$dimen.picture3d_group_photo_display_rect_margin_bottom_landscape);
        } else {
            bj6 Y = Y();
            int i2 = 0;
            if (Y != null) {
                int top = Y.l.getTop();
                View view = Y.D;
                if (view != null) {
                    i2 = view.getBottom();
                } else {
                    kg8.H("EditorGroupPhotoUIController", 3, oj6.INSTANCE);
                }
                pair = new Pair(Integer.valueOf(i2), Integer.valueOf(top));
            } else {
                kg8.H("EditorGroupPhotoState", 3, g.INSTANCE);
                pair = new Pair(0, 0);
            }
            rectF2.top = ((float) ((Number) pair.getFirst()).intValue()) + ((float) context.getResources().getDimensionPixelSize(R$dimen.picture3d_group_photo_display_rect_margin_top));
            rectF2.bottom = ((float) ((Number) pair.getSecond()).intValue()) - ((float) context.getResources().getDimensionPixelSize(R$dimen.picture3d_group_photo_display_rect_margin_bottom));
        }
        return rectF2;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean I(MotionEvent motionEvent) {
        if (this.w) {
            return super.I(motionEvent);
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001d, code lost:
        if (r0.R == true) goto L_0x0021;
     */
    @Override // com.oplus.aiunit.vision.zd6
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void R() {
        /*
            r3 = this;
            com.oplus.aiunit.vision.ni6$i r0 = com.oplus.aiunit.vision.ni6.i.INSTANCE
            java.lang.String r1 = "EditorGroupPhotoState"
            r2 = 3
            com.oplus.aiunit.vision.kg8.c(r1, r2, r0)
            super.R()
            com.oplus.aiunit.vision.jkd r0 = r3.j
            if (r0 == 0) goto L_0x0014
            r1 = 0
            r0.a(r1)
        L_0x0014:
            com.oplus.aiunit.vision.bj6 r0 = r3.Y()
            if (r0 == 0) goto L_0x0020
            boolean r0 = r0.R
            r1 = 1
            if (r0 != r1) goto L_0x0020
            goto L_0x0021
        L_0x0020:
            r1 = 0
        L_0x0021:
            if (r1 == 0) goto L_0x002c
            com.oplus.aiunit.vision.bj6 r3 = r3.Y()
            if (r3 == 0) goto L_0x002c
            r3.G0()
        L_0x002c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ni6.R():void");
    }

    @Override // com.oplus.aiunit.vision.ym6
    public final zm6 T() {
        q8h q8h = this.d;
        Intrinsics.checkNotNullExpressionValue(q8h, "mPictureContext");
        return new bj6(q8h, this.f, this);
    }

    @Override // com.oplus.aiunit.vision.ym6
    public final void U() {
        jk6 jk6;
        ic9 k0;
        qlc qlc;
        bj6 Y = Y();
        if (Y != null) {
            Y.H0();
        }
        this.B = true;
        bj6 Y2 = Y();
        if (Y2 != null) {
            Y2.l.setVisible(false);
            SuitableSizeTextView suitableSizeTextView = Y2.F;
            if (suitableSizeTextView != null) {
                suitableSizeTextView.setVisibility(4);
            }
            ImageView imageView = Y2.G;
            if (imageView != null) {
                imageView.setVisibility(4);
            }
            GroupPhotoStateView groupPhotoStateView = Y2.C;
            if (groupPhotoStateView != null) {
                groupPhotoStateView.setVisibility(4);
            }
            View view = Y2.D;
            if (view != null) {
                view.setVisibility(4);
            }
        }
        RectF q = this.b.O.q();
        Rect rect = new Rect((int) q.left, (int) q.top, (int) q.right, (int) q.bottom);
        Size size = new Size(1, 1);
        re9 X = X();
        if (!(X == null || (k0 = X.k0()) == null || (qlc = k0.b) == null)) {
            size = vlc.e(qlc);
        }
        int width = size.getWidth();
        int height = size.getHeight();
        AppUiResponder.b k2 = this.b.b.k();
        Rect a2 = hk6.d.a(width, height, new Rect(0, 0, k2.f14055a.f14056a.intValue(), k2.b.f14056a.intValue()));
        kg8.c("EditorGroupPhotoState", 5, new aj6(a2));
        r86 r86 = this.b;
        if (!(r86 == null || (jk6 = r86.g0) == null)) {
            jk6.a(rect, a2);
        }
        super.U();
    }

    public final void W(Function2<? super nc9, ? super Boolean, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "stateCallback");
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new a(this, function2, null), 2, null);
    }

    public final re9 X() {
        ljk ljk = this.g;
        if (ljk instanceof re9) {
            return (re9) ljk;
        }
        return null;
    }

    public final bj6 Y() {
        zm6 zm6 = this.p;
        if (zm6 instanceof bj6) {
            return (bj6) zm6;
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    @androidx.annotation.UiThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Z(kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r7) {
        /*
            r6 = this;
            com.oplus.aiunit.vision.re9 r0 = r6.X()
            r1 = -1
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L_0x0019
            com.oplus.aiunit.vision.nc9 r0 = r0.F
            if (r0 == 0) goto L_0x0019
            int r0 = r0.b
            if (r0 == r1) goto L_0x0013
            r0 = r3
            goto L_0x0014
        L_0x0013:
            r0 = r2
        L_0x0014:
            if (r0 != 0) goto L_0x0017
            goto L_0x0019
        L_0x0017:
            r0 = r2
            goto L_0x001a
        L_0x0019:
            r0 = r3
        L_0x001a:
            r4 = 3
            if (r0 == 0) goto L_0x0041
            boolean r0 = com.oplus.gallery.standard_lib.util.network.NetworkMonitor.d
            if (r0 != 0) goto L_0x0041
            java.lang.String r0 = "EditorGroupPhotoState"
            com.oplus.aiunit.vision.ni6$d r1 = com.oplus.aiunit.vision.ni6.d.INSTANCE
            com.oplus.aiunit.vision.kg8.H(r0, r4, r1)
            com.oplus.aiunit.vision.re9 r6 = r6.X()
            if (r6 == 0) goto L_0x0039
            com.oplus.aiunit.vision.s3j r6 = r6.s
            if (r6 == 0) goto L_0x0039
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r6.b(r0)
        L_0x0039:
            if (r7 == 0) goto L_0x0040
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            r7.invoke(r6)
        L_0x0040:
            return
        L_0x0041:
            com.oplus.aiunit.vision.re9 r0 = r6.X()
            if (r0 == 0) goto L_0x0085
            com.oplus.aiunit.vision.nc9 r5 = r0.F
            int r5 = r5.b
            if (r5 == r1) goto L_0x004e
            r2 = r3
        L_0x004e:
            r1 = r3 ^ r2
            if (r1 == 0) goto L_0x007c
            boolean r1 = r0.t
            if (r1 == 0) goto L_0x007c
            com.oplus.aiunit.vision.s3j r1 = r0.s
            if (r1 == 0) goto L_0x005d
            r1.d()
        L_0x005d:
            java.util.Stack<java.lang.Runnable> r1 = r6.y
            com.oplus.aiunit.vision.pj2 r2 = new com.oplus.aiunit.vision.pj2
            r2.<init>(r4, r0, r7)
            r1.push(r2)
            com.oplus.aiunit.vision.pe6 r7 = r6.h
            com.oplus.gallery.photoeditor.widget.layout.ControlledRelativeLayout r7 = r7.g
            com.oplus.aiunit.vision.g31 r0 = r6.O
            r7.removeCallbacks(r0)
            com.oplus.aiunit.vision.pe6 r7 = r6.h
            com.oplus.gallery.photoeditor.widget.layout.ControlledRelativeLayout r7 = r7.g
            com.oplus.aiunit.vision.g31 r6 = r6.O
            r0 = 15000(0x3a98, double:7.411E-320)
            r7.postDelayed(r6, r0)
            goto L_0x0085
        L_0x007c:
            com.oplus.aiunit.vision.ni6$f r6 = new com.oplus.aiunit.vision.ni6$f
            r6.<init>(r0, r7)
            r7 = 0
            com.oplus.aiunit.vision.fw4.g(r7, r6, r4)
        L_0x0085:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ni6.Z(kotlin.jvm.functions.Function1):void");
    }

    public final void a0(Function1<? super Boolean, Unit> function1) {
        re9 X = X();
        if (X != null) {
            nc9 nc9 = X.G;
            nc9 nc92 = new nc9(nc9);
            nc92.f7534a = 1;
            LinkedHashMap linkedHashMap = X.S;
            Bitmap bitmap = (Bitmap) linkedHashMap.get(re9.g0(nc92));
            if (bitmap != null) {
                kg8.c("GroupPhotoSheet", 5, se9.INSTANCE);
                X.s0(bitmap, nc92);
                if (function1 != null) {
                    function1.invoke(Boolean.FALSE);
                    return;
                }
                return;
            }
            Uri h0 = X.h0();
            if (h0 == null) {
                kg8.H("GroupPhotoSheet", 3, ve9.INSTANCE);
                h0 = X.e.b.t;
            }
            if (h0 == null) {
                kg8.s("GroupPhotoSheet", 3, null, we9.INSTANCE, 4);
                if (function1 != null) {
                    function1.invoke(Boolean.FALSE);
                }
                s3j s3j = X.r;
                if (s3j != null) {
                    s3j.b(null);
                    return;
                }
                return;
            }
            Bitmap bitmap2 = (Bitmap) linkedHashMap.get(re9.g0(nc9));
            if (bitmap2 == null) {
                kg8.H("GroupPhotoSheet", 3, ue9.INSTANCE);
                if (function1 != null) {
                    function1.invoke(Boolean.FALSE);
                }
                s3j s3j2 = X.r;
                if (s3j2 != null) {
                    s3j2.b(null);
                    return;
                }
                return;
            }
            fw4.g(null, new te9(X, function1, h0, bitmap2, nc9.b()), 3);
        }
    }

    public final void b0() {
        ljk ljk = this.g;
        if (ljk != null) {
            ljk.L(new h(this));
        }
        e0(2);
    }

    public final Boolean c0() {
        r86 r86 = this.b;
        if (r86 == null) {
            return null;
        }
        mz4.c(new StringBuilder("<shouldDisableSave>, mIsFromMarketApp="), r86.j0, "EditablePhotoPage");
        return Boolean.valueOf(r86.j0);
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x008d  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x008f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d0(boolean r11, boolean r12) {
        /*
            r10 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.oplus.aiunit.vision.re9 r1 = r10.X()
            if (r1 == 0) goto L_0x001f
            java.lang.Integer r1 = r1.Z
            if (r1 == 0) goto L_0x001f
            int r1 = r1.intValue()
            java.lang.String r2 = "face_num"
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.Object r1 = r0.put(r2, r1)
            java.lang.String r1 = (java.lang.String) r1
        L_0x001f:
            com.oplus.aiunit.vision.bj6 r10 = r10.Y()
            r1 = 0
            r2 = 5
            java.lang.String r3 = "1"
            java.lang.String r4 = "0"
            if (r10 == 0) goto L_0x0098
            com.oplus.aiunit.vision.ni6 r5 = r10.K0()
            r6 = 1
            r7 = 0
            if (r5 == 0) goto L_0x0039
            boolean r5 = r5.z
            if (r5 != r6) goto L_0x0039
            r5 = r6
            goto L_0x003a
        L_0x0039:
            r5 = r7
        L_0x003a:
            java.lang.String r8 = "EditorGroupPhotoUIController"
            java.lang.String r9 = "GroupPhoto"
            if (r5 == 0) goto L_0x0070
            com.oplus.aiunit.vision.ni6 r5 = r10.K0()
            if (r5 == 0) goto L_0x004b
            boolean r5 = r5.A
            if (r5 != r6) goto L_0x004b
            goto L_0x004c
        L_0x004b:
            r6 = r7
        L_0x004c:
            if (r6 != 0) goto L_0x004f
            goto L_0x0070
        L_0x004f:
            com.oplus.gallery.pictureeditorpage.app.groupphoto.GroupPhotoMenuAdapter r10 = r10.O
            if (r10 == 0) goto L_0x006a
            java.util.List<T extends com.oplus.aiunit.vision.fy1> r10 = r10.c
            if (r10 == 0) goto L_0x006a
            com.oplus.gallery.pictureeditorpage.app.groupphoto.GPOptimizationOption r5 = com.oplus.gallery.pictureeditorpage.app.groupphoto.GPOptimizationOption.OPTION_RESOLUTION
            int r5 = r5.getPos()
            java.lang.Object r10 = r10.get(r5)
            com.oplus.aiunit.vision.sl6 r10 = (com.oplus.aiunit.vision.sl6) r10
            if (r10 == 0) goto L_0x006a
            boolean r7 = r10.isSelected()
            goto L_0x008b
        L_0x006a:
            java.lang.String r10 = "[hasFaceSRItemSelected] groupPhotoMenuAdapter?.data?.get is null. false will be returned!"
            com.oplus.aiunit.vision.kg8.J(r9, r8, r2, r10, r1)
            goto L_0x008b
        L_0x0070:
            com.oplus.gallery.pictureeditorpage.app.groupphoto.GroupPhotoMenuAdapter r10 = r10.O
            if (r10 == 0) goto L_0x0086
            java.util.List<T extends com.oplus.aiunit.vision.fy1> r10 = r10.c
            if (r10 == 0) goto L_0x0086
            java.lang.Object r10 = r10.get(r7)
            com.oplus.aiunit.vision.sl6 r10 = (com.oplus.aiunit.vision.sl6) r10
            if (r10 != 0) goto L_0x0081
            goto L_0x0086
        L_0x0081:
            boolean r7 = r10.isSelected()
            goto L_0x008b
        L_0x0086:
            java.lang.String r10 = "[hasFaceSRItemSelected] cant find menuData [resolutionOptState]! update skip!"
            com.oplus.aiunit.vision.kg8.J(r9, r8, r2, r10, r1)
        L_0x008b:
            if (r7 == 0) goto L_0x008f
            r10 = r3
            goto L_0x0090
        L_0x008f:
            r10 = r4
        L_0x0090:
            java.lang.String r5 = "face_SR"
            java.lang.Object r10 = r0.put(r5, r10)
            java.lang.String r10 = (java.lang.String) r10
        L_0x0098:
            if (r11 == 0) goto L_0x009f
            if (r12 == 0) goto L_0x009d
            goto L_0x00a1
        L_0x009d:
            r3 = r4
            goto L_0x00a1
        L_0x009f:
            java.lang.String r3 = "2"
        L_0x00a1:
            java.lang.String r10 = "oper_result"
            r0.put(r10, r3)
            com.oplus.aiunit.vision.ni6$j r10 = new com.oplus.aiunit.vision.ni6$j
            r10.<init>(r0)
            java.lang.String r11 = "EditorGroupPhotoState"
            com.oplus.aiunit.vision.kg8.c(r11, r2, r10)
            com.oplus.aiunit.vision.kge<java.lang.Integer> r10 = com.oplus.aiunit.vision.c9h.f2690a
            java.lang.String r10 = "map"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r10)
            com.oplus.aiunit.vision.vnm r2 = com.oplus.aiunit.vision.vnm.f11351a
            r3 = 0
            r4 = 0
            com.oplus.aiunit.vision.z8h r5 = new com.oplus.aiunit.vision.z8h
            r5.<init>(r0, r1)
            r6 = 3
            r7 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ni6.d0(boolean, boolean):void");
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: int : 0x00f7: IGET  (r5v1 int A[REMOVE]) = (r1v16 com.oplus.aiunit.vision.re9) com.oplus.aiunit.vision.re9.C int), ('|' char), (wrap: int : 0x0101: INVOKE  (r1v21 int A[REMOVE]) = (r1v16 com.oplus.aiunit.vision.re9) type: VIRTUAL call: com.oplus.aiunit.vision.re9.j0():int)] */
    public final void e0(int i2) {
        int i3;
        long j2;
        long j3;
        Integer num;
        ArrayList arrayList;
        ArrayList arrayList2;
        Integer num2;
        int i4;
        if (!this.z) {
            kg8.c("EditorGroupPhotoState", 5, k.INSTANCE);
            return;
        }
        re9 X = X();
        if (X != null) {
            nc9 nc9 = X.F;
            boolean b2 = nc9.b();
            nc9 nc92 = X.G;
            boolean b3 = nc92.b();
            kg8.c("EditorGroupPhotoState", 5, new li6(b2, b3));
            if (b2 || b3) {
                i4 = 3;
                if (!b2 || b3) {
                    if (b2 && b3) {
                        i4 = 2;
                    } else if (b2 || !b3) {
                        kg8.H("EditorGroupPhotoState", 3, new mi6(nc9, nc92));
                    } else {
                        i4 = 4;
                    }
                }
                this.C = i4;
            }
            i4 = 1;
            this.C = i4;
        }
        ExtraMap extraMap = new ExtraMap();
        Float f2 = this.H;
        if (f2 != null) {
            extraMap.put("aes_score", Double.valueOf((double) f2.floatValue()));
        }
        re9 X2 = X();
        if (!(X2 == null || (num2 = X2.Z) == null)) {
            extraMap.put("n_face", Integer.valueOf(num2.intValue()));
        }
        re9 X3 = X();
        if (X3 != null) {
            i3 = X3.B;
        } else {
            i3 = 0;
        }
        extraMap.put("n_closed_eye", Integer.valueOf(i3));
        extraMap.put("n_fixed_eye", Integer.valueOf(this.G));
        extraMap.put("n_valid_closed_eye", Integer.valueOf(this.F));
        re9 X4 = X();
        long j4 = 0;
        if (X4 == null || (arrayList2 = X4.D) == null) {
            j2 = 0;
        } else {
            j2 = (long) CollectionsKt___CollectionsKt.averageOfLong(arrayList2);
        }
        extraMap.put("decode_time", Long.valueOf(j2));
        re9 X5 = X();
        if (X5 == null || (arrayList = X5.E) == null) {
            j3 = 0;
        } else {
            j3 = (long) CollectionsKt___CollectionsKt.averageOfLong(arrayList);
        }
        extraMap.put("FD_time", Long.valueOf(j3));
        extraMap.put("eye_detection_time", Long.valueOf(this.E));
        extraMap.put("fix_time", Long.valueOf(this.D));
        re9 X6 = X();
        if (X6 != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(X6.C);
            sb.append('|');
            sb.append(X6.j0());
            extraMap.put("used_algorithm", sb.toString());
        }
        extraMap.put("clicked_button", Integer.valueOf(i2));
        extraMap.put("eye_fix_enabled", Integer.valueOf(this.C));
        bj6 Y = Y();
        if (Y != null) {
            j4 = Y.S;
        }
        extraMap.put("interval", Long.valueOf(j4));
        bj6 Y2 = Y();
        if (!(Y2 == null || (num = Y2.T) == null)) {
            extraMap.put("error_message", Integer.valueOf(num.intValue()));
        }
        kge<Integer> kge = c9h.f2690a;
        Intrinsics.checkNotNullParameter(extraMap, "map");
        Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new y8h(extraMap, null), 3, null);
    }

    public final void f0(nc9 nc9) {
        Intrinsics.checkNotNullParameter(nc9, "optState");
        bj6 Y = Y();
        if (Y != null) {
            Y.W0(nc9);
        }
    }

    @Override // com.oplus.aiunit.vision.ym6, com.oplus.aiunit.vision.zd6
    public final void n(View view) {
        d0(false, false);
        e0(1);
        U();
    }

    @Override // com.oplus.aiunit.vision.ym6, com.oplus.aiunit.vision.zd6
    public final void o() {
        boolean z;
        ic9 k0;
        qlc qlc;
        kg8.b("EditorGroupPhotoState", 3, "<clickDone>..");
        if (Intrinsics.areEqual(c0(), Boolean.TRUE)) {
            kg8.s("EditorGroupPhotoState", 3, null, b.INSTANCE, 4);
            return;
        }
        Context context = this.e;
        if (context == null) {
            ViewGroup viewGroup = this.f;
            if (viewGroup != null) {
                viewGroup.post(new h31(this, 9));
            }
            kg8.H("EditorGroupPhotoState", 3, yi6.INSTANCE);
        } else if (bq4.e("feature_is_support_save_olive", false, 4)) {
            b0();
        } else {
            re9 X = X();
            if (X == null || (k0 = X.k0()) == null || (qlc = k0.b) == null) {
                z = false;
            } else {
                z = vlc.r(qlc);
            }
            if (!z) {
                b0();
            } else if (bq4.d("no_more_remind_when_edit_olive_group_photo", false, true)) {
                b0();
            } else {
                Object systemService = context.getSystemService("layout_inflater");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
                View inflate = ((LayoutInflater) systemService).inflate(R$layout.editor_save_dialog_check_box_item, (ViewGroup) null);
                ((TextView) inflate.findViewById(R$id.check_box_hint_text)).setText(context.getString(R$string.picture_editor_local_hdr_popups_no_longer_remind));
                COUICheckBox cOUICheckBox = (COUICheckBox) inflate.findViewById(R$id.checkbox);
                inflate.setOnClickListener(new ppg(cOUICheckBox, 2));
                AlertDialog create = new COUIAlertDialogBuilder(context, R$style.COUIAlertDialog_List_Bottom).mo84setTitle(R$string.picture3d_editor_save_olive_dialog_title_backup).setView(inflate).setPositiveButton(com.oplus.gallery.basebiz.R$string.common_ok, new DialogInterface.OnClickListener(this) { // from class: com.oplus.aiunit.vision.ji6
                    public final /* synthetic */ ni6 b;

                    {
                        this.b = r2;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r2v6, types: [com.oplus.gallery.framework.app.GalleryApplication] */
                    /* JADX WARN: Type inference failed for: r2v11 */
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i2) {
                        Context context2;
                        Context applicationContext;
                        GalleryApplication galleryApplication;
                        Object obj;
                        ni6 ni6 = this.b;
                        Intrinsics.checkNotNullParameter(ni6, "this$0");
                        kg8.c("EditorGroupPhotoState", 3, zi6.INSTANCE);
                        COUICheckBox cOUICheckBox2 = COUICheckBox.this;
                        if (!(cOUICheckBox2 == null || !cOUICheckBox2.isChecked() || (context2 = ni6.e) == null || (applicationContext = context2.getApplicationContext()) == null)) {
                            Context applicationContext2 = applicationContext.getApplicationContext();
                            Throwable th = null;
                            if (applicationContext2 instanceof GalleryApplication) {
                                galleryApplication = (GalleryApplication) applicationContext2;
                            } else {
                                galleryApplication = th;
                            }
                            if (galleryApplication != 0) {
                                obj = galleryApplication.a(yla.class);
                            } else {
                                obj = th;
                            }
                            yla yla = (yla) obj;
                            if (yla != null) {
                                try {
                                    yla.o0();
                                    Unit unit = Unit.INSTANCE;
                                } finally {
                                    try {
                                        throw th;
                                    } finally {
                                    }
                                }
                            }
                        }
                        ni6.b0();
                    }
                }).create();
                Intrinsics.checkNotNullExpressionValue(create, "create(...)");
                create.show();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void p() {
        String str;
        Bundle bundle = this.b.D;
        if (bundle != null) {
            str = bundle.getString("open_ability_group_photo");
        } else {
            str = null;
        }
        this.P = str;
        super.p();
        if (this.u == null) {
            c cVar = new c(this);
            this.u = cVar;
            vn6 vn6 = this.b.G;
            synchronized (vn6) {
                vn6.j.add(cVar);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final ljk q() {
        return new re9();
    }

    @Override // com.oplus.aiunit.vision.ym6, com.oplus.aiunit.vision.zd6
    public final void t() {
        VFXTextureView vFXTextureView;
        super.t();
        c cVar = this.u;
        if (cVar != null) {
            vn6 vn6 = this.b.G;
            synchronized (vn6) {
                vn6.j.remove(cVar);
            }
        }
        bj6 Y = Y();
        if (Y != null) {
            Y.H0();
        }
        bj6 Y2 = Y();
        if (Y2 != null && (vFXTextureView = Y2.J0().b) != null) {
            vFXTextureView.e();
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean y() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean z() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.ym6
    public final void V(int i2) {
    }
}
