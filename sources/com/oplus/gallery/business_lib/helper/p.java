package com.oplus.gallery.business_lib.helper;

import android.content.res.Resources;
import android.os.Bundle;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.nrj;
import com.oplus.aiunit.vision.pkb;
import com.oplus.aiunit.vision.rkb;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.support.appcompat.R$attr;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class p extends Lambda implements Function1<Set<? extends fue>, Unit> {
    final /* synthetic */ String $actionId;
    final /* synthetic */ BottomMenuHelper.LifecycleCallbackWrapper $callbackWrapper;
    final /* synthetic */ Ref.BooleanRef $isContainCShot;
    final /* synthetic */ Resources $resource;
    final /* synthetic */ int $totalItemCount;
    final /* synthetic */ TrackCallerEntry $trackCallerEntry;
    final /* synthetic */ BottomMenuHelper this$0;

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ String $actionId;
        final /* synthetic */ BottomMenuHelper.LifecycleCallbackWrapper $callbackWrapper;
        final /* synthetic */ Ref.BooleanRef $isContainCShot;
        final /* synthetic */ Resources $resource;
        final /* synthetic */ Set<fue> $set;
        final /* synthetic */ int $totalItemCount;
        final /* synthetic */ TrackCallerEntry $trackCallerEntry;
        final /* synthetic */ BottomMenuHelper this$0;

        /* compiled from: BottomMenuHelper.kt */
        /* renamed from: com.oplus.gallery.business_lib.helper.p$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0661a extends Lambda implements Function1<Integer, Unit> {
            final /* synthetic */ BottomMenuHelper.LifecycleCallbackWrapper $callbackWrapper;
            final /* synthetic */ int $imageCount;
            final /* synthetic */ Set<fue> $set;
            final /* synthetic */ int $totalItemCount;
            final /* synthetic */ TrackCallerEntry $trackCallerEntry;
            final /* synthetic */ int $videoCount;
            final /* synthetic */ BottomMenuHelper this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0661a(BottomMenuHelper bottomMenuHelper, int i, TrackCallerEntry trackCallerEntry, BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper, Set<fue> set, int i2, int i3) {
                super(1);
                this.this$0 = bottomMenuHelper;
                this.$totalItemCount = i;
                this.$trackCallerEntry = trackCallerEntry;
                this.$callbackWrapper = lifecycleCallbackWrapper;
                this.$set = set;
                this.$imageCount = i2;
                this.$videoCount = i3;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                if (i == -3) {
                    BottomMenuHelper.D(this.this$0, "action_recycle_all", this.$totalItemCount, null, this.$trackCallerEntry, false, null, null, this.$callbackWrapper, 228);
                    return;
                }
                BottomMenuHelper.c(this.this$0, "action_recycle_all", i, this.$set, this.$trackCallerEntry, this.$imageCount, this.$videoCount);
                if (i == -2) {
                    BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper = this.$callbackWrapper;
                    if (lifecycleCallbackWrapper != null) {
                        lifecycleCallbackWrapper.b(null, 3);
                        return;
                    }
                    return;
                }
                BottomMenuHelper bottomMenuHelper = this.this$0;
                List list = CollectionsKt.toList(this.$set);
                BottomMenuHelper.i(this.$callbackWrapper, bottomMenuHelper, this.$trackCallerEntry, list, true);
                this.this$0.getClass();
                rkb rkb = rkb.f9520a;
                pkb pkb = new pkb(null, IndexProtocol.METHOD_DELETE);
                rkb.f9520a.getClass();
                rkb.a("2006000008", pkb);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BottomMenuHelper bottomMenuHelper, String str, Ref.BooleanRef booleanRef, Set<fue> set, Resources resources, int i, TrackCallerEntry trackCallerEntry, BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper) {
            super(1);
            this.this$0 = bottomMenuHelper;
            this.$actionId = str;
            this.$isContainCShot = booleanRef;
            this.$set = set;
            this.$resource = resources;
            this.$totalItemCount = i;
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

        public final void invoke(Bundle bundle) {
            int i;
            String str;
            int i2;
            int i3;
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            int i4 = bundle.getInt("key_image_count", 0);
            int i5 = bundle.getInt("key_video_count", 0);
            WeakReference<BaseActivity> weakReference = this.this$0.f13559a;
            Integer num = null;
            Integer valueOf = (weakReference == null || weakReference.get() == null) ? null : Integer.valueOf(COUIContextUtil.getAttrColor(weakReference.get(), R$attr.couiColorError));
            if (!(weakReference == null || weakReference.get() == null)) {
                num = Integer.valueOf(COUIContextUtil.getAttrColor(weakReference.get(), R$attr.couiColorPrimaryTextOnPopup));
            }
            Pair pair = new Pair(valueOf, num);
            Integer num2 = (Integer) pair.component1();
            Integer num3 = (Integer) pair.component2();
            if (Intrinsics.areEqual(this.$actionId, "action_recycle") && i4 > 0) {
                this.$isContainCShot.element = BottomMenuHelper.e(this.this$0, CollectionsKt.toList(this.$set));
            }
            if (this.$isContainCShot.element) {
                i = 2;
            } else {
                this.this$0.getClass();
                i = i5 == 0 ? 1 : i4 == 0 ? 3 : 2;
            }
            BottomMenuHelper bottomMenuHelper = this.this$0;
            Resources resources = this.$resource;
            int i6 = this.$totalItemCount;
            C0661a aVar = new C0661a(bottomMenuHelper, i6, this.$trackCallerEntry, this.$callbackWrapper, this.$set, i4, i5);
            bottomMenuHelper.getClass();
            bottomMenuHelper.i = new BottomMenuHelper.f(aVar, bottomMenuHelper);
            Triple<String, String, String> O = bottomMenuHelper.O(resources, false, i);
            if (i4 == 0) {
                if (i6 == i5) {
                    str = resources.getString(R$string.base_delete_seleted_all_video_title);
                } else {
                    str = resources.getQuantityString(R$plurals.base_delete_seleted_these_video_title, i5, Integer.valueOf(i5));
                }
                Intrinsics.checkNotNull(str);
            } else if (i5 == 0) {
                if (i6 == i4) {
                    if (!bottomMenuHelper.L() || i != 2) {
                        i3 = R$string.base_delete_seleted_all_photo_title;
                    } else {
                        i3 = R$string.base_delete_seleted_all_project_title;
                    }
                    str = resources.getString(i3);
                } else {
                    if (!bottomMenuHelper.L() || i != 2) {
                        i2 = R$plurals.base_delete_seleted_these_photo_title;
                    } else {
                        i2 = R$plurals.base_delete_seleted_these_project_title;
                    }
                    str = resources.getQuantityString(i2, i4, Integer.valueOf(i4));
                }
                Intrinsics.checkNotNull(str);
            } else {
                int i7 = i4 + i5;
                if (i6 == i7) {
                    str = resources.getString(R$string.base_delete_seleted_all_project_title);
                } else {
                    str = resources.getQuantityString(R$plurals.base_delete_seleted_these_project_title, i7, Integer.valueOf(i7));
                }
                Intrinsics.checkNotNull(str);
            }
            bottomMenuHelper.d0(str, O.getThird(), O.getFirst(), O.getSecond(), num3, num2);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p(BottomMenuHelper bottomMenuHelper, String str, Ref.BooleanRef booleanRef, Resources resources, int i, TrackCallerEntry trackCallerEntry, BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper) {
        super(1);
        this.this$0 = bottomMenuHelper;
        this.$actionId = str;
        this.$isContainCShot = booleanRef;
        this.$resource = resources;
        this.$totalItemCount = i;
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
            nrj.getSelectedItemImageAndVideoCount(new a(this.this$0, this.$actionId, this.$isContainCShot, set, this.$resource, this.$totalItemCount, this.$trackCallerEntry, this.$callbackWrapper));
        }
    }
}
