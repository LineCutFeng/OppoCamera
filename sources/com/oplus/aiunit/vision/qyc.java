package com.oplus.aiunit.vision;

import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Metadata.kt */
/* loaded from: classes8.dex */
public interface qyc {

    /* compiled from: Metadata.kt */
    /* loaded from: classes8.dex */
    public static final class a implements qyc {

        /* renamed from: a  reason: collision with root package name */
        public static final a f9213a = new a();
        public static final Set<String> b = SetsKt.emptySet();

        @Override // com.oplus.aiunit.vision.qyc
        public final Object a(String str) {
            Intrinsics.checkNotNullParameter(str, "key");
            return null;
        }

        @Override // com.oplus.aiunit.vision.qyc
        public final Set<String> getKeys() {
            return b;
        }

        public final String toString() {
            Intrinsics.checkNotNullParameter(this, "<this>");
            Intrinsics.checkNotNullParameter("Empty", "host");
            return if3.a("Empty(", CollectionsKt___CollectionsKt.joinToString$default(b, null, null, null, 0, null, new pyc(this), 31, null), ")");
        }
    }

    Object a(String str);

    Set<String> getKeys();
}
