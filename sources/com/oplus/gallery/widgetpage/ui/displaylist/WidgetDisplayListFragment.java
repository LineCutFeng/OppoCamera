package com.oplus.gallery.widgetpage.ui.displaylist;

import android.content.Context;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.k2o;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.vbb;
import com.oplus.aiunit.vision.w6j;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import com.oplus.gallery.widgetpage.R$id;
import com.oplus.gallery.widgetpage.R$menu;
import com.oplus.gallery.widgetpage.R$string;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: WidgetDisplayListFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/widgetpage/ui/displaylist/WidgetDisplayListFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BaseAlbumFragment;", "<init>", "()V", "widgetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nWidgetDisplayListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WidgetDisplayListFragment.kt\ncom/oplus/gallery/widgetpage/ui/displaylist/WidgetDisplayListFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,216:1\n1#2:217\n11065#3:218\n11400#3,3:219\n*S KotlinDebug\n*F\n+ 1 WidgetDisplayListFragment.kt\ncom/oplus/gallery/widgetpage/ui/displaylist/WidgetDisplayListFragment\n*L\n146#1:218\n146#1:219,3\n*E\n"})
/* loaded from: classes11.dex */
public final class WidgetDisplayListFragment extends BaseAlbumFragment {
    public static final /* synthetic */ int V1 = 0;
    public String S1 = "";
    public int T1;
    public WidgetDisplayListViewModel U1;

