package com.oplus.gallery.business_lib.helper;

import com.oplus.aiunit.vision.eyc;
import com.oplus.aiunit.vision.fn0;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.jxc;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.rkk;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class d extends Lambda implements Function1<Set<? extends fue>, Unit> {
    final /* synthetic */ String $actionId;
    final /* synthetic */ BottomMenuHelper.LifecycleCallbackWrapper $callbackWrapper;
    final /* synthetic */ String $confirmMsg;
    final /* synthetic */ boolean $enable;
    final /* synthetic */ String $hint;
    final /* synthetic */ String $title;
    final /* synthetic */ TrackCallerEntry $trackCallerEntry;
    final /* synthetic */ BottomMenuHelper this$0;

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ String $actionId;
        final /* synthetic */ BottomMenuHelper.LifecycleCallbackWrapper $callbackWrapper;
        final /* synthetic */ Set<fue> $set;
        final /* synthetic */ TrackCallerEntry $trackCallerEntry;
        final /* synthetic */ BottomMenuHelper this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(TrackCallerEntry trackCallerEntry, Set<fue> set, BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper, String str, BottomMenuHelper bottomMenuHelper) {
            super(1);
            this.$trackCallerEntry = trackCallerEntry;
            this.$set = set;
            this.$callbackWrapper = lifecycleCallbackWrapper;
            this.$actionId = str;
            this.this$0 = bottomMenuHelper;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            fn0.g(null, null, TrackHelper.VALUE_SOURCE_MESSENGER_2, this.$trackCallerEntry.getCurrentAlbumName(), this.$trackCallerEntry.getPath(), this.$trackCallerEntry.getAlbumsActionCurrentPage(), null, null, null, Integer.valueOf(i == -3 ? 1 : 2), CollectionsKt.toList(this.$set), 2951);
            if (i != -3) {
                BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper = this.$callbackWrapper;
                if (lifecycleCallbackWrapper != null) {
                    lifecycleCallbackWrapper.b(null, 3);
                }
            } else if (Intrinsics.areEqual(this.$actionId, "action_merge_and_move_to_person_album")) {
                BottomMenuHelper bottomMenuHelper = this.this$0;
                List<fue> list = CollectionsKt.toList(this.$set);
                TrackCallerEntry trackCallerEntry = this.$trackCallerEntry;
                BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper2 = this.$callbackWrapper;
                Lazy<Integer> lazy = BottomMenuHelper.o;
                bottomMenuHelper.getClass();
                kg8.b("BottomMenuHelper", 3, "mergeOtherPersonAlbum: path list: " + list + ", enable: true");
                if (list.size() > 1) {
                    bottomMenuHelper.e0(R$string.base_merge_and_showing, list.size(), 0);
                }
                if (lifecycleCallbackWrapper2 != null) {
                    lifecycleCallbackWrapper2.b(list, 1);
                }
                eyc eyc = new eyc();
                Intrinsics.checkNotNullParameter(list, "paths");
                eyc.e = list;
                eyc.d = true;
                eyc.f8198a = trackCallerEntry;
                jxc.f(6, eyc.a(), new s(bottomMenuHelper, lifecycleCallbackWrapper2, list), 8);
            } else if (Intrinsics.areEqual(this.$actionId, "action_merge_person_pet_album")) {
                BottomMenuHelper bottomMenuHelper2 = this.this$0;
                List<fue> list2 = CollectionsKt.toList(this.$set);
                TrackCallerEntry trackCallerEntry2 = this.$trackCallerEntry;
                BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper3 = this.$callbackWrapper;
                Lazy<Integer> lazy2 = BottomMenuHelper.o;
                bottomMenuHelper2.getClass();
                kg8.b("BottomMenuHelper", 3, "mergePersonAlbum: path list: " + list2 + ", enable: true");
                if (list2.size() > 1) {
                    bottomMenuHelper2.e0(R$string.base_merging, list2.size(), 0);
                }
                if (lifecycleCallbackWrapper3 != null) {
                    lifecycleCallbackWrapper3.b(list2, 1);
                }
                eyc eyc2 = new eyc();
                Intrinsics.checkNotNullParameter(list2, "paths");
                eyc2.e = list2;
                eyc2.d = false;
                eyc2.f8198a = trackCallerEntry2;
                jxc.f(6, eyc2.a(), new t(bottomMenuHelper2, lifecycleCallbackWrapper3, list2), 8);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(String str, BottomMenuHelper bottomMenuHelper, boolean z, TrackCallerEntry trackCallerEntry, BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper, String str2, String str3, String str4) {
        super(1);
        this.$actionId = str;
        this.this$0 = bottomMenuHelper;
        this.$enable = z;
        this.$trackCallerEntry = trackCallerEntry;
        this.$callbackWrapper = lifecycleCallbackWrapper;
        this.$confirmMsg = str2;
        this.$hint = str3;
        this.$title = str4;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Set<? extends fue> set) {
        invoke((Set<fue>) set);
        return Unit.INSTANCE;
    }

    public final void invoke(Set<fue> set) {
        Intrinsics.checkNotNullParameter(set, "set");
        String str = this.$actionId;
        if (Intrinsics.areEqual(str, "action_move_to_other_person_album") ? true : Intrinsics.areEqual(str, "action_move_to_person_album")) {
            BottomMenuHelper bottomMenuHelper = this.this$0;
            boolean z = this.$enable;
            List<fue> list = CollectionsKt.toList(set);
            TrackCallerEntry trackCallerEntry = this.$trackCallerEntry;
            BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper = this.$callbackWrapper;
            Lazy<Integer> lazy = BottomMenuHelper.o;
            bottomMenuHelper.getClass();
            if (!list.isEmpty()) {
                bottomMenuHelper.e0(z ? R$string.base_showing : R$string.base_hiding, list.size(), 0);
            }
            if (lifecycleCallbackWrapper != null) {
                lifecycleCallbackWrapper.b(list, 1);
            }
            rkk rkk = new rkk();
            Intrinsics.checkNotNullParameter(list, "paths");
            rkk.e = list;
            rkk.d = z;
            rkk.f8198a = trackCallerEntry;
            jxc.f(7, rkk.a(), new x(bottomMenuHelper, lifecycleCallbackWrapper, list), 8);
            fn0.g(null, null, this.$enable ? TrackHelper.VALUE_SOURCE_IS_IM : "14", this.$trackCallerEntry.getCurrentAlbumName(), this.$trackCallerEntry.getPath(), this.$trackCallerEntry.getAlbumsActionCurrentPage(), null, null, null, null, CollectionsKt.toList(set), 3975);
            return;
        }
        BottomMenuHelper bottomMenuHelper2 = this.this$0;
        String str2 = this.$confirmMsg;
        String str3 = this.$hint;
        String str4 = this.$title;
        String str5 = this.$actionId;
        BottomMenuHelper.a0(bottomMenuHelper2, str2, str3, str4, str5, new a(this.$trackCallerEntry, set, this.$callbackWrapper, str5, bottomMenuHelper2), 8);
    }
}
