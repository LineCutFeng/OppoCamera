package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MainTabAlbumSetFragment.kt */
/* loaded from: classes8.dex */
public final class c4c extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
    public static final c4c INSTANCE = new c4c();

    /* compiled from: MainTabAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $result;
        final /* synthetic */ Map<String, Object> $resultMap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Map<String, ? extends Object> map) {
            super(0);
            this.$result = str;
            this.$resultMap = map;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[doCreateAlbumAction] result = ");
            sb.append(this.$result);
            sb.append(", resultMap = ");
            Map<String, Object> map = this.$resultMap;
            sb.append(map != null ? Integer.valueOf(map.size()) : null);
            return sb.toString();
        }
    }

    public c4c() {
        super(2);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
        invoke(str, map);
        return Unit.INSTANCE;
    }

    public final void invoke(String str, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(str, "result");
        kg8.c("MainTabAlbumSetFragment", 3, new a(str, map));
    }
}
