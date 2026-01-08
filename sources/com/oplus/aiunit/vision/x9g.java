package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuGifActionRule.kt */
/* loaded from: classes8.dex */
public final class x9g extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0<Unit> $onDone;
    final /* synthetic */ Map<String, Object> $paramMap;
    final /* synthetic */ gag this$0;

    /* compiled from: PhotoMenuGifActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
        final /* synthetic */ Function0<Unit> $onDone;
        final /* synthetic */ gag this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function0<Unit> function0, gag gag) {
            super(2);
            this.$onDone = function0;
            this.this$0 = gag;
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
            PhotoPageManagementViewModel.I(this.this$0.c.S().h, PhotoPageManagementViewModel.JumpablePage.SYNTHESIS_GIF_PAGE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x9g(Map<String, ? extends Object> map, Function0<Unit> function0, gag gag) {
        super(0);
        this.$paramMap = map;
        this.$onDone = function0;
        this.this$0 = gag;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        jxc.f(41, this.$paramMap, new a(this.$onDone, this.this$0), 8);
    }
}
