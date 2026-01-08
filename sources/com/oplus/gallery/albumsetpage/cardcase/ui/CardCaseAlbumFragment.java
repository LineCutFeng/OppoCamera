package com.oplus.gallery.albumsetpage.cardcase.ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.chip.COUIChip;
import com.coui.appcompat.chip.COUIChipGroup;
import com.coui.appcompat.emptyview.COUIEmptyStateView;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.scrollview.COUIHorizontalScrollView;
import com.google.android.material.appbar.AppBarLayout;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.f53;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.g53;
import com.oplus.aiunit.vision.g8d;
import com.oplus.aiunit.vision.h53;
import com.oplus.aiunit.vision.i53;
import com.oplus.aiunit.vision.im7;
import com.oplus.aiunit.vision.j53;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.jxc;
import com.oplus.aiunit.vision.k53;
import com.oplus.aiunit.vision.k63;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.lsj;
import com.oplus.aiunit.vision.m53;
import com.oplus.aiunit.vision.m63;
import com.oplus.aiunit.vision.m6m;
import com.oplus.aiunit.vision.o63;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.q63;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.t1l;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.uue;
import com.oplus.aiunit.vision.vbb;
import com.oplus.aiunit.vision.w63;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.y53;
import com.oplus.aiunit.vision.ynm;
import com.oplus.aiunit.vision.yt4;
import com.oplus.aiunit.vision.yw4;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.zu5;
import com.oplus.gallery.albumsetpage.R$id;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.cardcase.viewmodel.CardCaseAlbumViewModel;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$raw;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import com.oplus.gallery.business_lib.cardcase.data.CardCaseType;
import com.oplus.gallery.business_lib.model.selection.NotifyState;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment;
import com.oplus.gallery.business_lib.viewmodel.AlbumViewModel;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CardCaseAlbumFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/albumsetpage/cardcase/ui/CardCaseAlbumFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BaseAlbumFragment;", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCardCaseAlbumFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardCaseAlbumFragment.kt\ncom/oplus/gallery/albumsetpage/cardcase/ui/CardCaseAlbumFragment\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Uri.kt\nandroidx/core/net/UriKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n+ 7 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,666:1\n657#1:669\n657#1:684\n657#1:685\n215#2,2:667\n1#3:670\n29#4:671\n1549#5:672\n1620#5,3:673\n766#5:681\n857#5,2:682\n26#6:676\n11065#7:677\n11400#7,3:678\n*S KotlinDebug\n*F\n+ 1 CardCaseAlbumFragment.kt\ncom/oplus/gallery/albumsetpage/cardcase/ui/CardCaseAlbumFragment\n*L\n173#1:669\n646#1:684\n647#1:685\n167#1:667,2\n425#1:671\n469#1:672\n469#1:673,3\n522#1:681\n522#1:682,2\n520#1:676\n521#1:677\n521#1:678,3\n*E\n"})
/* loaded from: classes8.dex */
public final class CardCaseAlbumFragment extends BaseAlbumFragment {
    public static final /* synthetic */ int h2 = 0;
    public boolean S1;
    public b U1;
    public y53 V1;
    public PanelDialog W1;
    public COUIHorizontalScrollView X1;
    public COUIChipGroup Y1;
    public MenuItem a2;
    public CardCaseAlbumViewModel b2;
    public String c2;
    public boolean d2;
    public boolean T1 = true;
    public final LinkedHashMap Z1 = new LinkedHashMap();
    public final boolean e2 = bq4.e("feature_is_support_health_classify", false, 6);
    public final boolean f2 = true;
    public final g53 g2 = new g53(this);

    /* compiled from: CardCaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13350a;

        static {
            int[] iArr = new int[CardCaseType.values().length];
            try {
                iArr[CardCaseType.HEALTHCARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CardCaseType.CERTIFICATES_AND_TICKETS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CardCaseType.ALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f13350a = iArr;
        }
    }

    /* compiled from: CardCaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "chipGroupCheckedStateChangeListener checkedIds is null";
        }
    }

    /* compiled from: CardCaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function1<g8d, Unit> {
        final /* synthetic */ CardCaseAlbumFragment this$0;

