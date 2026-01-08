package com.oplus.gallery.business_lib.helper;

import android.content.res.Resources;
import android.os.Bundle;
import com.oplus.aiunit.vision.bzi;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.id5;
import com.oplus.aiunit.vision.jji;
import com.oplus.aiunit.vision.jxc;
import com.oplus.aiunit.vision.nrj;
import com.oplus.aiunit.vision.pkb;
import com.oplus.aiunit.vision.rkb;
import com.oplus.aiunit.vision.y92;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class o extends Lambda implements Function1<Set<? extends fue>, Unit> {
    final /* synthetic */ String $actionId;
    final /* synthetic */ BottomMenuHelper.LifecycleCallbackWrapper $callbackWrapper;
    final /* synthetic */ Ref.IntRef $imageCount;
    final /* synthetic */ Ref.BooleanRef $isContainCShot;
    final /* synthetic */ boolean $isFromTimeline;
    final /* synthetic */ Integer $neutralButtonTextColor;
    final /* synthetic */ Resources $resource;
    final /* synthetic */ String $selectedAlbumName;
    final /* synthetic */ Bundle $specialCount;
    final /* synthetic */ int $totalItemCount;
    final /* synthetic */ int $totalSelectedCount;
    final /* synthetic */ TrackCallerEntry $trackCallerEntry;
    final /* synthetic */ Ref.IntRef $videoCount;
    final /* synthetic */ BottomMenuHelper this$0;

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ String $actionId;
        final /* synthetic */ BottomMenuHelper.LifecycleCallbackWrapper $callbackWrapper;
        final /* synthetic */ Ref.IntRef $imageCount;
        final /* synthetic */ Ref.BooleanRef $isContainCShot;
        final /* synthetic */ boolean $isFromTimeline;
        final /* synthetic */ Integer $neutralButtonTextColor;
        final /* synthetic */ Resources $resource;
        final /* synthetic */ String $selectedAlbumName;
        final /* synthetic */ Set<fue> $set;
        final /* synthetic */ Bundle $specialCount;
        final /* synthetic */ int $totalItemCount;
        final /* synthetic */ int $totalSelectedCount;
        final /* synthetic */ TrackCallerEntry $trackCallerEntry;
        final /* synthetic */ Ref.IntRef $videoCount;
        final /* synthetic */ BottomMenuHelper this$0;

        /* compiled from: BottomMenuHelper.kt */
        /* renamed from: com.oplus.gallery.business_lib.helper.o$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0659a extends Lambda implements Function4<String, String, String, Boolean, Unit> {
            final /* synthetic */ String $actionId;
            final /* synthetic */ BottomMenuHelper.LifecycleCallbackWrapper $callbackWrapper;
            final /* synthetic */ Ref.IntRef $imageCount;
            final /* synthetic */ boolean $isFromTimeline;
            final /* synthetic */ Integer $neutralButtonTextColor;
            final /* synthetic */ Set<fue> $set;
            final /* synthetic */ int $totalItemCount;
            final /* synthetic */ int $totalSelectedCount;
            final /* synthetic */ TrackCallerEntry $trackCallerEntry;
            final /* synthetic */ Ref.IntRef $videoCount;
            final /* synthetic */ BottomMenuHelper this$0;

            /* compiled from: BottomMenuHelper.kt */
            /* renamed from: com.oplus.gallery.business_lib.helper.o$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0660a extends Lambda implements Function1<Integer, Unit> {
                final /* synthetic */ String $actionId;
                final /* synthetic */ BottomMenuHelper.LifecycleCallbackWrapper $callbackWrapper;
                final /* synthetic */ Ref.IntRef $imageCount;
                final /* synthetic */ boolean $isFromTimeline;
                final /* synthetic */ Set<fue> $set;
                final /* synthetic */ boolean $showBatchCloudDeleteDialog;
                final /* synthetic */ int $totalItemCount;
                final /* synthetic */ TrackCallerEntry $trackCallerEntry;
                final /* synthetic */ Ref.IntRef $videoCount;
                final /* synthetic */ BottomMenuHelper this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0660a(BottomMenuHelper bottomMenuHelper, String str, boolean z, boolean z2, Set<fue> set, TrackCallerEntry trackCallerEntry, Ref.IntRef intRef, Ref.IntRef intRef2, int i, BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper) {
                    super(1);
                    this.this$0 = bottomMenuHelper;
                    this.$actionId = str;
                    this.$isFromTimeline = z;
                    this.$showBatchCloudDeleteDialog = z2;
                    this.$set = set;
                    this.$trackCallerEntry = trackCallerEntry;
                    this.$imageCount = intRef;
                    this.$videoCount = intRef2;
                    this.$totalItemCount = i;
                    this.$callbackWrapper = lifecycleCallbackWrapper;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                    invoke(num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(int i) {
                    BottomMenuHelper.a(this.this$0, this.$actionId);
                    if (this.$isFromTimeline && i == -2 && Intrinsics.areEqual(this.$actionId, "action_recycle") && this.$showBatchCloudDeleteDialog) {
                        this.this$0.getClass();
                        rkb rkb = rkb.f9520a;
                        pkb pkb = new pkb(null, TrackHelper.KEY_CANCEL);
                        rkb.f9520a.getClass();
                        rkb.a("2006000008", pkb);
                    }
                    if (Intrinsics.areEqual(this.$actionId, "action_recycle_all") && i == -3) {
                        e01.c().C(false);
                    }
                    BottomMenuHelper.c(this.this$0, this.$actionId, i, this.$set, this.$trackCallerEntry, this.$imageCount.element, this.$videoCount.element);
                    if (i != -3) {
                        BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper = this.$callbackWrapper;
                        if (lifecycleCallbackWrapper != null) {
                            lifecycleCallbackWrapper.b(null, 3);
                            return;
                        }
                        return;
                    }
                    String str = this.$actionId;
                    switch (str.hashCode()) {
                        case -1973462346:
                            if (str.equals("action_delete_all")) {
                                BottomMenuHelper bottomMenuHelper = this.this$0;
                                List list = CollectionsKt.toList(this.$set);
                                TrackCallerEntry trackCallerEntry = this.$trackCallerEntry;
                                BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper2 = this.$callbackWrapper;
                                bottomMenuHelper.getClass();
                                bottomMenuHelper.e0(R$string.base_deleting, list.size(), 0);
                                if (lifecycleCallbackWrapper2 != null) {
                                    lifecycleCallbackWrapper2.b(null, 1);
                                }
                                id5 id5 = new id5();
                                id5.e = Boolean.TRUE;
                                id5.f8198a = trackCallerEntry;
                                jxc.f(12, id5.a(), new y92(12, bottomMenuHelper, false, new b(lifecycleCallbackWrapper2, list)), 8);
                                return;
                            }
                            return;
                        case -1420225670:
                            if (str.equals("action_recycle_album")) {
                                BottomMenuHelper bottomMenuHelper2 = this.this$0;
                                List<fue> list2 = CollectionsKt.toList(this.$set);
                                TrackCallerEntry trackCallerEntry2 = this.$trackCallerEntry;
                                BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper3 = this.$callbackWrapper;
                                bottomMenuHelper2.getClass();
                                bottomMenuHelper2.e0(R$string.base_deleting, list2.size(), 0);
                                if (lifecycleCallbackWrapper3 != null) {
                                    lifecycleCallbackWrapper3.b(null, 1);
                                }
                                jji jji = new jji();
                                Intrinsics.checkNotNullParameter(list2, "recycleList");
                                jji.d = list2;
                                jji.f = Boolean.TRUE;
                                jji.f8198a = trackCallerEntry2;
                                jxc.f(10, jji.a(), new y92(10, bottomMenuHelper2, false, new b0(lifecycleCallbackWrapper3, list2)), 8);
                                return;
                            }
                            return;
                        case -832831094:
                            if (!str.equals("action_recycle")) {
                                return;
                            }
                            break;
                        case -818191995:
                            if (str.equals("action_restore")) {
                                BottomMenuHelper bottomMenuHelper3 = this.this$0;
                                List list3 = CollectionsKt.toList(this.$set);
                                BottomMenuHelper.j(this.$callbackWrapper, bottomMenuHelper3, this.$trackCallerEntry, list3, true);
                                return;
                            }
                            return;
                        case 404864999:
                            if (str.equals("action_restore_all")) {
                                BottomMenuHelper bottomMenuHelper4 = this.this$0;
                                List list4 = CollectionsKt.toList(this.$set);
                                TrackCallerEntry trackCallerEntry3 = this.$trackCallerEntry;
                                BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper4 = this.$callbackWrapper;
                                bottomMenuHelper4.getClass();
                                bottomMenuHelper4.e0(R$string.base_restoring, list4.size(), 0);
                                if (lifecycleCallbackWrapper4 != null) {
                                    lifecycleCallbackWrapper4.b(null, 1);
                                }
                                bzi bzi = new bzi();
                                bzi.f = Boolean.TRUE;
                                bzi.f8198a = trackCallerEntry3;
                                jxc.f(11, bzi.a(), new y92(11, bottomMenuHelper4, false, new e0(lifecycleCallbackWrapper4, list4)), 8);
                                return;
                            }
                            return;
                        case 1323263036:
                            if (str.equals("action_delete_recycled")) {
                                BottomMenuHelper.b(this.this$0, CollectionsKt.toList(this.$set), this.$trackCallerEntry, this.$callbackWrapper);
                                return;
                            }
                            return;
                        case 1446565228:
                            if (!str.equals("action_recycle_all")) {
                                return;
                            }
                            break;
                        default:
                            return;
                    }
                    BottomMenuHelper bottomMenuHelper5 = this.this$0;
                    List list5 = CollectionsKt.toList(this.$set);
                    BottomMenuHelper.i(this.$callbackWrapper, bottomMenuHelper5, this.$trackCallerEntry, list5, true);
                    BottomMenuHelper bottomMenuHelper6 = this.this$0;
                    int i2 = this.$imageCount.element;
                    int i3 = this.$videoCount.element;
                    bottomMenuHelper6.getClass();
                    rkb rkb2 = rkb.f9520a;
                    pkb pkb2 = new pkb(null, IndexProtocol.METHOD_DELETE);
                    rkb.f9520a.getClass();
                    rkb.a("2006000008", pkb2);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0659a(String str, BottomMenuHelper bottomMenuHelper, Set<fue> set, int i, int i2, Integer num, boolean z, TrackCallerEntry trackCallerEntry, Ref.IntRef intRef, Ref.IntRef intRef2, BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper) {
                super(4);
                this.$actionId = str;
                this.this$0 = bottomMenuHelper;
                this.$set = set;
                this.$totalSelectedCount = i;
                this.$totalItemCount = i2;
                this.$neutralButtonTextColor = num;
                this.$isFromTimeline = z;
                this.$trackCallerEntry = trackCallerEntry;
                this.$imageCount = intRef;
                this.$videoCount = intRef2;
                this.$callbackWrapper = lifecycleCallbackWrapper;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, String str3, Boolean bool) {
                invoke(str, str2, str3, bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(String str, String str2, String str3, boolean z) {
                String str4;
                Intrinsics.checkNotNullParameter(str2, "confirmMsg");
                C0660a aVar = new C0660a(this.this$0, this.$actionId, this.$isFromTimeline, z, this.$set, this.$trackCallerEntry, this.$imageCount, this.$videoCount, this.$totalItemCount, this.$callbackWrapper);
                if (Intrinsics.areEqual(this.$actionId, "action_delete_recycled") || Intrinsics.areEqual(this.$actionId, "action_delete_all")) {
                    BottomMenuHelper bottomMenuHelper = this.this$0;
                    List<fue> list = CollectionsKt.toList(this.$set);
                    if (this.$totalSelectedCount == this.$totalItemCount) {
                        str4 = "action_delete_all";
                    } else {
                        str4 = this.$actionId;
                    }
                    Lazy<Integer> lazy = BottomMenuHelper.o;
                    bottomMenuHelper.A(list, str, str3, str2, str4, aVar, null);
                    return;
                }
                BottomMenuHelper bottomMenuHelper2 = this.this$0;
                Integer num = this.$neutralButtonTextColor;
                String str5 = this.$actionId;
                Lazy<Integer> lazy2 = BottomMenuHelper.o;
                bottomMenuHelper2.Z(num, str2, str, str3, str5, aVar);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Ref.IntRef intRef, Bundle bundle, Ref.IntRef intRef2, Ref.BooleanRef booleanRef, BottomMenuHelper bottomMenuHelper, Set<fue> set, int i, int i2, Resources resources, String str2, Integer num, boolean z, TrackCallerEntry trackCallerEntry, BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper) {
            super(1);
            this.$actionId = str;
            this.$imageCount = intRef;
            this.$specialCount = bundle;
            this.$videoCount = intRef2;
            this.$isContainCShot = booleanRef;
            this.this$0 = bottomMenuHelper;
            this.$set = set;
            this.$totalSelectedCount = i;
            this.$totalItemCount = i2;
            this.$resource = resources;
            this.$selectedAlbumName = str2;
            this.$neutralButtonTextColor = num;
            this.$isFromTimeline = z;
            this.$trackCallerEntry = trackCallerEntry;
            this.$callbackWrapper = lifecycleCallbackWrapper;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            invoke(bundle);
            return Unit.INSTANCE;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:45:0x0157, code lost:
            if (r2.equals("action_delete_recycled") == false) goto L_0x0173;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:50:0x0171, code lost:
            if (r2.equals("action_delete_all") == false) goto L_0x0173;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:61:0x019d, code lost:
            r2 = r10.getString(com.oplus.gallery.basebiz.R$string.base_delete_single_permanently);
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2);
         */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x00e0  */
        /* JADX WARNING: Removed duplicated region for block: B:29:0x00e9  */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x0134  */
        /* JADX WARNING: Removed duplicated region for block: B:40:0x0146  */
        /* JADX WARNING: Removed duplicated region for block: B:49:0x016d  */
        /* JADX WARNING: Removed duplicated region for block: B:63:0x01a8 A[ADDED_TO_REGION] */
        /* JADX WARNING: Removed duplicated region for block: B:66:0x01ae  */
        /* JADX WARNING: Removed duplicated region for block: B:78:0x01c9  */
        /* JADX WARNING: Removed duplicated region for block: B:79:0x01cb  */
        /* JADX WARNING: Removed duplicated region for block: B:81:0x01ce  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(android.os.Bundle r30) {
            /*
            // Method dump skipped, instructions count: 475
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.helper.o.a.invoke(android.os.Bundle):void");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o(BottomMenuHelper bottomMenuHelper, String str, Ref.IntRef intRef, Bundle bundle, Ref.IntRef intRef2, Ref.BooleanRef booleanRef, int i, int i2, Resources resources, String str2, Integer num, boolean z, TrackCallerEntry trackCallerEntry, BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper) {
        super(1);
        this.this$0 = bottomMenuHelper;
        this.$actionId = str;
        this.$imageCount = intRef;
        this.$specialCount = bundle;
        this.$videoCount = intRef2;
        this.$isContainCShot = booleanRef;
        this.$totalSelectedCount = i;
        this.$totalItemCount = i2;
        this.$resource = resources;
        this.$selectedAlbumName = str2;
        this.$neutralButtonTextColor = num;
        this.$isFromTimeline = z;
        this.$trackCallerEntry = trackCallerEntry;
        this.$callbackWrapper = lifecycleCallbackWrapper;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Set<? extends fue> set) {
        invoke((Set<fue>) set);
        return Unit.INSTANCE;
    }

    public final void invoke(Set<fue> set) {
        nrj nrj;
        Intrinsics.checkNotNullParameter(set, "set");
        WeakReference<nrj> weakReference = this.this$0.b;
        if (weakReference != null && (nrj = weakReference.get()) != null) {
            nrj.getSelectedItemImageAndVideoCount(new a(this.$actionId, this.$imageCount, this.$specialCount, this.$videoCount, this.$isContainCShot, this.this$0, set, this.$totalSelectedCount, this.$totalItemCount, this.$resource, this.$selectedAlbumName, this.$neutralButtonTextColor, this.$isFromTimeline, this.$trackCallerEntry, this.$callbackWrapper));
        }
    }
}
