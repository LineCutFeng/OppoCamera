package com.oplus.gallery.business_lib.helper;

import android.content.res.Resources;
import com.oplus.aiunit.vision.fn0;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.jji;
import com.oplus.aiunit.vision.jxc;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nrj;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class m extends Lambda implements Function1<Set<? extends fue>, Unit> {
    final /* synthetic */ BottomMenuHelper.LifecycleCallbackWrapper $callbackWrapper;
    final /* synthetic */ Resources $resources;
    final /* synthetic */ TrackCallerEntry $trackCallerEntry;
    final /* synthetic */ BottomMenuHelper this$0;

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ BottomMenuHelper.LifecycleCallbackWrapper $callbackWrapper;
        final /* synthetic */ Set<fue> $set;
        final /* synthetic */ TrackCallerEntry $trackCallerEntry;
        final /* synthetic */ BottomMenuHelper this$0;

        /* compiled from: BottomMenuHelper.kt */
        /* renamed from: com.oplus.gallery.business_lib.helper.m$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0658a extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
            final /* synthetic */ BottomMenuHelper.LifecycleCallbackWrapper $callbackWrapper;
            final /* synthetic */ Set<fue> $set;
            final /* synthetic */ BottomMenuHelper this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0658a(BottomMenuHelper bottomMenuHelper, BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper, Set<fue> set) {
                super(2);
                this.this$0 = bottomMenuHelper;
                this.$callbackWrapper = lifecycleCallbackWrapper;
                this.$set = set;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
                invoke(str, map);
                return Unit.INSTANCE;
            }

            public final void invoke(String str, Map<String, ? extends Object> map) {
                nrj nrj;
                Intrinsics.checkNotNullParameter(str, AIAskManager.TRACE_EVENT_KEY_RESULT_CODE);
                kg8.b("BottomMenuHelper", 3, "Action : 10 on complete: resultCode:" + str + "resultMap:" + map);
                WeakReference<nrj> weakReference = this.this$0.b;
                if (!(weakReference == null || (nrj = weakReference.get()) == null)) {
                    nrj.exitSelectionMode();
                }
                this.this$0.U();
                BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper = this.$callbackWrapper;
                if (lifecycleCallbackWrapper != null) {
                    lifecycleCallbackWrapper.b(CollectionsKt.toList(this.$set), 2);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(TrackCallerEntry trackCallerEntry, Set<fue> set, BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper, BottomMenuHelper bottomMenuHelper) {
            super(1);
            this.$trackCallerEntry = trackCallerEntry;
            this.$set = set;
            this.$callbackWrapper = lifecycleCallbackWrapper;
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
            String albumsActionCurrentPage = this.$trackCallerEntry.getAlbumsActionCurrentPage();
            fn0.g(null, null, TrackHelper.VALUE_SOURCE_QQ_0, this.$trackCallerEntry.getCurrentAlbumName(), this.$trackCallerEntry.getPath(), albumsActionCurrentPage, null, null, null, Integer.valueOf(i == -3 ? 1 : 2), CollectionsKt.toList(this.$set), 2951);
            if (i != -3) {
                BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper = this.$callbackWrapper;
                if (lifecycleCallbackWrapper != null) {
                    lifecycleCallbackWrapper.b(null, 3);
                    return;
                }
                return;
            }
            BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper2 = this.$callbackWrapper;
            if (lifecycleCallbackWrapper2 != null) {
                lifecycleCallbackWrapper2.b(null, 1);
            }
            BottomMenuHelper bottomMenuHelper = this.this$0;
            int i2 = R$string.base_deleting;
            int size = this.$set.size();
            Lazy<Integer> lazy = BottomMenuHelper.o;
            bottomMenuHelper.e0(i2, size, 0);
            jji jji = new jji();
            List<fue> list = CollectionsKt.toList(this.$set);
            Intrinsics.checkNotNullParameter(list, "recycleList");
            jji.d = list;
            jji.f8198a = this.$trackCallerEntry;
            jxc.f(10, jji.a(), new C0658a(this.this$0, this.$callbackWrapper, this.$set), 8);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m(BottomMenuHelper bottomMenuHelper, Resources resources, TrackCallerEntry trackCallerEntry, BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper) {
        super(1);
        this.this$0 = bottomMenuHelper;
        this.$resources = resources;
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
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(set, "set");
        WeakReference<nrj> weakReference = this.this$0.b;
        if (weakReference != null && (nrj = weakReference.get()) != null) {
            int selectedItemCount = nrj.getSelectedItemCount();
            if (selectedItemCount > 1) {
                str = this.$resources.getQuantityString(R$plurals.base_delete_selected_these_memories_title, selectedItemCount, Integer.valueOf(selectedItemCount));
            } else {
                str = this.$resources.getString(R$string.base_delete_selected_this_memories_title);
            }
            Intrinsics.checkNotNull(str);
            if (selectedItemCount > 1) {
                str2 = this.$resources.getQuantityString(R$plurals.base_delete_selected_these_memories_message, selectedItemCount, Integer.valueOf(selectedItemCount));
            } else {
                str2 = this.$resources.getString(R$string.base_delete_selected_this_memories_message);
            }
            Intrinsics.checkNotNull(str2);
            BottomMenuHelper bottomMenuHelper = this.this$0;
            String string = this.$resources.getString(R$string.base_comfirm_delete);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            BottomMenuHelper.a0(bottomMenuHelper, string, str2, str, "action_delete_memories", new a(this.$trackCallerEntry, set, this.$callbackWrapper, this.this$0), 8);
        }
    }
}
