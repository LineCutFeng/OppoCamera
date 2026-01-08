package com.oplus.gallery.explorepage.person;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Pair;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.vision.bbm;
import com.oplus.aiunit.vision.dgm;
import com.oplus.aiunit.vision.dh0;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.fe0;
import com.oplus.aiunit.vision.fn0;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.jxc;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.prk;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.rkb;
import com.oplus.aiunit.vision.sxe;
import com.oplus.aiunit.vision.txe;
import com.oplus.aiunit.vision.uxe;
import com.oplus.aiunit.vision.vam;
import com.oplus.aiunit.vision.vhc;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wv5;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.ybm;
import com.oplus.aiunit.vision.z2f;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$menu;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.business_lib.api.IScanDM;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment;
import com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.explorepage.R$id;
import com.oplus.gallery.explorepage.R$layout;
import com.oplus.gallery.foundation.ui.R$dimen;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import com.oplus.gallery.standard_lib.ui.toolbar.actionview.MenuButton;
import com.oplus.tbl.exoplayer2.extractor.ts.TsExtractor;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import okio.Utf8;

/* compiled from: PersonDetailAlbumFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/explorepage/person/PersonDetailAlbumFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/TimeNodeFragment;", "<init>", "()V", "explorepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPersonDetailAlbumFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonDetailAlbumFragment.kt\ncom/oplus/gallery/explorepage/person/PersonDetailAlbumFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,570:1\n68#2,4:571\n40#2:575\n56#2:576\n75#2:577\n262#2,2:578\n262#2,2:580\n*S KotlinDebug\n*F\n+ 1 PersonDetailAlbumFragment.kt\ncom/oplus/gallery/explorepage/person/PersonDetailAlbumFragment\n*L\n286#1:571,4\n286#1:575\n286#1:576\n286#1:577\n558#1:578,2\n564#1:580,2\n*E\n"})
/* loaded from: classes8.dex */
public final class PersonDetailAlbumFragment extends TimeNodeFragment {
    public static final /* synthetic */ int x1 = 0;
    public String n1;
    public long o1;
    public PersonDetailHeaderView q1;
    public prk s1;
    public DialogFragment t1;
    public boolean u1;
    public final String k1 = "person_details_timeline_fragment";
    public String l1 = "face_album";
    public final boolean m1 = true;
    public final Lazy p1 = LazyKt.lazy(new i(this));
    public boolean r1 = true;
    public final c v1 = new c(this);
    public final h w1 = new h(this);

