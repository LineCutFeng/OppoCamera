package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.oplus.gallery.albumsetpage.R$id;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.albumset.view.MediaAlbumSetView;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: AllAlbumSetFooterViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class uo0 extends bob<uln> {
    public static final /* synthetic */ int m = 0;
    public final LifecycleCoroutineScope f;
    public List<thc> g;
    public Function2<? super Integer, ? super Integer, Unit> h;
    public MediaAlbumSetView i;
    public thc j;
    public thc k;
    public thc l;

    /* compiled from: AllAlbumSetFooterViewDataBinding.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.ui.AllAlbumSetFooterViewDataBinding$updateRecycleEntry$1$1$1$1", f = "AllAlbumSetFooterViewDataBinding.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ thc $it;
        final /* synthetic */ uo0 $this_runCatching;
        final /* synthetic */ Pair<Integer, Integer> $typeIndexCount;
        int label;

        /* compiled from: AllAlbumSetFooterViewDataBinding.kt */
        @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.ui.AllAlbumSetFooterViewDataBinding$updateRecycleEntry$1$1$1$1$1", f = "AllAlbumSetFooterViewDataBinding.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.uo0$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0491a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ thc $it;
            final /* synthetic */ boolean $needVerifyPassword;
            final /* synthetic */ uo0 $this_runCatching;
            final /* synthetic */ Pair<Integer, Integer> $typeIndexCount;
            int label;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0491a(thc thc, boolean z, Pair<Integer, Integer> pair, uo0 uo0, Continuation<? super C0491a> continuation) {
                super(2, continuation);
                this.$it = thc;
                this.$needVerifyPassword = z;
                this.$typeIndexCount = pair;
                this.$this_runCatching = uo0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0491a(this.$it, this.$needVerifyPassword, this.$typeIndexCount, this.$this_runCatching, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    thc thc = this.$it;
                    boolean z = this.$needVerifyPassword;
                    thc.g = !z;
                    thc.i = z;
                    thc.c = this.$typeIndexCount.getFirst().intValue();
                    this.$it.f = this.$typeIndexCount.getSecond().intValue();
                    kg8.b("VirtualAlbumFooterViewDataBinding", 3, "updateRecycleEntry fileCount=" + this.$it + ".fileCount");
                    MediaAlbumSetView mediaAlbumSetView = this.$this_runCatching.i;
                    if (mediaAlbumSetView != null) {
                        mediaAlbumSetView.f(this.$it);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0491a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(uo0 uo0, thc thc, Pair<Integer, Integer> pair, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$this_runCatching = uo0;
            this.$it = thc;
            this.$typeIndexCount = pair;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$this_runCatching, this.$it, this.$typeIndexCount, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                uo0 uo0 = this.$this_runCatching;
                int i2 = uo0.m;
                boolean d = kh0.d(uo0.f4837a);
                MainCoroutineDispatcher main = Dispatchers.getMain();
                C0491a aVar = new C0491a(this.$it, d, this.$typeIndexCount, this.$this_runCatching, null);
                this.label = 1;
                if (BuildersKt.withContext(main, aVar, this) == coroutine_suspended) {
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
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AllAlbumSetFooterViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "lifecycleScope launch fail";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uo0(Context context, LifecycleCoroutineScope lifecycleCoroutineScope) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleCoroutineScope, "lifecycleScope");
        this.f = lifecycleCoroutineScope;
        kg8.e("VirtualAlbumFooterViewDataBinding", "init", null);
        View inflate = LayoutInflater.from(context).inflate(R$layout.main_fragment_all_album_set_footer, (ViewGroup) null, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        p(inflate);
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final gy1 c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this;
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final void e(BaseViewHolder baseViewHolder, int i, uln uln) {
        String str;
        MediaAlbumSetView mediaAlbumSetView;
        MediaAlbumSetView mediaAlbumSetView2;
        MediaAlbumSetView mediaAlbumSetView3;
        MediaAlbumSetView mediaAlbumSetView4;
        BaseListViewHolder baseListViewHolder = (BaseListViewHolder) baseViewHolder;
        Intrinsics.checkNotNullParameter(baseListViewHolder, "itemViewHolder");
        View view = baseListViewHolder.f15517a;
        MediaAlbumSetView mediaAlbumSetView5 = (MediaAlbumSetView) view.findViewById(R$id.main_fragment_all_album_set_footer_view);
        this.i = mediaAlbumSetView5;
        if (mediaAlbumSetView5 != null) {
            mediaAlbumSetView5.setOnClickCallback(new to0(this));
        }
        StringBuilder a2 = be8.a("onBindViewHolder. position=", i, ", viewData=");
        if (uln != null) {
            str = uln.getId();
        } else {
            str = null;
        }
        a2.append(str);
        a2.append(" mediaAlbumSetView=");
        a2.append(this.i);
        kg8.e("VirtualAlbumFooterViewDataBinding", a2.toString(), null);
        thc thc = this.j;
        if (!(thc == null || (mediaAlbumSetView4 = this.i) == null)) {
            mediaAlbumSetView4.g(thc);
        }
        thc thc2 = this.l;
        if (!(thc2 == null || (mediaAlbumSetView3 = this.i) == null)) {
            mediaAlbumSetView3.e(thc2);
        }
        thc thc3 = this.k;
        if (!(thc3 == null || (mediaAlbumSetView2 = this.i) == null)) {
            mediaAlbumSetView2.f(thc3);
        }
        List<thc> list = this.g;
        if (!(list == null || (mediaAlbumSetView = this.i) == null)) {
            mediaAlbumSetView.c(list);
        }
        view.animate().setUpdateListener(new so0(this, 0));
    }

    @Override // com.oplus.aiunit.vision.bob
    public final View j(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View inflate = LayoutInflater.from(context).inflate(R$layout.main_fragment_all_album_set_footer, (ViewGroup) null, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        p(inflate);
        return i();
    }

    @Override // com.oplus.aiunit.vision.bob
    public final void l() {
        i().setEnabled(false);
        MediaAlbumSetView mediaAlbumSetView = this.i;
        if (mediaAlbumSetView != null) {
            mediaAlbumSetView.setViewEnable(!rmn.b(h()));
        }
    }

    public final void q() {
        if (this.k == null) {
            this.k = new thc(R$drawable.main_ic_list_delete, R$string.main_title_recycle, 0, 0, 2044);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void r(List<thc> list) {
        Intrinsics.checkNotNullParameter(list, "updateAlbumSet");
        kg8.e("VirtualAlbumFooterViewDataBinding", "updateAlbumSet mediaAlbumSetView=" + this.i + " updateAlbumSet=" + list, null);
        q();
        this.g = list;
        MediaAlbumSetView mediaAlbumSetView = this.i;
        if (mediaAlbumSetView != null) {
            mediaAlbumSetView.c(list);
        }
    }

    public final void s(thc thc) {
        kg8.e("VirtualAlbumFooterViewDataBinding", "updateSafeBoxEntry : " + thc, null);
        this.l = thc;
        MediaAlbumSetView mediaAlbumSetView = this.i;
        if (mediaAlbumSetView != null) {
            mediaAlbumSetView.e(thc);
        }
    }

    public final void t(Pair<Integer, Integer> pair) {
        Object obj;
        Result r10;
        if (pair != null) {
            q();
            thc thc = this.k;
            if (thc != null) {
                try {
                    Result.Companion companion = Result.Companion;
                    obj = Result.m99constructorimpl(BuildersKt__Builders_commonKt.launch$default(this.f, tfj.b(Dispatchers.INSTANCE), null, new a(this, thc, pair, null), 2, null));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r1 = Result.m102exceptionOrNullimpl(obj);
                if (r1 != null) {
                    kg8.q("VirtualAlbumFooterViewDataBinding", r1, b.INSTANCE);
                }
                r10 = Result.m98boximpl(obj);
            } else {
                r10 = null;
            }
            if (r10 != null) {
                return;
            }
        }
        this.k = null;
        MediaAlbumSetView mediaAlbumSetView = this.i;
        if (mediaAlbumSetView != null) {
            mediaAlbumSetView.f(null);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void u(thc thc) {
        Intrinsics.checkNotNullParameter(thc, TrackHelper.KEY_ENTRY);
        kg8.e("VirtualAlbumFooterViewDataBinding", "updateSafeBoxEntry : " + thc, null);
        this.j = thc;
        MediaAlbumSetView mediaAlbumSetView = this.i;
        if (mediaAlbumSetView != null) {
            mediaAlbumSetView.g(thc);
        }
    }
}
