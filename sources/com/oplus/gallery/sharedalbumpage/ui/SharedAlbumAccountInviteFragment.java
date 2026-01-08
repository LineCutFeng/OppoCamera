package com.oplus.gallery.sharedalbumpage.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.util.Rfc822Token;
import android.text.util.Rfc822Tokenizer;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.MultiAutoCompleteTextView;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.em2;
import com.oplus.aiunit.vision.hz9;
import com.oplus.aiunit.vision.im2;
import com.oplus.aiunit.vision.jhk;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.mq1;
import com.oplus.aiunit.vision.rbk;
import com.oplus.aiunit.vision.sbk;
import com.oplus.aiunit.vision.t58;
import com.oplus.aiunit.vision.tbk;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tt0;
import com.oplus.aiunit.vision.ubk;
import com.oplus.aiunit.vision.vck;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wae;
import com.oplus.aiunit.vision.wbk;
import com.oplus.aiunit.vision.xbk;
import com.oplus.aiunit.vision.xek;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.ybk;
import com.oplus.aiunit.vision.yim;
import com.oplus.aiunit.vision.ynm;
import com.oplus.contacts.common.ContactParcelable;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.sidepane.ToolBarMarginAdjust;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$drawable;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$layout;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$menu;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$plurals;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$string;
import com.oplus.gallery.sharedalbumpage.push.SharedAlbumMessage;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumAccountInviteFragment;
import com.oplus.gallery.sharedalbumpage.ui.adapter.HistoryContactsAdapter;
import com.oplus.gallery.sharedalbumpage.ui.widget.ChipEditText;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumAccountInviteViewModel;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMainViewModel;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SharedAlbumAccountInviteFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/ui/SharedAlbumAccountInviteFragment;", "Lcom/oplus/gallery/sharedalbumpage/ui/BaseSharedAlbumFragment;", "Lcom/oplus/aiunit/vision/wae;", "<init>", "()V", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSharedAlbumAccountInviteFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumAccountInviteFragment.kt\ncom/oplus/gallery/sharedalbumpage/ui/SharedAlbumAccountInviteFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,420:1\n78#2,5:421\n56#2,3:426\n65#3,16:429\n93#3,3:445\n3792#4:448\n4307#4,2:449\n1549#5:451\n1620#5,3:452\n1549#5:455\n1620#5,3:456\n1855#5,2:459\n*S KotlinDebug\n*F\n+ 1 SharedAlbumAccountInviteFragment.kt\ncom/oplus/gallery/sharedalbumpage/ui/SharedAlbumAccountInviteFragment\n*L\n75#1:421,5\n76#1:426,3\n134#1:429,16\n134#1:445,3\n367#1:448\n367#1:449,2\n369#1:451\n369#1:452,3\n379#1:455\n379#1:456,3\n201#1:459,2\n*E\n"})
/* loaded from: classes10.dex */
public final class SharedAlbumAccountInviteFragment extends BaseSharedAlbumFragment implements wae {
    public static final /* synthetic */ int q0 = 0;
    public final Lazy d0 = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SharedAlbumMainViewModel.class), new Function0<ViewModelStore>(this) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumAccountInviteFragment$special$$inlined$activityViewModels$default$1
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelStore invoke() {
            return mq1.a(this.$this_activityViewModels, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new Function0<ViewModelProvider.Factory>(this) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumAccountInviteFragment$special$$inlined$activityViewModels$default$2
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelProvider.Factory invoke() {
            return t58.b(this.$this_activityViewModels, "requireActivity()");
        }
    });
    public final Lazy e0 = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SharedAlbumAccountInviteViewModel.class), new Function0<ViewModelStore>(new Function0<Fragment>(this) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumAccountInviteFragment$special$$inlined$viewModels$default$1
        final /* synthetic */ Fragment $this_viewModels;

        {
            this.$this_viewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Fragment invoke() {
            return this.$this_viewModels;
        }
    }) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumAccountInviteFragment$special$$inlined$viewModels$default$2
        final /* synthetic */ Function0 $ownerProducer;

        {
            this.$ownerProducer = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = ((ViewModelStoreOwner) this.$ownerProducer.invoke()).getViewModelStore();
            Intrinsics.checkNotNullExpressionValue(viewModelStore, "ownerProducer().viewModelStore");
            return viewModelStore;
        }
    }, null);
    public MenuItem f0;
    public View g0;
    public TextView h0;
    public ChipEditText i0;
    public ImageView j0;
    public TextView k0;
    public RecyclerView l0;
    public HistoryContactsAdapter m0;
    public HistoryContactsAdapter n0;
    public ActivityResultLauncher<String[]> o0;
    public ActivityResultLauncher<Intent> p0;

    /* compiled from: SharedAlbumAccountInviteFragment.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<List<? extends hz9>, Unit> {
        final /* synthetic */ SharedAlbumAccountInviteFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SharedAlbumAccountInviteFragment sharedAlbumAccountInviteFragment) {
            super(1);
            this.this$0 = sharedAlbumAccountInviteFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends hz9> list) {
            invoke((List<hz9>) list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<hz9> list) {
            HistoryContactsAdapter historyContactsAdapter = this.this$0.m0;
            if (historyContactsAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("historyContactsAdapter");
                historyContactsAdapter = null;
            }
            Intrinsics.checkNotNull(list);
            historyContactsAdapter.getClass();
            Intrinsics.checkNotNullParameter(list, "dataList");
            historyContactsAdapter.f15436a = list;
            historyContactsAdapter.notifyDataSetChanged();
        }
    }

    /* compiled from: SharedAlbumAccountInviteFragment.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<List<? extends hz9>, Unit> {
        final /* synthetic */ SharedAlbumAccountInviteFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(SharedAlbumAccountInviteFragment sharedAlbumAccountInviteFragment) {
            super(1);
            this.this$0 = sharedAlbumAccountInviteFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends hz9> list) {
            invoke((List<hz9>) list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<hz9> list) {
            HistoryContactsAdapter historyContactsAdapter = this.this$0.n0;
            if (historyContactsAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recommendContactsAdapter");
                historyContactsAdapter = null;
            }
            Intrinsics.checkNotNull(list);
            historyContactsAdapter.getClass();
            Intrinsics.checkNotNullParameter(list, "dataList");
            historyContactsAdapter.f15436a = list;
            historyContactsAdapter.notifyDataSetChanged();
        }
    }

    /* compiled from: SharedAlbumAccountInviteFragment.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ SharedAlbumAccountInviteFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SharedAlbumAccountInviteFragment sharedAlbumAccountInviteFragment) {
            super(1);
            this.this$0 = sharedAlbumAccountInviteFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool);
            return Unit.INSTANCE;
        }

        public final void invoke(Boolean bool) {
            if (!bool.booleanValue()) {
                kg8.K("SharedAlbumAccountInviteFragment", "onCreate is not login", null);
                vck.a(this.this$0);
            }
        }
    }

    /* compiled from: SharedAlbumAccountInviteFragment.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ SharedAlbumAccountInviteFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(SharedAlbumAccountInviteFragment sharedAlbumAccountInviteFragment) {
            super(1);
            this.this$0 = sharedAlbumAccountInviteFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool);
            return Unit.INSTANCE;
        }

        public final void invoke(Boolean bool) {
            if (!bool.booleanValue()) {
                kim.c(R$string.shared_album_state_enable);
                vck.a(this.this$0);
            }
        }
    }

    /* compiled from: SharedAlbumAccountInviteFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.ui.SharedAlbumAccountInviteFragment$onPushProcessor$1", f = "SharedAlbumAccountInviteFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SharedAlbumResponse $album;
        final /* synthetic */ SharedAlbumMessage $sharedAlbumMessage;
        int label;
        final /* synthetic */ SharedAlbumAccountInviteFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(SharedAlbumResponse sharedAlbumResponse, SharedAlbumAccountInviteFragment sharedAlbumAccountInviteFragment, SharedAlbumMessage sharedAlbumMessage, Continuation<? super f> continuation) {
            super(2, continuation);
            this.$album = sharedAlbumResponse;
            this.this$0 = sharedAlbumAccountInviteFragment;
            this.$sharedAlbumMessage = sharedAlbumMessage;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.$album, this.this$0, this.$sharedAlbumMessage, continuation);
        }

        /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARNING: Code restructure failed: missing block: B:29:0x008e, code lost:
            if (r5.equals("0022") == false) goto L_0x00ba;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:31:0x0097, code lost:
            if (r5.equals("0012") == false) goto L_0x00ba;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:32:0x009a, code lost:
            r5 = r4.this$0.getActivity();
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.activity.BaseActivity");
            r4 = r4.this$0.getClass().getName();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, "getName(...)");
            r0 = ((com.oplus.gallery.basebiz.uikit.activity.BaseActivity) r5).u(1, r4);
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r4.label
                if (r0 != 0) goto L_0x00c2
                kotlin.ResultKt.throwOnFailure(r5)
                com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse r5 = r4.$album
                java.lang.String r5 = r5.getAlbumId()
                if (r5 != 0) goto L_0x0014
                java.lang.String r5 = ""
            L_0x0014:
                int r0 = r5.length()
                if (r0 <= 0) goto L_0x001c
                r0 = 1
                goto L_0x001d
            L_0x001c:
                r0 = 0
            L_0x001d:
                if (r0 == 0) goto L_0x00bf
                com.oplus.gallery.sharedalbumpage.ui.SharedAlbumAccountInviteFragment r0 = r4.this$0
                int r1 = com.oplus.gallery.sharedalbumpage.ui.SharedAlbumAccountInviteFragment.q0
                com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumAccountInviteViewModel r0 = r0.D3()
                com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse r0 = r0.d
                java.lang.String r1 = "sharedAlbum"
                r2 = 0
                if (r0 == 0) goto L_0x002f
                goto L_0x0033
            L_0x002f:
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                r0 = r2
            L_0x0033:
                java.lang.String r0 = r0.getAlbumId()
                boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
                if (r5 == 0) goto L_0x00bf
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r0 = "onPushProcess, type:"
                r5.<init>(r0)
                com.oplus.gallery.sharedalbumpage.push.SharedAlbumMessage r0 = r4.$sharedAlbumMessage
                java.lang.String r0 = r0.getType()
                r5.append(r0)
                java.lang.String r5 = r5.toString()
                java.lang.String r0 = "SharedAlbumAccountInviteFragment"
                com.oplus.aiunit.vision.kg8.e(r0, r5, r2)
                com.oplus.gallery.sharedalbumpage.push.SharedAlbumMessage r5 = r4.$sharedAlbumMessage
                java.lang.String r5 = r5.getType()
                if (r5 == 0) goto L_0x00ba
                int r3 = r5.hashCode()
                switch(r3) {
                    case 1477665: goto L_0x0091;
                    case 1477696: goto L_0x0088;
                    case 1477697: goto L_0x0066;
                    default: goto L_0x0065;
                }
            L_0x0065:
                goto L_0x00ba
            L_0x0066:
                java.lang.String r3 = "0023"
                boolean r5 = r5.equals(r3)
                if (r5 != 0) goto L_0x006f
                goto L_0x00ba
            L_0x006f:
                com.oplus.gallery.sharedalbumpage.ui.SharedAlbumAccountInviteFragment r5 = r4.this$0
                com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumAccountInviteViewModel r5 = r5.D3()
                com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse r5 = r5.d
                if (r5 == 0) goto L_0x007b
                r2 = r5
                goto L_0x007e
            L_0x007b:
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            L_0x007e:
                com.oplus.gallery.sharedalbumpage.push.SharedAlbumMessage r4 = r4.$sharedAlbumMessage
                java.lang.String r4 = r4.getAlbumName()
                r2.setAlbumName(r4)
                goto L_0x00bf
            L_0x0088:
                java.lang.String r1 = "0022"
                boolean r5 = r5.equals(r1)
                if (r5 != 0) goto L_0x009a
                goto L_0x00ba
            L_0x0091:
                java.lang.String r1 = "0012"
                boolean r5 = r5.equals(r1)
                if (r5 != 0) goto L_0x009a
                goto L_0x00ba
            L_0x009a:
                com.oplus.gallery.sharedalbumpage.ui.SharedAlbumAccountInviteFragment r5 = r4.this$0
                androidx.fragment.app.FragmentActivity r5 = r5.getActivity()
                java.lang.String r0 = "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.activity.BaseActivity"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r0)
                com.oplus.gallery.basebiz.uikit.activity.BaseActivity r5 = (com.oplus.gallery.basebiz.uikit.activity.BaseActivity) r5
                com.oplus.gallery.sharedalbumpage.ui.SharedAlbumAccountInviteFragment r4 = r4.this$0
                java.lang.Class r4 = r4.getClass()
                java.lang.String r4 = r4.getName()
                java.lang.String r0 = "getName(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
                com.oplus.aiunit.vision.uaa.a.a(r5, r4)
                goto L_0x00bf
            L_0x00ba:
                java.lang.String r4 = "onPushProcess, do nothing"
                com.oplus.aiunit.vision.kg8.e(r0, r4, r2)
            L_0x00bf:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            L_0x00c2:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumAccountInviteFragment.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SharedAlbumAccountInviteFragment.kt */
    /* loaded from: classes10.dex */
    public static final class g implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f15422a;

        public g(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f15422a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f15422a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f15422a;
        }

        public final int hashCode() {
            return this.f15422a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f15422a.invoke(obj);
        }
    }

    public static final void B3(SharedAlbumAccountInviteFragment sharedAlbumAccountInviteFragment, hz9 hz9, boolean z) {
        String str;
        boolean z2;
        int i;
        int i2;
        int i3;
        Character ch;
        sharedAlbumAccountInviteFragment.getClass();
        if (z) {
            str = "recent";
        } else {
            str = "recommend";
        }
        Intrinsics.checkNotNullParameter(str, "button");
        ChipEditText chipEditText = null;
        tt0.h("2006021007", new jhk(str, null, null));
        ChipEditText chipEditText2 = sharedAlbumAccountInviteFragment.i0;
        if (chipEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recipientEdittext");
            chipEditText2 = null;
        }
        String str2 = hz9.f5287a;
        chipEditText2.getClass();
        Intrinsics.checkNotNullParameter(str2, "number");
        Editable text = chipEditText2.getText();
        int i4 = 0;
        if (text != null) {
            Rfc822Token[] rfc822TokenArr = Rfc822Tokenizer.tokenize(text);
            Intrinsics.checkNotNull(rfc822TokenArr);
            for (Rfc822Token rfc822Token : rfc822TokenArr) {
                if (Intrinsics.areEqual(rfc822Token.getAddress(), str2)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (!z2) {
            ChipEditText chipEditText3 = sharedAlbumAccountInviteFragment.i0;
            if (chipEditText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recipientEdittext");
                chipEditText3 = null;
            }
            if (chipEditText3.f15439a == null) {
                i = chipEditText3.getSelectionStart();
            } else {
                Editable text2 = chipEditText3.getText();
                int selectionStart = chipEditText3.getSelectionStart();
                MultiAutoCompleteTextView.Tokenizer tokenizer = chipEditText3.f15439a;
                if (tokenizer != null) {
                    i2 = tokenizer.findTokenStart(text2, selectionStart);
                } else {
                    i2 = 0;
                }
                MultiAutoCompleteTextView.Tokenizer tokenizer2 = chipEditText3.f15439a;
                if (tokenizer2 != null) {
                    i3 = tokenizer2.findTokenEnd(text2, i2);
                } else {
                    i3 = 0;
                }
                if (text2 != null) {
                    i4 = text2.length();
                }
                int i5 = i3 + 1;
                if (i4 > i5) {
                    if (text2 != null) {
                        ch = Character.valueOf(text2.charAt(i5));
                    } else {
                        ch = null;
                    }
                    if ((ch != null && ch.charValue() == ',') || (ch != null && ch.charValue() == ';')) {
                        i3 = i5;
                    }
                }
                if (text2 != null) {
                    text2.replace(i2, i3, "");
                }
                i = i2;
            }
            ChipEditText chipEditText4 = sharedAlbumAccountInviteFragment.i0;
            if (chipEditText4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recipientEdittext");
                chipEditText4 = null;
            }
            chipEditText4.a(i, hz9.b, hz9.f5287a);
            ChipEditText chipEditText5 = sharedAlbumAccountInviteFragment.i0;
            if (chipEditText5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recipientEdittext");
                chipEditText5 = null;
            }
            ChipEditText chipEditText6 = sharedAlbumAccountInviteFragment.i0;
            if (chipEditText6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recipientEdittext");
                chipEditText6 = null;
            }
            chipEditText5.setSelection(chipEditText6.getEditableText().length());
            ChipEditText chipEditText7 = sharedAlbumAccountInviteFragment.i0;
            if (chipEditText7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recipientEdittext");
            } else {
                chipEditText = chipEditText7;
            }
            chipEditText.requestFocus();
        }
    }

    public final boolean C3() {
        Context context = getContext();
        if (context == null || context.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.wae
    public final void D1(SharedAlbumMessage sharedAlbumMessage) {
        Intrinsics.checkNotNullParameter(sharedAlbumMessage, "sharedAlbumMessage");
        SharedAlbumResponse album = sharedAlbumMessage.getAlbum();
        if (album != null) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new f(album, this, sharedAlbumMessage, null), 2, null);
        }
    }

    public final SharedAlbumAccountInviteViewModel D3() {
        return (SharedAlbumAccountInviteViewModel) this.e0.getValue();
    }

    public final void E3() {
        InputMethodManager inputMethodManager;
        Object systemService = requireContext().getSystemService("input_method");
        ChipEditText chipEditText = null;
        if (systemService instanceof InputMethodManager) {
            inputMethodManager = (InputMethodManager) systemService;
        } else {
            inputMethodManager = null;
        }
        if (inputMethodManager != null) {
            ChipEditText chipEditText2 = this.i0;
            if (chipEditText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recipientEdittext");
            } else {
                chipEditText = chipEditText2;
            }
            inputMethodManager.hideSoftInputFromWindow(chipEditText.getWindowToken(), 0);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        Serializable serializable;
        SharedAlbumResponse sharedAlbumResponse;
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable("bundle_current_album");
        } else {
            serializable = null;
        }
        if (serializable instanceof SharedAlbumResponse) {
            sharedAlbumResponse = (SharedAlbumResponse) serializable;
        } else {
            sharedAlbumResponse = null;
        }
        if (sharedAlbumResponse != null) {
            str = sharedAlbumResponse.getAlbumId();
        } else {
            str = null;
        }
        if (str == null) {
            kg8.o("SharedAlbumAccountInviteFragment", "doViewCreated fail: album is null", null);
            requireActivity().onBackPressed();
            return;
        }
        SharedAlbumAccountInviteViewModel D3 = D3();
        D3.getClass();
        Intrinsics.checkNotNullParameter(sharedAlbumResponse, "<set-?>");
        D3.d = sharedAlbumResponse;
        this.o0 = registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.nbk
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                int i = SharedAlbumAccountInviteFragment.q0;
                SharedAlbumAccountInviteFragment sharedAlbumAccountInviteFragment = SharedAlbumAccountInviteFragment.this;
                Intrinsics.checkNotNullParameter(sharedAlbumAccountInviteFragment, "this$0");
                if (!Intrinsics.areEqual(((Map) obj).get("android.permission.READ_CONTACTS"), Boolean.TRUE)) {
                    sharedAlbumAccountInviteFragment.getClass();
                    AlertDialog create = new COUIAlertDialogBuilder(sharedAlbumAccountInviteFragment.requireContext()).mo84setTitle(R$string.shared_album_permission_request_read_contact).setMessage(R$string.shared_album_permission_request_read_contact_statement).setPositiveButton(com.oplus.gallery.basebiz.R$string.base_permission_setting, (DialogInterface.OnClickListener) new qmk(1, sharedAlbumAccountInviteFragment, "android.permission.READ_CONTACTS")).setNegativeButton(com.oplus.gallery.basebiz.R$string.base_permission_statement_cancel, (DialogInterface.OnClickListener) new pbk()).setCancelable(false).setOnKeyListener(new qbk()).create();
                    Intrinsics.checkNotNullExpressionValue(create, "create(...)");
                    FragmentActivity activity = sharedAlbumAccountInviteFragment.getActivity();
                    if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
                        create.show();
                    }
                }
            }
        });
        this.p0 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.obk
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                Intent data;
                boolean z;
                List<hz9> list;
                hz9 hz9;
                ActivityResult activityResult = (ActivityResult) obj;
                int i = SharedAlbumAccountInviteFragment.q0;
                SharedAlbumAccountInviteFragment sharedAlbumAccountInviteFragment = SharedAlbumAccountInviteFragment.this;
                Intrinsics.checkNotNullParameter(sharedAlbumAccountInviteFragment, "this$0");
                if (!(activityResult.getResultCode() != -1 || activityResult.getData() == null || (data = activityResult.getData()) == null)) {
                    sharedAlbumAccountInviteFragment.D3().getClass();
                    Intrinsics.checkNotNullParameter(data, "result");
                    ArrayList<Parcelable> parcelableArrayListExtra = data.getParcelableArrayListExtra("SELECTED_CONTACTS");
                    if (parcelableArrayListExtra == null || parcelableArrayListExtra.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        list = CollectionsKt.emptyList();
                    } else {
                        ArrayList arrayList = new ArrayList();
                        for (Parcelable parcelable : parcelableArrayListExtra) {
                            if (parcelable instanceof ContactParcelable) {
                                ContactParcelable contactParcelable = (ContactParcelable) parcelable;
                                String primaryPhone = contactParcelable.getPrimaryPhone();
                                Intrinsics.checkNotNullExpressionValue(primaryPhone, "getPrimaryPhone(...)");
                                hz9 = new hz9(primaryPhone, contactParcelable.getName());
                            } else if (parcelable instanceof com.coloros.contacts.common.ContactParcelable) {
                                com.coloros.contacts.common.ContactParcelable contactParcelable2 = (com.coloros.contacts.common.ContactParcelable) parcelable;
                                String primaryPhone2 = contactParcelable2.getPrimaryPhone();
                                Intrinsics.checkNotNullExpressionValue(primaryPhone2, "getPrimaryPhone(...)");
                                hz9 = new hz9(primaryPhone2, contactParcelable2.getName());
                            } else {
                                hz9 = null;
                            }
                            if (hz9 != null) {
                                arrayList.add(hz9);
                            }
                        }
                        list = arrayList;
                    }
                    for (hz9 hz92 : list) {
                        String str2 = hz92.b;
                        String str3 = hz92.f5287a;
                        if (str2 != null && !Intrinsics.areEqual(str2, str3)) {
                            Map<String, String> map = lxh.f6957a;
                            Intrinsics.checkNotNullParameter(str2, "name");
                            nxh.f("name", str2, ixh.INSTANCE);
                        }
                        ChipEditText chipEditText = sharedAlbumAccountInviteFragment.i0;
                        if (chipEditText == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("recipientEdittext");
                            chipEditText = null;
                        }
                        int i2 = ChipEditText.e;
                        chipEditText.a(-1, str2, str3);
                        ChipEditText chipEditText2 = sharedAlbumAccountInviteFragment.i0;
                        if (chipEditText2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("recipientEdittext");
                            chipEditText2 = null;
                        }
                        ChipEditText chipEditText3 = sharedAlbumAccountInviteFragment.i0;
                        if (chipEditText3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("recipientEdittext");
                            chipEditText3 = null;
                        }
                        chipEditText2.setSelection(chipEditText3.getEditableText().length());
                        ChipEditText chipEditText4 = sharedAlbumAccountInviteFragment.i0;
                        if (chipEditText4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("recipientEdittext");
                            chipEditText4 = null;
                        }
                        chipEditText4.requestFocus();
                    }
                }
            }
        });
        if (!C3()) {
            kg8.e("SharedAlbumAccountInviteFragment", "reqContactsPermissions call", null);
            ActivityResultLauncher<String[]> activityResultLauncher = this.o0;
            if (activityResultLauncher != null) {
                activityResultLauncher.launch(new String[]{"android.permission.READ_CONTACTS"});
            }
        }
        View findViewById = view.findViewById(R$id.divider);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.g0 = findViewById;
        this.F = (COUIToolbar) view.findViewById(com.oplus.gallery.cloudsyncpage.sharedalbum.R$id.toolbar);
        View findViewById2 = view.findViewById(com.oplus.gallery.cloudsyncpage.sharedalbum.R$id.tv_hint);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.h0 = (TextView) findViewById2;
        View findViewById3 = view.findViewById(com.oplus.gallery.cloudsyncpage.sharedalbum.R$id.recipient_edittext);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        this.i0 = (ChipEditText) findViewById3;
        View findViewById4 = view.findViewById(com.oplus.gallery.cloudsyncpage.sharedalbum.R$id.iv_add_member);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
        this.j0 = (ImageView) findViewById4;
        View findViewById5 = view.findViewById(com.oplus.gallery.cloudsyncpage.sharedalbum.R$id.tv_history_title);
        Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(...)");
        this.k0 = (TextView) findViewById5;
        View findViewById6 = view.findViewById(com.oplus.gallery.cloudsyncpage.sharedalbum.R$id.rv_history_contacts);
        Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(...)");
        this.l0 = (RecyclerView) findViewById6;
        yim.b(this, true, 2, null, null, 28);
        COUIToolbar cOUIToolbar = this.F;
        if (cOUIToolbar != null) {
            ToolBarMarginAdjust toolBarMarginAdjust = this.Z;
            if (toolBarMarginAdjust != null) {
                toolBarMarginAdjust.v(cOUIToolbar);
            }
            cOUIToolbar.setNavigationIcon(R$drawable.ic_shared_album_home_close);
            cOUIToolbar.setNavigationOnClickListener(new im2(this, 3));
        }
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        ActionBar supportActionBar = ((AppCompatActivity) activity).getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setTitle(R$string.shared_album_add_shared_members);
        }
        View view2 = this.g0;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("divider");
            view2 = null;
        }
        view2.setVisibility(8);
        HistoryContactsAdapter historyContactsAdapter = new HistoryContactsAdapter();
        historyContactsAdapter.b = new rbk(this);
        this.m0 = historyContactsAdapter;
        HistoryContactsAdapter historyContactsAdapter2 = new HistoryContactsAdapter();
        historyContactsAdapter2.b = new sbk(this);
        this.n0 = historyContactsAdapter2;
        RecyclerView recyclerView = this.l0;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvHistoryContacts");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        RecyclerView recyclerView2 = this.l0;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvHistoryContacts");
            recyclerView2 = null;
        }
        HistoryContactsAdapter historyContactsAdapter3 = this.m0;
        if (historyContactsAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("historyContactsAdapter");
            historyContactsAdapter3 = null;
        }
        recyclerView2.setAdapter(historyContactsAdapter3);
        ChipEditText chipEditText = this.i0;
        if (chipEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recipientEdittext");
            chipEditText = null;
        }
        chipEditText.addTextChangedListener(new a(this));
        ChipEditText chipEditText2 = this.i0;
        if (chipEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recipientEdittext");
            chipEditText2 = null;
        }
        chipEditText2.setTokenizer(new ChipEditText.b());
        ImageView imageView = this.j0;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAddMember");
            imageView = null;
        }
        imageView.setOnClickListener(new em2(this, 4));
        SharedAlbumAccountInviteViewModel D32 = D3();
        D32.getClass();
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new xbk(D32, null), 2, null);
        xek xek = xek.f12082a;
        xek.b(this);
        D3().i.observe(this, new g(new b(this)));
        D3().j.observe(this, new g(new c(this)));
        D3().h.observe(this, new g(new tbk(this)));
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.fragment_shared_album_account_invite;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Lazy lazy = this.d0;
        ((SharedAlbumMainViewModel) lazy.getValue()).d.observe(this, new g(new d(this)));
        ((SharedAlbumMainViewModel) lazy.getValue()).D().observe(this, new g(new e(this)));
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        boolean z;
        MenuItem menuItem;
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        menu.clear();
        menuInflater.inflate(R$menu.shared_album_add_member_menu, menu);
        this.f0 = menu.findItem(com.oplus.gallery.cloudsyncpage.sharedalbum.R$id.add_member_done);
        ChipEditText chipEditText = this.i0;
        if (chipEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recipientEdittext");
            chipEditText = null;
        }
        Editable text = chipEditText.getText();
        if (text == null || text.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z && (menuItem = this.f0) != null) {
            menuItem.setEnabled(true);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        xek xek = xek.f12082a;
        xek.c(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ActivityResultLauncher<String[]> activityResultLauncher = this.o0;
        if (activityResultLauncher != null) {
            activityResultLauncher.unregister();
        }
        this.o0 = null;
        ActivityResultLauncher<Intent> activityResultLauncher2 = this.p0;
        if (activityResultLauncher2 != null) {
            activityResultLauncher2.unregister();
        }
        this.p0 = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        ArrayList<hz9> arrayList;
        boolean z;
        Intrinsics.checkNotNullParameter(menuItem, MapController.ITEM_LAYER_TAG);
        if (menuItem.getItemId() != com.oplus.gallery.cloudsyncpage.sharedalbum.R$id.add_member_done) {
            return super.onOptionsItemSelected(menuItem);
        }
        ChipEditText chipEditText = this.i0;
        if (chipEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recipientEdittext");
            chipEditText = null;
        }
        chipEditText.c();
        if (!NetworkMonitor.d) {
            kim.g(R$string.shared_album_no_network_connection_no_invitation);
        } else {
            ChipEditText chipEditText2 = this.i0;
            if (chipEditText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recipientEdittext");
                chipEditText2 = null;
            }
            Rfc822Token[] tokenized = chipEditText2.getTokenized();
            boolean z2 = false;
            if (tokenized != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Rfc822Token rfc822Token : tokenized) {
                    String address = rfc822Token.getAddress();
                    if (address == null || address.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        arrayList2.add(rfc822Token);
                    }
                }
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    Rfc822Token rfc822Token2 = (Rfc822Token) it.next();
                    String address2 = rfc822Token2.getAddress();
                    if (address2 == null) {
                        address2 = "";
                    }
                    Intrinsics.checkNotNull(address2);
                    arrayList.add(new hz9(address2, rfc822Token2.getName()));
                }
            } else {
                arrayList = null;
            }
            if (arrayList == null || arrayList.isEmpty()) {
                z2 = true;
            }
            if (z2) {
                kg8.K("SharedAlbumAccountInviteFragment", "inviteMember, contacts is empty", null);
            } else {
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                for (hz9 hz9 : arrayList) {
                    arrayList3.add(hz9.f5287a);
                }
                SharedAlbumAccountInviteViewModel D3 = D3();
                HashSet hashSet = new HashSet(arrayList3);
                D3.getClass();
                Intrinsics.checkNotNullParameter(hashSet, "phones");
                int size = hashSet.size();
                int C = SharedAlbumAccountInviteViewModel.C();
                int size2 = hashSet.size();
                y41 y41 = y41.f12395a;
                if (size2 > C) {
                    Integer valueOf = Integer.valueOf(size);
                    Intrinsics.checkNotNullParameter("confirm", "button");
                    ynm.c(kom.b, "2006021007", "2006021", null, false, new jhk("confirm", valueOf, "fail_02"), 12);
                    kim.h(D3.f15453a.getResources().getQuantityString(R$plurals.shared_album_single_most_invita, C, Integer.valueOf(C)));
                } else {
                    SharedAlbumResponse sharedAlbumResponse = D3.d;
                    if (sharedAlbumResponse == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sharedAlbum");
                        sharedAlbumResponse = null;
                    }
                    String albumId = sharedAlbumResponse.getAlbumId();
                    if (albumId != null) {
                        Job unused = BuildersKt__Builders_commonKt.launch$default(y41, Dispatchers.getIO(), null, new ubk(D3, albumId, hashSet, size, null), 2, null);
                    }
                }
                SharedAlbumAccountInviteViewModel D32 = D3();
                D32.getClass();
                Intrinsics.checkNotNullParameter(arrayList, "contacts");
                Job unused2 = BuildersKt__Builders_commonKt.launch$default(y41, Dispatchers.getIO(), null, new ybk(D32, arrayList, null), 2, null);
            }
        }
        return true;
    }

    /* compiled from: TextView.kt */
    @SourceDebugExtension({"SMAP\nTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$textWatcher$1\n+ 2 SharedAlbumAccountInviteFragment.kt\ncom/oplus/gallery/sharedalbumpage/ui/SharedAlbumAccountInviteFragment\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$1\n+ 4 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$2\n*L\n1#1,97:1\n135#2,14:98\n71#3:112\n77#4:113\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ SharedAlbumAccountInviteFragment f15421a;

        public a(SharedAlbumAccountInviteFragment sharedAlbumAccountInviteFragment) {
            this.f15421a = sharedAlbumAccountInviteFragment;
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            boolean z;
            int i;
            boolean z2;
            SharedAlbumAccountInviteFragment sharedAlbumAccountInviteFragment = this.f15421a;
            TextView textView = sharedAlbumAccountInviteFragment.h0;
            HistoryContactsAdapter historyContactsAdapter = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvHint");
                textView = null;
            }
            boolean z3 = true;
            if (editable == null || editable.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
            MenuItem menuItem = sharedAlbumAccountInviteFragment.f0;
            if (menuItem != null) {
                if (StringsKt.trim((CharSequence) String.valueOf(editable)).toString().length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                menuItem.setEnabled(z2);
            }
            ChipEditText chipEditText = sharedAlbumAccountInviteFragment.i0;
            if (chipEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recipientEdittext");
                chipEditText = null;
            }
            String currentInputText = chipEditText.getCurrentInputText();
            if (!(currentInputText == null || currentInputText.length() == 0)) {
                z3 = false;
            }
            y41 y41 = y41.f12395a;
            if (z3) {
                TextView textView2 = sharedAlbumAccountInviteFragment.k0;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvHistoryTitle");
                    textView2 = null;
                }
                textView2.setVisibility(0);
                SharedAlbumAccountInviteViewModel D3 = sharedAlbumAccountInviteFragment.D3();
                D3.getClass();
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41, Dispatchers.getIO(), null, new xbk(D3, null), 2, null);
                RecyclerView recyclerView = sharedAlbumAccountInviteFragment.l0;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvHistoryContacts");
                    recyclerView = null;
                }
                HistoryContactsAdapter historyContactsAdapter2 = sharedAlbumAccountInviteFragment.m0;
                if (historyContactsAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("historyContactsAdapter");
                } else {
                    historyContactsAdapter = historyContactsAdapter2;
                }
                recyclerView.setAdapter(historyContactsAdapter);
                return;
            }
            TextView textView3 = sharedAlbumAccountInviteFragment.k0;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvHistoryTitle");
                textView3 = null;
            }
            textView3.setVisibility(8);
            if (sharedAlbumAccountInviteFragment.C3()) {
                SharedAlbumAccountInviteViewModel D32 = sharedAlbumAccountInviteFragment.D3();
                D32.getClass();
                Intrinsics.checkNotNullParameter(currentInputText, AIAskManager.KEY_QUERY);
                Job unused2 = BuildersKt__Builders_commonKt.launch$default(y41, Dispatchers.getIO(), null, new wbk(D32, currentInputText, null), 2, null);
            }
            RecyclerView recyclerView2 = sharedAlbumAccountInviteFragment.l0;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvHistoryContacts");
                recyclerView2 = null;
            }
            HistoryContactsAdapter historyContactsAdapter3 = sharedAlbumAccountInviteFragment.n0;
            if (historyContactsAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recommendContactsAdapter");
            } else {
                historyContactsAdapter = historyContactsAdapter3;
            }
            recyclerView2.setAdapter(historyContactsAdapter);
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}
