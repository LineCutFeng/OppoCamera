package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.mappage.MapViewFragment;
import com.oplus.gallery.mappage.R$id;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MapViewFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.mappage.MapViewFragment$processMarkerPick$1", f = "MapViewFragment.kt", i = {}, l = {474}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class b9c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $index;
    final /* synthetic */ ArrayList<fue> $items;
    int label;
    final /* synthetic */ MapViewFragment this$0;

    /* compiled from: MapViewFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.mappage.MapViewFragment$processMarkerPick$1$1", f = "MapViewFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $index;
        int label;
        final /* synthetic */ MapViewFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(MapViewFragment mapViewFragment, int i, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = mapViewFragment;
            this.$index = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$index, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            boolean z;
            int i;
            CharSequence title;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MapViewFragment mapViewFragment = this.this$0;
                int i2 = this.$index;
                int i3 = MapViewFragment.I0;
                mapViewFragment.getClass();
                Bundle bundle = new Bundle();
                fue fue = mapViewFragment.o0;
                String str2 = null;
                if (fue != null) {
                    str = fue.toString();
                } else {
                    str = null;
                }
                bundle.putString("media-path", str);
                bundle.putBoolean("hide_internal_toolbar", false);
                bundle.putInt("from_page", 3);
                FragmentActivity activity = mapViewFragment.getActivity();
                if (!(activity == null || (title = activity.getTitle()) == null)) {
                    str2 = title.toString();
                }
                bundle.putString("album_title", str2);
                bundle.putBoolean("album_support_personal_filter", false);
                bundle.putInt("path_child_index", i2);
                if (mapViewFragment.getParentFragment() == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    i = R$id.base_fragment_container;
                } else {
                    i = e65.d(mapViewFragment.getActivity());
                }
                BaseFragment.D2(mapViewFragment, 0, i, new pkh("router://main/album_fragment"), null, null, bundle, BaseFragment.B, 24);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b9c(MapViewFragment mapViewFragment, ArrayList<fue> arrayList, int i, Continuation<? super b9c> continuation) {
        super(2, continuation);
        this.this$0 = mapViewFragment;
        this.$items = arrayList;
        this.$index = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new b9c(this.this$0, this.$items, this.$index, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x00ba A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            r16 = this;
            r0 = r16
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x001a
            if (r2 != r3) goto L_0x0012
            kotlin.ResultKt.throwOnFailure(r17)
            goto L_0x00bb
        L_0x0012:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x001a:
            kotlin.ResultKt.throwOnFailure(r17)
            com.oplus.gallery.mappage.MapViewFragment r2 = r0.this$0
            java.util.ArrayList<com.oplus.aiunit.vision.fue> r4 = r0.$items
            int r5 = r0.$index
            int r6 = com.oplus.gallery.mappage.MapViewFragment.I0
            r2.getClass()
            if (r4 == 0) goto L_0x0033
            boolean r6 = r4.isEmpty()
            if (r6 == 0) goto L_0x0031
            goto L_0x0033
        L_0x0031:
            r6 = 0
            goto L_0x0034
        L_0x0033:
            r6 = r3
        L_0x0034:
            r7 = 0
            r8 = 3
            if (r6 == 0) goto L_0x0040
            java.lang.String r4 = "MapViewFragment"
            java.lang.String r5 = "createAlbum, Path items are null or empty"
            com.oplus.aiunit.vision.kg8.G(r8, r4, r5)
            goto L_0x00a1
        L_0x0040:
            com.oplus.aiunit.vision.fue r6 = com.oplus.aiunit.vision.t1l.h1
            com.oplus.aiunit.vision.fue r5 = r6.c(r5)
            java.lang.String r6 = "getChild(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            com.oplus.aiunit.vision.wmc r5 = com.oplus.aiunit.vision.j45.h(r5)
            boolean r6 = r5 instanceof com.oplus.aiunit.vision.r6c
            if (r6 == 0) goto L_0x0056
            com.oplus.aiunit.vision.r6c r5 = (com.oplus.aiunit.vision.r6c) r5
            goto L_0x0057
        L_0x0056:
            r5 = r7
        L_0x0057:
            if (r5 == 0) goto L_0x00a1
            r5.i = r4
            long r9 = java.lang.System.currentTimeMillis()
            java.util.List r6 = com.oplus.aiunit.vision.fwb.j(r4, r3)
            long r11 = java.lang.System.currentTimeMillis()
            monitor-enter(r5)
            r5.I0(r6)     // Catch: all -> 0x009e
            monitor-exit(r5)     // Catch: all -> 0x009e
            long r13 = java.lang.System.currentTimeMillis()
            java.lang.String r6 = "MapAlbum"
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            java.lang.String r3 = "setMediaItems size "
            r15.<init>(r3)
            int r3 = r4.size()
            r15.append(r3)
            java.lang.String r3 = ", step1 time cost: "
            r15.append(r3)
            long r3 = r11 - r9
            r15.append(r3)
            java.lang.String r3 = ", step2 time cost: "
            r15.append(r3)
            long r13 = r13 - r11
            r15.append(r13)
            java.lang.String r3 = r15.toString()
            com.oplus.aiunit.vision.kg8.b(r6, r8, r3)
            com.oplus.aiunit.vision.fue r3 = r5.b
            goto L_0x00a2
        L_0x009e:
            r0 = move-exception
            monitor-exit(r5)     // Catch: all -> 0x009e
            throw r0
        L_0x00a1:
            r3 = r7
        L_0x00a2:
            r2.o0 = r3
            kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
            com.oplus.aiunit.vision.b9c$a r3 = new com.oplus.aiunit.vision.b9c$a
            com.oplus.gallery.mappage.MapViewFragment r4 = r0.this$0
            int r5 = r0.$index
            r3.<init>(r4, r5, r7)
            r4 = 1
            r0.label = r4
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r3, r0)
            if (r0 != r1) goto L_0x00bb
            return r1
        L_0x00bb:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.b9c.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((b9c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