        /* compiled from: CardCaseAlbumFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ g8d $movableCardCaseInfo;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(g8d g8d) {
                super(0);
                this.$movableCardCaseInfo = g8d;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onPostRegisterLiveDataObserver: movableCardCaseInfo=" + this.$movableCardCaseInfo;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(CardCaseAlbumFragment cardCaseAlbumFragment) {
            super(1);
            this.this$0 = cardCaseAlbumFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(g8d g8d) {
            invoke(g8d);
            return Unit.INSTANCE;
        }

        public final void invoke(g8d g8d) {
            String str;
            kg8.c("CardCaseAlbumFragment", 3, new a(g8d));
            View view = this.this$0.getView();
            Unit unit = null;
            Context context = view != null ? view.getContext() : null;
            if (context != null) {
                if (g8d != null) {
                    CardCaseAlbumFragment cardCaseAlbumFragment = this.this$0;
                    Intrinsics.checkNotNullParameter(context, "context");
                    int i = g8d.c;
                    int i2 = g8d.d;
                    int i3 = g8d.e;
                    int i4 = g8d.f;
                    ArrayList<String> b = w63.b(context, i, i2, i3, i4);
                    int i5 = i + i2 + i3 + i4;
                    int size = b.size();
                    boolean z = true;
                    if (size == 1) {
                        str = context.getResources().getQuantityString(R$plurals.base_have_one_type_card_tips, i5, b.get(0));
                        Intrinsics.checkNotNull(str);
                    } else if (size == 2) {
                        str = context.getResources().getString(R$string.base_have_two_type_card_tips, b.get(0), b.get(1));
                        Intrinsics.checkNotNull(str);
                    } else if (size == 3) {
                        str = context.getResources().getString(R$string.base_have_three_type_card_tips, b.get(0), b.get(1), b.get(2));
                        Intrinsics.checkNotNull(str);
                    } else if (size != 4) {
                        kg8.e("CardCaseUtils", "generateGuideText, no movable card, return empty string here!", null);
                        str = "";
                    } else {
                        str = context.getResources().getString(R$string.base_have_four_type_card_tips, b.get(0), b.get(1), b.get(2), b.get(3));
                        Intrinsics.checkNotNull(str);
                    }
                    cardCaseAlbumFragment.V1 = new y53(i, i2, i3, i4);
                    if (!(str.length() > 0) || !g8d.f4466a) {
                        z = false;
                    }
                    cardCaseAlbumFragment.S1 = z;
                    cardCaseAlbumFragment.c2 = str;
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    this.this$0.S1 = false;
                }
                CardCaseAlbumFragment cardCaseAlbumFragment2 = this.this$0;
                int i6 = CardCaseAlbumFragment.h2;
                cardCaseAlbumFragment2.l5();
            }
        }
    }

    /* compiled from: CardCaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ CardCaseAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(CardCaseAlbumFragment cardCaseAlbumFragment) {
            super(1);
            this.this$0 = cardCaseAlbumFragment;
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$0(CardCaseAlbumFragment cardCaseAlbumFragment) {
            Intrinsics.checkNotNullParameter(cardCaseAlbumFragment, "this$0");
            int i = CardCaseAlbumFragment.h2;
            cardCaseAlbumFragment.l5();
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num);
            return Unit.INSTANCE;
        }

        public final void invoke(Integer num) {
            View view = this.this$0.getView();
            if (view != null) {
                view.post(new im7(this.this$0, 3));
            }
        }
    }

    /* compiled from: CardCaseAlbumFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.cardcase.ui.CardCaseAlbumFragment$onSelectionChange$1$1", f = "CardCaseAlbumFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseListAdapter<vbb> $this_apply;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(BaseListAdapter<vbb> baseListAdapter, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$this_apply = baseListAdapter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.$this_apply, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                BaseListAdapter<vbb> baseListAdapter = this.$this_apply;
                baseListAdapter.notifyItemRangeChanged(baseListAdapter.L(), this.$this_apply.F());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: CardCaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function1<List<? extends fue>, Unit> {
        final /* synthetic */ CardCaseAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(CardCaseAlbumFragment cardCaseAlbumFragment) {
            super(1);
            this.this$0 = cardCaseAlbumFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list) {
            invoke((List<fue>) list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<fue> list) {
            Intrinsics.checkNotNullParameter(list, "it");
            CardCaseAlbumFragment cardCaseAlbumFragment = this.this$0;
            int i = CardCaseAlbumFragment.h2;
            cardCaseAlbumFragment.getClass();
            if (!list.isEmpty()) {
                Bundle bundle = new Bundle();
                List<fue> list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                for (fue fue : list2) {
                    arrayList.add(fue.b);
                }
                ArrayList<String> arrayList2 = new ArrayList<>(arrayList);
                bundle.putString("path_str", t1l.w0.c(arrayList2.toString().hashCode()).toString());
                bundle.putStringArrayList("KEY_ID_LIST", arrayList2);
                bundle.putInt("KEY_MEDIA_TYPE_SUPPORT", 1);
                bundle.putInt("KEY_ORDER_TYPE", 2);
                lsj<fue> a2 = uue.c.a(-1);
                a2.m(CollectionsKt.toSet(list2));
                Context context = cardCaseAlbumFragment.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                Bundle createBundle = new SelectInputData(1, true, false, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, cardCaseAlbumFragment.getResources().getString(R$string.base_card_case_dialog_select_photo), a2.f6904a, Integer.valueOf(m6m.d(0)), null, null, "/Local/IdListAlbum", bundle, "from_gallery", null, false, 0, 0, false, false, 132325364, null).createBundle();
                createBundle.putString("request_key", "cardCaseAlbumSelect.requestKey");
                Unit unit = Unit.INSTANCE;
                PanelDialog panelDialog = (PanelDialog) k53.a(supportFragmentManager, createBundle, new pkh("router://main/selection_panel_dialog"), 8);
                if (panelDialog != null) {
                    panelDialog.setFinalNavColorAfterDismiss(PanelFragment.getPanelFinalNavColor(cardCaseAlbumFragment.getActivity(), true));
                    panelDialog.R1("cardCaseAlbumSelect.requestKey", new h53(cardCaseAlbumFragment, list));
                } else {
                    panelDialog = null;
                }
                cardCaseAlbumFragment.W1 = panelDialog;
            }
        }
    }

