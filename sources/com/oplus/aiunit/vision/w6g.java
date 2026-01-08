package com.oplus.aiunit.vision;

import androidx.annotation.IdRes;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.tracing.constant.PictureTrackConstant$Value$MenuOperationAction;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoMenuDetailActionRule.kt */
@SourceDebugExtension({"SMAP\nPhotoMenuDetailActionRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuDetailActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuDetailActionRule\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,132:1\n1#2:133\n*E\n"})
/* loaded from: classes8.dex */
public final class w6g extends j3g {
    public final BaseActivity k;
    public nxc l;
    public Function0<Unit> m;
    public final Object n = new Object();

    /* compiled from: PhotoMenuDetailActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<if5, Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        public final void invoke(if5 if5) {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(if5 if5) {
            invoke(if5);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PhotoMenuDetailActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
        final /* synthetic */ w6g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(w6g w6g) {
            super(2);
            this.this$0 = w6g;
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
            this.this$0.c.I().h(!Intrinsics.areEqual(this.this$0.c.I().l.getValue(), Boolean.TRUE), true);
            w6g w6g = this.this$0;
            synchronized (w6g.n) {
                Function0<Unit> function0 = w6g.m;
                if (function0 != null) {
                    function0.invoke();
                }
                w6g.l = null;
                w6g.m = null;
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w6g(@IdRes int i, PhotoViewModel photoViewModel, BaseActivity baseActivity) {
        super("PhotoMenuDetailActionRule", i, photoViewModel, (int[]) null, 24);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        this.k = baseActivity;
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        PictureTrackConstant$Value$MenuOperationAction pictureTrackConstant$Value$MenuOperationAction;
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        ExtraMap extraMap = new ExtraMap();
        if (Intrinsics.areEqual(this.c.I().l.getValue(), Boolean.TRUE)) {
            pictureTrackConstant$Value$MenuOperationAction = PictureTrackConstant$Value$MenuOperationAction.ENTER;
        } else {
            pictureTrackConstant$Value$MenuOperationAction = PictureTrackConstant$Value$MenuOperationAction.EXIT;
        }
        extraMap.putString("oper_action", pictureTrackConstant$Value$MenuOperationAction.getActionCode());
        j3g.p(this, TrackHelper.VALUE_SOURCE_DD, extraMap, null, 4);
        synchronized (this.n) {
            this.m = function0;
            Unit unit = Unit.INSTANCE;
        }
        r(qlc);
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void m(jj5 jj5) {
        String str;
        Intrinsics.checkNotNullParameter(jj5, "diffedFocusViewData");
        synchronized (this.n) {
            nxc nxc = this.l;
            if (nxc != null) {
                if (jj5.a()) {
                    nxc.a();
                    Function0<Unit> function0 = this.m;
                    if (function0 != null) {
                        function0.invoke();
                    }
                } else {
                    PhotoItemViewData photoItemViewData = jj5.f5920a;
                    String str2 = null;
                    if (photoItemViewData != null) {
                        str = photoItemViewData.f;
                    } else {
                        str = null;
                    }
                    PhotoItemViewData photoItemViewData2 = jj5.b;
                    if (photoItemViewData2 != null) {
                        str2 = photoItemViewData2.f;
                    }
                    if (!Intrinsics.areEqual(str, str2)) {
                        nxc.a();
                        PhotoItemViewData photoItemViewData3 = jj5.b;
                        if (photoItemViewData3 != null) {
                            this.c.H().getClass();
                            qlc u = j.u(photoItemViewData3);
                            if (u != null) {
                                r(u);
                            }
                        }
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void r(qlc qlc) {
        jf5 jf5 = new jf5();
        BaseActivity baseActivity = this.k;
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        jf5.f = new WeakReference<>(baseActivity);
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        jf5.d = qlc;
        a aVar = a.INSTANCE;
        Intrinsics.checkNotNullParameter(aVar, "detailsOperationRegister");
        jf5.e = aVar;
        jf5.f8198a = h();
        this.l = jxc.f(21, jf5.a(), new b(this), 8);
    }
}
