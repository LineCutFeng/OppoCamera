package com.oplus.aiunit.vision;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.albumsetpage.albumset.entry.MediaAlbumViewData;
import com.oplus.gallery.albumsetpage.allalbum.ui.AlbumSetTitleBinding;
import com.oplus.gallery.albumsetpage.shortcutedit.bean.EditShortcutAlbumViewData;
import com.oplus.gallery.albumsetpage.shortcutedit.bean.EditShortcutMyAlbumViewData;
import com.oplus.gallery.albumsetpage.shortcutedit.bean.EditTitleAlbumViewData;
import com.oplus.gallery.albumsetpage.shortcutedit.ui.EditShortcutAlbumSetFragment;
import com.oplus.gallery.albumsetpage.shortcutedit.ui.FoldableAdapter;
import com.oplus.gallery.albumsetpage.shortcutedit.utils.EditGroupType;
import com.oplus.gallery.albumsetpage.shortcutedit.viewmodel.EditShortcutAlbumSetViewModel;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.animation.expandable.ExpandItemAnimator;
import com.oplus.gallery.basebiz.util.screen.ScreenType;
import com.oplus.gallery.basebiz.widget.AlbumRecycleView;
import com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditShortcutAlbumSetFragment.kt */
/* loaded from: classes8.dex */
public final class q36 extends lk {
    public final ArrayList b;
    public final /* synthetic */ EditShortcutAlbumSetFragment c;