    /* compiled from: PersonDetailAlbumFragment.kt */
    @SourceDebugExtension({"SMAP\nPersonDetailAlbumFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonDetailAlbumFragment.kt\ncom/oplus/gallery/explorepage/person/PersonDetailAlbumFragment$doViewCreated$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,570:1\n68#2,4:571\n40#2:575\n56#2:576\n75#2:577\n*S KotlinDebug\n*F\n+ 1 PersonDetailAlbumFragment.kt\ncom/oplus/gallery/explorepage/person/PersonDetailAlbumFragment$doViewCreated$1\n*L\n402#1:571,4\n402#1:575\n402#1:576\n402#1:577\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<AlbumViewData, Unit> {
        final /* synthetic */ PersonDetailAlbumFragment this$0;

        /* compiled from: View.kt */
        @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnNextLayout$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 PersonDetailAlbumFragment.kt\ncom/oplus/gallery/explorepage/person/PersonDetailAlbumFragment$doViewCreated$1\n*L\n1#1,432:1\n72#2:433\n73#2:435\n402#3:434\n*E\n"})
        /* renamed from: com.oplus.gallery.explorepage.person.PersonDetailAlbumFragment$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class View$OnLayoutChangeListenerC0759a implements View.OnLayoutChangeListener {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ PersonDetailAlbumFragment f13936a;

            public View$OnLayoutChangeListenerC0759a(PersonDetailAlbumFragment personDetailAlbumFragment) {
                this.f13936a = personDetailAlbumFragment;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                view.removeOnLayoutChangeListener(this);
                int i9 = PersonDetailAlbumFragment.x1;
                this.f13936a.P3().J(view.getMeasuredHeight());
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PersonDetailAlbumFragment personDetailAlbumFragment) {
            super(1);
            this.this$0 = personDetailAlbumFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AlbumViewData albumViewData) {
            invoke(albumViewData);
            return Unit.INSTANCE;
        }

        public final void invoke(AlbumViewData albumViewData) {
            PersonDetailHeaderView personDetailHeaderView;
            this.this$0.n1 = albumViewData.getTitle();
            PersonDetailAlbumFragment personDetailAlbumFragment = this.this$0;
            PersonDetailHeaderView personDetailHeaderView2 = personDetailAlbumFragment.q1;
            PersonDetailHeaderView personDetailHeaderView3 = null;
            String str = null;
            personDetailHeaderView3 = null;
            if (personDetailHeaderView2 != null) {
                AlbumViewData albumViewData2 = personDetailHeaderView2.getAlbumViewData();
                if (albumViewData2 != null) {
                    str = albumViewData2.getId();
                }
                if (!Intrinsics.areEqual(str, albumViewData.getId()) && personDetailAlbumFragment.u1) {
                    personDetailAlbumFragment.u1 = false;
                    kim.g(R$string.main_setas_face_cover_success_caption);
                }
            } else {
                View view = personDetailAlbumFragment.getView();
                if (!(view == null || (personDetailHeaderView = (PersonDetailHeaderView) view.findViewById(R$id.timeline_header)) == null)) {
                    personDetailHeaderView.setProfileClickCallback(new sxe(personDetailAlbumFragment, personDetailHeaderView));
                    personDetailHeaderView.setTitleClickCallback(new txe(personDetailAlbumFragment, personDetailHeaderView));
                    personDetailHeaderView3 = personDetailHeaderView;
                }
                personDetailAlbumFragment.q1 = personDetailHeaderView3;
            }
            PersonDetailAlbumFragment personDetailAlbumFragment2 = this.this$0;
            PersonDetailHeaderView personDetailHeaderView4 = personDetailAlbumFragment2.q1;
            if (personDetailHeaderView4 != null) {
                personDetailHeaderView4.setAlbumViewData(albumViewData);
                PersonDetailAlbumFragment.P4(personDetailAlbumFragment2, false, false, 3);
                if (!ViewCompat.isLaidOut(personDetailHeaderView4) || personDetailHeaderView4.isLayoutRequested()) {
                    personDetailHeaderView4.addOnLayoutChangeListener(new View$OnLayoutChangeListenerC0759a(personDetailAlbumFragment2));
                } else {
                    personDetailAlbumFragment2.P3().J(personDetailHeaderView4.getMeasuredHeight());
                }
            }
        }
    }

    /* compiled from: PersonDetailAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ PersonDetailAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PersonDetailAlbumFragment personDetailAlbumFragment) {
            super(1);
            this.this$0 = personDetailAlbumFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num);
            return Unit.INSTANCE;
        }

        /* JADX WARNING: Removed duplicated region for block: B:10:0x001f  */
        /* JADX WARNING: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(java.lang.Integer r3) {
            /*
                r2 = this;
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                int r3 = r3.intValue()
                r0 = 30
                r1 = 1
                if (r3 <= r0) goto L_0x0016
                com.oplus.gallery.explorepage.person.PersonDetailAlbumFragment r3 = r2.this$0
                int r0 = com.oplus.gallery.explorepage.person.PersonDetailAlbumFragment.x1
                boolean r3 = r3.W0
                if (r3 == 0) goto L_0x0016
                r3 = r1
                goto L_0x0017
            L_0x0016:
                r3 = 0
            L_0x0017:
                com.oplus.gallery.explorepage.person.PersonDetailAlbumFragment r2 = r2.this$0
                int r0 = com.oplus.gallery.explorepage.person.PersonDetailAlbumFragment.x1
                boolean r0 = r2.X0
                if (r3 == r0) goto L_0x002c
                r3 = r0 ^ 1
                r2.X0 = r3
                androidx.fragment.app.FragmentActivity r2 = r2.getActivity()
                if (r2 == 0) goto L_0x002c
                r2.invalidateOptionsMenu()
            L_0x002c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.explorepage.person.PersonDetailAlbumFragment.b.invoke(java.lang.Integer):void");
        }
    }

    /* compiled from: PersonDetailAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c implements prk.b {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PersonDetailAlbumFragment f13937a;

        /* compiled from: PersonDetailAlbumFragment.kt */
        @DebugMetadata(c = "com.oplus.gallery.explorepage.person.PersonDetailAlbumFragment$mListener$1$onSaved$2", f = "PersonDetailAlbumFragment.kt", i = {}, l = {TsExtractor.TS_STREAM_TYPE_SPLICE_INFO}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $text;
            int label;
            final /* synthetic */ PersonDetailAlbumFragment this$0;
            final /* synthetic */ c this$1;

            /* compiled from: PersonDetailAlbumFragment.kt */
            @DebugMetadata(c = "com.oplus.gallery.explorepage.person.PersonDetailAlbumFragment$mListener$1$onSaved$2$groupName$1", f = "PersonDetailAlbumFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.oplus.gallery.explorepage.person.PersonDetailAlbumFragment$c$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0760a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
                final /* synthetic */ String $text;
                int label;
                final /* synthetic */ c this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0760a(c cVar, String str, Continuation<? super C0760a> continuation) {
                    super(2, continuation);
                    this.this$0 = cVar;
                    this.$text = str;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0760a(this.this$0, this.$text, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    String str;
                    com.oplus.gallery.business_lib.timeline.viewmodel.a aVar;
                    com.oplus.gallery.business_lib.timeline.viewmodel.a aVar2;
                    String id;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        c cVar = this.this$0;
                        String str2 = this.$text;
                        cVar.getClass();
                        IScanDM i = e01.i();
                        Context context = zt4.f13129a;
                        Context context2 = null;
                        if (context == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            context = null;
                        }
                        PersonDetailAlbumFragment personDetailAlbumFragment = cVar.f13937a;
                        Pair l = i.l(context, str2, personDetailAlbumFragment.o1, 0);
                        Long l2 = (Long) l.first;
                        Integer num = (Integer) l.second;
                        long j = personDetailAlbumFragment.o1;
                        if (l2 == null || l2.longValue() != j) {
                            AlbumViewData albumViewData = personDetailAlbumFragment.a1;
                            if (albumViewData == null || (id = albumViewData.getId()) == null || (str = StringsKt__StringsJVMKt.replace$default(id, String.valueOf(personDetailAlbumFragment.o1), String.valueOf(l2), false, 4, (Object) null)) == null) {
                                str = "";
                            }
                            Intrinsics.checkNotNull(l2);
                            PersonAlbumViewData personAlbumViewData = new PersonAlbumViewData(str, 0, "/Person/PersonAlbum", true, 0, 0, "", null, null, null, null, null, l2.longValue(), Utf8.MASK_2BYTES, null);
                            personDetailAlbumFragment.o1 = l2.longValue();
                            personDetailAlbumFragment.L4(personAlbumViewData);
                            TimelineViewModel Q3 = personDetailAlbumFragment.Q3();
                            com.oplus.gallery.framework.abilities.data.model.a<qlc> L3 = BaseTimeNodeFragment.L3(personDetailAlbumFragment, null, 3);
                            Q3.getClass();
                            Intrinsics.checkNotNullParameter(L3, RequestData.TYPE_MODEL);
                            com.oplus.gallery.business_lib.timeline.viewmodel.e eVar = Q3.p;
                            if (eVar != null) {
                                aVar = eVar.e;
                            } else {
                                aVar = null;
                            }
                            if (aVar != null) {
                                Intrinsics.checkNotNullParameter(L3, "value");
                                aVar.d = L3;
                            }
                            kg8.e(Q3.f13675a, "setDataModel. model register listener:" + L3, null);
                            dgm dgm = Q3.B;
                            L3.registerContentChangedListener(dgm);
                            Q3.m.put(Q3.P(), dgm);
                            Q3.getSelectionModel().h(Q3);
                            com.oplus.gallery.business_lib.timeline.viewmodel.e eVar2 = Q3.p;
                            if (eVar2 != null) {
                                aVar2 = eVar2.e;
                            } else {
                                aVar2 = null;
                            }
                            Q3.f0(TimelineViewModel.H(Q3, aVar2, "setDataModel"), true);
                        }
                        Intrinsics.checkNotNull(num);
                        if (num.intValue() > 0) {
                            return str2;
                        }
                        String C = e01.i().C(0, personDetailAlbumFragment.o1);
                        if (C != null) {
                            return C;
                        }
                        Context context3 = zt4.f13129a;
                        if (context3 != null) {
                            context2 = context3;
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                        }
                        String string = context2.getResources().getString(R$string.model_ambiguous_face_album);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        return string;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
                    return ((C0760a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(PersonDetailAlbumFragment personDetailAlbumFragment, c cVar, String str, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = personDetailAlbumFragment;
                this.this$1 = cVar;
                this.$text = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.this$1, this.$text, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                AlbumViewData albumViewData;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    C0760a aVar = new C0760a(this.this$1, this.$text, null);
                    this.label = 1;
                    obj = BuildersKt.withContext(io2, aVar, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str = (String) obj;
                PersonDetailAlbumFragment personDetailAlbumFragment = this.this$0;
                personDetailAlbumFragment.n1 = str;
                TemplateFragment.a aVar2 = personDetailAlbumFragment.T;
                if (aVar2 != null) {
                    aVar2.setTitle(str);
                }
                PersonDetailHeaderView personDetailHeaderView = this.this$0.q1;
                if (!(personDetailHeaderView == null || (albumViewData = personDetailHeaderView.getAlbumViewData()) == null)) {
                    PersonDetailAlbumFragment personDetailAlbumFragment2 = this.this$0;
                    albumViewData.setTitle(str);
                    PersonDetailAlbumFragment.P4(personDetailAlbumFragment2, false, false, 3);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public c(PersonDetailAlbumFragment personDetailAlbumFragment) {
            this.f13937a = personDetailAlbumFragment;
        }

        @Override // com.oplus.aiunit.vision.prk.b
        public final void a() {
            PersonAlbumViewData personAlbumViewData;
            int i;
            String str;
            Bundle specifiedCount;
            Bundle specifiedCount2;
            int i2 = PersonDetailAlbumFragment.x1;
            PersonDetailAlbumFragment personDetailAlbumFragment = this.f13937a;
            AlbumViewData albumViewData = personDetailAlbumFragment.a1;
            if (albumViewData instanceof PersonAlbumViewData) {
                personAlbumViewData = (PersonAlbumViewData) albumViewData;
            } else {
                personAlbumViewData = null;
            }
            if (personDetailAlbumFragment.r1) {
                int i3 = 0;
                personDetailAlbumFragment.r1 = false;
                if (personDetailAlbumFragment.getActivity() != null) {
                    String g2 = personDetailAlbumFragment.g2(null);
                    if (personAlbumViewData == null || (specifiedCount2 = personAlbumViewData.getSpecifiedCount()) == null) {
                        i = 0;
                    } else {
                        i = specifiedCount2.getInt("key_image_count");
                    }
                    String valueOf = String.valueOf(i);
                    if (!(personAlbumViewData == null || (specifiedCount = personAlbumViewData.getSpecifiedCount()) == null)) {
                        i3 = specifiedCount.getInt("key_video_count");
                    }
                    String valueOf2 = String.valueOf(i3);
                    if (personAlbumViewData != null) {
                        str = personAlbumViewData.getTitle();
                    } else {
                        str = null;
                    }
                    fn0.g(null, null, "17", str, personDetailAlbumFragment.Q3().O(), g2, valueOf2, valueOf, null, 2, null, 6663);
                }
            }
            prk prk = personDetailAlbumFragment.s1;
            if (prk != null) {
                prk.a();
            }
            personDetailAlbumFragment.s1 = null;
        }

        @Override // com.oplus.aiunit.vision.prk.b
        public final void b(String str) {
            PersonAlbumViewData personAlbumViewData;
            int i;
            String str2;
            Bundle specifiedCount;
            Bundle specifiedCount2;
            PersonDetailAlbumFragment personDetailAlbumFragment = this.f13937a;
            int i2 = 0;
            personDetailAlbumFragment.r1 = false;
            if (str == null) {
                kg8.G(3, personDetailAlbumFragment.e0, "onSaved, text is null");
                return;
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new a(personDetailAlbumFragment, this, str, null), 2, null);
            AlbumViewData albumViewData = personDetailAlbumFragment.a1;
            if (albumViewData instanceof PersonAlbumViewData) {
                personAlbumViewData = (PersonAlbumViewData) albumViewData;
            } else {
                personAlbumViewData = null;
            }
            String g2 = personDetailAlbumFragment.g2(null);
            if (personAlbumViewData == null || (specifiedCount2 = personAlbumViewData.getSpecifiedCount()) == null) {
                i = 0;
            } else {
                i = specifiedCount2.getInt("key_image_count");
            }
            String valueOf = String.valueOf(i);
            if (!(personAlbumViewData == null || (specifiedCount = personAlbumViewData.getSpecifiedCount()) == null)) {
                i2 = specifiedCount.getInt("key_video_count");
            }
            String valueOf2 = String.valueOf(i2);
            if (personAlbumViewData != null) {
                str2 = personAlbumViewData.getTitle();
            } else {
                str2 = null;
            }
            fn0.g(str, null, "17", str2, personDetailAlbumFragment.Q3().O(), g2, valueOf2, valueOf, null, 1, null, 6662);
            prk prk = personDetailAlbumFragment.s1;
            if (prk != null) {
                prk.a();
            }
            personDetailAlbumFragment.s1 = null;
        }
    }

    /* compiled from: PersonDetailAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ PersonDetailAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(PersonDetailAlbumFragment personDetailAlbumFragment) {
            super(1);
            this.this$0 = personDetailAlbumFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            prk prk = this.this$0.s1;
            if (prk != null) {
                prk.d();
            }
        }
    }

    /* compiled from: View.kt */
    @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnNextLayout$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 PersonDetailAlbumFragment.kt\ncom/oplus/gallery/explorepage/person/PersonDetailAlbumFragment\n*L\n1#1,432:1\n72#2:433\n73#2:435\n286#3:434\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class e implements View.OnLayoutChangeListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PersonDetailAlbumFragment f13938a;

        public e(PersonDetailAlbumFragment personDetailAlbumFragment) {
            this.f13938a = personDetailAlbumFragment;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            view.removeOnLayoutChangeListener(this);
            int i9 = PersonDetailAlbumFragment.x1;
            this.f13938a.P3().J(view.getMeasuredHeight());
        }
    }

    /* compiled from: PersonDetailAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function1<Set<? extends fue>, Unit> {
        final /* synthetic */ MenuItem $menuItem;
        final /* synthetic */ PersonDetailAlbumFragment this$0;

        /* compiled from: PersonDetailAlbumFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function1<Bundle, Unit> {
            final /* synthetic */ MenuItem $menuItem;
            final /* synthetic */ PersonDetailAlbumFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(MenuItem menuItem, PersonDetailAlbumFragment personDetailAlbumFragment) {
                super(1);
                this.$menuItem = menuItem;
                this.this$0 = personDetailAlbumFragment;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
                invoke(bundle);
                return Unit.INSTANCE;
            }

            public final void invoke(Bundle bundle) {
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                int i = bundle.getInt("key_image_count", 0);
                int i2 = bundle.getInt("key_video_count", 0);
                int i3 = bundle.getInt("key_olive_image_count", 0);
                List integerArrayList = bundle.getIntegerArrayList("key_olive_image_duration");
                if (integerArrayList == null) {
                    integerArrayList = CollectionsKt.emptyList();
                }
                int itemId = this.$menuItem.getItemId();
                this.this$0.f4(integerArrayList, itemId, i, i2, i3);
                if (itemId == com.oplus.gallery.basebiz.R$id.action_free_face_from_group) {
                    BottomMenuHelper H3 = this.this$0.H3();
                    PersonDetailAlbumFragment personDetailAlbumFragment = this.this$0;
                    Lazy<Integer> lazy = BottomMenuHelper.o;
                    H3.q(personDetailAlbumFragment.o1, (TrackCallerEntry) personDetailAlbumFragment.p1.getValue(), 0);
                    rkb.b("19", this.this$0.l1, i, i2, null, 48);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(PersonDetailAlbumFragment personDetailAlbumFragment, MenuItem menuItem) {
            super(1);
            this.this$0 = personDetailAlbumFragment;
            this.$menuItem = menuItem;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Set<? extends fue> set) {
            invoke((Set<fue>) set);
            return Unit.INSTANCE;
        }

        public final void invoke(Set<fue> set) {
            Intrinsics.checkNotNullParameter(set, "it");
            PersonDetailAlbumFragment personDetailAlbumFragment = this.this$0;
            a aVar = new a(this.$menuItem, personDetailAlbumFragment);
            int i = PersonDetailAlbumFragment.x1;
            personDetailAlbumFragment.getClass();
            Intrinsics.checkNotNullParameter(aVar, "getSpecifiedCount");
            personDetailAlbumFragment.Q3().getSelectedItemSpecifiedInfo(CollectionsKt.listOf((Object[]) new String[]{"key_image_count", "key_video_count", "key_olive_image_count", "key_olive_image_duration"}), aVar);
        }
    }

    /* compiled from: PersonDetailAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class g implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13939a;

        public g(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f13939a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13939a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13939a;
        }

        public final int hashCode() {
            return this.f13939a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13939a.invoke(obj);
        }
    }

    /* compiled from: PersonDetailAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<TrackCallerEntry> {
        final /* synthetic */ PersonDetailAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(PersonDetailAlbumFragment personDetailAlbumFragment) {
            super(0);
            this.this$0 = personDetailAlbumFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TrackCallerEntry invoke() {
            PersonDetailAlbumFragment personDetailAlbumFragment = this.this$0;
            String str = personDetailAlbumFragment.k1;
            String O = personDetailAlbumFragment.Q3().O();
            PersonDetailAlbumFragment personDetailAlbumFragment2 = this.this$0;
            String str2 = personDetailAlbumFragment2.l1;
            AlbumViewData albumViewData = personDetailAlbumFragment2.a1;
            PersonAlbumViewData personAlbumViewData = albumViewData instanceof PersonAlbumViewData ? (PersonAlbumViewData) albumViewData : null;
            String title = personAlbumViewData != null ? personAlbumViewData.getTitle() : null;
            this.this$0.g2("2006002");
            return new TrackCallerEntry(str, O, str2, title, "face_album_page");
        }
    }

    public static void P4(PersonDetailAlbumFragment personDetailAlbumFragment, boolean z, boolean z2, int i2) {
        if ((i2 & 1) != 0) {
            z = personDetailAlbumFragment.P3().w();
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        PersonDetailHeaderView personDetailHeaderView = personDetailAlbumFragment.q1;
        if (personDetailHeaderView != null) {
            personDetailHeaderView.b(Boolean.valueOf(z), z2);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment
    public final void J4() {
        super.J4();
        O4();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final com.oplus.gallery.framework.abilities.data.model.a K3(Bundle bundle, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(str, "modelType");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        long j = this.o1;
        if (j != 0) {
            bundle.putLong("group_id", j);
        } else {
            Bundle arguments = getArguments();
            if (arguments != null) {
                str2 = arguments.getString("media-path");
            } else {
                str2 = null;
            }
            bundle.putString("path_str", str2);
        }
        return y45.c(bundle, "/Person/PersonAlbum");
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment
    public final void L4(AlbumViewData albumViewData) {
        boolean z;
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
        Bundle supportedAbilities = albumViewData.getSupportedAbilities();
        if (supportedAbilities != null) {
            z = supportedAbilities.getBoolean("isSupportCreateMemory");
        } else {
            z = false;
        }
        this.W0 = z;
        super.L4(albumViewData);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.aiunit.vision.uim.a
    public final void M() {
        boolean z;
        String str;
        super.M();
        String str2 = this.n1;
        if (str2 == null || str2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            String str3 = this.n1;
            AlbumViewData albumViewData = this.a1;
            if (albumViewData != null) {
                str = albumViewData.getTitle();
            } else {
                str = null;
            }
            if (StringsKt__StringsJVMKt.equals$default(str3, str, false, 2, null)) {
                return;
            }
        }
        O4();
    }

    public final void N4(PersonDetailTimelineViewModel personDetailTimelineViewModel) {
        if (getContext() != null) {
            StyleData styleData = new StyleData();
            styleData.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 1);
            styleData.put(StyleData.KEY_THUMB_SIZE_TYPE, 8);
            styleData.put(StyleData.KEY_THUMB_STROKE_WIDTH, Float.valueOf(getResources().getDimension(R$dimen.common_round_drawable_frame_stroke_width)));
            styleData.put(StyleData.KEY_THUMB_STROKE_PAINT_COLOR, Integer.valueOf(getResources().getColor(R$color.common_round_drawable_frame_stroke_color, null)));
            styleData.put(StyleData.KEY_THUMB_LAYOUT_BOTTOM_COVER_PAINT_COLOR, Integer.valueOf(getResources().getColor(R$color.common_person_cover_mask_color, null)));
            personDetailTimelineViewModel.addStyle(StyleType.TYPE_PERSON_COVER_THUMB_STYLE, styleData);
        }
    }

    public final void O4() {
        TemplateFragment.a aVar;
        boolean z;
        String str;
        if (!P3().w() && (aVar = this.T) != null) {
            String str2 = this.n1;
            if (str2 == null || str2.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                str = getResources().getString(R$string.base_back_title_with_no_name);
            } else {
                str = this.n1;
            }
            aVar.setTitle(str);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int P2() {
        return R$menu.base_selection_face_album_without_creation_append_to_split_tab;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        TimelineViewModel Q3 = Q3();
        Intrinsics.checkNotNull(Q3, "null cannot be cast to non-null type com.oplus.gallery.explorepage.person.PersonDetailTimelineViewModel");
        PersonDetailTimelineViewModel personDetailTimelineViewModel = (PersonDetailTimelineViewModel) Q3;
        personDetailTimelineViewModel.e0.observe(this, new g(new a(this)));
        personDetailTimelineViewModel.f0.observe(this, new g(new b(this)));
        P3().g(this.w1);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.explore_fragment_person_detail;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        PersonDetailHeaderView personDetailHeaderView;
        Intrinsics.checkNotNullParameter(bVar, "config");
        super.a(bVar);
        boolean d4 = d4(bVar);
        if (d4 && (personDetailHeaderView = this.q1) != null) {
            P4(this, false, d4, 1);
            if (!ViewCompat.isLaidOut(personDetailHeaderView) || personDetailHeaderView.isLayoutRequested()) {
                personDetailHeaderView.addOnLayoutChangeListener(new e(this));
            } else {
                P3().J(personDetailHeaderView.getMeasuredHeight());
            }
        }
        com.oplus.gallery.foundation.uikit.responsiveui.b.a(bVar, new d(this));
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final boolean b4() {
        return this.m1;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void c3() {
        super.c3();
        PersonDetailHeaderView personDetailHeaderView = this.q1;
        if (personDetailHeaderView != null) {
            personDetailHeaderView.setVisibility(0);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String d2() {
        return this.l1;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String e2() {
        return this.k1;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String g2(String str) {
        Intrinsics.areEqual(str, "2006002");
        return "face_album_page";
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final ArrayList h4() {
        ArrayList arrayList = new ArrayList();
        AppUiResponder.b k = k();
        Lazy lazy = bbm.f2297a;
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        arrayList.add(new z2f(bbm.c(requireContext, k.f14055a.f14056a.intValue(), k.b.f14056a.intValue()), new uxe(this), f3()));
        return arrayList;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final TimelineViewModel i4() {
        ViewModel viewModel = new ViewModelProvider(this).get(PersonDetailTimelineViewModel.class);
        PersonDetailTimelineViewModel personDetailTimelineViewModel = (PersonDetailTimelineViewModel) viewModel;
        personDetailTimelineViewModel.O = this.m1;
        N4(personDetailTimelineViewModel);
        return (TimelineViewModel) viewModel;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void j3(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        H3().c = menuItem.getItemId();
        f fVar = new f(this, menuItem);
        Intrinsics.checkNotNullParameter(fVar, "completedHandle");
        Q3().submitSelection(fVar);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final void k4() {
        super.k4();
        P4(this, true, false, 2);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final void l4() {
        super.l4();
        P4(this, false, false, 2);
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        TimelineViewModel Q3 = Q3();
        Intrinsics.checkNotNull(Q3, "null cannot be cast to non-null type com.oplus.gallery.explorepage.person.PersonDetailTimelineViewModel");
        N4((PersonDetailTimelineViewModel) Q3);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("media-path");
            if (string != null) {
                fue b2 = fue.b(string);
                String str = b2.b;
                Intrinsics.checkNotNullExpressionValue(str, "getSuffix(...)");
                this.o1 = Long.parseLong(str);
                String fue = b2.toString();
                Intrinsics.checkNotNullExpressionValue(fue, "toString(...)");
                L4(new PersonAlbumViewData(fue, 0, "/Person/PersonAlbum", true, 0, 0, arguments.getString("album_title"), null, null, null, null, null, this.o1, Utf8.MASK_2BYTES, null));
            }
            this.n1 = arguments.getString("album_title");
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        boolean z;
        MenuButton menuButton;
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        if (isResumed()) {
            menu.clear();
            if (P3().w()) {
                COUIToolbar cOUIToolbar = this.F;
                if (cOUIToolbar != null) {
                    cOUIToolbar.setIsTitleCenterStyle(true);
                }
                TemplateFragment.t3(this, false);
                menuInflater.inflate(R$menu.base_opt_album_button_cancel, menu);
                MenuItem findItem = menu.findItem(com.oplus.gallery.basebiz.R$id.action_cancel);
                if (findItem != null) {
                    View actionView = findItem.getActionView();
                    if (actionView instanceof MenuButton) {
                        menuButton = (MenuButton) actionView;
                    } else {
                        menuButton = null;
                    }
                    this.K0 = menuButton;
                    if (menuButton != null) {
                        menuButton.setOnClickListener(new vhc(1, this, findItem));
                    }
                }
            } else {
                menuInflater.inflate(R$menu.main_opt_person_detail, menu);
                v4(menu.findItem(com.oplus.gallery.basebiz.R$id.action_filter));
                MenuItem findItem2 = menu.findItem(com.oplus.gallery.basebiz.R$id.action_create_memories);
                this.J0 = findItem2;
                if (findItem2 != null) {
                    findItem2.setIcon(wv5.d(R$drawable.base_menu_ic_create_memories, getContext()));
                }
                MenuItem menuItem = this.J0;
                if (menuItem != null) {
                    if (!this.X0 || BaseTimeNodeFragment.X3(this)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    menuItem.setVisible(z);
                }
                MenuItem findItem3 = menu.findItem(com.oplus.gallery.basebiz.R$id.action_select);
                if (findItem3 != null) {
                    findItem3.setEnabled(!V3());
                }
            }
            TemplateFragment.I2(this, P3().G(), true, false, 8);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        prk prk = this.s1;
        if (prk != null) {
            prk.a();
        }
        DialogFragment dialogFragment = this.t1;
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, MapController.ITEM_LAYER_TAG);
        if (!isResumed()) {
            return false;
        }
        if (menuItem.getItemId() == com.oplus.gallery.basebiz.R$id.action_create_memories) {
            com.oplus.gallery.framework.abilities.data.model.a L3 = BaseTimeNodeFragment.L3(this, null, 3);
            kg8.b(this.e0, 3, "onOptionsItemSelected: ID: action_create_memories");
            fe0 fe0 = new fe0();
            Intrinsics.checkNotNull(L3, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.data.model.AlbumModel");
            dh0 dh0 = (dh0) L3;
            Intrinsics.checkNotNullParameter(dh0, "albumModel");
            fe0.d = dh0;
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.activity.BaseActivity");
            BaseActivity baseActivity = (BaseActivity) activity;
            Intrinsics.checkNotNullParameter(baseActivity, "activity");
            fe0.e = new WeakReference<>(baseActivity);
            fe0.d(getLifecycle());
            fe0.f8198a = (TrackCallerEntry) this.p1.getValue();
            jxc.f(17, fe0.a(), null, 12);
            return true;
        }
        super.onOptionsItemSelected(menuItem);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putLong("group_id", this.o1);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment, com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final void s4(int i2, Bundle bundle) {
        vam e2;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        super.s4(i2, bundle);
        ybm m0 = Q3().m0(P3().n.d.i.f4628a);
        if (m0 != null && (e2 = m0.e(i2)) != null) {
            bundle.putString("media-item-path", e2.getId());
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment
    public final void u4(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "savedInstanceState");
        this.o1 = bundle.getLong("group_id", 0);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void x2(String str) {
        this.l1 = str;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void y3(boolean z) {
        PersonDetailHeaderView personDetailHeaderView;
        super.y3(z);
        if (BaseTimeNodeFragment.X3(this) && (personDetailHeaderView = this.q1) != null) {
            personDetailHeaderView.setVisibility(8);
        }
    }

    /* compiled from: PersonDetailAlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class h implements TimelineView.f {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PersonDetailAlbumFragment f13940a;

        public h(PersonDetailAlbumFragment personDetailAlbumFragment) {
            this.f13940a = personDetailAlbumFragment;
        }

        @Override // com.oplus.gallery.business_lib.timeline.view.TimelineView.f
        public final void b(int i) {
            int i2;
            int i3 = PersonDetailAlbumFragment.x1;
            PersonDetailAlbumFragment personDetailAlbumFragment = this.f13940a;
            TimelineView P3 = personDetailAlbumFragment.P3();
            int scrollY = (-P3.n.d.i().A) - P3.getScrollY();
            PersonDetailHeaderView personDetailHeaderView = personDetailAlbumFragment.q1;
            if (personDetailHeaderView != null) {
                i2 = personDetailHeaderView.getMeasuredHeight();
            } else {
                i2 = 0;
            }
            int i4 = scrollY - i2;
            PersonDetailHeaderView personDetailHeaderView2 = personDetailAlbumFragment.q1;
            if (personDetailHeaderView2 != null) {
                personDetailHeaderView2.setTranslationY((float) i4);
            }
            TemplateFragment.a aVar = personDetailAlbumFragment.T;
            if (aVar != null) {
                aVar.V(i);
            }
        }

        @Override // com.oplus.gallery.business_lib.timeline.view.TimelineView.f
        public final void c(int i, int i2) {
        }
    }
}
