package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.photo_page.R$string;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoMenuSetCoverActionRule.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuSetCoverActionRule$execute$1", f = "PhotoMenuSetCoverActionRule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nPhotoMenuSetCoverActionRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuSetCoverActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuSetCoverActionRule$execute$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,86:1\n1#2:87\n*E\n"})
/* loaded from: classes8.dex */
public final class ceg extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ Function0<Unit> $onDone;
    final /* synthetic */ PhotoItemViewData $viewData;
    int label;
    final /* synthetic */ deg this$0;

    /* compiled from: PhotoMenuSetCoverActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
        final /* synthetic */ Function0<Unit> $onDone;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function0<Unit> function0) {
            super(2);
            this.$onDone = function0;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
            invoke(str, map);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
            this.$onDone.invoke();
        }
    }

    /* compiled from: PhotoMenuSetCoverActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class b implements ee0 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ deg f2760a;

        /* compiled from: PhotoMenuSetCoverActionRule.kt */
        @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuSetCoverActionRule$execute$1$coverSetter$1$setAlbumCover$1", f = "PhotoMenuSetCoverActionRule.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $coverItemPath;
            int label;
            final /* synthetic */ deg this$0;

            /* compiled from: PhotoMenuSetCoverActionRule.kt */
            /* renamed from: com.oplus.aiunit.vision.ceg$b$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0131a extends Lambda implements Function0<String> {
                final /* synthetic */ String $coverItemPath;
                final /* synthetic */ boolean $result;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0131a(boolean z, String str) {
                    super(0);
                    this.$result = z;
                    this.$coverItemPath = str;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[execute]set cover , result : " + this.$result + " , cover path : " + this.$coverItemPath;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(deg deg, String str, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = deg;
                this.$coverItemPath = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$coverItemPath, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String str;
                j8a j8a;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    j H = this.this$0.c.H();
                    fue b = fue.b(this.$coverItemPath);
                    Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
                    this.label = 1;
                    if (!H.w()) {
                        kg8.s("PhotoDataLoadingViewModel", 3, null, new imf(b), 4);
                    }
                    n55<qlc> n55 = H.l;
                    if (n55 == null) {
                        kg8.s("PhotoDataLoadingViewModel", 3, null, new lmf(b), 4);
                        obj = Boxing.boxBoolean(false);
                    } else {
                        pga d = n55.d();
                        if (d == null) {
                            kg8.s("PhotoDataLoadingViewModel", 3, null, new kmf(b), 4);
                            obj = Boxing.boxBoolean(false);
                        } else {
                            pga d2 = n55.d();
                            if (d2 instanceof j8a) {
                                j8a = (j8a) d2;
                            } else {
                                j8a = null;
                            }
                            if (j8a == null) {
                                kg8.s("PhotoDataLoadingViewModel", 3, null, new jmf(b, d), 4);
                                obj = Boxing.boxBoolean(false);
                            } else {
                                obj = j8a.a(b);
                            }
                        }
                    }
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean booleanValue = ((Boolean) obj).booleanValue();
                kg8.z("PhotoMenuSetCoverActionRule", null, new C0131a(booleanValue, this.$coverItemPath));
                if (booleanValue) {
                    str = this.this$0.c.getContext().getString(R$string.photopage_album_cover_set_succeed);
                } else {
                    str = this.this$0.c.getContext().getString(R$string.photopage_album_cover_set_failed);
                }
                Intrinsics.checkNotNull(str);
                this.this$0.c.S().N(str);
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public b(deg deg) {
            this.f2760a = deg;
        }

        @Override // com.oplus.aiunit.vision.ee0
        public final void u(String str) {
            Intrinsics.checkNotNullParameter(str, "coverItemPath");
            deg deg = this.f2760a;
            Job unused = BuildersKt__Builders_commonKt.launch$default(deg.c, Dispatchers.getIO(), null, new a(deg, str, null), 2, null);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ceg(deg deg, PhotoItemViewData photoItemViewData, qlc qlc, Function0<Unit> function0, Continuation<? super ceg> continuation) {
        super(2, continuation);
        this.this$0 = deg;
        this.$viewData = photoItemViewData;
        this.$mediaItem = qlc;
        this.$onDone = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ceg(this.this$0, this.$viewData, this.$mediaItem, this.$onDone, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            PhotoInputArgumentsViewModel.DataSource value = this.this$0.c.J().f.getValue();
            if (value != null) {
                qlc qlc = this.$mediaItem;
                str = value.b;
                if (StringsKt.isBlank(str)) {
                    fue fue = qlc.b;
                    if (fue != null) {
                        str = fue.toString();
                    }
                }
                TrackCallerEntry trackCallerEntry = new TrackCallerEntry("picture_fragment", str, "photo_page", null, null, 24, null);
                b bVar = new b(this.this$0);
                y0k y0k = new y0k();
                BaseFragment baseFragment = this.this$0.k;
                Intrinsics.checkNotNullParameter(baseFragment, "fragment");
                y0k.f = new WeakReference<>(baseFragment);
                String str2 = this.$viewData.c;
                Intrinsics.checkNotNullParameter(str2, "coverPath");
                y0k.d = str2;
                y0k.e = bVar;
                y0k.f8198a = trackCallerEntry;
                jxc.f(48, y0k.a(), new a(this.$onDone), 8);
                return Unit.INSTANCE;
            }
            str = null;
            TrackCallerEntry trackCallerEntry = new TrackCallerEntry("picture_fragment", str, "photo_page", null, null, 24, null);
            b bVar = new b(this.this$0);
            y0k y0k = new y0k();
            BaseFragment baseFragment = this.this$0.k;
            Intrinsics.checkNotNullParameter(baseFragment, "fragment");
            y0k.f = new WeakReference<>(baseFragment);
            String str2 = this.$viewData.c;
            Intrinsics.checkNotNullParameter(str2, "coverPath");
            y0k.d = str2;
            y0k.e = bVar;
            y0k.f8198a = trackCallerEntry;
            jxc.f(48, y0k.a(), new a(this.$onDone), 8);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ceg) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