    /* compiled from: WidgetDisplayListFragment.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ WidgetDisplayListFragment this$0;

        /* compiled from: WidgetDisplayListFragment.kt */
        @DebugMetadata(c = "com.oplus.gallery.widgetpage.ui.displaylist.WidgetDisplayListFragment$onBottomMenuBarItemClicked$1$1$1", f = "WidgetDisplayListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.gallery.widgetpage.ui.displaylist.WidgetDisplayListFragment$a$a  reason: collision with other inner class name */
        /* loaded from: classes11.dex */
        public static final class C1051a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ WidgetDisplayListFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C1051a(WidgetDisplayListFragment widgetDisplayListFragment, Continuation<? super C1051a> continuation) {
                super(2, continuation);
                this.this$0 = widgetDisplayListFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1051a(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.exitSelectionMode();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C1051a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(WidgetDisplayListFragment widgetDisplayListFragment) {
            super(0);
            this.this$0 = widgetDisplayListFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.this$0), tfj.i(Dispatchers.INSTANCE), null, new C1051a(this.this$0, null), 2, null);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0083  */
    /* JADX WARNING: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object i5(com.oplus.gallery.widgetpage.ui.displaylist.WidgetDisplayListFragment r6, kotlin.coroutines.Continuation r7) {
        /*
            r6.getClass()
            boolean r0 = r7 instanceof com.oplus.gallery.widgetpage.ui.displaylist.a
            if (r0 == 0) goto L_0x0016
            r0 = r7
            com.oplus.gallery.widgetpage.ui.displaylist.a r0 = (com.oplus.gallery.widgetpage.ui.displaylist.a) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x001b
        L_0x0016:
            com.oplus.gallery.widgetpage.ui.displaylist.a r0 = new com.oplus.gallery.widgetpage.ui.displaylist.a
            r0.<init>(r6, r7)
        L_0x001b:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0041
            if (r2 == r4) goto L_0x0037
            if (r2 != r3) goto L_0x002f
            kotlin.ResultKt.throwOnFailure(r7)
            goto L_0x007e
        L_0x002f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0037:
            int r6 = r0.I$0
            java.lang.Object r2 = r0.L$0
            com.oplus.gallery.widgetpage.ui.displaylist.WidgetDisplayListViewModel r2 = (com.oplus.gallery.widgetpage.ui.displaylist.WidgetDisplayListViewModel) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L_0x0060
        L_0x0041:
            kotlin.ResultKt.throwOnFailure(r7)
            com.oplus.gallery.widgetpage.ui.displaylist.WidgetDisplayListViewModel r2 = r6.U1
            if (r2 == 0) goto L_0x0085
            r0.L$0 = r2
            r6 = 0
            r0.I$0 = r6
            r0.label = r4
            com.oplus.gallery.framework.abilities.data.model.a<com.oplus.aiunit.vision.qlc> r7 = r2.n
            if (r7 == 0) goto L_0x0058
            int r7 = r7.getCount()
            goto L_0x0059
        L_0x0058:
            r7 = r6
        L_0x0059:
            java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r7)
            if (r7 != r1) goto L_0x0060
            goto L_0x008a
        L_0x0060:
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            r4 = 0
            r0.L$0 = r4
            r0.label = r3
            r2.getClass()
            kotlinx.coroutines.CoroutineDispatcher r3 = kotlinx.coroutines.Dispatchers.getIO()
            com.oplus.aiunit.vision.p2o r5 = new com.oplus.aiunit.vision.p2o
            r5.<init>(r7, r2, r6, r4)
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r3, r5, r0)
            if (r7 != r1) goto L_0x007e
            goto L_0x008a
        L_0x007e:
            java.util.List r7 = (java.util.List) r7
            if (r7 != 0) goto L_0x0083
            goto L_0x0085
        L_0x0083:
            r1 = r7
            goto L_0x008a
        L_0x0085:
            java.util.List r6 = kotlin.collections.CollectionsKt.emptyList()
            r1 = r6
        L_0x008a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.widgetpage.ui.displaylist.WidgetDisplayListFragment.i5(com.oplus.gallery.widgetpage.ui.displaylist.WidgetDisplayListFragment, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final boolean N3() {
        return false;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int P2() {
        return R$menu.widget_selection;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final jlb U3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        jlb U3 = super.U3(context);
        U3.f5942a = 1;
        return U3;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        WidgetDisplayListViewModel widgetDisplayListViewModel;
        int i;
        RecyclerView.LayoutManager layoutManager;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        AndroidViewModel androidViewModel = this.k0;
        String str = null;
        if (androidViewModel instanceof WidgetDisplayListViewModel) {
            widgetDisplayListViewModel = (WidgetDisplayListViewModel) androidViewModel;
        } else {
            widgetDisplayListViewModel = null;
        }
        this.U1 = widgetDisplayListViewModel;
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("widget_code");
        }
        if (str != null) {
            this.S1 = str;
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                i = arguments2.getInt("widget_mode");
            } else {
                i = 0;
            }
            this.T1 = i;
            RecyclerView recyclerView = this.j0;
            if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null && (layoutManager instanceof GridLayoutManager)) {
                ((GridLayoutManager) layoutManager).setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.oplus.gallery.widgetpage.ui.displaylist.WidgetDisplayListFragment$doViewCreated$1$1
                    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                    public final int getSpanSize(int i2) {
                        return 1;
                    }
                });
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final ListViewModel<qlc, vbb> e4() {
        ViewModel viewModel = new ViewModelProvider(this).get(WidgetDisplayListViewModel.class);
        ((WidgetDisplayListViewModel) viewModel).s = false;
        return (ListViewModel) viewModel;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment
    public final void e5(Set set, int i) {
        boolean z;
        super.e5(set, i);
        BottomNavigationView Q2 = Q2();
        if (Q2 != null) {
            BottomMenuHelper E4 = E4();
            int i2 = R$id.action_moved_out;
            if (i > 0) {
                z = true;
            } else {
                z = false;
            }
            E4.getClass();
            BottomMenuHelper.Y(i2, z, Q2);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void j3(MenuItem menuItem) {
        Set<fue> set;
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        List list = null;
        if (listViewModel != 0) {
            set = listViewModel.getSelectedItems();
        } else {
            set = null;
        }
        if (set != null) {
            list = CollectionsKt.toList(set);
        }
        if (list != null) {
            BottomMenuHelper E4 = E4();
            String str = this.S1;
            TrackCallerEntry O4 = O4();
            a aVar = new a(this);
            E4.getClass();
            BottomMenuHelper.W(list, str, O4, aVar);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.Q0 = false;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        int i;
        Intrinsics.checkNotNullParameter(menuItem, MapController.ITEM_LAYER_TAG);
        if (menuItem.getItemId() != com.oplus.gallery.basebiz.R$id.action_add_to_album) {
            return super.onOptionsItemSelected(menuItem);
        }
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != 0) {
            i = listViewModel.getTotalSize();
        } else {
            i = 0;
        }
        if (i >= 50) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = getString(R$string.widget_custom_tip_num_limit);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String format = String.format(string, Arrays.copyOf(new Object[]{50}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            kim.h(format);
            return true;
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), tfj.i(Dispatchers.INSTANCE), null, new k2o(this, null), 2, null);
        return true;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final boolean z3() {
        return true;
    }
}
