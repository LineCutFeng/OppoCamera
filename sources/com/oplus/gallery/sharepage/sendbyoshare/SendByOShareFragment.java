package com.oplus.gallery.sharepage.sendbyoshare;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.cpj;
import com.oplus.aiunit.vision.csd;
import com.oplus.aiunit.vision.ddo;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.iwh;
import com.oplus.aiunit.vision.jkd;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l7k;
import com.oplus.aiunit.vision.lsj;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.q6k;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tvj;
import com.oplus.aiunit.vision.vvj;
import com.oplus.aiunit.vision.x8b;
import com.oplus.aiunit.vision.xn;
import com.oplus.aiunit.vision.y11;
import com.oplus.aiunit.vision.y41;
import com.oplus.gallery.addon.oshare.OShareServiceManager;
import com.oplus.gallery.addon.oshare.OplusOshareDeviceWrapper;
import com.oplus.gallery.addon.oshare.OplusOshareStateWrapper;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.util.ShareUtils;
import com.oplus.gallery.foundation.ui.widget.GalleryCircleProgressBar;
import com.oplus.gallery.sharepage.R$color;
import com.oplus.gallery.sharepage.R$drawable;
import com.oplus.gallery.sharepage.R$id;
import com.oplus.gallery.sharepage.R$layout;
import com.oplus.gallery.sharepage.R$plurals;
import com.oplus.gallery.sharepage.R$string;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import com.support.appcompat.R$attr;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: SendByOShareFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/sharepage/sendbyoshare/SendByOShareFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/BaseFragment;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSendByOShareFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SendByOShareFragment.kt\ncom/oplus/gallery/sharepage/sendbyoshare/SendByOShareFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,655:1\n1#2:656\n*E\n"})
/* loaded from: classes10.dex */
public final class SendByOShareFragment extends BaseFragment {
    public static final /* synthetic */ int d0 = 0;
    public int C;
    public cpj D;
    public Function2<? super Activity, ? super Function1<? super Set<fue>, Unit>, Unit> E;
    public OShareServiceManager F;
    public lsj<fue> G;
    public Intent H;
    public a O;
    public View Q;
    public TextView R;
    public TextView S;
    public TextView T;
    public Group U;
    public ImageView V;
    public RecyclerView W;
    public ShareInnerViewModel b0;
    public final ArrayList P = new ArrayList();
    public final Lazy X = LazyKt.lazy(c.INSTANCE);
    public final Lazy Y = LazyKt.lazy(new e(this));
    public final Lazy Z = LazyKt.lazy(new f(this));
    public final d a0 = new d(this);
    public final boolean c0 = bq4.e("is_realme_brand", false, 6);

    /* compiled from: SendByOShareFragment.kt */
    /* loaded from: classes10.dex */
    public final class a extends RecyclerView.Adapter<C1005a> {

        /* renamed from: a  reason: collision with root package name */
        public final Context f15479a;
        public final int b;
        public final int c;
        public final int d;
        public final String e;
        public final String f;
        public final String g;
        public final String h;
        public final String i;
        public final String j;
        public final String k;
        public final String l;
        public final String m;
        public final String n;
        public final Drawable o;
        public final /* synthetic */ SendByOShareFragment p;

        /* compiled from: SendByOShareFragment.kt */
        /* renamed from: com.oplus.gallery.sharepage.sendbyoshare.SendByOShareFragment$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public final class C1005a extends RecyclerView.ViewHolder {

            /* renamed from: a  reason: collision with root package name */
            public final TextView f15480a;
            public final TextView b;
            public final ImageView c;
            public final GalleryCircleProgressBar d;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C1005a(View view) {
                super(view);
                Intrinsics.checkNotNullParameter(view, "itemView");
                View findViewById = view.findViewById(R$id.oshare_user_name);
                Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
                this.f15480a = (TextView) findViewById;
                View findViewById2 = view.findViewById(R$id.oshare_user_status);
                Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
                this.b = (TextView) findViewById2;
                View findViewById3 = view.findViewById(R$id.oshare_user_icon);
                Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
                this.c = (ImageView) findViewById3;
                View findViewById4 = view.findViewById(R$id.oshare_progress);
                Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
                this.d = (GalleryCircleProgressBar) findViewById4;
            }
        }

        public a(SendByOShareFragment sendByOShareFragment, Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.p = sendByOShareFragment;
            this.f15479a = context;
            this.b = context.getColor(R$color.main_oshare_status_text_color_normal);
            this.c = COUIContextUtil.getAttrColor(context, R$attr.couiColorPrimary);
            this.d = context.getColor(R$color.main_oshare_status_text_color_cancelling);
            int i = R$string.main_oshare_state_wait;
            String string = context.getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.e = string;
            String string2 = context.getString(i);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.f = string2;
            String string3 = context.getString(R$string.main_oshare_state_transiting);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            this.g = string3;
            String string4 = context.getString(com.oplus.gallery.basebiz.R$string.base_oshare_state_transit_failed);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            this.h = string4;
            String string5 = context.getString(R$string.main_oshare_state_reject);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            this.i = string5;
            String string6 = context.getString(R$string.main_oshare_state_succes);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            this.j = string6;
            String string7 = context.getString(R$string.main_oshare_state_busy);
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            this.k = string7;
            String string8 = context.getString(R$string.main_oshare_state_cancel);
            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
            this.l = string8;
            String string9 = context.getString(R$string.main_oshare_state_cancel_wait);
            Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
            this.m = string9;
            String string10 = context.getString(R$string.main_oshare_state_transit_timeout);
            Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
            this.n = string10;
            this.o = context.getDrawable(R$drawable.main_resolver_oshare_process_cover_bg);
        }