    /* compiled from: CardCaseAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class g implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13351a;

        public g(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f13351a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13351a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13351a;
        }

        public final int hashCode() {
            return this.f13351a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13351a.invoke(obj);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.aiunit.vision.kma
    public final void H(SidePaneState sidePaneState) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        super.H(sidePaneState);
        j5();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final boolean N3() {
        return false;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final jlb U3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        jlb U3 = super.U3(context);
        U3.f5942a = 1;
        RectF rectF = U3.g;
        rectF.top = context.getResources().getDimension(R$dimen.main_memories_detail_fragment_item_padding_top);
        rectF.bottom = context.getResources().getDimension(R$dimen.main_memories_detail_fragment_item_padding_bottom);
        return U3;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment
    public final boolean U4() {
        return this.f2;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int V2() {
        return R$raw.base_empty_view_normal;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        Integer num;
        COUIChip chipAt;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        COUIHorizontalScrollView cOUIHorizontalScrollView = (COUIHorizontalScrollView) view.findViewById(R$id.chip_group_wrapper);
        this.X1 = cOUIHorizontalScrollView;
        CardCaseAlbumViewModel cardCaseAlbumViewModel = null;
        boolean z = false;
        if (this.e2) {
            this.Y1 = (COUIChipGroup) view.findViewById(R$id.card_case_chip_group);
            Context context = getContext();
            if (context != null) {
                LinkedHashMap linkedHashMap = this.Z1;
                linkedHashMap.clear();
                CardCaseType cardCaseType = CardCaseType.ALL;
                String string = context.getString(R$string.main_filter_all);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                linkedHashMap.put(cardCaseType, string);
                CardCaseType cardCaseType2 = CardCaseType.CERTIFICATES_AND_TICKETS;
                String string2 = context.getString(R$string.certificates_and_tickets);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                linkedHashMap.put(cardCaseType2, string2);
                CardCaseType cardCaseType3 = CardCaseType.HEALTHCARE;
                String string3 = context.getString(R$string.healthcare);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                linkedHashMap.put(cardCaseType3, string3);
                COUIChipGroup cOUIChipGroup = this.Y1;
                if (cOUIChipGroup != null) {
                    cOUIChipGroup.removeAllChips(false);
                }
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    View inflate = getLayoutInflater().inflate(R$layout.albumsetpage_item_chip_card_case, (ViewGroup) this.Y1, false);
                    Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type com.coui.appcompat.chip.COUIChip");
                    COUIChip cOUIChip = (COUIChip) inflate;
                    cOUIChip.setText((CharSequence) entry.getValue());
                    COUIChipGroup cOUIChipGroup2 = this.Y1;
                    if (cOUIChipGroup2 != null) {
                        cOUIChipGroup2.addChip(cOUIChip, ((CardCaseType) entry.getKey()).getPosition(), false);
                    }
                }
                CardCaseType cardCaseType4 = CardCaseType.ALL;
                COUIChipGroup cOUIChipGroup3 = this.Y1;
                if (cOUIChipGroup3 == null || (chipAt = cOUIChipGroup3.getChipAt(cardCaseType4.getPosition())) == null) {
                    num = null;
                } else {
                    num = Integer.valueOf(chipAt.getId());
                }
                if (num != null) {
                    int intValue = num.intValue();
                    COUIChipGroup cOUIChipGroup4 = this.Y1;
                    if (cOUIChipGroup4 != null) {
                        cOUIChipGroup4.check(intValue);
                    }
                }
                COUIChipGroup cOUIChipGroup5 = this.Y1;
                if (cOUIChipGroup5 != null) {
                    cOUIChipGroup5.setOnCheckedStateChangeListener(this.g2);
                }
            }
        } else if (cOUIHorizontalScrollView != null) {
            cOUIHorizontalScrollView.setVisibility(8);
        }
        AndroidViewModel androidViewModel = this.k0;
        if (androidViewModel instanceof CardCaseAlbumViewModel) {
            cardCaseAlbumViewModel = (CardCaseAlbumViewModel) androidViewModel;
        }
        this.b2 = cardCaseAlbumViewModel;
        Bundle arguments = getArguments();
        if (arguments != null) {
            z = arguments.getBoolean("is_first_preview", false);
        }
        if (z) {
            n5();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int X2() {
        if (S4()) {
            return -1;
        }
        return R$string.main_card_case_no_data_summary;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.album_fragment_card_case;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        super.a(bVar);
        if (bVar.f14055a.b() || bVar.b.b()) {
            k5();
            j5();
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final ListViewModel<qlc, vbb> e4() {
        ViewModel viewModel = new ViewModelProvider(this).get(CardCaseAlbumViewModel.class);
        ((CardCaseAlbumViewModel) viewModel).s = this.f2;
        return (ListViewModel) viewModel;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void f4() {
        super.f4();
        l5();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void g4() {
        super.g4();
        l5();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void h4() {
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        super.h4();
        CardCaseAlbumViewModel cardCaseAlbumViewModel = this.b2;
        if (!(cardCaseAlbumViewModel == null || (mutableLiveData2 = cardCaseAlbumViewModel.w) == null)) {
            mutableLiveData2.observe(this, new g(new c(this)));
        }
        CardCaseAlbumViewModel cardCaseAlbumViewModel2 = this.b2;
        if (cardCaseAlbumViewModel2 != null && (mutableLiveData = cardCaseAlbumViewModel2.g) != null) {
            mutableLiveData.observe(this, new g(new d(this)));
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void i4(int i, List list) {
        int i2;
        super.i4(i, list);
        if (i == 0) {
            if (list != null) {
                i2 = list.size();
            } else {
                i2 = 0;
            }
            o63.a("200600220", new k63(i2));
        }
    }

    public final CardCaseType i5() {
        Integer num;
        COUIChip chipAt;
        COUIChip chipAt2;
        COUIChipGroup cOUIChipGroup = this.Y1;
        if (cOUIChipGroup != null) {
            int checkedChipId = cOUIChipGroup.getCheckedChipId();
            CardCaseType cardCaseType = CardCaseType.CERTIFICATES_AND_TICKETS;
            COUIChipGroup cOUIChipGroup2 = this.Y1;
            Integer num2 = null;
            if (cOUIChipGroup2 == null || (chipAt2 = cOUIChipGroup2.getChipAt(cardCaseType.getPosition())) == null) {
                num = null;
            } else {
                num = Integer.valueOf(chipAt2.getId());
            }
            if (num == null || checkedChipId != num.intValue()) {
                cardCaseType = CardCaseType.HEALTHCARE;
                COUIChipGroup cOUIChipGroup3 = this.Y1;
                if (!(cOUIChipGroup3 == null || (chipAt = cOUIChipGroup3.getChipAt(cardCaseType.getPosition())) == null)) {
                    num2 = Integer.valueOf(chipAt.getId());
                }
                if (num2 == null || checkedChipId != num2.intValue()) {
                    cardCaseType = CardCaseType.ALL;
                }
            }
            if (cardCaseType != null) {
                return cardCaseType;
            }
        }
        return CardCaseType.ALL;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    /* renamed from: j4 */
    public final void onSelectionChange(fue fue, NotifyState notifyState) {
        Intrinsics.checkNotNullParameter(notifyState, "state");
        super.onSelectionChange(fue, notifyState);
        if (getView() != null && getContext() != null && this.n0 && fue == null) {
            BaseListAdapter<vbb> O3 = O3();
            if (!O3.h.c() && O3.F() > 0) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), tfj.i(Dispatchers.INSTANCE).plus(tfj.f10336a), null, new e(O3, null), 2, null);
            }
        }
    }

    public final void j5() {
        boolean z;
        RecyclerView recyclerView;
        if (o5()) {
            b bVar = this.U1;
            if (bVar == null || bVar.i().getVisibility() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z && (recyclerView = this.j0) != null) {
                recyclerView.post(new f53(this, 0));
            }
        }
    }

    public final void k5() {
        int i;
        b bVar;
        LinearLayout linearLayout;
        COUIEmptyStateView cOUIEmptyStateView = this.D;
        if (cOUIEmptyStateView != null) {
            int i2 = 0;
            if (!o5() || (bVar = this.U1) == null || (linearLayout = bVar.l) == null) {
                i = 0;
            } else {
                i = linearLayout.getHeight();
            }
            AppBarLayout appBarLayout = this.r0;
            if (appBarLayout != null) {
                i2 = appBarLayout.getHeight();
            }
            zln.p(cOUIEmptyStateView, 0, i2 + i, 0, 0, 13);
        }
    }

    public final void l5() {
        b bVar;
        if (o5()) {
            String str = this.c2;
            if (str == null) {
                return;
            }
            if (this.U1 == null) {
                Context context = getContext();
                if (context != null) {
                    bVar = new b(context, str, new a(this));
                } else {
                    bVar = null;
                }
                this.U1 = bVar;
                if (bVar != null) {
                    O3().A(bVar);
                    i53 i53 = new i53(this);
                    Intrinsics.checkNotNullParameter(i53, "listener");
                    bVar.j = i53;
                    j53 j53 = new j53(this);
                    Intrinsics.checkNotNullParameter(j53, "listener");
                    bVar.k = j53;
                    RecyclerView recyclerView = this.j0;
                    if (recyclerView != null) {
                        recyclerView.scrollToPosition(0);
                        return;
                    }
                    return;
                }
                return;
            }
            p5(true);
            return;
        }
        p5(false);
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0049  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void m5() {
        /*
            r4 = this;
            android.view.MenuItem r0 = r4.a2
            if (r0 == 0) goto L_0x004d
            com.oplus.gallery.business_lib.cardcase.data.CardCaseType r1 = r4.i5()
            int[] r2 = com.oplus.gallery.albumsetpage.cardcase.ui.CardCaseAlbumFragment.a.f13350a
            int r1 = r1.ordinal()
            r1 = r2[r1]
            r2 = 1
            r3 = 0
            if (r1 == r2) goto L_0x001f
            r4 = 2
            if (r1 == r4) goto L_0x001b
            r4 = 3
            if (r1 == r4) goto L_0x001b
            goto L_0x004d
        L_0x001b:
            r0.setVisible(r3)
            goto L_0x004d
        L_0x001f:
            boolean r1 = r4.e2
            if (r1 == 0) goto L_0x0038
            kotlin.Lazy r1 = com.oplus.aiunit.vision.y11.f.A
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            int r1 = r1.length()
            if (r1 <= 0) goto L_0x0033
            r1 = r2
            goto L_0x0034
        L_0x0033:
            r1 = r3
        L_0x0034:
            if (r1 == 0) goto L_0x0038
            r1 = r2
            goto L_0x0039
        L_0x0038:
            r1 = r3
        L_0x0039:
            r0.setVisible(r1)
            com.oplus.gallery.business_lib.viewmodel.base.ListViewModel<Data extends com.oplus.gallery.business_lib.model.data.base.MediaObject, TViewData extends com.oplus.aiunit.vision.uln> r4 = r4.k0
            if (r4 == 0) goto L_0x0045
            int r4 = r4.getTotalSize()
            goto L_0x0046
        L_0x0045:
            r4 = r3
        L_0x0046:
            if (r4 <= 0) goto L_0x0049
            goto L_0x004a
        L_0x0049:
            r2 = r3
        L_0x004a:
            r0.setEnabled(r2)
        L_0x004d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.cardcase.ui.CardCaseAlbumFragment.m5():void");
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void n3(COUIEmptyStateView cOUIEmptyStateView) {
        Intrinsics.checkNotNullParameter(cOUIEmptyStateView, "emptyView");
        k5();
    }

    public final void n5() {
        CardCaseAlbumViewModel cardCaseAlbumViewModel = this.b2;
        if (cardCaseAlbumViewModel != null) {
            f fVar = new f(this);
            Intrinsics.checkNotNullParameter(fVar, "function");
            Job unused = BuildersKt__Builders_commonKt.launch$default(cardCaseAlbumViewModel, Dispatchers.getIO(), null, new m53(fVar, null), 2, null);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean o2() {
        List<String> list = zu5.f13140a;
        return true;
    }

    public final boolean o5() {
        boolean z;
        boolean z2;
        if (!this.S1 || this.n0) {
            return false;
        }
        PanelDialog panelDialog = this.W1;
        if (panelDialog != null) {
            COUIBottomSheetDialog cOUIBottomSheetDialog = panelDialog.d;
            if (cOUIBottomSheetDialog == null || !cOUIBottomSheetDialog.isShowing() || panelDialog.i || panelDialog.e) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                z = true;
                if (z && i5() == CardCaseType.ALL) {
                    return true;
                }
            }
        }
        z = false;
        return z ? false : false;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.O = false;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        MenuItem menuItem;
        boolean z;
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        if (isResumed()) {
            this.a2 = null;
            this.a2 = menu.findItem(com.oplus.gallery.basebiz.R$id.action_privacy_view_health_records);
            if (this.e2 && (menuItem = this.G1) != null) {
                if (i5() != CardCaseType.ALL) {
                    z = true;
                } else {
                    z = false;
                }
                menuItem.setVisible(z);
            }
            m5();
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        if (this.T1 && o5()) {
            ynm.c(kom.b, "200600219", "2006002", null, false, new m63("0"), 12);
        }
        PanelDialog panelDialog = this.W1;
        if (panelDialog != null) {
            panelDialog.dismiss();
        }
        AlbumViewModel albumViewModel = null;
        this.W1 = null;
        super.onDestroy();
        if (!this.f2 || !S4()) {
            AndroidViewModel androidViewModel = this.k0;
            if (androidViewModel instanceof AlbumViewModel) {
                albumViewModel = (AlbumViewModel) androidViewModel;
            }
            if (albumViewModel != null) {
                AlbumViewModel.C(this.I0, this.s1, this.d0);
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, MapController.ITEM_LAYER_TAG);
        if (!isResumed()) {
            return false;
        }
        if (menuItem.getItemId() == com.oplus.gallery.basebiz.R$id.action_add_to_album) {
            yw4 yw4 = new yw4();
            yw4.e(this);
            Intrinsics.checkNotNullParameter("卡证档案", "targetAlbumName");
            yw4.e = "卡证档案";
            yw4.h = Integer.valueOf(i5().getPosition());
            Intrinsics.checkNotNullParameter(VideoUtils.IMAGE_UNSPECIFIED, "type");
            yw4.f = VideoUtils.IMAGE_UNSPECIFIED;
            yw4.f8198a = O4();
            jxc.f(24, yw4.a(), null, 12);
            return true;
        } else if (menuItem.getItemId() != com.oplus.gallery.basebiz.R$id.action_privacy_view_health_records) {
            return super.onOptionsItemSelected(menuItem);
        } else {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse("healthap://app/path=1013?extra_launch_type=7&channel=gallery&moveToBack=0"));
            intent.addFlags(335544320);
            Context context = getContext();
            if (context != null) {
                Intrinsics.checkNotNull(context);
                yt4.d(context, intent);
            }
            ynm.c(kom.b, "2006002033", "2006002", null, false, q63.INSTANCE, 12);
            return true;
        }
    }

    public final void p5(boolean z) {
        Function0<Unit> function0;
        b bVar = this.U1;
        if (bVar != null) {
            View i = bVar.i();
            if (z) {
                ViewGroup.LayoutParams layoutParams = i.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = -1;
                }
                ViewGroup.LayoutParams layoutParams2 = i.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = -2;
                }
                i.setVisibility(0);
                if (bVar.i != i.getResources().getConfiguration().orientation && (function0 = bVar.k) != null) {
                    function0.invoke();
                    return;
                }
                return;
            }
            ViewGroup.LayoutParams layoutParams3 = i.getLayoutParams();
            if (layoutParams3 != null) {
                layoutParams3.width = 0;
            }
            ViewGroup.LayoutParams layoutParams4 = i.getLayoutParams();
            if (layoutParams4 != null) {
                layoutParams4.height = 0;
            }
            i.setVisibility(8);
        }
    }
}
