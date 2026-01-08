package com.oplus.gallery.business_lib.helper;

import androidx.lifecycle.Lifecycle;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.k63;
import com.oplus.aiunit.vision.o63;
import com.oplus.aiunit.vision.t1l;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class q extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ String $actionId;
    final /* synthetic */ int $cShotCount;
    final /* synthetic */ BottomMenuHelper.h $confirmProgressListener;
    final /* synthetic */ fue $itemPath;
    final /* synthetic */ Lifecycle $lifecycle;
    final /* synthetic */ String $setPathString;
    final /* synthetic */ TrackCallerEntry $trackCallerEntry;
    final /* synthetic */ BottomMenuHelper this$0;

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function2<List<? extends fue>, Integer, Unit> {
        final /* synthetic */ BottomMenuHelper.h $confirmProgressListener;
        final /* synthetic */ String $setPathString;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BottomMenuHelper.h hVar, String str) {
            super(2);
            this.$confirmProgressListener = hVar;
            this.$setPathString = str;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list, Integer num) {
            invoke((List<fue>) list, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(List<fue> list, int i) {
            if (i == 0) {
                BottomMenuHelper.h hVar = this.$confirmProgressListener;
                if (hVar != null) {
                    hVar.a(list);
                }
                String str = this.$setPathString;
                if (str != null ? str.equals(t1l.G1.toString()) : false) {
                    o63.a("200600220", new k63(1));
                }
            }
        }
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function2<List<? extends fue>, Integer, Unit> {
        final /* synthetic */ BottomMenuHelper.h $confirmProgressListener;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(BottomMenuHelper.h hVar) {
            super(2);
            this.$confirmProgressListener = hVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list, Integer num) {
            invoke((List<fue>) list, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(List<fue> list, int i) {
            BottomMenuHelper.h hVar;
            if (i == 0 && (hVar = this.$confirmProgressListener) != null) {
                hVar.a(list);
            }
        }
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function2<List<? extends fue>, Integer, Unit> {
        final /* synthetic */ BottomMenuHelper.h $confirmProgressListener;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(BottomMenuHelper.h hVar) {
            super(2);
            this.$confirmProgressListener = hVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list, Integer num) {
            invoke((List<fue>) list, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(List<fue> list, int i) {
            BottomMenuHelper.h hVar;
            if (i == 0 && (hVar = this.$confirmProgressListener) != null) {
                hVar.a(list);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q(String str, BottomMenuHelper bottomMenuHelper, BottomMenuHelper.h hVar, fue fue, int i, Lifecycle lifecycle, TrackCallerEntry trackCallerEntry, String str2) {
        super(1);
        this.$actionId = str;
        this.this$0 = bottomMenuHelper;
        this.$confirmProgressListener = hVar;
        this.$itemPath = fue;
        this.$cShotCount = i;
        this.$lifecycle = lifecycle;
        this.$trackCallerEntry = trackCallerEntry;
        this.$setPathString = str2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        if (Intrinsics.areEqual(this.$actionId, "action_delete_recycled")) {
            BottomMenuHelper.a(this.this$0, this.$actionId);
        }
        if (i == -3) {
            BottomMenuHelper.h hVar = this.$confirmProgressListener;
            if (hVar != null) {
                hVar.b();
            }
            String str = this.$actionId;
            int hashCode = str.hashCode();
            boolean z = true;
            if (hashCode != -832831094) {
                if (hashCode != -818191995) {
                    if (hashCode == 1323263036 && str.equals("action_delete_recycled")) {
                        BottomMenuHelper.b(this.this$0, CollectionsKt.listOf(this.$itemPath), this.$trackCallerEntry, new BottomMenuHelper.LifecycleCallbackWrapper(this.$lifecycle, new b(this.$confirmProgressListener)));
                    }
                } else if (str.equals("action_restore")) {
                    List listOf = CollectionsKt.listOf(this.$itemPath);
                    if (this.$cShotCount <= 0) {
                        z = false;
                    }
                    BottomMenuHelper.j(new BottomMenuHelper.LifecycleCallbackWrapper(this.$lifecycle, new c(this.$confirmProgressListener)), this.this$0, this.$trackCallerEntry, listOf, z);
                }
            } else if (str.equals("action_recycle")) {
                List listOf2 = CollectionsKt.listOf(this.$itemPath);
                if (this.$cShotCount <= 0) {
                    z = false;
                }
                BottomMenuHelper.i(new BottomMenuHelper.LifecycleCallbackWrapper(this.$lifecycle, new a(this.$confirmProgressListener, this.$setPathString)), this.this$0, this.$trackCallerEntry, listOf2, z);
            }
        }
    }
}