        /* JADX WARNING: Removed duplicated region for block: B:11:0x0017 A[Catch: all -> 0x002e, TRY_LEAVE, TryCatch #0 {all -> 0x002e, blocks: (B:3:0x0005, B:5:0x000b, B:11:0x0017), top: B:43:0x0005 }] */
        /* JADX WARNING: Removed duplicated region for block: B:16:0x003b  */
        /* JADX WARNING: Removed duplicated region for block: B:41:0x0091  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static void z(android.widget.ImageView r5, com.oplus.gallery.addon.oshare.OplusOshareDeviceWrapper r6) {
            /*
                java.lang.String r0 = "SendByOShareFragment"
                java.lang.String r1 = "bindCompanyIcon. iconUrl="
                r2 = 0
                java.lang.String r3 = r6.getHeadIconUrl()     // Catch: all -> 0x002e
                if (r3 == 0) goto L_0x0014
                int r4 = r3.length()     // Catch: all -> 0x002e
                if (r4 != 0) goto L_0x0012
                goto L_0x0014
            L_0x0012:
                r4 = 0
                goto L_0x0015
            L_0x0014:
                r4 = 1
            L_0x0015:
                if (r4 != 0) goto L_0x0033
                java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: all -> 0x002e
                r4.<init>(r1)     // Catch: all -> 0x002e
                r4.append(r3)     // Catch: all -> 0x002e
                java.lang.String r1 = r4.toString()     // Catch: all -> 0x002e
                com.oplus.aiunit.vision.kg8.e(r0, r1, r2)     // Catch: all -> 0x002e
                android.net.Uri r1 = android.net.Uri.parse(r3)     // Catch: all -> 0x002e
                r5.setImageURI(r1)     // Catch: all -> 0x002e
                return
            L_0x002e:
                java.lang.String r1 = "bindCompanyIcon. Failed to set icon from OShare sdk, skip."
                com.oplus.aiunit.vision.kg8.o(r0, r1, r2)
            L_0x0033:
                int r6 = r6.getVender()
                r0 = 10
                if (r6 == r0) goto L_0x0091
                r0 = 11
                if (r6 == r0) goto L_0x008b
                r0 = 20
                if (r6 == r0) goto L_0x0085
                r0 = 30
                if (r6 == r0) goto L_0x007f
                r0 = 32
                if (r6 == r0) goto L_0x0079
                r0 = 42
                if (r6 == r0) goto L_0x0073
                r0 = 50
                if (r6 == r0) goto L_0x006d
                r0 = 160(0xa0, float:2.24E-43)
                if (r6 == r0) goto L_0x0067
                r0 = 170(0xaa, float:2.38E-43)
                if (r6 == r0) goto L_0x0061
                int r6 = com.oplus.gallery.sharepage.R$drawable.main_oshare_icon_default
                r5.setImageResource(r6)
                goto L_0x0096
            L_0x0061:
                int r6 = com.oplus.gallery.sharepage.R$drawable.main_oshare_icon_hisense
                r5.setImageResource(r6)
                goto L_0x0096
            L_0x0067:
                int r6 = com.oplus.gallery.sharepage.R$drawable.main_oshare_icon_rog
                r5.setImageResource(r6)
                goto L_0x0096
            L_0x006d:
                int r6 = com.oplus.gallery.sharepage.R$drawable.main_oshare_icon_meizu
                r5.setImageResource(r6)
                goto L_0x0096
            L_0x0073:
                int r6 = com.oplus.gallery.sharepage.R$drawable.main_oshare_icon_oneplus
                r5.setImageResource(r6)
                goto L_0x0096
            L_0x0079:
                int r6 = com.oplus.gallery.sharepage.R$drawable.main_oshare_icon_black_shark
                r5.setImageResource(r6)
                goto L_0x0096
            L_0x007f:
                int r6 = com.oplus.gallery.sharepage.R$drawable.main_oshare_icon_mi
                r5.setImageResource(r6)
                goto L_0x0096
            L_0x0085:
                int r6 = com.oplus.gallery.sharepage.R$drawable.main_oshare_icon_vivo
                r5.setImageResource(r6)
                goto L_0x0096
            L_0x008b:
                int r6 = com.oplus.gallery.sharepage.R$drawable.main_oshare_icon_realme
                r5.setImageResource(r6)
                goto L_0x0096
            L_0x0091:
                int r6 = com.oplus.gallery.sharepage.R$drawable.main_oshare_icon_oppo
                r5.setImageResource(r6)
            L_0x0096:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.sharepage.sendbyoshare.SendByOShareFragment.a.z(android.widget.ImageView, com.oplus.gallery.addon.oshare.OplusOshareDeviceWrapper):void");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            return this.p.P.size();
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(C1005a aVar, int i) {
            boolean z;
            OplusOshareDeviceWrapper oplusOshareDeviceWrapper;
            String str;
            int i2;
            C1005a aVar2 = aVar;
            Intrinsics.checkNotNullParameter(aVar2, "holder");
            SendByOShareFragment sendByOShareFragment = this.p;
            if (i < 0 || i >= sendByOShareFragment.P.size()) {
                z = false;
            } else {
                z = true;
            }
            if (z && (oplusOshareDeviceWrapper = (OplusOshareDeviceWrapper) sendByOShareFragment.P.get(i)) != null) {
                try {
                    z(aVar2.c, oplusOshareDeviceWrapper);
                } catch (Throwable th) {
                    kg8.o("SendByOShareFragment", "onBindViewHolder: bind company info fail.", th);
                }
                aVar2.c.setOnClickListener(new tvj(sendByOShareFragment, i, oplusOshareDeviceWrapper));
                OplusOshareStateWrapper state = oplusOshareDeviceWrapper.getState();
                OplusOshareStateWrapper.Companion companion = OplusOshareStateWrapper.Companion;
                boolean areEqual = Intrinsics.areEqual(state, companion.getTRANSITING());
                ImageView imageView = aVar2.c;
                GalleryCircleProgressBar galleryCircleProgressBar = aVar2.d;
                if (areEqual) {
                    galleryCircleProgressBar.setVisibility(0);
                    galleryCircleProgressBar.setProgress(oplusOshareDeviceWrapper.getProgress());
                    imageView.setForeground(this.o);
                } else {
                    galleryCircleProgressBar.setVisibility(4);
                    imageView.setForeground(null);
                }
                OplusOshareStateWrapper state2 = oplusOshareDeviceWrapper.getState();
                if (Intrinsics.areEqual(state2, companion.getREADY())) {
                    str = this.e;
                } else if (Intrinsics.areEqual(state2, companion.getTRANSIT_WAIT())) {
                    str = this.f;
                } else if (Intrinsics.areEqual(state2, companion.getTRANSITING())) {
                    str = this.g;
                } else if (Intrinsics.areEqual(state2, companion.getTRANSIT_FAILED())) {
                    str = this.h;
                } else if (Intrinsics.areEqual(state2, companion.getTRANSIT_REJECT())) {
                    str = this.i;
                } else if (Intrinsics.areEqual(state2, companion.getTRANSIT_SUCCESS())) {
                    str = this.j;
                } else if (Intrinsics.areEqual(state2, companion.getBUSUY())) {
                    str = this.k;
                } else if (Intrinsics.areEqual(state2, companion.getCANCEL())) {
                    str = this.l;
                } else if (Intrinsics.areEqual(state2, companion.getCANCEL_WAIT())) {
                    str = this.m;
                } else if (Intrinsics.areEqual(state2, companion.getTRANSIT_TIMEOUT())) {
                    str = this.n;
                } else {
                    str = "";
                }
                TextView textView = aVar2.b;
                textView.setText(str);
                OplusOshareStateWrapper state3 = oplusOshareDeviceWrapper.getState();
                if (Intrinsics.areEqual(state3, companion.getTRANSIT_SUCCESS())) {
                    i2 = this.c;
                } else if (Intrinsics.areEqual(state3, companion.getCANCEL_WAIT())) {
                    i2 = this.d;
                } else {
                    i2 = this.b;
                }
                textView.setTextColor(i2);
                aVar2.f15480a.setText(oplusOshareDeviceWrapper.getName());
            }
        }

        /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final C1005a onCreateViewHolder(ViewGroup viewGroup, int i) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            View inflate = LayoutInflater.from(this.f15479a).inflate(R$layout.main_resolver_oshare_item, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new C1005a(inflate);
        }
    }

    /* compiled from: SendByOShareFragment.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<Intent, Unit> {
        final /* synthetic */ SendByOShareFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SendByOShareFragment sendByOShareFragment) {
            super(1);
            this.this$0 = sendByOShareFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Intent intent) {
            invoke(intent);
            return Unit.INSTANCE;
        }

        public final void invoke(Intent intent) {
            SendByOShareFragment.H2(this.this$0, intent);
        }
    }

    /* compiled from: SendByOShareFragment.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(ShareUtils.l() && ShareUtils.h());
        }
    }

    /* compiled from: SendByOShareFragment.kt */
    /* loaded from: classes10.dex */
    public static final class d implements OShareServiceManager.ICallback {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ SendByOShareFragment f15481a;

        /* compiled from: SendByOShareFragment.kt */
        @DebugMetadata(c = "com.oplus.gallery.sharepage.sendbyoshare.SendByOShareFragment$oShareCallback$1$onDeviceChanged$1", f = "SendByOShareFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ List<OplusOshareDeviceWrapper> $devices;
            int label;
            final /* synthetic */ SendByOShareFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(SendByOShareFragment sendByOShareFragment, List<OplusOshareDeviceWrapper> list, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = sendByOShareFragment;
                this.$devices = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$devices, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.P.clear();
                    this.this$0.P.addAll(this.$devices);
                    this.this$0.N2();
                    a aVar = this.this$0.O;
                    if (aVar != null) {
                        aVar.notifyDataSetChanged();
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: SendByOShareFragment.kt */
        @DebugMetadata(c = "com.oplus.gallery.sharepage.sendbyoshare.SendByOShareFragment$oShareCallback$1$onSendSwitchChanged$1", f = "SendByOShareFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ SendByOShareFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(SendByOShareFragment sendByOShareFragment, Continuation<? super b> continuation) {
                super(2, continuation);
                this.this$0 = sendByOShareFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    SendByOShareFragment sendByOShareFragment = this.this$0;
                    int i = SendByOShareFragment.d0;
                    sendByOShareFragment.N2();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: SendByOShareFragment.kt */
        @DebugMetadata(c = "com.oplus.gallery.sharepage.sendbyoshare.SendByOShareFragment$oShareCallback$1$onShareInit$1", f = "SendByOShareFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ SendByOShareFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(SendByOShareFragment sendByOShareFragment, Continuation<? super c> continuation) {
                super(2, continuation);
                this.this$0 = sendByOShareFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    SendByOShareFragment sendByOShareFragment = this.this$0;
                    int i = SendByOShareFragment.d0;
                    sendByOShareFragment.N2();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public d(SendByOShareFragment sendByOShareFragment) {
            this.f15481a = sendByOShareFragment;
        }

        @Override // com.oplus.gallery.addon.oshare.OShareServiceManager.ICallback
        @SuppressLint({"NotifyDataSetChanged"})
        public final void onDeviceChanged(List<OplusOshareDeviceWrapper> list) {
            Intrinsics.checkNotNullParameter(list, "devices");
            kg8.e("SendByOShareFragment", "onDeviceChanged deviceList = " + list.size(), null);
            SendByOShareFragment sendByOShareFragment = this.f15481a;
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(sendByOShareFragment), tfj.i(Dispatchers.INSTANCE), null, new a(sendByOShareFragment, list, null), 2, null);
        }

        @Override // com.oplus.gallery.addon.oshare.OShareServiceManager.ICallback
        public final void onSendSwitchChanged(boolean z) {
            nl.f("onSendSwitchChanged isOn = ", z, "SendByOShareFragment", null);
            SendByOShareFragment sendByOShareFragment = this.f15481a;
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(sendByOShareFragment), tfj.i(Dispatchers.INSTANCE), null, new b(sendByOShareFragment, null), 2, null);
        }

        @Override // com.oplus.gallery.addon.oshare.OShareServiceManager.ICallback
        public final void onShareInit() {
            kg8.e("SendByOShareFragment", "onShareInit ", null);
            SendByOShareFragment sendByOShareFragment = this.f15481a;
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(sendByOShareFragment), tfj.i(Dispatchers.INSTANCE), null, new c(sendByOShareFragment, null), 2, null);
        }

        @Override // com.oplus.gallery.addon.oshare.OShareServiceManager.ICallback
        public final void onShareUninit() {
            kg8.e("SendByOShareFragment", "onShareUninit ", null);
        }
    }

    /* compiled from: SendByOShareFragment.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<q6k> {
        final /* synthetic */ SendByOShareFragment this$0;

        /* compiled from: SendByOShareFragment.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function3<Integer, Map<fue, ? extends Uri>, Boolean, Unit> {
            final /* synthetic */ FragmentActivity $localActivity;
            final /* synthetic */ SendByOShareFragment this$0;

            /* compiled from: SendByOShareFragment.kt */
            @DebugMetadata(c = "com.oplus.gallery.sharepage.sendbyoshare.SendByOShareFragment$shareConvertHelperNewUI$2$1$1", f = "SendByOShareFragment.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.oplus.gallery.sharepage.sendbyoshare.SendByOShareFragment$e$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C1006a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ Map<fue, Uri> $convertedMap;
                int label;
                final /* synthetic */ SendByOShareFragment this$0;

                /* compiled from: SendByOShareFragment.kt */
                @DebugMetadata(c = "com.oplus.gallery.sharepage.sendbyoshare.SendByOShareFragment$shareConvertHelperNewUI$2$1$1$1", f = "SendByOShareFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.oplus.gallery.sharepage.sendbyoshare.SendByOShareFragment$e$a$a$a  reason: collision with other inner class name */
                /* loaded from: classes10.dex */
                public static final class C1007a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ Intent $secureIntent;
                    int label;
                    final /* synthetic */ SendByOShareFragment this$0;

                    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                    public C1007a(SendByOShareFragment sendByOShareFragment, Intent intent, Continuation<? super C1007a> continuation) {
                        super(2, continuation);
                        this.this$0 = sendByOShareFragment;
                        this.$secureIntent = intent;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C1007a(this.this$0, this.$secureIntent, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label == 0) {
                            ResultKt.throwOnFailure(obj);
                            SendByOShareFragment.H2(this.this$0, this.$secureIntent);
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((C1007a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.Map<com.oplus.aiunit.vision.fue, ? extends android.net.Uri> */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C1006a(SendByOShareFragment sendByOShareFragment, Map<fue, ? extends Uri> map, Continuation<? super C1006a> continuation) {
                    super(2, continuation);
                    this.this$0 = sendByOShareFragment;
                    this.$convertedMap = map;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1006a(this.this$0, this.$convertedMap, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Set<fue> set;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Intent intent = new Intent(this.this$0.H);
                        lsj<fue> lsj = this.this$0.G;
                        if (lsj != null) {
                            AtomicInteger atomicInteger = lsj.h;
                            set = lsj.h(false);
                        } else {
                            set = null;
                        }
                        ShareUtils.o(intent, set, this.$convertedMap);
                        MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
                        C1007a aVar = new C1007a(this.this$0, intent, null);
                        this.label = 1;
                        if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    return Unit.INSTANCE;
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C1006a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(FragmentActivity fragmentActivity, SendByOShareFragment sendByOShareFragment) {
                super(3);
                this.$localActivity = fragmentActivity;
                this.this$0 = sendByOShareFragment;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Map<fue, ? extends Uri> map, Boolean bool) {
                invoke(num.intValue(), map, bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i, Map<fue, ? extends Uri> map, boolean z) {
                if (!((BaseActivity) this.$localActivity).isFinishing() && !((BaseActivity) this.$localActivity).isDestroyed()) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.this$0), tfj.f(Dispatchers.INSTANCE), null, new C1006a(this.this$0, map, null), 2, null);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(SendByOShareFragment sendByOShareFragment) {
            super(0);
            this.this$0 = sendByOShareFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final q6k invoke() {
            FragmentActivity activity = this.this$0.getActivity();
            Set<fue> set = null;
            if (!(activity instanceof BaseActivity)) {
                return null;
            }
            BaseActivity baseActivity = (BaseActivity) activity;
            SendByOShareFragment sendByOShareFragment = this.this$0;
            int i = SendByOShareFragment.d0;
            iwh c2 = sendByOShareFragment.c2();
            lsj<fue> lsj = this.this$0.G;
            if (lsj != null) {
                AtomicInteger atomicInteger = lsj.h;
                set = lsj.h(false);
            }
            return new q6k(baseActivity, c2, set, new a(activity, this.this$0));
        }
    }

    /* compiled from: SendByOShareFragment.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<q6k> {
        final /* synthetic */ SendByOShareFragment this$0;

        /* compiled from: SendByOShareFragment.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function3<Integer, Map<fue, ? extends Uri>, Boolean, Unit> {
            final /* synthetic */ FragmentActivity $localActivity;
            final /* synthetic */ SendByOShareFragment this$0;

            /* compiled from: SendByOShareFragment.kt */
            @DebugMetadata(c = "com.oplus.gallery.sharepage.sendbyoshare.SendByOShareFragment$shareConvertHelperOldUI$2$1$1", f = "SendByOShareFragment.kt", i = {}, l = {139}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.oplus.gallery.sharepage.sendbyoshare.SendByOShareFragment$f$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C1008a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ Map<fue, Uri> $convertedMap;
                int label;
                final /* synthetic */ SendByOShareFragment this$0;

                /* compiled from: SendByOShareFragment.kt */
                @DebugMetadata(c = "com.oplus.gallery.sharepage.sendbyoshare.SendByOShareFragment$shareConvertHelperOldUI$2$1$1$1", f = "SendByOShareFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                @SourceDebugExtension({"SMAP\nSendByOShareFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SendByOShareFragment.kt\ncom/oplus/gallery/sharepage/sendbyoshare/SendByOShareFragment$shareConvertHelperOldUI$2$1$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,655:1\n1#2:656\n*E\n"})
                /* renamed from: com.oplus.gallery.sharepage.sendbyoshare.SendByOShareFragment$f$a$a$a  reason: collision with other inner class name */
                /* loaded from: classes10.dex */
                public static final class C1009a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ Intent $secureIntent;
                    int label;
                    final /* synthetic */ SendByOShareFragment this$0;

                    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                    public C1009a(SendByOShareFragment sendByOShareFragment, Intent intent, Continuation<? super C1009a> continuation) {
                        super(2, continuation);
                        this.this$0 = sendByOShareFragment;
                        this.$secureIntent = intent;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C1009a(this.this$0, this.$secureIntent, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label == 0) {
                            ResultKt.throwOnFailure(obj);
                            SendByOShareFragment sendByOShareFragment = this.this$0;
                            OplusOshareDeviceWrapper oplusOshareDeviceWrapper = (OplusOshareDeviceWrapper) sendByOShareFragment.P.get(sendByOShareFragment.C);
                            if (oplusOshareDeviceWrapper != null) {
                                SendByOShareFragment.G2(this.this$0, this.$secureIntent, oplusOshareDeviceWrapper);
                            }
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((C1009a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.Map<com.oplus.aiunit.vision.fue, ? extends android.net.Uri> */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C1008a(SendByOShareFragment sendByOShareFragment, Map<fue, ? extends Uri> map, Continuation<? super C1008a> continuation) {
                    super(2, continuation);
                    this.this$0 = sendByOShareFragment;
                    this.$convertedMap = map;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1008a(this.this$0, this.$convertedMap, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Set<fue> set;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Intent intent = new Intent(this.this$0.H);
                        lsj<fue> lsj = this.this$0.G;
                        if (lsj != null) {
                            AtomicInteger atomicInteger = lsj.h;
                            set = lsj.h(false);
                        } else {
                            set = null;
                        }
                        ShareUtils.o(intent, set, this.$convertedMap);
                        MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
                        C1009a aVar = new C1009a(this.this$0, intent, null);
                        this.label = 1;
                        if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    return Unit.INSTANCE;
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C1008a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(FragmentActivity fragmentActivity, SendByOShareFragment sendByOShareFragment) {
                super(3);
                this.$localActivity = fragmentActivity;
                this.this$0 = sendByOShareFragment;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Map<fue, ? extends Uri> map, Boolean bool) {
                invoke(num.intValue(), map, bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i, Map<fue, ? extends Uri> map, boolean z) {
                if (!((BaseActivity) this.$localActivity).isFinishing() && !((BaseActivity) this.$localActivity).isDestroyed()) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.this$0), tfj.f(Dispatchers.INSTANCE), null, new C1008a(this.this$0, map, null), 2, null);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(SendByOShareFragment sendByOShareFragment) {
            super(0);
            this.this$0 = sendByOShareFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final q6k invoke() {
            FragmentActivity activity = this.this$0.getActivity();
            Set<fue> set = null;
            if (!(activity instanceof BaseActivity)) {
                return null;
            }
            BaseActivity baseActivity = (BaseActivity) activity;
            SendByOShareFragment sendByOShareFragment = this.this$0;
            int i = SendByOShareFragment.d0;
            iwh c2 = sendByOShareFragment.c2();
            lsj<fue> lsj = this.this$0.G;
            if (lsj != null) {
                AtomicInteger atomicInteger = lsj.h;
                set = lsj.h(false);
            }
            return new q6k(baseActivity, c2, set, new a(activity, this.this$0));
        }
    }

    public static final void G2(SendByOShareFragment sendByOShareFragment, Intent intent, OplusOshareDeviceWrapper oplusOshareDeviceWrapper) {
        sendByOShareFragment.getClass();
        Lazy lazy = l7k.f6653a;
        String str = null;
        if (!l7k.e(null, sendByOShareFragment.G, 11) && intent != null) {
            lsj<fue> lsj = sendByOShareFragment.G;
            if (lsj != null) {
                AtomicInteger atomicInteger = lsj.h;
                Set<fue> h = lsj.h(false);
                ShareInnerViewModel shareInnerViewModel = sendByOShareFragment.b0;
                if (shareInnerViewModel != null) {
                    shareInnerViewModel.g0(h);
                }
            }
            Context context = sendByOShareFragment.getContext();
            if (context != null) {
                str = context.getPackageName();
            }
            if (!TextUtils.isEmpty(str)) {
                intent.putExtra("send_entrance", str);
            }
            OShareServiceManager oShareServiceManager = sendByOShareFragment.F;
            if (oShareServiceManager != null) {
                oShareServiceManager.sendData(intent, oplusOshareDeviceWrapper);
            }
        }
    }

    public static final void H2(SendByOShareFragment sendByOShareFragment, Intent intent) {
        jkd jkd;
        if (sendByOShareFragment.isDetached() || sendByOShareFragment.getActivity() == null) {
            kg8.o("SendByOShareFragment", "startOshareUi error can not startActivity", null);
            return;
        }
        lsj<fue> lsj = sendByOShareFragment.G;
        if (lsj != null) {
            AtomicInteger atomicInteger = lsj.h;
            Set<fue> h = lsj.h(false);
            ShareInnerViewModel shareInnerViewModel = sendByOShareFragment.b0;
            if (shareInnerViewModel != null) {
                shareInnerViewModel.g0(h);
            }
        }
        if (intent != null) {
            intent.setComponent(new ComponentName(y11.f.d(), (String) ShareUtils.c.getValue()));
        }
        if (intent != null) {
            intent.addFlags(268435456);
        }
        Context context = sendByOShareFragment.getContext();
        if (context != null) {
            jkd = new jkd(context, null, 0, 6);
        } else {
            jkd = null;
        }
        if (jkd != null) {
            jkd.e(500);
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(sendByOShareFragment), tfj.f(Dispatchers.INSTANCE), null, new vvj(sendByOShareFragment, intent, jkd, null), 2, null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void I2() {
        /*
            r4 = this;
            android.content.Context r0 = r4.getContext()
            if (r0 != 0) goto L_0x0007
            return
        L_0x0007:
            android.view.View r0 = r4.Q
            if (r0 != 0) goto L_0x00aa
            boolean r0 = r4.J2()
            r1 = 0
            if (r0 == 0) goto L_0x0027
            android.view.View r0 = r4.getView()
            if (r0 == 0) goto L_0x003c
            int r2 = com.oplus.gallery.sharepage.R$id.open_oshare_new_stub
            android.view.View r0 = r0.findViewById(r2)
            android.view.ViewStub r0 = (android.view.ViewStub) r0
            if (r0 == 0) goto L_0x003c
            android.view.View r0 = r0.inflate()
            goto L_0x003d
        L_0x0027:
            android.view.View r0 = r4.getView()
            if (r0 == 0) goto L_0x003c
            int r2 = com.oplus.gallery.sharepage.R$id.open_oshare_stub
            android.view.View r0 = r0.findViewById(r2)
            android.view.ViewStub r0 = (android.view.ViewStub) r0
            if (r0 == 0) goto L_0x003c
            android.view.View r0 = r0.inflate()
            goto L_0x003d
        L_0x003c:
            r0 = r1
        L_0x003d:
            if (r0 == 0) goto L_0x00aa
            int r2 = com.oplus.gallery.sharepage.R$id.open_oshare_container
            android.view.View r2 = r0.findViewById(r2)
            if (r2 == 0) goto L_0x0054
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            com.oplus.aiunit.vision.xs7 r1 = new com.oplus.aiunit.vision.xs7
            r3 = 0
            r1.<init>(r2, r3)
            com.oplus.aiunit.vision.bt7.d(r1, r2)
            r1 = r2
        L_0x0054:
            r4.Q = r1
            int r1 = com.oplus.gallery.sharepage.R$id.open_oshare_title
            android.view.View r1 = r0.findViewById(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            r4.R = r1
            r4.M2()
            int r1 = com.oplus.gallery.sharepage.R$id.open_oshare_icon
            android.view.View r1 = r0.findViewById(r1)
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            r4.V = r1
            int r1 = com.oplus.gallery.sharepage.R$id.open_share_search_group
            android.view.View r1 = r0.findViewById(r1)
            androidx.constraintlayout.widget.Group r1 = (androidx.constraintlayout.widget.Group) r1
            r4.U = r1
            int r1 = com.oplus.gallery.sharepage.R$id.open_share_search_title
            android.view.View r1 = r0.findViewById(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            r4.T = r1
            int r1 = com.oplus.gallery.sharepage.R$id.open_share_search_subtitle
            android.view.View r1 = r0.findViewById(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            r4.S = r1
            boolean r2 = r4.c0
            if (r2 == 0) goto L_0x0097
            if (r1 == 0) goto L_0x009e
            int r2 = com.oplus.gallery.sharepage.R$string.main_oshare_requset_oshare_new_realme
            r1.setText(r2)
            goto L_0x009e
        L_0x0097:
            if (r1 == 0) goto L_0x009e
            int r2 = com.oplus.gallery.sharepage.R$string.main_oshare_requset_oshare_new
            r1.setText(r2)
        L_0x009e:
            android.view.View r1 = r4.Q
            if (r1 == 0) goto L_0x00aa
            com.oplus.aiunit.vision.svj r2 = new com.oplus.aiunit.vision.svj
            r2.<init>(r0, r4)
            r1.setOnClickListener(r2)
        L_0x00aa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.sharepage.sendbyoshare.SendByOShareFragment.I2():void");
    }

    public final boolean J2() {
        return ((Boolean) this.X.getValue()).booleanValue();
    }

    public final void K2(boolean z) {
        float f2;
        kg8.e("SendByOShareFragment", "setTouchable. enable=" + z, null);
        View view = getView();
        if (view != null) {
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.3f;
            }
            view.setAlpha(f2);
        }
        View view2 = this.Q;
        if (view2 != null) {
            view2.setEnabled(z);
        }
        View view3 = this.Q;
        if (view3 != null) {
            view3.setClickable(z);
        }
    }

    public final void L2() {
        TextView textView;
        int i;
        if (getContext() != null && (textView = this.T) != null) {
            if (this.c0) {
                i = R$string.main_oshare_new_open_oshare_realme;
            } else {
                i = R$string.main_oshare_new_open_oshare;
            }
            textView.setText(getString(i));
        }
    }

    public final void M2() {
        if (this.c0) {
            if (J2()) {
                TextView textView = this.R;
                if (textView != null) {
                    textView.setText(R$string.main_oshare_new_open_oshare_realme);
                    return;
                }
                return;
            }
            TextView textView2 = this.R;
            if (textView2 != null) {
                textView2.setText(R$string.main_oshare_open_oshare_realme);
            }
        } else if (J2()) {
            TextView textView3 = this.R;
            if (textView3 != null) {
                textView3.setText(R$string.main_oshare_new_open_oshare);
            }
        } else {
            TextView textView4 = this.R;
            if (textView4 != null) {
                textView4.setText(R$string.main_oshare_open_oshare);
            }
        }
    }

    public final void N2() {
        boolean z;
        boolean z2;
        ViewStub viewStub;
        View inflate;
        String str;
        Resources resources;
        String str2;
        if (!isDetached()) {
            FragmentActivity activity = getActivity();
            boolean z3 = true;
            if (activity == null || !activity.isFinishing()) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                FragmentActivity activity2 = getActivity();
                if (activity2 == null || !activity2.isDestroyed()) {
                    z3 = false;
                }
                if (!z3 && getContext() != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    OShareServiceManager oShareServiceManager = this.F;
                    if (oShareServiceManager != null) {
                        z2 = oShareServiceManager.isSendOn();
                    } else {
                        z2 = false;
                    }
                    ArrayList arrayList = this.P;
                    boolean isEmpty = arrayList.isEmpty();
                    kg8.e("SendByOShareFragment", x8b.a("updateOShareUI, isSendOn=", z2, ", isOShareDeviceEmpty=", isEmpty), null);
                    if (z2 && isEmpty) {
                        I2();
                        RecyclerView recyclerView = this.W;
                        if (recyclerView != null) {
                            recyclerView.setVisibility(8);
                        }
                        TextView textView = this.R;
                        if (textView != null) {
                            textView.setVisibility(8);
                        }
                        if (J2()) {
                            View view = this.Q;
                            if (view != null) {
                                view.setVisibility(0);
                            }
                            Group group = this.U;
                            if (group != null) {
                                group.setVisibility(0);
                            }
                            L2();
                            TextView textView2 = this.S;
                            if (textView2 != null) {
                                if (csd.b(34)) {
                                    str2 = getString(R$string.main_oshare_new_open_oshare_brand_tip);
                                } else {
                                    str2 = getString(R$string.main_oshare_new_search_oshare);
                                }
                                textView2.setText(str2);
                            }
                        } else {
                            View view2 = this.Q;
                            if (view2 != null) {
                                view2.setVisibility(0);
                            }
                            Group group2 = this.U;
                            if (group2 != null) {
                                group2.setVisibility(0);
                            }
                        }
                    } else if (!z2 || isEmpty) {
                        I2();
                        View view3 = this.Q;
                        if (view3 != null) {
                            view3.setVisibility(0);
                        }
                        ImageView imageView = this.V;
                        if (imageView != null) {
                            imageView.setVisibility(0);
                        }
                        if (J2()) {
                            ImageView imageView2 = this.V;
                            if (imageView2 != null) {
                                imageView2.setImageResource(R$drawable.share_page_main_ic_oshare_search);
                            }
                        } else {
                            ImageView imageView3 = this.V;
                            if (imageView3 != null) {
                                imageView3.setImageResource(R$drawable.main_ic_oshare_search);
                            }
                        }
                        M2();
                        if (csd.b(34)) {
                            TextView textView3 = this.R;
                            if (textView3 != null) {
                                textView3.setVisibility(8);
                            }
                            Group group3 = this.U;
                            if (group3 != null) {
                                group3.setVisibility(0);
                            }
                            L2();
                            TextView textView4 = this.S;
                            if (textView4 != null) {
                                textView4.setText(getString(R$string.main_oshare_new_open_oshare_brand_tip));
                            }
                        } else {
                            TextView textView5 = this.R;
                            if (textView5 != null) {
                                textView5.setVisibility(0);
                            }
                            Group group4 = this.U;
                            if (group4 != null) {
                                group4.setVisibility(8);
                            }
                        }
                        RecyclerView recyclerView2 = this.W;
                        if (recyclerView2 != null) {
                            recyclerView2.setVisibility(8);
                        }
                    } else {
                        Group group5 = this.U;
                        if (group5 != null) {
                            group5.setVisibility(8);
                        }
                        if (J2()) {
                            TextView textView6 = this.R;
                            if (textView6 != null) {
                                textView6.setVisibility(8);
                            }
                            View view4 = this.Q;
                            if (view4 != null) {
                                view4.setVisibility(0);
                            }
                            ImageView imageView4 = this.V;
                            if (imageView4 != null) {
                                imageView4.setImageResource(R$drawable.share_page_main_ic_oshare_search);
                            }
                            ImageView imageView5 = this.V;
                            if (imageView5 != null) {
                                imageView5.setVisibility(0);
                            }
                            L2();
                            Group group6 = this.U;
                            if (group6 != null) {
                                group6.setVisibility(0);
                            }
                            RecyclerView recyclerView3 = this.W;
                            if (recyclerView3 != null) {
                                recyclerView3.setVisibility(8);
                            }
                            TextView textView7 = this.S;
                            if (textView7 != null) {
                                if (csd.b(34)) {
                                    str = getString(R$string.main_oshare_new_open_oshare_brand_tip);
                                } else {
                                    FragmentActivity activity3 = getActivity();
                                    if (activity3 == null || (resources = activity3.getResources()) == null) {
                                        str = null;
                                    } else {
                                        str = resources.getQuantityString(R$plurals.main_oshare_search_oshare_find_count, arrayList.size(), Integer.valueOf(arrayList.size()));
                                    }
                                }
                                textView7.setText(str);
                            }
                        } else {
                            if (getContext() != null && this.W == null) {
                                View view5 = getView();
                                if (!(view5 == null || (viewStub = (ViewStub) view5.findViewById(R$id.device_list_stub)) == null || (inflate = viewStub.inflate()) == null)) {
                                    this.W = (RecyclerView) inflate.findViewById(R$id.devices_recycler_view);
                                }
                                Context requireContext = requireContext();
                                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                                a aVar = new a(this, requireContext);
                                this.O = aVar;
                                RecyclerView recyclerView4 = this.W;
                                if (recyclerView4 != null) {
                                    recyclerView4.setAdapter(aVar);
                                }
                                RecyclerView recyclerView5 = this.W;
                                if (recyclerView5 != null) {
                                    recyclerView5.setLayoutManager(new OShareDeviceLinearLayoutManager(getContext()));
                                }
                            }
                            View view6 = this.Q;
                            if (view6 != null) {
                                view6.setVisibility(8);
                            }
                            ImageView imageView6 = this.V;
                            if (imageView6 != null) {
                                imageView6.setVisibility(8);
                            }
                            TextView textView8 = this.R;
                            if (textView8 != null) {
                                textView8.setVisibility(8);
                            }
                            RecyclerView recyclerView6 = this.W;
                            if (recyclerView6 != null) {
                                recyclerView6.setVisibility(0);
                            }
                        }
                    }
                    xn.c(currentTimeMillis, new StringBuilder("updateOShareUI, time: "), "SendByOShareFragment", null);
                    return;
                }
            }
        }
        kg8.b("SendByOShareFragment", 3, "activity is destroyed or fragment is detached");
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        Set<fue> set;
        fue fue;
        Context applicationContext;
        Object obj;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        lsj<fue> lsj = this.G;
        boolean z = false;
        if (lsj != null) {
            AtomicInteger atomicInteger = lsj.h;
            set = lsj.h(false);
        } else {
            set = null;
        }
        String[] strArr = ShareUtils.f13714a;
        if (set != null) {
            Iterator<T> it = set.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (ShareUtils.m((fue) obj)) {
                    break;
                }
            }
            fue = (fue) obj;
        } else {
            fue = null;
        }
        if (fue != null) {
            z = true;
        }
        if (z) {
            kg8.e("SendByOShareFragment", "[doViewCreated] hasSupportSharePath=" + z, null);
            Context context = getContext();
            if (!(context == null || (applicationContext = context.getApplicationContext()) == null)) {
                this.F = new OShareServiceManager(applicationContext, y41.f12395a);
            }
            OShareServiceManager oShareServiceManager = this.F;
            if (oShareServiceManager != null) {
                oShareServiceManager.setCallback(this.a0);
            }
            StringBuilder a2 = ddo.a("[doViewCreated] hasSupportSharePath = ", z, " , oShareServiceManager = ");
            a2.append(this.F);
            kg8.e("SendByOShareFragment", a2.toString(), null);
        }
        N2();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.main_resolver_dialog_send_oshare_fragment;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        kg8.e("SendByOShareFragment", "onDestroy.", null);
        OShareServiceManager oShareServiceManager = this.F;
        if (oShareServiceManager != null) {
            oShareServiceManager.destroy();
        }
        OShareServiceManager oShareServiceManager2 = this.F;
        if (oShareServiceManager2 != null) {
            oShareServiceManager2.setCallback(null);
        }
        this.F = null;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        kg8.e("SendByOShareFragment", "onPause.", null);
        OShareServiceManager oShareServiceManager = this.F;
        if (oShareServiceManager != null) {
            oShareServiceManager.pause();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        kg8.e("SendByOShareFragment", "onResume.", null);
        OShareServiceManager oShareServiceManager = this.F;
        if (oShareServiceManager != null) {
            oShareServiceManager.resume();
        }
    }
}
