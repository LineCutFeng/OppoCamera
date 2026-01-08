package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.track.producttracker.template.ClickTrackTemplate;
import com.oplus.gallery.photo_page.viewmodel.track.producttracker.template.PictureTrackTemplate;
import com.oplus.gallery.photo_page.viewmodel.track.producttracker.tracker.LiftShiftProductTracker;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ProductTracker.kt */
/* loaded from: classes8.dex */
public final class w5i implements sia {

    /* renamed from: a  reason: collision with root package name */
    public final PhotoViewModel f11570a;
    public final /* synthetic */ l9h b;
    public final /* synthetic */ khn c;
    public final /* synthetic */ LiftShiftProductTracker d;
    public final /* synthetic */ j1e e = new j1e();
    public final /* synthetic */ d5b f = new d5b();
    public final Lazy g = LazyKt.lazy(v5i.INSTANCE);

    /* compiled from: ProductTracker.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.track.producttracker.tracker.ProductTracker$trackVideoPlayerOperation$1", f = "ProductTracker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nProductTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductTracker.kt\ncom/oplus/gallery/photo_page/viewmodel/track/producttracker/tracker/ProductTracker$trackVideoPlayerOperation$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,216:1\n1#2:217\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $actionResultValue;
        final /* synthetic */ String $actionTypeValue;
        final /* synthetic */ String $touchEventValue;
        int label;
        final /* synthetic */ w5i this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(w5i w5i, String str, String str2, String str3, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = w5i;
            this.$touchEventValue = str;
            this.$actionResultValue = str2;
            this.$actionTypeValue = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$touchEventValue, this.$actionResultValue, this.$actionTypeValue, continuation);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r1v7, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r1v15, resolved type: T */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x0048  */
        /* JADX WARNING: Removed duplicated region for block: B:20:0x004b  */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x0085  */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x0088  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r10.label
                if (r0 != 0) goto L_0x00ba
                kotlin.jvm.internal.Ref$ObjectRef r11 = com.oplus.aiunit.vision.ou8.b(r11)
                com.oplus.aiunit.vision.w5i r0 = r10.this$0
                com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = r0.f11570a
                com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel r0 = r0.J()
                androidx.lifecycle.MutableLiveData<com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel$DataSource> r1 = r0.f
                java.lang.Object r1 = r1.getValue()
                com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel$DataSource r1 = (com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel.DataSource) r1
                r2 = 0
                if (r1 == 0) goto L_0x003b
                java.lang.String r1 = r1.b
                if (r1 == 0) goto L_0x003b
                com.oplus.aiunit.vision.fue r1 = com.oplus.aiunit.vision.fue.b(r1)
                com.oplus.gallery.business_lib.model.data.base.MediaObject r1 = com.oplus.aiunit.vision.j45.g(r1)
                if (r1 == 0) goto L_0x003b
                boolean r3 = r1 instanceof com.oplus.aiunit.vision.wmc
                if (r3 == 0) goto L_0x0033
                com.oplus.aiunit.vision.wmc r1 = (com.oplus.aiunit.vision.wmc) r1
                goto L_0x0034
            L_0x0033:
                r1 = r2
            L_0x0034:
                if (r1 == 0) goto L_0x003b
                java.lang.String r1 = r1.E()
                goto L_0x003c
            L_0x003b:
                r1 = r2
            L_0x003c:
                r11.element = r1
                androidx.lifecycle.MutableLiveData<com.oplus.gallery.basebiz.transition.InvokeFrom> r0 = r0.e
                java.lang.Object r0 = r0.getValue()
                com.oplus.gallery.basebiz.transition.InvokeFrom r0 = (com.oplus.gallery.basebiz.transition.InvokeFrom) r0
                if (r0 == 0) goto L_0x004b
                java.lang.String r0 = r0.b
                goto L_0x004c
            L_0x004b:
                r0 = r2
            L_0x004c:
                com.oplus.aiunit.vision.w5i r1 = r10.this$0
                com.oplus.aiunit.vision.e9h r4 = r1.b()
                com.oplus.aiunit.vision.w5i r5 = r10.this$0
                r1 = 3
                kotlin.Pair[] r1 = new kotlin.Pair[r1]
                java.lang.String r3 = "current_page"
                kotlin.Pair r0 = kotlin.TuplesKt.to(r3, r0)
                r3 = 0
                r1[r3] = r0
                java.lang.String r0 = "album_name"
                T r11 = r11.element
                kotlin.Pair r11 = kotlin.TuplesKt.to(r0, r11)
                r0 = 1
                r1[r0] = r11
                com.oplus.aiunit.vision.w5i r11 = r10.this$0
                com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r11 = r11.f11570a
                com.oplus.aiunit.vision.nig r11 = r11.P()
                com.oplus.aiunit.vision.sig r11 = r11.h()
                androidx.lifecycle.MutableLiveData<java.lang.Boolean> r11 = r11.f
                java.lang.Object r11 = r11.getValue()
                java.lang.Boolean r0 = java.lang.Boolean.TRUE
                boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r0)
                if (r11 == 0) goto L_0x0088
                java.lang.String r11 = "1"
                goto L_0x008a
            L_0x0088:
                java.lang.String r11 = "0"
            L_0x008a:
                java.lang.String r0 = "is_dlna"
                kotlin.Pair r11 = kotlin.TuplesKt.to(r0, r11)
                r0 = 2
                r1[r0] = r11
                java.util.Map r9 = kotlin.collections.MapsKt.mapOf(r1)
                java.lang.String r6 = r10.$touchEventValue
                java.lang.String r7 = r10.$actionResultValue
                java.lang.String r8 = r10.$actionTypeValue
                r4.getClass()
                java.lang.String r10 = "pictureTrack"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r10)
                java.lang.String r10 = "values"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r10)
                com.oplus.aiunit.vision.k9h r10 = new com.oplus.aiunit.vision.k9h
                r3 = r10
                r3.<init>(r4, r5, r6, r7, r8, r9)
                java.lang.String r11 = "2006007018"
                com.oplus.aiunit.vision.e9h.c(r11, r2, r10, r0)
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            L_0x00ba:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.w5i.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public w5i(PhotoViewModel photoViewModel, d3g d3g) {
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        Intrinsics.checkNotNullParameter(d3g, "mediaItemGetter");
        this.f11570a = photoViewModel;
        this.b = new l9h(photoViewModel, d3g);
        this.c = new khn(photoViewModel);
        this.d = new LiftShiftProductTracker(photoViewModel);
    }

    @Override // com.oplus.aiunit.vision.sia
    public final qlc a() {
        return this.b.a();
    }

    public final e9h b() {
        return (e9h) this.g.getValue();
    }

    public final void c(sia sia, String str) {
        b().getClass();
        if (sia != null) {
            e9h.c("2006007003", new ClickTrackTemplate(new PictureTrackTemplate.a(sia.e(), sia.a(), sia.g(), sia.f()), str), null, 4);
        }
    }

    public final void d(sia sia, String str) {
        b().getClass();
        if (sia != null) {
            e9h.c("2006007001", new ClickTrackTemplate(new PictureTrackTemplate.a(sia.e(), sia.a(), sia.g(), sia.f()), str), null, 4);
        }
    }

    @Override // com.oplus.aiunit.vision.sia
    public final String e() {
        return this.b.e();
    }

    @Override // com.oplus.aiunit.vision.sia
    public final String f() {
        return this.b.f();
    }

    @Override // com.oplus.aiunit.vision.sia
    public final String g() {
        return this.b.g();
    }

    public final void h(int i, Uri uri, String str, String str2, WeakReference<AVPlayer> weakReference, Function1<? super ExtraMap, Unit> function1) {
        Intrinsics.checkNotNullParameter(str, TrackHelper.KEY_ACTION_NAME);
        Intrinsics.checkNotNullParameter(str2, "actionData");
        Intrinsics.checkNotNullParameter(weakReference, "avPlayerRef");
        Intrinsics.checkNotNullParameter(function1, "content");
        this.c.a(i, uri, str, str2, weakReference, function1);
    }

    public final void i(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "touchEventValue");
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new a(this, str, str2, str3, null), 2, null);
    }
}