    /* compiled from: EditShortcutAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ FragmentActivity $activity;
        final /* synthetic */ EditShortcutAlbumSetViewModel $vm;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel, FragmentActivity fragmentActivity) {
            super(0);
            this.$vm = editShortcutAlbumSetViewModel;
            this.$activity = fragmentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getAdapterConfigs, params is null, vm=" + this.$vm + ", activity=" + this.$activity;
        }
    }

    /* compiled from: EditShortcutAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function2<Integer, AlbumViewData, Unit> {
        final /* synthetic */ EditShortcutAlbumSetViewModel $vm;
        final /* synthetic */ EditShortcutAlbumSetFragment this$0;

        /* compiled from: EditShortcutAlbumSetFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "rv animating，not response my item click";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(EditShortcutAlbumSetFragment editShortcutAlbumSetFragment, EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel) {
            super(2);
            this.this$0 = editShortcutAlbumSetFragment;
            this.$vm = editShortcutAlbumSetViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, AlbumViewData albumViewData) {
            invoke(num.intValue(), albumViewData);
            return Unit.INSTANCE;
        }

        public final void invoke(int i, AlbumViewData albumViewData) {
            Intrinsics.checkNotNullParameter(albumViewData, "data");
            AlbumRecycleView albumRecycleView = this.this$0.f0;
            if (albumRecycleView != null) {
                if (!albumRecycleView.isAnimating()) {
                    qmi.c(albumRecycleView);
                    EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel = this.$vm;
                    EditGroupType editGroupType = EditGroupType.My;
                    int i2 = EditShortcutAlbumSetViewModel.q;
                    editShortcutAlbumSetViewModel.F(i, albumViewData, editGroupType, null);
                    return;
                }
                kg8.c("EditShortcutAlbumSetFragment", 3, a.INSTANCE);
            }
        }
    }

    /* compiled from: EditShortcutAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function2<Integer, AlbumViewData, Unit> {
        final /* synthetic */ EditShortcutAlbumSetViewModel $vm;
        final /* synthetic */ EditShortcutAlbumSetFragment this$0;

        /* compiled from: EditShortcutAlbumSetFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "rv animating，not response shortcut item click";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(EditShortcutAlbumSetFragment editShortcutAlbumSetFragment, EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel) {
            super(2);
            this.this$0 = editShortcutAlbumSetFragment;
            this.$vm = editShortcutAlbumSetViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, AlbumViewData albumViewData) {
            invoke(num.intValue(), albumViewData);
            return Unit.INSTANCE;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:11:0x0022, code lost:
            if (r1.getBoolean(com.oplus.gallery.basebiz.uikit.AlbumViewData.SUPPORT_CAN_MOVE_OUT) == true) goto L_0x0026;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(int r10, com.oplus.gallery.basebiz.uikit.AlbumViewData r11) {
            /*
                r9 = this;
                java.lang.String r0 = "data"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                com.oplus.gallery.albumsetpage.shortcutedit.ui.EditShortcutAlbumSetFragment r0 = r9.this$0
                com.oplus.gallery.basebiz.widget.AlbumRecycleView r0 = r0.f0
                if (r0 != 0) goto L_0x000c
                return
            L_0x000c:
                boolean r1 = r0.isAnimating()
                r2 = 3
                if (r1 != 0) goto L_0x0052
                if (r11 == 0) goto L_0x0025
                android.os.Bundle r1 = r11.getSupportedAbilities()
                if (r1 == 0) goto L_0x0025
                java.lang.String r3 = "keyCanDeleted"
                boolean r1 = r1.getBoolean(r3)
                r3 = 1
                if (r1 != r3) goto L_0x0025
                goto L_0x0026
            L_0x0025:
                r3 = 0
            L_0x0026:
                if (r3 == 0) goto L_0x0052
                com.oplus.aiunit.vision.qmi.c(r0)
                com.oplus.gallery.albumsetpage.shortcutedit.viewmodel.EditShortcutAlbumSetViewModel r9 = r9.$vm
                r9.getClass()
                r0 = 0
                if (r11 != 0) goto L_0x003c
                com.oplus.aiunit.vision.l56 r9 = com.oplus.aiunit.vision.l56.INSTANCE
                r10 = 4
                java.lang.String r11 = "EditShortcutAlbumSetViewModel"
                com.oplus.aiunit.vision.kg8.s(r11, r2, r0, r9, r10)
                goto L_0x0059
            L_0x003c:
                kotlinx.coroutines.CoroutineScope r3 = androidx.lifecycle.ViewModelKt.getViewModelScope(r9)
                kotlinx.coroutines.Dispatchers r1 = kotlinx.coroutines.Dispatchers.INSTANCE
                kotlinx.coroutines.ExecutorCoroutineDispatcher r4 = r9.getReloadTask(r1)
                r5 = 0
                com.oplus.aiunit.vision.m56 r6 = new com.oplus.aiunit.vision.m56
                r6.<init>(r9, r10, r11, r0)
                r7 = 2
                r8 = 0
                kotlinx.coroutines.BuildersKt.launch$default(r3, r4, r5, r6, r7, r8)
                goto L_0x0059
            L_0x0052:
                com.oplus.aiunit.vision.q36$c$a r9 = com.oplus.aiunit.vision.q36.c.a.INSTANCE
                java.lang.String r10 = "EditShortcutAlbumSetFragment"
                com.oplus.aiunit.vision.kg8.c(r10, r2, r9)
            L_0x0059:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.q36.c.invoke(int, com.oplus.gallery.basebiz.uikit.AlbumViewData):void");
        }
    }

    /* compiled from: EditShortcutAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Lifecycle> {
        final /* synthetic */ EditShortcutAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(EditShortcutAlbumSetFragment editShortcutAlbumSetFragment) {
            super(0);
            this.this$0 = editShortcutAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Lifecycle invoke() {
            Lifecycle lifecycle = this.this$0.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            return lifecycle;
        }
    }

    /* compiled from: EditShortcutAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function1<EditGroupType, Boolean> {
        final /* synthetic */ EditShortcutAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(EditShortcutAlbumSetFragment editShortcutAlbumSetFragment) {
            super(1);
            this.this$0 = editShortcutAlbumSetFragment;
        }

        public final Boolean invoke(EditGroupType editGroupType) {
            boolean z;
            Intrinsics.checkNotNullParameter(editGroupType, "type");
            EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel = this.this$0.d0;
            if (editShortcutAlbumSetViewModel != null) {
                Intrinsics.checkNotNullParameter(editGroupType, "type");
                z = editShortcutAlbumSetViewModel.p.contains(editGroupType);
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: EditShortcutAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function2<Integer, AlbumSetTitleBinding, Boolean> {
        final /* synthetic */ EditShortcutAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(EditShortcutAlbumSetFragment editShortcutAlbumSetFragment) {
            super(2);
            this.this$0 = editShortcutAlbumSetFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Boolean invoke(Integer num, AlbumSetTitleBinding albumSetTitleBinding) {
            return invoke(num.intValue(), albumSetTitleBinding);
        }

        public final Boolean invoke(int i, AlbumSetTitleBinding albumSetTitleBinding) {
            AlbumRecycleView albumRecycleView;
            Intrinsics.checkNotNullParameter(albumSetTitleBinding, "binding");
            EditShortcutAlbumSetFragment editShortcutAlbumSetFragment = this.this$0;
            FoldableAdapter<AlbumViewData> foldableAdapter = editShortcutAlbumSetFragment.i0;
            if (!(foldableAdapter == null || (albumRecycleView = editShortcutAlbumSetFragment.f0) == null)) {
                qmi.c(albumRecycleView);
                EditGroupType editGroupType = EditGroupType.My;
                EditGroupType f = x76.f(editGroupType, (AlbumViewData) MultiTypeListAdapter.J(foldableAdapter, i));
                EditGroupType editGroupType2 = EditGroupType.MediaType;
                EditGroupType editGroupType3 = f == editGroupType2 ? editGroupType2 : editGroupType;
                AlbumRecycleView albumRecycleView2 = editShortcutAlbumSetFragment.f0;
                RecyclerView.ItemAnimator itemAnimator = albumRecycleView2 != null ? albumRecycleView2.getItemAnimator() : null;
                AlbumRecycleView albumRecycleView3 = editShortcutAlbumSetFragment.f0;
                if (albumRecycleView3 != null) {
                    ExpandItemAnimator expandItemAnimator = new ExpandItemAnimator();
                    expandItemAnimator.e = new o36(editShortcutAlbumSetFragment, itemAnimator);
                    albumRecycleView3.setItemAnimator(expandItemAnimator);
                }
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(editShortcutAlbumSetFragment), Dispatchers.getIO(), null, new p36(albumRecycleView, editShortcutAlbumSetFragment, editGroupType3, albumSetTitleBinding, null), 2, null);
            }
            return Boolean.TRUE;
        }
    }

    /* compiled from: EditShortcutAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function4<Integer, AlbumViewData, EditGroupType, View, Unit> {
        final /* synthetic */ EditShortcutAlbumSetViewModel $vm;
        final /* synthetic */ EditShortcutAlbumSetFragment this$0;

        /* compiled from: EditShortcutAlbumSetFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "rv animating，not response media item click";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(EditShortcutAlbumSetFragment editShortcutAlbumSetFragment, EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel) {
            super(4);
            this.this$0 = editShortcutAlbumSetFragment;
            this.$vm = editShortcutAlbumSetViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, AlbumViewData albumViewData, EditGroupType editGroupType, View view) {
            invoke(num.intValue(), albumViewData, editGroupType, view);
            return Unit.INSTANCE;
        }

        public final void invoke(int i, AlbumViewData albumViewData, EditGroupType editGroupType, View view) {
            Intrinsics.checkNotNullParameter(editGroupType, "type");
            AlbumRecycleView albumRecycleView = this.this$0.f0;
            if (albumRecycleView != null) {
                if (!albumRecycleView.isAnimating()) {
                    qmi.c(albumRecycleView);
                    this.$vm.F(i, albumViewData, editGroupType, view);
                    return;
                }
                kg8.c("EditShortcutAlbumSetFragment", 3, a.INSTANCE);
            }
        }
    }

    public q36(EditShortcutAlbumSetFragment editShortcutAlbumSetFragment) {
        this.c = editShortcutAlbumSetFragment;
        ArrayList arrayList = new ArrayList();
        EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel = editShortcutAlbumSetFragment.d0;
        FragmentActivity activity = editShortcutAlbumSetFragment.getActivity();
        if (editShortcutAlbumSetViewModel == null || activity == null) {
            kg8.c("EditShortcutAlbumSetFragment", 3, new a(editShortcutAlbumSetViewModel, activity));
        } else {
            arrayList.add(new dbb(EditShortcutMyAlbumViewData.class, new i46(activity, editShortcutAlbumSetViewModel, false, new b(editShortcutAlbumSetFragment, editShortcutAlbumSetViewModel))));
            arrayList.add(new dbb(EditShortcutAlbumViewData.class, new i46(activity, editShortcutAlbumSetViewModel, true, new c(editShortcutAlbumSetFragment, editShortcutAlbumSetViewModel))));
            arrayList.add(new dbb(EditTitleAlbumViewData.class, new u76(activity, new d(editShortcutAlbumSetFragment), new e(editShortcutAlbumSetFragment), new f(editShortcutAlbumSetFragment))));
            arrayList.add(new dbb(MediaAlbumViewData.class, new y56(activity, new g(editShortcutAlbumSetFragment, editShortcutAlbumSetViewModel))));
        }
        this.b = arrayList;
    }

    @Override // com.oplus.aiunit.vision.lk, com.oplus.aiunit.vision.e2a
    public final int b(int i, uln uln, int i2) {
        ScreenType screenType;
        if (uln instanceof EditTitleAlbumViewData) {
            return i2;
        }
        if (!(uln instanceof MediaAlbumViewData)) {
            return 2;
        }
        y2n y2n = this.c.j0;
        if (y2n != null) {
            screenType = y2n.h;
        } else {
            screenType = null;
        }
        if (screenType == ScreenType.SMALL) {
            return i2;
        }
        return i2 / 2;
    }

    @Override // com.oplus.aiunit.vision.lk
    public final ArrayList d() {
        return this.b;
    }
}
