package com.oplus.aiunit.vision;

import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaMetadataImpl.kt */
/* loaded from: classes8.dex */
public final class s7c implements qyc {

    /* renamed from: a  reason: collision with root package name */
    public final Map<String, Object> f9785a;
    public final Lazy b = LazyKt.lazy(new a(this));

    /* compiled from: MediaMetadataImpl.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Set<? extends String>> {
        final /* synthetic */ s7c this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(s7c s7c) {
            super(0);
            this.this$0 = s7c;
        }

        /* Return type fixed from 'java.util.Set<java.lang.String>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Set<? extends String> invoke() {
            return this.this$0.f9785a.keySet();
        }
    }

    public s7c(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "data");
        this.f9785a = map;
    }

    @Override // com.oplus.aiunit.vision.qyc
    public final Object a(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        return this.f9785a.get(str);
    }

    @Override // com.oplus.aiunit.vision.qyc
    public final Set<String> getKeys() {
        return (Set) this.b.getValue();
    }

    public final String toString() {
        Intrinsics.checkNotNullParameter(this, "<this>");
        Intrinsics.checkNotNullParameter("MediaMapMetadata", "host");
        return if3.a("MediaMapMetadata(", CollectionsKt___CollectionsKt.joinToString$default(getKeys(), null, null, null, 0, null, new pyc(this), 31, null), ")");
    }
}
